package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/**
 * One line of an Edi-Bot-3 message: an article or a service, with its quantity, dates and price.
 *
 * <p>The line id is unique inside the message. The article is identified by the customer's number, the
 * supplier's number, or both. The quantity is in {@link #getUnit()}. A quantity of 0 means the line is
 * cancelled by the customer or rejected by the supplier, depending on who sends the message.
 * Dates in the future are requested or confirmed. Dates in the past are the moment it happened.
 *
 * <p>{@link #getParents()} ties this line to the line it answers, for example the order line behind an
 * invoice line. {@link #setParent} keeps a single reference of that document type.
 * {@link #addParent} keeps several. Drawing numbers, weights and barcodes are not fields of this class.
 * Put them on {@link #findExtras()}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Item {
	/**
	 * The identification of the line item; this number must be unique within this message. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	private String ItemId = null;

	/**
	 * The identification of the line item; this number must be unique within this message. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public void setItemId(String value) {
		ItemId = Edi3Util.toId(value, 32);
	}

	/**
	 * The identification of the line item; this number must be unique within this message. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public String getItemId() {
		return ItemId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Earlier documents this line belongs to, for example the order and the order line an invoice line settles.
	 * Returns {@code null} when this line has no such reference. Use {@link #findParents()} to add one.
	 * Each entry is an {@link Edi3Parent}: a document type, that document's message id, and optionally its line id.
	 */
	private List<Edi3Parent> Parents = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Earlier documents this line belongs to, for example the order and the order line an invoice line settles.
	 * Returns {@code null} when this line has no such reference. Use {@link #findParents()} to add one.
	 * Each entry is an {@link Edi3Parent}: a document type, that document's message id, and optionally its line id.
	 */
	public List<Edi3Parent> getParents() {
		if (Parents != null && Parents.isEmpty()) {
			return null;
		}
		return Parents;
	}

	/**
	 * Earlier documents this line belongs to. Never {@code null}: the list is created when it is missing.
	 * Prefer {@link #setParent} or {@link #addParent} when you have the type and the message id at hand.
	 */
	public List<Edi3Parent> findParents() {
		if (Parents == null) {
			Parents = new ArrayList<>();
		}
		return Parents;
	}

	/**
	 * The reference from this line to an earlier document of the given type.
	 * Use it to read the order id stored on a confirmation line, or the second reference when a line points at two
	 * documents of the same type. Returns {@code null} when this line has no parent of that type.
	 * The type is one of the {@code TYPE…} constants on {@link Edi3}. The comparison ignores case.
	 *
	 * @param type  The type of the parent-document.
	 * @param index When several parents share that type, which one to return. The first is 0. Omitted means 0.
	 */
	public Edi3Parent findParent(String type, int... index) {
		type = Edi3Util.toId(type, 32);
		if (type == null || Parents == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Parents.size()) {
			if (type.equalsIgnoreCase(Parents.get(i).getType())) {
				if (findindex <= 0) {
					return Parents.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Records which earlier document this line answers, replacing a previous reference of the same type.
	 * Call this for the usual case of one order behind a confirmation, or one delivery behind an invoice.
	 * A second call with the same type overwrites the message id. Use {@link #addParent} when the line really
	 * refers to two documents of the same type. Returns {@code null} when the type or the message id is missing.
	 *
	 * @param type      Document type of the earlier message, one of the {@code TYPE…} constants on {@link Edi3}.
	 * @param messageid {@link Edi3#getMessageId()} of that earlier message. Matched exactly.
	 * @param itemid    Optional {@link Edi3Item#getItemId()} of the line in that message. Omitted leaves the line id unchanged.
	 */
	public Edi3Parent setParent(String type, String messageid, String... itemid) {
		type = Edi3Util.toId(type, 32);
		if (type == null || messageid == null) {
			return null;
		}
		Edi3Parent parent = findParent(type);
		if (parent == null) {
			parent = new Edi3Parent();
			findParents().add(parent);
		}
		parent.setType(type);
		parent.setMessageId(messageid);
		if (itemid != null && itemid.length > 0 && itemid[0] != null) {
			parent.setItemId(itemid[0]);
		}
		return parent;
	}

	/**
	 * Appends another reference to an earlier document, even when this line already refers to that type.
	 * Use this when one invoice line settles two order lines, or one dispatch line collects two orders.
	 * Returns the new {@link Edi3Parent}, or {@code null} when the type or the message id is missing.
	 *
	 * @param type      Document type of the earlier message, one of the {@code TYPE…} constants on {@link Edi3}.
	 * @param messageid {@link Edi3#getMessageId()} of that earlier message. Matched exactly.
	 * @param itemid    Optional line id in that earlier message.
	 */
	public Edi3Parent addParent(String type, String messageid, String... itemid) {
		type = Edi3Util.toId(type, 32);
		if (type == null || messageid == null) {
			return null;
		}
		Edi3Parent parent = new Edi3Parent();
		findParents().add(parent);
		parent.setType(type);
		parent.setMessageId(messageid);
		if (itemid != null && itemid.length > 0 && itemid[0] != null) {
			parent.setItemId(itemid[0]);
		}
		return parent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The article number used to identify the article on the customer's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	private String CustomerArticleId = null;

	/**
	 * The article number used to identify the article on the customer's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	public void setCustomerArticleId(String value) {
		CustomerArticleId = Edi3Util.toNull(value, 0);
	}

	/**
	 * The article number used to identify the article on the customer's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	public String getCustomerArticleId() {
		return CustomerArticleId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The article number used to identify the article on the supplier's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	private String SupplierArticleId = null;

	/**
	 * The article number used to identify the article on the supplier's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	public void setSupplierArticleId(String value) {
		SupplierArticleId = Edi3Util.toNull(value, 0);
	}

	/**
	 * The article number used to identify the article on the supplier's side. Additional article numbers can be stored
	 * in {@link #getExtras()}.
	 */
	public String getSupplierArticleId() {
		return SupplierArticleId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The unit in which the article is ordered. If a fixed unit from below is used, always this defined unit is
	 * assumed. Max. length is 8 characters.
	 */
	private String Unit = UNITPCE;

	/**
	 * The unit in which the article is ordered. If a fixed unit from below is used, always this defined unit is
	 * assumed. Max. length is 8 characters.
	 */
	public void setUnit(String value) {
		Unit = Edi3Util.toNull(value, 8);
	}

	/**
	 * The unit in which the article is ordered. If a fixed unit from below is used, always this defined unit is
	 * assumed. Max. length is 8 characters.
	 */
	public String getUnit() {
		return Unit;
	}

	/**
	 * Years.
	 */
	public static final String UNITANN = "ANN";

	/**
	 * US Barrels [bll].
	 */
	public static final String UNITBLL = "BLL";

	/**
	 * Centometers [cm].
	 */
	public static final String UNITCMT = "CMT";

	/**
	 * Days [d].
	 */
	public static final String UNITDAY = "DAY";

	/**
	 * Foots [ft].
	 */
	public static final String UNITFOT = "FOT";

	/**
	 * Square Survey Foots [ft^2].
	 */
	public static final String UNITFTK = "FTK";

	/**
	 * Cubic Foots [ft^3].
	 */
	public static final String UNITFTQ = "FTQ";

	/**
	 * US Gallons [gll].
	 */
	public static final String UNITGLL = "GLL";

	/**
	 * Gramms [g].
	 */
	public static final String UNITGRM = "GRM";

	/**
	 * Hours [h].
	 */
	public static final String UNITHUR = "HUR";

	/**
	 * Inch [in].
	 */
	public static final String UNITINH = "INH";

	/**
	 * Kilograms [kg].
	 */
	public static final String UNITKGM = "KGM";

	/**
	 * Kilometer [km].
	 */
	public static final String UNITKMT = "KMT";

	/**
	 * Kilo Watt Hours [kWh].
	 */
	public static final String UNITKWH = "KWH";

	/**
	 * Pound [lb].
	 */
	public static final String UNITLBR = "LBR";

	/**
	 * Liters [l].
	 */
	public static final String UNITLTR = "LTR";

	/**
	 * Minuten [min].
	 */
	public static final String UNITMIN = "MIN";

	/**
	 * Millimeters [mm].
	 */
	public static final String UNITMMT = "MMT";

	/**
	 * Months.
	 */
	public static final String UNITMON = "MON";

	/**
	 * Square meters [m^2].
	 */
	public static final String UNITMTK = "MTK";

	/**
	 * Cubic meters [m^3].
	 */
	public static final String UNITMTQ = "MTQ";

	/**
	 * Meters [m].
	 */
	public static final String UNITMTR = "MTR";

	/**
	 * Pieces.
	 */
	public static final String UNITPCE = "PCE";

	/**
	 * A set of articles indicates that the number and type of the articles is contained in the {@link #getExtras()}
	 * or it is clear between customer and supplier.
	 */
	public static final String UNITSET = "SET";

	/**
	 * US (Short) Ton [tn].
	 */
	public static final String UNITSTN = "STN";

	/**
	 * Tons [t].
	 */
	public static final String UNITTNE = "TNE";

	/**
	 * Yards [yd].
	 */
	public static final String UNITYRD = "YRD";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The quantity of the article in the unit defined above {@link #getUnit()}. The quantity of 0 ("zero") indicates
	 * that this line item is either canceled by the customer or rejected by the supplier (depending on the type of the
	 * document).
	 */
	private double Quantity = 0;

	/**
	 * The quantity of the article in the unit defined above {@link #getUnit()}. The quantity of 0 ("zero") indicates
	 * that this line item is either canceled by the customer or rejected by the supplier (depending on the type of the
	 * document).
	 */
	public void setQuantity(double value) {
		Quantity = Edi3Util.round(value >= 0 ? value : 0, 6);
	}

	/**
	 * The quantity of the article in the unit defined above {@link #getUnit()}. The quantity of 0 ("zero") indicates
	 * that this line item is either canceled by the customer or rejected by the supplier (depending on the type of the
	 * document).
	 */
	public double getQuantity() {
		return Quantity;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The latest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past indicate the time, when the arrival took place.
	 */
	private Calendar Arrival = null;

	/**
	 * The latest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past indicate the time, when the arrival took place.
	 */
	public void setArrival(Calendar value) {
		Arrival = value;
	}

	/**
	 * The latest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past indicate the time, when the arrival took place.
	 */
	public Calendar getArrival() {
		return Arrival;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The earliest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past are skipped.
	 */
	private Calendar ArrivalEarliest = null;

	/**
	 * The earliest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past are skipped.
	 */
	public void setArrivalEarliest(Calendar value) {
		ArrivalEarliest = value;
	}

	/**
	 * The earliest date when the goods will be arriving at the destination or the services will be delivered. Dates in
	 * the future are requested dates of the customer or - if the supplier is the sender of the document - confirmed
	 * dates of the supplier. Dates in the past are skipped.
	 */
	public Calendar getArrivalEarliest() {
		return ArrivalEarliest;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The latest date when the goods will be dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * indicate the time, when the dispatch took place.
	 */
	private Calendar Dispatch = null;

	/**
	 * The latest date when the goods will be dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * indicate the time, when the dispatch took place.
	 */
	public void setDispatch(Calendar value) {
		Dispatch = value;
	}

	/**
	 * The latest date when the goods will be dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * indicate the time, when the dispatch took place.
	 */
	public Calendar getDispatch() {
		return Dispatch;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The earliest date when the goods are dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * are skipped.
	 */
	private Calendar DispatchEarliest = null;

	/**
	 * The earliest date when the goods are dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * are skipped.
	 */
	public void setDispatchEarliest(Calendar value) {
		DispatchEarliest = value;
	}

	/**
	 * The earliest date when the goods are dispatched at the origin. Dates in the future are requested dates of the
	 * customer or - if the supplier is the sender of the document - confirmed dates of the supplier. Dates in the past
	 * are skipped.
	 */
	public Calendar getDispatchEarliest() {
		return DispatchEarliest;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", this line item is only announced but not ordered yet. In this case the line item is only intended to
	 * tell the supplier about planned purchases.
	 */
	private boolean Announced = false;

	/**
	 * If "true", this line item is only announced but not ordered yet. In this case the line item is only intended to
	 * tell the supplier about planned purchases.
	 */
	public void setAnnounced(boolean value) {
		Announced = value;
	}

	/**
	 * If "true", this line item is only announced but not ordered yet. In this case the line item is only intended to
	 * tell the supplier about planned purchases.
	 */
	public boolean isAnnounced() {
		return Announced;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", this field indicates that the quantity is already delivered. Thus this line item has to be ignored in
	 * an order or change order. It is just an information for the recipient.
	 */
	private boolean Delivered = false;

	/**
	 * If "true", this field indicates that the quantity is already delivered. Thus this line item has to be ignored in
	 * an order or change order. It is just an information for the recipient.
	 */
	public void setDelivered(boolean value) {
		Delivered = value;
	}

	/**
	 * If "true", this field indicates that the quantity is already delivered. Thus this line item has to be ignored in
	 * an order or change order. It is just an information for the recipient.
	 */
	public boolean isDelivered() {
		return Delivered;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The base price in the currency of the document {@link Edi3#getCurrency()} for the quantity of articles defined
	 * in {@link #getBaseQuantity()}.
	 */
	private double BasePrice = 0;

	/**
	 * The base price in the currency of the document {@link Edi3#getCurrency()} for the quantity of articles defined
	 * in {@link #getBaseQuantity()}.
	 */
	public void setBasePrice(double value) {
		BasePrice = Edi3Util.round(value, 6);
	}

	/**
	 * The base price in the currency of the document {@link Edi3#getCurrency()} for the quantity of articles defined
	 * in {@link #getBaseQuantity()}.
	 */
	public double getBasePrice() {
		return BasePrice;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The base quantity in {@link #getUnit()} for the {@link #getBasePrice()}. If this field is omitted or the content
	 * equals or is less than 0 the content of 1 is assumed.
	 */
	private double BaseQuantity = 1.0;

	/**
	 * The base quantity in {@link #getUnit()} for the {@link #getBasePrice()}. If this field is omitted or the content
	 * equals or is less than 0 the content of 1 is assumed.
	 */
	public void setBaseQuantity(double value) {
		value = Edi3Util.round(value, 6);
		BaseQuantity = value > 0 ? value : 1.0;
	}

	/**
	 * The base quantity in {@link #getUnit()} for the {@link #getBasePrice()}. If this field is omitted or the content
	 * equals or is less than 0 the content of 1 is assumed.
	 */
	public double getBaseQuantity() {
		if (BaseQuantity == 0) {
			BaseQuantity = 1; // To be sure
		}
		return BaseQuantity;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The total net amount in {@link Edi3#getCurrency()} of this line item including the base amount
	 * ({@link #getQuantity()} * {@link #getBasePrice()} / {@link #getBaseQuantity()}) and all amounts from
	 * {@link Edi3Extras#getAmounts()} without any taxes.
	 */
	private double NetAmount = 0;

	/**
	 * The total net amount in {@link Edi3#getCurrency()} of this line item including the base amount
	 * ({@link #getQuantity()} * {@link #getBasePrice()} / {@link #getBaseQuantity()}) and all amounts from
	 * {@link Edi3Extras#getAmounts()} without any taxes.
	 */
	public void setNetAmount(double value) {
		NetAmount = Edi3Util.round(value, 6);
	}

	/**
	 * The total net amount in {@link Edi3#getCurrency()} of this line item including the base amount
	 * ({@link #getQuantity()} * {@link #getBasePrice()} / {@link #getBaseQuantity()}) and all amounts from
	 * {@link Edi3Extras#getAmounts()} without any taxes.
	 */
	public double getNetAmount() {
		return NetAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in
	 * {@link #getNetAmount()}. Leave the field "null", if no tax should be applied to this amount.
	 */
	private String TaxId = null;

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in
	 * {@link #getNetAmount()}. Leave the field "null", if no tax should be applied to this amount.
	 */
	public void setTaxId(String value) {
		TaxId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in
	 * {@link #getNetAmount()}. Leave the field "null", if no tax should be applied to this amount.
	 */
	public String getTaxId() {
		return TaxId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Extra fields of this line: article text, drawing, weight, barcode, a second article number, a surcharge.
	 * Returns {@code null} when the line has none. The ids are the {@code EXTRA…} constants on {@link Edi3Extra},
	 * or an id the two companies have agreed. Use {@link #findExtras()} to add one.
	 */
	private Edi3Extras Extras = null;

	/**
	 * Extra fields of this line: article text, drawing, weight, barcode, a second article number, a surcharge.
	 * Returns {@code null} when the line has none. The ids are the {@code EXTRA…} constants on {@link Edi3Extra},
	 * or an id the two companies have agreed. Use {@link #findExtras()} to add one.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * Extra fields of this line: article text, drawing, weight, barcode, a second article number, a surcharge.
	 * Returns {@code null} when the line has none. The ids are the {@code EXTRA…} constants on {@link Edi3Extra},
	 * or an id the two companies have agreed. Use {@link #findExtras()} to add one.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * Extra fields of this line. Never {@code null}: the container is created when it is missing.
	 * Choose {@code setText}, {@code setId}, {@code setValue}, {@code setDate}, {@code setAmount} or {@code setUrl}
	 * by the kind of value. {@code set…} replaces the first extra with that id. {@code add…} appends another one.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this line. The line id is required. Each parent is checked. A tax id must name a tax on the message.
	 * Returns an empty map when the line is valid. The caller on {@link Edi3#check()} drops that empty map.
	 * Keys look like {@code Items_0_ItemId}. Values are translation keys such as <code>${ErrorMissing}</code>.
	 *
	 * @param edi  The message this line belongs to, used to resolve the tax id.
	 * @param path Prefix of the field names in the result, for example {@code Items_0_}.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		int i;
		if (ItemId == null) {
			errors.put(path + "ItemId", "${ErrorMissing}");
		}
		i = -1;
		while (++i < findParents().size()) {
			errors.putAll(findParents().get(i).check(edi, path + "Parents_" + i + "_"));
		}
		if (TaxId != null && edi.findTax(TaxId, 0) == null) {
			errors.put(path + "TaxId", "${ErrorNotFound}");
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, true, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * {@code true} when the line carries no article, no quantity, no price, no date and no extras.
	 * {@link Edi3#normalize} removes such a line. A quantity of 0 with an article id is not empty:
	 * that is a cancelled or rejected line and it must be sent.
	 */
	public boolean isEmpty() {
		return (Arrival == null && ArrivalEarliest == null && BasePrice == 0 && CustomerArticleId == null && Dispatch == null && DispatchEarliest == null && (Extras == null || Extras.isEmpty()) && ItemId == null && NetAmount == 0 && (Parents == null || Parents.isEmpty()) && Quantity == 0 && SupplierArticleId == null && TaxId == null && Unit == null);
	}

	/**
	 * Drops empty parent references and empty extras.
	 *
	 * @param export When {@code true}, extras whose id starts with {@link Edi3Extra#PREFIXINTERNAL} are removed.
	 */
	public void normalize(boolean export) {
		if (Parents != null) {
			int i = Parents.size();
			while (--i >= 0) {
				if (Parents.get(i) == null) {
					Parents.remove(i);
				} else {
					Parents.get(i).normalize(export);
					if (Parents.get(i).isEmpty()) {
						Parents.remove(i);
					}
				}
			}
			if (Parents.isEmpty()) {
				Parents = null;
			}
		}
		if (Extras != null) {
			Extras.normalize(export);
			if (Extras.isEmpty()) {
				Extras = null;
			}
		}
	}

	/**
	 * Deep copy of the line, including parents, extras and dates.
	 * Changing the copy does not change this line.
	 */
	@Override
	public Edi3Item clone() {
		int i;
		Edi3Item result = new Edi3Item();
		result.setAnnounced(isAnnounced());
		result.setArrival(getArrival() == null ? null : (Calendar) getArrival().clone());
		result.setArrivalEarliest(getArrivalEarliest() == null ? null : (Calendar) getArrivalEarliest().clone());
		result.setBasePrice(getBasePrice());
		result.setBaseQuantity(getBaseQuantity());
		result.setCustomerArticleId(getCustomerArticleId());
		result.setDelivered(isDelivered());
		result.setDispatch(getDispatch() == null ? null : (Calendar) getDispatch().clone());
		result.setDispatchEarliest(getDispatchEarliest() == null ? null : (Calendar) getDispatchEarliest().clone());
		result.setExtras(findExtras().clone());
		result.setItemId(getItemId());
		result.setNetAmount(getNetAmount());
		i = -1;
		while (++i < getParents().size()) {
			if (getParents().get(i) != null) {
				result.getParents().add(getParents().get(i).clone());
			}
		}
		result.setQuantity(getQuantity());
		result.setSupplierArticleId(getSupplierArticleId());
		result.setTaxId(getTaxId());
		result.setUnit(getUnit());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the line id, the quantity, the unit, an article number and a date.
	 *
	 * @param customer When {@code true}, the customer's article number is preferred. Otherwise the supplier's.
	 */
	public String toString(boolean customer) {
		String article = (customer ? getCustomerArticleId() : getSupplierArticleId());
		if (article == null) {
			article = (customer ? getSupplierArticleId() : getCustomerArticleId());
		}
		Calendar date = getArrival();
		if (date == null) {
			date = getArrivalEarliest();
		}
		if (date == null) {
			date = getDispatch();
		}
		if (date == null) {
			date = getDispatchEarliest();
		}
		return getItemId() + ": " + Edi3Util.formatDouble(getQuantity(), 1) + (getUnit() == null ? "" : " " + Edi3Util.toUnitVerbal(getUnit())) + (article == null ? "" : " / " + article) + (date == null ? "" : " / " + new SimpleDateFormat(Edi3Util.FORMATDATE).format(date.getTime()));
	}

	/**
	 * Same label as {@link #toString(boolean)}, preferring the customer's article number.
	 */
	@Override
	public String toString() {
		return toString(true);
	}
}
