package com.edi_bot.edi3.util;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import com.google.gson.JsonDeserializationContext;
import com.google.gson.JsonDeserializer;
import com.google.gson.JsonElement;
import com.google.gson.JsonParseException;
import com.google.gson.JsonPrimitive;
import com.google.gson.JsonSerializationContext;
import com.google.gson.JsonSerializer;
import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.bean.Edi3Extra;
import com.edi_bot.edi3.bean.Edi3ExtraAmount;
import com.edi_bot.edi3.bean.Edi3Item;
import com.edi_bot.edi3.bean.Edi3Party;
import com.edi_bot.edi3.bean.Edi3Tax;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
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
 * Utilities for the EDI-BOT-format (Version 3).
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3Util {
	/**
	 * Contains the format for dates within a message.
	 */
	public static final String FORMATDATE = "yyyy-MM-dd";

	/**
	 * Contains the format for dates within a message.
	 */
	public static final String FORMATDATETIME = "yyyy-MM-dd'T'HH:mm:ssZ";

	/**
	 * The prefix for the translation of countries (see "language.json").
	 */
	public final static String OPTIONCOUNTRY = "Edi3CountryOption";

	/**
	 * The prefix for the translation of features (see "language.json").
	 */
	public final static String OPTIONEXTRA = "Edi3ExtraOption";

	/**
	 * The prefix for the translation of languages (see "language.json").
	 */
	public final static String OPTIONLANGUAGE = "Edi3LanguageOption";

	/**
	 * The prefix for the translation of message-types (see "language.json").
	 */
	public final static String OPTIONTYPE = "Edi3TypeOption";

	/**
	 * The prefix for the translation of units (see "language.json").
	 */
	public final static String OPTIONUNIT = "Edi3UnitOption";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", the customer is the sender of this message-type.
	 */
	public static boolean isCustomerOut(String type) {
		if (type == null) {
			return false;
		}
		return (type.equals(Edi3.TYPEREQUESTFORQUOTATION) || type.equals(Edi3.TYPEFORECAST) || type.equals(Edi3.TYPEORDER) || type.equals(Edi3.TYPEINVENTORYREPORT) || type.equals(Edi3.TYPEGOODSRECEIPT) || type.equals(Edi3.TYPESELFBILLING) || type.equals(Edi3.TYPECOMPLAINT) || type.equals(Edi3.TYPERETURNS) || type.equals(Edi3.TYPEMASTERDATACUSTOMER) || type.equals(Edi3.TYPEMESSAGECUSTOMER));
	}

	/**
	 * If "true", the customer is the role of the company sending (out=true) or receiving (out=false) a message of the
	 * given type.
	 */
	public static boolean isCustomer(boolean out, String type) {
		return (out == isCustomerOut(type));
	}

	/**
	 * If "true", the comapny with the given role (customer or supplier) is the sender of a message of the given type.
	 */
	public static boolean isOut(boolean customer, String type) {
		return (customer == isCustomerOut(type));
	}

	/**
	 * If "true", the given message-type has prices.
	 */
	public static boolean isPrice(String type) {
		if (type == null) {
			return false;
		}
		return (type.equals(Edi3.TYPEMASTERDATACUSTOMER) || type.equals(Edi3.TYPEMASTERDATASUPPLIER) || type.equals(Edi3.TYPECONTRACT) || type.equals(Edi3.TYPEREQUESTFORQUOTATION) || type.equals(Edi3.TYPEQUOTATION) || type.equals(Edi3.TYPEORDERREQUEST) || type.equals(Edi3.TYPEORDER) || type.equals(Edi3.TYPEORDERCONFIRMATION) || type.equals(Edi3.TYPEINVENTORYREPORT) || type.equals(Edi3.TYPEWAREHOUSEREPORT) || type.equals(Edi3.TYPESELFBILLING) || type.equals(Edi3.TYPEINVOICE) || type.equals(Edi3.TYPEPAYMENTREMINDER) || type.equals(Edi3.TYPECREDITNOTE));
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns "null" if the given String is "", else the given String is returned.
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
	 * Transforms the given String to a valid id only with (A-Z) and (0-9) with the given max. length.
	 */
	public static String toId(String value, int maxlength) {
		value = toNull(value, 0);
		if (value == null) {
			return null;
		}
		StringBuilder result = new StringBuilder();
		char c;
		int i = -1;
		while (++i < value.length() && (maxlength == 0 || result.length() < maxlength)) {
			c = value.charAt(i);
			if ((c >= '0' && c <= '9') || (c >= 'A' && c <= 'Z')) {
				result.append(c);
			} else if (c >= 'a' && c <= 'z') {
				result.append(c + 'A' - 'a');
			} // Ignore unallowed characters
		}
		if (result.length() == 0) {
			return null;
		}
		return result.toString();
	}

	/**
	 * Returns the String representation of the given value.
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
	 * Returns the boolean-value.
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
						return (s.equals("true") || s.equals("1") || s.equals("j") || s.equals("ja") || s.equals("y") || s.equals("yes") || s.equals("X"));
					}
				}
			}
		} catch (Exception e) {
		}
		return false;
	}

	/**
	 * Returns the int-value.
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
		} catch (Exception e) {
		}
		return 0;
	}

	/**
	 * Returns the double-value.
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
	 * Rounding the given value.
	 */
	public static double round(double d, int digits) {
		if (digits < 0) {
			return d;
		}
		return (new BigDecimal(d)).setScale(digits, RoundingMode.HALF_UP).doubleValue();
	}

	/**
	 * Format for Double with 6 sub-comma-digits.
	 */
	public static final DecimalFormat DOUBLEFORMAT = new DecimalFormat("0.0000000000");

	/**
	 * Formats the given value as a String. digits=-1 only removes all "0" at the end.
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
	 * Returns the timestamp.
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
	 * Returns the timestamp.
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
	 * Checks if the Strings equals eachother.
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

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", the given feature ID is a standard feature ID.
	 */
	public static boolean isExtraStandard(String featureid) {
		featureid = Edi3Util.toNull(featureid, 64);
		if (featureid == null) {
			return false;
		}
		switch (featureid.toUpperCase()) {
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
	 * If "true", the given message type is a standard type.
	 */
	public static boolean isTypeStandard(String type) {
		type = Edi3Util.toId(type, 32);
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
	 * If "true", the given unit is a standard unit.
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
	 * The verbal message type.
	 */
	public static String toCountryVerbal(String value) {
		value = toNull(value, 0);
		if (value == null) {
			return "";
		}
		if (isExtraStandard(value)) {
			return "${" + OPTIONCOUNTRY + value + "}";
		}
		return value;
	}

	/**
	 * The verbal message type.
	 */
	public static String toCurrencyVerbal(String value) {
		value = toId(value, 3);
		if (value == null) {
			return "";
		}
		return value;
	}

	/**
	 * The verbal message type.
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
	 * The verbal message type.
	 */
	public static String toTypeVerbal(String value) {
		value = toNull(value, 32);
		if (value == null) {
			return "";
		}
		if (isTypeStandard(value)) {
			return "${" + OPTIONTYPE + value + "}";
		}
		return value;
	}

	/**
	 * The verbal unit.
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
	 * Calculates the unique hash of the address of the given party.
	 *
	 * @param party The party of which the address should be hashed (using county, postal code and street).
	 */
	public static String calcPartyId(Edi3Party party) {
		if (party == null) {
			return null;
		}
		return calcPartyId(party.getCountry(), party.getPostalCode(), party.getCity(), party.getStreet(), party.getEmail(), party.getTaxPayerKey());
	}

	/**
	 * Calculates the unique hash of the address of the given party.
	 *
	 * @param country    The country (ISO 3166:2001).
	 * @param postalcode The postal code.
	 * @param street     The street.
	 */
	public static String calcPartyId(String country, String postalcode, String city, String street, String email, String taxpayerid) {
		String hash = toId((city == null ? "" : city.toUpperCase().replace("Ä", "AE").replace("Ö", "OE").replace("Ü", "UE").replace("ß", "SS")) + (street == null ? null : street.toUpperCase().replace("Ä", "AE").replace("Ö", "OE").replace("Ü", "UE").replace("ß", "SS").replace("STREET", "ST").replace("STRASSE", "ST").replace("STR", "ST")), 0);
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
				country = toId(country, 2);
				country = (country == null ? "" : country);
				postalcode = toId(postalcode, 5);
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
	 * Calculates the amounts of the given document.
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
	 * Calculates the net amount of the given item.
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
	 * The Map containing all translations.
	 */
	private static Map<String, Object> Translations = null;

	/**
	 * Returns the translation of the field-name at the given path (e.g. "Items_0_ArticleCustomer" referes to the
	 * customer's article number of the first item).
	 */
	public static String translateField(String path, String language) throws Exception {
		if (path == null) {
			return null;
		}
		int p = path.lastIndexOf('_');
		if (p < 0) {
			return translate("Edi3" + path, language);
		} else {
			int q = path.lastIndexOf('_', p - 1);
			if (q < 0) {
				return translate("Edi3" + path.substring(0, p) + path.substring(p + 1), language);
			} else {
				return translate("Edi3" + path.substring(q + 1, p) + path.substring(p + 1), language);
			}
		}
	}

	/**
	 * Returns the translation for the field-name of the given field within the given object.
	 */
	public static String translateField(Object o, String field, String language) throws Exception {
		if (o == null || field == null) {
			return null;
		}
		return translate("Edi3" + (o.getClass() == String.class ? (String) o : o.getClass().getSimpleName()) + field, language);
	}

	/**
	 * Returns the translation for the given language-key in the requested language.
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
					throw new Exception("${Edi3ErrorMissing|com/phitera/edi3/language.json}");
				}
				ByteArrayOutputStream out = new ByteArrayOutputStream();
				byte[] buffer = new byte[4096];
				int len = -1;
				while ((len = in.read(buffer, 0, buffer.length)) > 0) {
					out.write(buffer, 0, len);
				}
				out.close();
				in.close();
				GsonBuilder builder = new GsonBuilder();
				builder.registerTypeAdapter(List.class, new ListTypeAdapter());
				builder.registerTypeAdapter(ArrayList.class, new ListTypeAdapter());
				Gson gson = builder.create();
				Translations = (Map<String, Object>) gson.fromJson(new String(out.toByteArray(), StandardCharsets.UTF_8), Map.class);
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
	 * Transforms the given message into a text (formatted in JSON).
	 */
	public static String serializeJson(Edi3 message) throws Exception {
		if (message == null) {
			return null;
		}
		return getGson().toJson(message);
	}

	/**
	 * Transforms the given text (formatted in JSON) into a message.
	 */
	public static Edi3 deserializeJson(String value) throws Exception {
		value = toNull(value, 0);
		if (value == null) {
			return null;
		}
		return getGson().fromJson(value, Edi3.class);
	}

	/**
	 * Contains the class to serialize and deserialize JSON.
	 */
	protected static Gson Gson = null;

	/**
	 * Returns the class to serialize and deserialize JSON.
	 */
	protected static Gson getGson() {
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
	 * Class to serialize and deserialize lists.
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
	 * Class to serialize and deserialize dates.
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
			} catch (Exception e) {
			}
			return c;
		}
	}
}
