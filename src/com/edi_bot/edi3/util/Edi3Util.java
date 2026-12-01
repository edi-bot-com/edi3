package com.edi_bot.edi3.util;

import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.bean.Edi3Extra;
import com.edi_bot.edi3.bean.Edi3ExtraAmount;
import com.edi_bot.edi3.bean.Edi3Item;
import com.edi_bot.edi3.bean.Edi3Party;
import com.edi_bot.edi3.bean.Edi3Tax;
import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.sql.Timestamp;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Calendar;
import java.util.Date;
import java.util.GregorianCalendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.TimeZone;

/**
 * Reads and writes an Edi-Bot-3 message, and helps fill it correctly.
 *
 * <p>Most callers need three methods. {@link #serializeJson} writes an {@link Edi3} as JSON.
 * {@link #deserializeJson} reads that JSON back. {@link #calc} fills the net, tax and gross amounts from the lines.
 * {@link #translate} turns a key from {@code language.json} into English, German, French or Italian.
 *
 * <p>The {@code to…} methods are the conversions the setters use: trimming, upper-case ids, dates and numbers.
 * Use them when you handle a value before you put it on a bean. The {@code is…} methods answer which side sends a
 * message type, and whether that type carries prices.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Util {
	/**
	 * Pattern of a date that has no time of day: {@code yyyy-MM-dd}.
	 * A date read without a time is stored as 23:59:59, so the whole day is included.
	 */
	public static final String FORMATDATE = "yyyy-MM-dd";

	/**
	 * Pattern of a date and time in the JSON, with the timezone offset: {@code yyyy-MM-dd'T'HH:mm:ssZ}.
	 * Example: {@code 2026-03-01T23:59:59+0100}.
	 */
	public static final String FORMATDATETIME = "yyyy-MM-dd'T'HH:mm:ssZ";

	/**
	 * Start of a country key in {@code language.json}. The full key is this prefix plus the ISO code, for example {@code Edi3CountryOptionDE}.
	 */
	public final static String OPTIONCOUNTRY = "Edi3CountryOption";

	/**
	 * Start of an extra-field key in {@code language.json}. The full key is this prefix plus the extra id, for example {@code Edi3ExtraOptionDRAWING}.
	 */
	public final static String OPTIONEXTRA = "Edi3ExtraOption";

	/**
	 * Start of a language key in {@code language.json}. The full key is this prefix plus the ISO 639-1 code.
	 */
	public final static String OPTIONLANGUAGE = "Edi3LanguageOption";

	/**
	 * Start of a message-type key in {@code language.json}. The full key is this prefix plus the type, for example {@code Edi3TypeOptionORDER}.
	 */
	public final static String OPTIONTYPE = "Edi3TypeOption";

	/**
	 * Start of a unit key in {@code language.json}. The full key is this prefix plus the unit code, for example {@code Edi3UnitOptionPCE}.
	 */
	public final static String OPTIONUNIT = "Edi3UnitOption";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when the customer sends this message type.
	 * That is a request for quotation, a forecast, an order, an inventory report, a goods receipt, a self-billing
	 * invoice, a complaint, a return, customer master data or a customer message.
	 * The supplier sends quotations, order confirmations, dispatches and invoices, so those return {@code false}.
	 * An empty type returns {@code false}.
	 */
	public static boolean isCustomerOut(String type) {
		if (type == null) {
			return false;
		}
		return (type.equals(Edi3.TYPEREQUESTFORQUOTATION) || type.equals(Edi3.TYPEFORECAST) || type.equals(Edi3.TYPEORDER) || type.equals(Edi3.TYPEINVENTORYREPORT) || type.equals(Edi3.TYPEGOODSRECEIPT) || type.equals(Edi3.TYPESELFBILLING) || type.equals(Edi3.TYPECOMPLAINT) || type.equals(Edi3.TYPERETURNS) || type.equals(Edi3.TYPEMASTERDATACUSTOMER) || type.equals(Edi3.TYPEMESSAGECUSTOMER));
	}

	/**
	 * {@code true} when the customer is the company on this side of the message.
	 * Pass {@code out} as {@code true} to ask about the sender, and {@code false} to ask about the recipient.
	 * For an order the sender is the customer, so {@code isCustomer(true, "ORDER")} is {@code true}.
	 */
	public static boolean isCustomer(boolean out, String type) {
		return (out == isCustomerOut(type));
	}

	/**
	 * {@code true} when the company in the given role sends this message type.
	 * Pass {@code customer} as {@code true} for the customer and {@code false} for the supplier.
	 * For an invoice, {@code isOut(false, "INVOICE")} is {@code true}, because the supplier sends it.
	 */
	public static boolean isOut(boolean customer, String type) {
		return (customer == isCustomerOut(type));
	}

	/**
	 * {@code true} when this message type carries prices: master data, contract, quotation, order request, order,
	 * order confirmation, inventory report, warehouse report, self-billing, invoice, credit note and payment reminder.
	 * Dispatch, receipt, transport and complaint messages return {@code false}. An empty type returns {@code false}.
	 */
	public static boolean isPrice(String type) {
		if (type == null) {
			return false;
		}
		return (type.equals(Edi3.TYPEMASTERDATACUSTOMER) || type.equals(Edi3.TYPEMASTERDATASUPPLIER) || type.equals(Edi3.TYPECONTRACT) || type.equals(Edi3.TYPEREQUESTFORQUOTATION) || type.equals(Edi3.TYPEQUOTATION) || type.equals(Edi3.TYPEORDERREQUEST) || type.equals(Edi3.TYPEORDER) || type.equals(Edi3.TYPEORDERCONFIRMATION) || type.equals(Edi3.TYPEINVENTORYREPORT) || type.equals(Edi3.TYPEWAREHOUSEREPORT) || type.equals(Edi3.TYPESELFBILLING) || type.equals(Edi3.TYPEINVOICE) || type.equals(Edi3.TYPEPAYMENTREMINDER) || type.equals(Edi3.TYPECREDITNOTE));
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Trims spaces and line breaks, and returns {@code null} when nothing is left.
	 * When {@code maxlength} is greater than 0, the result is cut to that many characters.
	 * A {@code maxlength} of 0 keeps the whole trimmed string. The setters use this so a blank field is stored as
	 * {@code null} and left out of the JSON.
	 *
	 * @param value     The text, or {@code null}.
	 * @param maxlength Maximum length, or 0 to keep it all.
	 */
	public static String toNull(String value, int maxlength) {
		if (value == null) {
			return null;
		}
		int i = 0;
		while (i < value.length() && (value.charAt(i) == 32 || value.charAt(i) == 9 || value.charAt(i) == 10 || value.charAt(i) == 13)) {
			i++;
		}
		int j = value.length() - 1;
		while (j >= i && (value.charAt(j) == 32 || value.charAt(j) == 9 || value.charAt(j) == 10 || value.charAt(j) == 13)) {
			j--;
		}
		if (i != 0 || j != value.length() - 1) {
			value = value.substring(i, j + 1);
		}
		if (value.length() == 0) {
			return null;
		}
		if (maxlength > 0 && value.length() > maxlength) {
			value = value.substring(0, maxlength);
		}
		return value;
	}

	/**
	 * Turns free text into an id. Letters become upper case, digits are kept, every other character is dropped.
	 * The result is cut to {@code maxlength} when that is greater than 0. Returns {@code null} when nothing remains.
	 * Document types, languages and currency codes pass through here, so {@code "en"} becomes {@code EN}.
	 *
	 * @param value     The text.
	 * @param maxlength Maximum length, or 0 to keep every character that was kept.
	 */
	public static String toId(String value, int maxlength) {
		value = toNull(value, 0);
		if (value == null) {
			return null;
		}
		if (value.toLowerCase().startsWith("mailto:")) {
			value = value.substring(7);
		}
		StringBuilder result = new StringBuilder();
		boolean email1 = false;
		boolean email2 = false;
		boolean noemail = false;
		char c;
		int i = -1;
		while (++i < value.length() && (maxlength == 0 || result.length() < maxlength)) {
			c = value.charAt(i);
			if ((c >= '0' && c <= '9') || (c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z') || c == '_' || c == '-' || c == '$') {
				result.append(c);
			} else if (c == '@') {
				result.append('@');
				if (!noemail) {
					if (!email1 && i > 0) {
						email1 = true;
					} else {
						noemail = true;
					}
				}
			} else if (c == '.') {
				result.append('.');
				if (!noemail && email1) {
					email2 = true;
				}
			} else if (c == '/') {
				result.append('-');
			} // Ignore unallowed characters
		}
		if (result.length() == 0) {
			return null;
		}
		if (!noemail && email1 && email2) { // This is an email-address => lower case
			return result.toString().toLowerCase();
		}
		return result.toString();
	}

	/**
	 * Turns free text into an id. Letters become upper case, digits are kept, every other character is dropped.
	 * The result is cut to {@code maxlength} when that is greater than 0. Returns {@code null} when nothing remains.
	 * Document types, languages and currency codes pass through here, so {@code "en"} becomes {@code EN}.
	 *
	 * @param value     The text.
	 * @param maxlength Maximum length, or 0 to keep every character that was kept.
	 */
	public static String toIdUpper(String value, int maxlength) {
		value = toId(value, maxlength);
		if (value != null) {
			value = value.toUpperCase();
		}
		return value;
	}

	/**
	 * Text form of a value, for a log line or a PDF cell.
	 * A boolean becomes {@code 1} or {@code 0}. A date uses {@link #FORMATDATETIME}. A number uses {@link #formatDouble}.
	 * {@code null} stays {@code null}.
	 */
	public static String toString(Object value) {
		if (value == null) {
			return null;
		}
		if (String.class.isAssignableFrom(value.getClass())) {
			return (String) value;
		}
		if (boolean.class.isAssignableFrom(value.getClass()) || Boolean.class.isAssignableFrom(value.getClass())) {
			return ((boolean) value) ? "1" : "0";
		}
		if (Calendar.class.isAssignableFrom(value.getClass())) {
			return new SimpleDateFormat(FORMATDATETIME).format(((Calendar) value).getTime());
		}
		if (long.class.isAssignableFrom(value.getClass()) || Long.class.isAssignableFrom(value.getClass())) {
			return String.valueOf((long) value);
		}
		if (double.class.isAssignableFrom(value.getClass()) || Double.class.isAssignableFrom(value.getClass()) || float.class.isAssignableFrom(value.getClass()) || Float.class.isAssignableFrom(value.getClass())) {
			return formatDouble((double) value, 0);
		}
		return value.toString();
	}

	/**
	 * Reads a boolean from a boolean or from text.
	 * {@code true}, {@code 1}, {@code y}, {@code yes}, {@code j}, {@code ja} and {@code X} are {@code true}.
	 * Anything else, including {@code null}, is {@code false}.
	 */
	public static boolean toBoolean(Object value) {
		try {
			if (value != null) {
				if (boolean.class.isAssignableFrom(value.getClass())) {
					return (boolean) value;
				}
				if (Boolean.class.isAssignableFrom(value.getClass())) {
					return ((Boolean) value).booleanValue();
				}
				if (String.class.isAssignableFrom(value.getClass())) {
					String s = toNull((String) value, 0);
					if (s != null) {
						s = s.toLowerCase();
						return (s.equals("true") || s.equals("1") || s.equals("j") || s.equals("ja") || s.equals("y") || s.equals("yes") || s.equals("x"));
					}
				}
			}
		} catch (Exception ignore) {
		}
		return false;
	}

	/**
	 * Reads an integer from a number or from text. A fractional number is rounded to the nearest integer.
	 * Returns 0 when the value is missing or not a number. Line ids use this so {@code "0003"} and {@code 3} agree.
	 */
	public static int toInt(Object value) {
		try {
			if (value != null) {
				if (int.class.isAssignableFrom(value.getClass())) {
					return (int) value;
				}
				if (Integer.class.isAssignableFrom(value.getClass())) {
					return ((Integer) value).intValue();
				}
				if (String.class.isAssignableFrom(value.getClass())) {
					value = toNull((String) value, 0);
					if (value != null) {
						return Integer.parseInt((String) value);
					}
					return 0;
				}
				if (long.class.isAssignableFrom(value.getClass())) {
					return (int) value;
				}
				if (Long.class.isAssignableFrom(value.getClass())) {
					return ((Long) value).intValue();
				}
				if (double.class.isAssignableFrom(value.getClass())) {
					return (int) Math.round((double) value);
				}
				if (Double.class.isAssignableFrom(value.getClass())) {
					return (int) Math.round(((Double) value).doubleValue());
				}
			}
		} catch (Exception ignore) {
		}
		return 0;
	}

	/**
	 * Reads a decimal number from a number or from text.
	 * A comma is accepted as the decimal separator. When both a comma and a dot are present, the one that appears
	 * last is the decimal separator and the other is a thousands separator.
	 * Returns 0 when the value is missing or not a number.
	 */
	public static double toDouble(Object value) {
		try {
			if (value != null) {
				if (String.class.isAssignableFrom(value.getClass())) {
					String s = toNull((String) value, 0);
					if (s != null) {
						int c = s.lastIndexOf(',');
						int p = s.lastIndexOf('.');
						if (c >= 0 && p >= 0) {
							if (p > c) { // "." is decimal => remove ","
								s = s.replace(",", "");
							} else {
								s = s.replace(".", "");
							}
						}
						if (c >= 0) {
							s = s.replace(',', '.');
						}
						return Double.parseDouble(s);
					}
					return 0;
				}
				if (double.class.isAssignableFrom(value.getClass())) {
					return (double) value;
				}
				if (Double.class.isAssignableFrom(value.getClass())) {
					return ((Double) value).doubleValue();
				}
				if (int.class.isAssignableFrom(value.getClass())) {
					return (double) value;
				}
				if (Integer.class.isAssignableFrom(value.getClass())) {
					return ((Integer) value).intValue();
				}
				if (long.class.isAssignableFrom(value.getClass())) {
					return (double) value;
				}
				if (Long.class.isAssignableFrom(value.getClass())) {
					return (double) ((Long) value).longValue();
				}
			}
		} catch (Exception ignore) {
		}
		return 0;
	}

	/**
	 * Rounds half up to {@code digits} places after the decimal point.
	 * Amounts on the beans are stored with 6 digits. A negative {@code digits} returns {@code d} unchanged.
	 */
	public static double round(double d, int digits) {
		if (digits < 0) {
			return d;
		}
		return (new BigDecimal(d)).setScale(digits, RoundingMode.HALF_UP).doubleValue();
	}

	/**
	 * Shared formatter used by {@link #formatDouble}. The pattern keeps ten digits, and {@link #formatDouble} then
	 * cuts the trailing zeros. Do not change this formatter. It is not safe to use from two threads at once.
	 */
	public static final DecimalFormat DOUBLEFORMAT = new DecimalFormat("0.0000000000");

	/**
	 * Decimal text with a dot as the separator and no trailing zeros.
	 * {@code digits} is the number of places the value is rounded to before formatting.
	 * A negative {@code digits} skips that rounding and only cuts trailing zeros.
	 */
	public static String formatDouble(double value, int digits) {
		String result = DOUBLEFORMAT.format(round(value, digits)).replace(',', '.');
		if (digits > 9) {
			return result;
		}
		int count = 10 - digits;
		while (--count >= 0 && result.endsWith("0")) {
			result = result.substring(0, result.length() - 1);
		}
		if (result.endsWith(".")) {
			result = result.substring(0, result.length() - 1);
		}
		return result;
	}

	/**
	 * Reads a {@link java.util.Calendar} from a calendar, a {@link java.util.Date}, a millisecond value or text.
	 * Text may be {@code yyyy-MM-dd}, {@code dd.MM.yyyy} or {@code MM/dd/yyyy}, with an optional time.
	 * A date without a time becomes 23:59:59 of that day. Returns {@code null} when the value cannot be read.
	 */
	public static Calendar toCalendar(Object value) {
		if (value != null) {
			if (Calendar.class.isAssignableFrom(value.getClass())) {
				return (Calendar) value;
			}
			if (String.class.isAssignableFrom(value.getClass())) {
				String s = toNull((String) value, 0);
				if (s != null) {
					StringBuilder f = new StringBuilder();
					s = s.toUpperCase();
					String sep = null;
					int p = s.indexOf('T');
					if (p > 0) { // Separated by "T"
						sep = "T";
					} else { // Separated by space
						p = s.indexOf(' ');
						if (p > 0) {
							sep = " ";
						} else {
							p = s.length();
						}
					}
					if (s.substring(0, p).indexOf('-') > 0) { // Ignore time zone!
						f.append("y-M-d");
					} else if (s.indexOf('/') > 0) {
						f.append("M/d/y");
					} else if (s.indexOf('.') > 0) {
						f.append("d.M.y");
					}
					if (s.indexOf(':') > 0) { // There is time data
						if (f.length() == 0) { // No date => today
							Calendar c = Calendar.getInstance();
							s = c.get(Calendar.YEAR) + "-" + (c.get(Calendar.MONTH) + 1) + "-" + c.get(Calendar.DAY_OF_MONTH) + "T" + s;
							f.append("y-M-d'T'");
							p = 10;
						} else {
							f.append("'");
							f.append(sep);
							f.append("'");
						}
						if (s.indexOf(':') != s.lastIndexOf(':')) {
							f.append("HH:mm:ss");
						} else {
							f.append("H:m");
						}
						if (s.indexOf('+', p) > 0 || s.indexOf('-', p) > 0) { // With timezone
							f.append("Z");
						}
					}
					return toCalendar(s, f.toString());
				}
			}
			if (Date.class.isAssignableFrom(value.getClass())) {
				Calendar c = Calendar.getInstance(TimeZone.getDefault());
				c.setTime((Date) value);
				return c;
			}
			if (Long.class.isAssignableFrom(value.getClass())) {
				Calendar c = Calendar.getInstance(TimeZone.getDefault());
				c.setTimeInMillis((Long) value);
				return c;
			}
			if (Timestamp.class.isAssignableFrom(value.getClass())) {
				Calendar c = Calendar.getInstance(TimeZone.getDefault());
				c.setTimeInMillis(((Timestamp) value).getTime());
				return c;
			}
		}
		return null;
	}

	/**
	 * Parses {@code value} with the given {@link java.text.SimpleDateFormat} pattern.
	 * A two-digit year is put into the current century. A year of 1970 is treated as "no year" and moved to this
	 * year, or to next year when that moment is already past. A time of midnight becomes 23:59:59.
	 * Returns {@code null} when {@code value} or {@code format} is empty, or when the text does not match.
	 */
	public static Calendar toCalendar(String value, String format) {
		if (value == null || value.length() == 0 || format == null) {
			return null;
		}
		try {
			SimpleDateFormat sdf = new SimpleDateFormat(format);
			sdf.setLenient(true);
			if (!format.toLowerCase().contains("z")) { // Use the correct time zone
				sdf.setTimeZone(TimeZone.getDefault());
			}
			Date d = sdf.parse(value);
			Calendar c = Calendar.getInstance();
			int year = c.get(Calendar.YEAR);
			c = sdf.getCalendar();
			if (c == null) {
				c = Calendar.getInstance();
				c.setTime(d);
			}
			if (c.get(Calendar.YEAR) / 100 == 0) {
				c.set(Calendar.YEAR, (year / 100) * 100 + c.get(Calendar.YEAR));
			}
			if (c.get(Calendar.YEAR) == 1970) {
				c.set(Calendar.YEAR, year);
				if (c.getTimeInMillis() < System.currentTimeMillis()) {
					c.add(Calendar.YEAR, 1);
				}
			}
			if (c.get(Calendar.HOUR_OF_DAY) == 0 && c.get(Calendar.MINUTE) == 0 && c.get(Calendar.SECOND) == 0) { // No time included => 23:59:59
				c.set(Calendar.HOUR_OF_DAY, 23);
				c.set(Calendar.MINUTE, 59);
				c.set(Calendar.SECOND, 59);
				c.set(Calendar.MILLISECOND, 0);
			}
			return c;
		} catch (Exception ignore) {
			return null;
		}
	}

	/**
	 * {@code true} when the two strings are equal.
	 * {@code null} and an empty string count as the same, so a missing field matches a blank one.
	 */
	public static boolean equals(String s1, String s2) {
		if ((s1 == null || s1.length() == 0) && (s2 == null || s2.length() == 0)) {
			return true;
		}
		if (s1 == null || s2 == null) {
			return false;
		}
		return s1.equals(s2);
	}

	/**
	 * Copies an InputStream to an OutputStream.
	 */
	public static void copyStream(InputStream in, OutputStream out) throws Exception {
		if (in == null || out == null) {
			return;
		}
		byte[] bytes = new byte[4096];
		int len = -1;
		while ((len = in.read(bytes, 0, bytes.length)) > 0) {
			out.write(bytes, 0, len);
		}
	}

	/**
	 * Returns the bytes of the given InputStream.
	 */
	public static byte[] toBytes(InputStream in) throws Exception {
		if (in == null) {
			return new byte[0];
		}
		ByteArrayOutputStream out = new ByteArrayOutputStream();
		copyStream(in, out);
		out.close();
		return out.toByteArray();
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when {@code extra} is one of the {@code EXTRA…} constants on {@link com.edi_bot.edi3.bean.Edi3Extra}.
	 * Standard ids receive a translated label on the PDF. An id the two companies invented themselves returns {@code false}
	 * and is printed as it is. The internal prefix {@code @} is not a standard id.
	 */
	public static boolean isExtraStandard(String extra) {
		extra = Edi3Util.toNull(extra, 64);
		if (extra == null) {
			return false;
		}
		switch (extra.toUpperCase()) {
			case Edi3Extra.EXTRAARTICLE:
			case Edi3Extra.EXTRACOMMISION:
			case Edi3Extra.EXTRACOMMODITYCODE:
			case Edi3Extra.EXTRACOMMODITYGROUP:
			case Edi3Extra.EXTRACOUNTRYOFORIGIN:
			case Edi3Extra.EXTRACUMULATEDQUANTITY:
			case Edi3Extra.EXTRACUMULATEDRESET:
			case Edi3Extra.EXTRACUMULATEDRESETQUANTITY:
			case Edi3Extra.EXTRACUSTOMERARTICLEID2:
			case Edi3Extra.EXTRACUSTOMERBARCODE:
			case Edi3Extra.EXTRACUSTOMERCOSTCENTER:
			case Edi3Extra.EXTRACUSTOMSCERTIFICATE:
			case Edi3Extra.EXTRACUSTOMSPREFERENCE:
			case Edi3Extra.EXTRACUSTOMSTARIFF:
			case Edi3Extra.EXTRADRAWING:
			case Edi3Extra.EXTRADUNS:
			case Edi3Extra.EXTRAECLASS:
			case Edi3Extra.EXTRAENDCUSTOMERID:
			case Edi3Extra.EXTRAENDCUSTOMERORDERID:
			case Edi3Extra.EXTRAGLN:
			case Edi3Extra.EXTRAGTIN:
			case Edi3Extra.EXTRAHEIGHT:
			case Edi3Extra.EXTRALEADTIME:
			case Edi3Extra.EXTRALENGTH:
			case Edi3Extra.EXTRARESTRICTIONAL:
			case Edi3Extra.EXTRARESTRICTIONECCN:
			case Edi3Extra.EXTRASENT:
			case Edi3Extra.EXTRASSCC:
			case Edi3Extra.EXTRASTOCKDESTINATION:
			case Edi3Extra.EXTRASTOCKMAX:
			case Edi3Extra.EXTRASTOCKMIN:
			case Edi3Extra.EXTRASTOCKORIGIN:
			case Edi3Extra.EXTRASUPPLIERARTICLEID2:
			case Edi3Extra.EXTRASUPPLIERBARCODE:
			case Edi3Extra.EXTRASUPPLIERCOSTCENTER:
			case Edi3Extra.EXTRAWEIGHT:
			case Edi3Extra.EXTRAWIDTH:
				return true;
			default:
				return false;
		}
	}

	/**
	 * {@code true} when {@code type} is one of the {@code TYPE…} constants on {@link Edi3}.
	 * Other type strings are kept, but they have no translated label and {@link #isCustomerOut} does not know who sends them.
	 */
	public static boolean isTypeStandard(String type) {
		type = Edi3Util.toIdUpper(type, 32);
		if (type == null) {
			return false;
		}
		switch (type) {
			case Edi3.TYPECONTRACT:
			case Edi3.TYPEREQUESTFORQUOTATION:
			case Edi3.TYPEQUOTATION:
			case Edi3.TYPEFORECAST:
			case Edi3.TYPEORDERREQUEST:
			case Edi3.TYPEORDER:
			case Edi3.TYPEORDERCONFIRMATION:
			case Edi3.TYPEINVENTORYREPORT:
			case Edi3.TYPEWAREHOUSEREPORT:
			case Edi3.TYPEREADYFORDISPATCH:
			case Edi3.TYPEDISPATCHNOTIFICATION:
			case Edi3.TYPETRANSPORTSTATUS:
			case Edi3.TYPEPROOFOFDELIVERY:
			case Edi3.TYPEGOODSRECEIPT:
			case Edi3.TYPESELFBILLING:
			case Edi3.TYPEINVOICE:
			case Edi3.TYPECREDITNOTE:
			case Edi3.TYPEPAYMENTREMINDER:
			case Edi3.TYPECOMPLAINT:
			case Edi3.TYPERETURNS:
			case Edi3.TYPEMASTERDATACUSTOMER:
			case Edi3.TYPEMASTERDATASUPPLIER:
			case Edi3.TYPEMESSAGECUSTOMER:
			case Edi3.TYPEMESSAGESUPPLIER:
				return true;
			default:
				return false;
		}
	}

	/**
	 * {@code true} when {@code unit} is one of the {@code UNIT…} constants on {@link com.edi_bot.edi3.bean.Edi3Item}.
	 * Those codes follow recommendation 20 of UN/ECE, for example {@code PCE} for a piece and {@code KGM} for a kilogram.
	 * Any other unit is allowed and is printed as written.
	 */
	public static boolean isUnitStandard(String unit) {
		if (toNull(unit, 0) == null) {
			return false;
		}
		switch (unit) {
			case Edi3Item.UNITANN:
			case Edi3Item.UNITBLL:
			case Edi3Item.UNITCMT:
			case Edi3Item.UNITDAY:
			case Edi3Item.UNITFOT:
			case Edi3Item.UNITFTK:
			case Edi3Item.UNITFTQ:
			case Edi3Item.UNITGLL:
			case Edi3Item.UNITGRM:
			case Edi3Item.UNITHUR:
			case Edi3Item.UNITINH:
			case Edi3Item.UNITKGM:
			case Edi3Item.UNITKMT:
			case Edi3Item.UNITKWH:
			case Edi3Item.UNITLBR:
			case Edi3Item.UNITLTR:
			case Edi3Item.UNITMIN:
			case Edi3Item.UNITMMT:
			case Edi3Item.UNITMON:
			case Edi3Item.UNITMTK:
			case Edi3Item.UNITMTQ:
			case Edi3Item.UNITMTR:
			case Edi3Item.UNITPCE:
			case Edi3Item.UNITSET:
			case Edi3Item.UNITSTN:
			case Edi3Item.UNITTNE:
			case Edi3Item.UNITYRD:
				return true;
			default:
				return false;
		}
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Text to print for a country code.
	 * Blank input returns an empty string. When {@code value} has 2 characters <code>${Edi3CountryOption…}</code>,
	 * which {@link #format(String, String)} can replace. Any other value is returned trimmed and without a placeholder.
	 */
	public static String toCountryVerbal(String value) {
		value = toNull(value, 0);
		if (value == null) {
			return "";
		}
		if (value.length() == 2) {
			return "${" + OPTIONCOUNTRY + value.toUpperCase() + "}";
		}
		return value;
	}

	/**
	 * The ISO 4217 currency code in upper case, cut to three characters, or an empty string when {@code value} is blank.
	 * The code is already the label. This method does not wrap a translation placeholder.
	 */
	public static String toCurrencyVerbal(String value) {
		value = toIdUpper(value, 3);
		if (value == null) {
			return "";
		}
		return value;
	}

	/**
	 * Label of an extra id. A standard id becomes <code>${Edi3ExtraOption…}</code> so {@link #translate} can turn it into
	 * a word. An id the two companies defined is returned unchanged. Blank input returns an empty string.
	 */
	public static String toExtraVerbal(String value) {
		value = toNull(value, 0);
		if (value == null) {
			return "";
		}
		if (isExtraStandard(value)) {
			return "${" + OPTIONEXTRA + value + "}";
		}
		return value;
	}

	/**
	 * Text to print for a language code.
	 * Blank input returns an empty string. When {@code value} has 2 characters <code>${Edi3LanguageOption…}</code>,
	 * which {@link #format(String, String)} can replace. Any other value is returned trimmed and without a placeholder.
	 */
	public static String toLanguageVerbal(String value) {
		value = toNull(value, 0);
		if (value == null) {
			return "";
		}
		if (value.length() == 2) {
			return "${" + OPTIONLANGUAGE + value.toUpperCase() + "}";
		}
		return value;
	}

	/**
	 * Label of a message type. A standard type becomes <code>${Edi3TypeOption…}</code> so {@link #translate} can turn
	 * {@code ORDER} into "Order". Any other type is returned unchanged. Blank input returns an empty string.
	 */
	public static String toTypeVerbal(String value) {
		value = toNull(value, 32);
		if (value == null) {
			return "";
		}
		if (isTypeStandard(value)) {
			return "${" + OPTIONTYPE + toIdUpper(value, 32) + "}";
		}
		return value;
	}

	/**
	 * Label of a unit code. A standard unit becomes <code>${Edi3UnitOption…}</code> so {@link #translate} can turn
	 * {@code PCE} into "piece". Any other unit is returned unchanged. Blank input returns an empty string.
	 */
	public static String toUnitVerbal(String value) {
		value = toNull(value, 8);
		if (value == null) {
			return "";
		}
		if (isUnitStandard(value)) {
			return "${" + OPTIONUNIT + value + "}";
		}
		return value;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Builds a stable party id from the address, so the same location gets the same id.
	 * Country and postal code are kept readable. City and street are reduced to a short hash.
	 * When the address is not complete enough, the domain of the e-mail is used, and then the tax id.
	 * Returns {@code null} when none of that is present.
	 *
	 * @param party The party. Country, postal code, city, street, e-mail and tax id are read from it.
	 */
	public static String calcPartyId(Edi3Party party) {
		if (party == null) {
			return null;
		}
		return calcPartyId(party.getCountry(), party.getPostalCode(), party.getCity(), party.getStreet(), party.getEmail(), party.getTaxPayerId());
	}

	/**
	 * Builds a stable party id from the address parts. See {@link #calcPartyId(com.edi_bot.edi3.bean.Edi3Party)}.
	 * The result starts with the country code and up to five characters of the postal code, and ends with a hash of
	 * the city and the street. Street words such as "Strasse" are folded so small spelling differences still match.
	 *
	 * @param country    ISO 3166-1 alpha-2 country code.
	 * @param postalcode Postal code.
	 * @param city       City. Hashed together with the street.
	 * @param street     Street. Hashed together with the city.
	 * @param email      Used when the address cannot be hashed. The domain after {@code @} is returned.
	 * @param taxpayerid Used when neither the address nor the e-mail yields an id.
	 */
	public static String calcPartyId(String country, String postalcode, String city, String street, String email, String taxpayerid) {
		String hash = toIdUpper((city == null ? "" : city.toUpperCase().replace("Ä", "AE").replace("Ö", "OE").replace("Ü", "UE").replace("ß", "SS")) + (street == null ? null : street.toUpperCase().replace("Ä", "AE").replace("Ö", "OE").replace("Ü", "UE").replace("ß", "SS").replace("STREET", "ST").replace("STRASSE", "ST").replace("STR", "ST").replace("-", "").replace(".", "").replace("_", "").replace("@", "")), 0);
		if (hash != null) {
			try {
				MessageDigest sha1 = MessageDigest.getInstance("SHA-1");
				sha1.update(hash.getBytes(StandardCharsets.UTF_8));
				byte[] condensed = new byte[]{0, 0};
				byte[] digest = sha1.digest();
				if (digest != null) {
					int i = -1;
					while (++i < digest.length) {
						condensed[i % 2] = (byte) (condensed[i % 2] ^ digest[i]);
					}
				}
				country = toIdUpper(country, 2);
				country = (country == null ? "" : country);
				postalcode = toIdUpper(postalcode, 5);
				postalcode = (postalcode == null ? "" : postalcode);
				return country + postalcode + new String(Base64.getEncoder().encode(condensed)).substring(0, 16 - country.length() - postalcode.length());
			} catch (Exception ignore) {
			}
		}
		if (email != null) {
			int i = email.indexOf(' ');
			if (i > 0) {
				email = email.substring(0, i);
			}
			i = email.indexOf('@');
			if (i >= 0) {
				return email.substring(i + 1); // Take the URL
			}
		}
		if (taxpayerid != null) {
			return taxpayerid;
		}
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Fills the amounts on the message from its lines and its monetary extras.
	 * Each line net is {@code quantity * basePrice / baseQuantity}, plus the amounts in the line's extras.
	 * Those nets are grouped by tax id. Each {@link com.edi_bot.edi3.bean.Edi3Tax} then receives its net and its
	 * tax amount, which is the net times the percent divided by 100. The message net, tax and gross are set from that.
	 * A tax id that appears on a line but not yet on the message is added with a percent of 0.
	 *
	 * @param edi    The message. Its amount fields are overwritten.
	 * @param digits Decimal places for every sum. 2 is the usual choice for money.
	 */
	public static void calc(Edi3 edi, int digits) {
		if (edi == null) {
			return;
		}
		Map<String, Double> taxnetamounts = new LinkedHashMap<>();
		double result = 0;
		int i = -1;
		while (++i < edi.findItems().size()) {
			edi.findItems().get(i).setNetAmount(calcItemNetAmount(edi.findItems().get(i), taxnetamounts, digits));
			result += edi.findItems().get(i).getNetAmount();
		}
		i = -1;
		while (++i < edi.findExtras().findAmounts().size()) {
			Edi3ExtraAmount feature = edi.findExtras().findAmounts().get(i);
			result += round(feature.getAmount(), digits);
			if (feature.getTaxId() != null) {
				taxnetamounts.put(feature.getTaxId(), round(toDouble(taxnetamounts.get(feature.getTaxId())) + result, digits));
			}
		}
		edi.setNetAmount(result);
		edi.setTaxAmount(0);
		for (String taxid : taxnetamounts.keySet()) {
			if (edi.findTax(taxid, 0) == null) {
				edi.setTax(taxid, 0);
			}
		}
		i = -1;
		while (++i < edi.getTaxes().size()) {
			Edi3Tax tax = edi.getTaxes().get(i);
			Double taxnetamount = taxnetamounts.get(tax.getTaxId());
			if (taxnetamount != null) {
				tax.setNetAmount(round(taxnetamount, digits));
				tax.setTaxAmount(round(taxnetamount * tax.getPercent() / 100, digits));
				edi.setTaxAmount(round(edi.getTaxAmount() + tax.getTaxAmount(), digits));
			} else {
				tax.setNetAmount(0);
				tax.setTaxAmount(0);
			}
			taxnetamounts.remove(tax.getTaxId());
		}
		edi.setGrossAmount(round(edi.getNetAmount() + edi.getTaxAmount(), digits));
	}

	/**
	 * Net amount of one line: {@code quantity * basePrice / baseQuantity}, plus each monetary extra on that line.
	 * The line's own net is added to {@code taxnetamounts} under the line's tax id. An extra amount is added under
	 * its own tax id, or under the line's tax id when the extra says {@link com.edi_bot.edi3.bean.Edi3ExtraAmount#TAXIDITEM}.
	 * Does not change the line. {@link #calc} writes the result back with {@code setNetAmount}.
	 *
	 * @param item          The line. {@code null} yields 0.
	 * @param taxnetamounts Sum of nets per tax id. This method adds to the map.
	 * @param digits        Decimal places.
	 */
	public static double calcItemNetAmount(Edi3Item item, Map<String, Double> taxnetamounts, int digits) {
		if (item == null) {
			return 0;
		}
		double result = round(item.getQuantity() * item.getBasePrice() / item.getBaseQuantity(), digits);
		if (item.getTaxId() != null) {
			taxnetamounts.put(item.getTaxId(), round(toDouble(taxnetamounts.get(item.getTaxId())) + result, digits));
		}
		int i = -1;
		while (++i < item.findExtras().findAmounts().size()) {
			Edi3ExtraAmount feature = item.findExtras().findAmounts().get(i);
			result += round(feature.getAmount(), digits);
			String taxid = feature.getTaxId();
			if (Edi3ExtraAmount.TAXIDITEM.equals(taxid)) {
				taxid = item.getTaxId();
			}
			if (taxid != null) {
				taxnetamounts.put(taxid, round(toDouble(taxnetamounts.get(taxid)) + result, digits));
			}
		}
		return round(result, digits); // Rounding to be sure
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Labels loaded from {@code language.json}, keyed by the translation key. Filled on the first call to {@link #translate}.
	 */
	private static Map<String, Object> Translations = null;

	/**
	 * Returns the translation for the given formated String ("${...|p0|p1|...|p9}") in the requested language. The
	 * additional parameters (p0, p1, ... p9) are inserted into the translation for the sub-string (|0, |1, ... |9).
	 */
	public static String format(String f, String language) { // RECURSIVE
		if (f == null) {
			return null;
		}
		if (language == null) {
			language = "EN";
		}
		List<String> ff;
		String p;
		int i, j, k, deep;
		i = -1;
		while ((i = f.indexOf("${", i)) >= 0) {
			deep = 1;
			ff = new ArrayList<>();
			j = i + 1;
			k = i + 2;
			while (deep > 0 && ++j < f.length()) {
				if (f.charAt(j) == '{') {
					deep++;
				} else if (f.charAt(j) == '|' && deep == 1) {
					ff.add(f.substring(k, j));
					k = j + 1;
				} else if (f.charAt(j) == '}') {
					if (deep == 1) {
						ff.add(f.substring(k, j));
					}
					deep--;
				}
			}
			if (deep > 0) { // Uncomplete format
				// No App.error(...) here! This could be recursive
				return f;
			}
			if (ff.size() == 0) {
				i = j;
			} else if (ff.size() == 1) { // No parameters
				p = translate(ff.get(0), language);
				if (p == null) { // Not found
					return f;
				} else {
					if (p.indexOf("${") >= 0) {
						p = format(p, language); // RECURSIVE
					}
					if (p == null) { // Not found => cancel translation
						return f;
					}
					f = f.substring(0, i) + p + f.substring(j + 1);
					j = i + p.length() - 1;
				}
			} else { // With parameters
				p = translate(ff.get(0) + "|", language);
				if (p == null) { // Not found
					return f;
				} else {
					if (p.indexOf("${") >= 0) {
						p = format(p, language); // RECURSIVE
					}
					k = -1;
					while (++k < ff.size() - 1) { // Parameter einsetzen
						String s = format(ff.get(k + 1), language);
						p = p.replace("|" + k, s == null ? "" : s);
					}
					f = f.substring(0, i) + p + f.substring(j + 1);
					j = i + p.length() - 1;
				}
			}
		}
		return f;
	}

	/**
	 * Translated name of one field of a bean, for example the {@code City} of an {@link com.edi_bot.edi3.bean.Edi3Party}.
	 * The key in {@code language.json} is {@code Edi3}, the simple class name, and the field name.
	 * Returns {@code null} when the object, the field or the label is missing.
	 */
	public static String translateField(Object o, String field, String language) {
		if (o == null || field == null) {
			return null;
		}
		return translate((o.getClass() == String.class ? (String) o : o.getClass().getSimpleName()) + field, language);
	}

	/**
	 * Looks up {@code key} in {@code language.json} and returns the text for {@code language}.
	 * {@code language} is {@code EN}, {@code DE}, {@code FR} or {@code IT}. An unknown language, or a missing
	 * translation, falls back to English. Returns {@code null} when the key itself is unknown.
	 * The file is loaded once, from the classpath at {@code com/edi_bot/edi3/language.json}.
	 */
	@SuppressWarnings("unchecked")
	public static String translate(String key, String language) {
		if (key == null) {
			return null;
		}
		if (Translations == null) {
			try {
				InputStream in = Thread.currentThread().getContextClassLoader().getResourceAsStream("com/edi_bot/edi3/language.json");
				if (in == null) {
					throw new Exception("${ErrorMissing|com/edi_bot/edi3/language.json}");
				}
				Translations = (Map<String, Object>) getGson().fromJson(new String(toBytes(in), StandardCharsets.UTF_8), Map.class);
				in.close();
			} catch (Exception e) {
				e.printStackTrace();
				Translations = new LinkedHashMap<>();
			}
		}
		Object translation = Translations.get(key);
		if (translation == null || !Map.class.isAssignableFrom(translation.getClass())) {
			return null;
		}
		if (language == null) {
			language = "EN";
		}
		Object result = ((Map<String, Object>) translation).get(language);
		if (result == null) {
			result = ((Map<String, Object>) translation).get("EN");
		}
		return (String) result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Writes the message as JSON. Dates use {@link #FORMATDATETIME}. Empty lists are written the way the getters
	 * return them, so call {@link Edi3#normalize} first when you want empty parts left out.
	 * Returns {@code null} when {@code message} is {@code null}.
	 */
	public static String serializeJson(Edi3 edi) {
		if (edi == null) {
			return null;
		}
		return getGson().toJson(edi);
	}

	/**
	 * Reads a message from JSON produced by {@link #serializeJson}.
	 * Returns {@code null} when {@code value} is blank. Unknown fields in the JSON are ignored.
	 */
	public static Edi3 deserializeJson(String value) {
		value = toNull(value, 0);
		if (value == null) {
			return null;
		}
		return getGson().fromJson(value, Edi3.class);
	}

	/**
	 * Shared Gson instance used by {@link #serializeJson} and {@link #deserializeJson}. Created on first use.
	 */
	protected static Gson Gson = null;

	/**
	 * The Gson instance that knows how to read and write lists and {@link java.util.Calendar} values of a message.
	 */
	public static Gson getGson() {
		if (Gson == null) {
			GsonBuilder builder = new GsonBuilder();
			builder.setDateFormat(FORMATDATETIME);
			builder.registerTypeAdapter(List.class, new ListTypeAdapter());
			builder.registerTypeAdapter(ArrayList.class, new ListTypeAdapter());
			builder.registerTypeAdapter(Calendar.class, new CalendarTypeAdapter());
			builder.registerTypeAdapter(GregorianCalendar.class, new CalendarTypeAdapter());
			Gson = builder.create();
		}
		return Gson;
	}

	/**
	 * Reads a JSON array into a {@link java.util.List}. A JSON value that is not an array becomes {@code null},
	 * which is how a missing list is stored on the beans.
	 */
	public static class ListTypeAdapter implements JsonDeserializer<List<?>> {
		@Override
		public List<?> deserialize(JsonElement value, Type type, JsonDeserializationContext jsoncontext) throws JsonParseException {
			List<Object> l = null;
			if (value.isJsonArray()) {
				ParameterizedType p = (ParameterizedType) type;
				Type t = p.getActualTypeArguments()[0];
				l = new ArrayList<>();
				for (JsonElement e : value.getAsJsonArray()) {
					l.add(jsoncontext.deserialize(e, t));
				}
			}
			return l;
		}
	}

	/**
	 * Writes a {@link java.util.Calendar} as {@link Edi3Util#FORMATDATETIME} and reads that text back.
	 * The same year and midnight rules as {@link Edi3Util#toCalendar(String, String)} apply.
	 */
	public static class CalendarTypeAdapter implements JsonSerializer<Calendar>, JsonDeserializer<Calendar> {
		@Override
		public JsonElement serialize(Calendar value, Type type, JsonSerializationContext jsoncontext) {
			if (value == null) {
				return null;
			}
			SimpleDateFormat f = new SimpleDateFormat(FORMATDATETIME);
			return new JsonPrimitive(f.format(value.getTime()));
		}

		@Override
		public Calendar deserialize(JsonElement value, Type type, JsonDeserializationContext jsoncontext) throws JsonParseException {
			Calendar c = null;
			try {
				SimpleDateFormat f = new SimpleDateFormat(FORMATDATETIME);
				f.setLenient(true);
				Date d = f.parse(value.getAsString());
				c = Calendar.getInstance();
				int year = c.get(Calendar.YEAR);
				c = f.getCalendar();
				if (c == null) {
					c = Calendar.getInstance();
					c.setTime(d);
				}
				if (c.get(Calendar.YEAR) / 100 == 0) {
					c.set(Calendar.YEAR, (year / 100) * 100 + c.get(Calendar.YEAR));
				}
				if (c.get(Calendar.YEAR) == 1970) {
					c.set(Calendar.YEAR, year);
					if (c.getTimeInMillis() < System.currentTimeMillis()) {
						c.add(Calendar.YEAR, 1);
					}
				}
				if (c.get(Calendar.HOUR_OF_DAY) == 0 && c.get(Calendar.MINUTE) == 0 && c.get(Calendar.SECOND) == 0) { // No time included => 23:59:59
					c.set(Calendar.HOUR_OF_DAY, 23);
					c.set(Calendar.MINUTE, 59);
					c.set(Calendar.SECOND, 59);
					c.set(Calendar.MILLISECOND, 0);
				}
			} catch (Exception ignore) {
			}
			return c;
		}
	}
}
