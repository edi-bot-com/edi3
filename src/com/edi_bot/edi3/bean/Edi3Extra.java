package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * An extra data field. Extras contain additional information which is not directly relevant for the exchange of the messages.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public abstract class Edi3Extra {
	/**
	 * The identification of the extra-data in a form that can be identified by another IT system. This ID may occure
	 * more than once in a list. Required.
	 */
	private String Extra = null;

	/**
	 * The identification of the extra-data in a form that can be identified by another IT system. This ID may occure
	 * more than once in a list. Required.
	 */
	public void setExtra(String value) {
		Extra = Edi3Util.toNull(value, 0);
	}

	/**
	 * The identification of the extra-data in a form that can be identified by another IT system. This ID may occure
	 * more than once in a list. Required.
	 */
	public String getExtra() {
		return Extra;
	}

	/**
	 * If the identification of the extra-data starts with this, the extra data field is only internally used and not
	 * printed out or passed on to the business-partner.
	 */
	public final static String EXTRAINTERNAL = "@";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the description of the article.
	 */
	public final static String EXTRAARTICLE = "ARTICLE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commission.
	 */
	public final static String EXTRACOMMISION = "COMMISION";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commodity code that the government of the
	 * supplier has assigned to the goods.
	 */
	public final static String EXTRACOMMODITYCODE = "COMMODITYCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commodity group of the article. Sub-groups
	 * may be separated by spaces.
	 */
	public final static String EXTRACOMMODITYGROUP = "COMMODITYGROUP";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the uppercase 2-digit code of the country of the
	 * origin of the goods. Values are restricted to the values defined in ISO 3166:2001.
	 */
	public final static String EXTRACOUNTRYOFORIGIN = "COUNTRYOFORIGIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cumulated quantity of the article.
	 */
	public final static String EXTRACUMULATEDQUANTITY = "CUMULATEDQUANTITY";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the date when the cumulated quantity was reset.
	 */
	public final static String EXTRACUMULATEDRESET = "CUMULATEDRESET";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cumulated quantity before the cumulation was
	 * reset.
	 */
	public final static String EXTRACUMULATEDRESETQUANTITY = "CUMULATEDRESETQUANTITY";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the second ID, the customer has assigned to the
	 * article.
	 */
	public final static String EXTRACUSTOMERARTICLEID2 = "CUSTOMERARTICLEID2";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the content of this field has to be printed as
	 * barcode on every label applied on goods relating to this line item that are sent to the customer. The customer is
	 * responsible to fill this field in the communication before a label is sent to him.
	 */
	public final static String EXTRACUSTOMERBARCODE = "CUSTOMERBARCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cost-center of the customer.
	 */
	public final static String EXTRACUSTOMERCOSTCENTER = "CUSTOMERCOSTCENTER";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the export certificate of the goods for the
	 * customs administration.
	 */
	public final static String EXTRACUSTOMSCERTIFICATE = "CUSTOMSCERTIFICATE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the preference indicator of the goods for the
	 * customs administration.
	 */
	public final static String EXTRACUSTOMSPREFERENCE = "CUSTOMSPREFERENCE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the customs tariff of the goods in this line
	 * item.
	 */
	public final static String EXTRACUSTOMSTARIFF = "CUSTOMSTARIFF";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the identification of a drawing (the version of
	 * the drawing can be added after a space).
	 */
	public final static String EXTRADRAWING = "DRAWING";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the eCl@ss of the article (the used version of
	 * the eCl@ss can be added after a space).
	 */
	public final static String EXTRAECLASS = "ECLASS";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the ID of the end-customer of the goods.
	 */
	public final static String EXTRAENDCUSTOMERID = "ENDCUSTOMERID";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the message identification of the order of the
	 * end-customer.
	 */
	public final static String EXTRAENDCUSTOMERORDERID = "ENDCUSTOMERORDERID";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the GLN of the party.
	 */
	public final static String EXTRAGLN = "GLN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the GTIN of the article.
	 */
	public final static String EXTRAGTIN = "GTIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the height of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRAHEIGHT = "HEIGHT";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the default lead time.
	 */
	public final static String EXTRALEADTIME = "LEADTIME";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the length of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRALENGTH = "LENGTH";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the number of the trade restriction AL
	 * ("Ausfuhrliste").
	 */
	public final static String EXTRARESTRICTIONAL = "RESTRICTIONAL";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the number of the trade restriction ECCN
	 * ("Export Control Classification Number").
	 */
	public final static String EXTRARESTRICTIONECCN = "RESTRICTIONECCN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the date when a document was sent.
	 */
	public final static String EXTRASENT = "SEND";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the place in the stock, where the goods should
	 * be stored.
	 */
	public final static String EXTRASTOCKDESTINATION = "STOCKDESTINATION";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the maximum quantity allowed in stock (for
	 * vendor managed inventories).
	 */
	public final static String EXTRASTOCKMAX = "STOCKMAX";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the minimum quantity that should be in stock
	 * (for vendor managed inventories).
	 */
	public final static String EXTRASTOCKMIN = "STOCKMIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the place in the stock, where the goods come
	 * from.
	 */
	public final static String EXTRASTOCKORIGIN = "STOCKORIGIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the second ID, the supplier has assigned to the
	 * article.
	 */
	public final static String EXTRASUPPLIERARTICLEID2 = "SUPPLIERARTICLEID2";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the content of this field has to be printed as
	 * barcode on every label applied on goods relating to this line item that are returned to the supplier. The
	 * supplier is responsible to fill this field in the communication before a label is sent to him.
	 */
	public final static String EXTRASUPPLIERBARCODE = "SUPPLIERBARCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cost-center of the supplier.
	 */
	public final static String EXTRASUPPLIERCOSTCENTER = "SUPPLIERCOSTCENTER";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the net weight of {@link Edi3Item#getQuantity()}
	 * {@link Edi3Item#getUnit()} articles of a line item.
	 */
	public final static String EXTRAWEIGHT = "WEIGHT";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the width of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRAWIDTH = "WIDTH";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The verbal description of this extra (a ':' separates the description from the value).
	 */
	private String Text = null;

	/**
	 * The verbal description of this extra (a ':' separates the description from the value).
	 */
	public void setText(String value) {
		Text = Edi3Util.toNull(value, 0);
	}

	/**
	 * The verbal description of this extra (a ':' separates the description from the value).
	 */
	public String getText() {
		return Text;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The index of this extra data field in the sequence in ascending order. This value shuold be unique in one parent
	 * element. If this is {@code <=} 0, the application will put the element at the end of the extra data fields.
	 * Normalizing will set a correct value. This value cannot be used to recognize the extra data field for it may
	 * change while processing.
	 */
	private int Sort = 0;

	/**
	 * The index of this extra data field in the sequence in ascending order. This value shuold be unique in one parent
	 * element. If this is {@code <=} 0, the application will put the element at the end of the extra data fields.
	 * Normalizing will set a correct value. This value cannot be used to recognize the extra data field for it may
	 * change while processing.
	 */
	public void setSort(int sort) {
		Sort = sort;
	}

	/**
	 * The index of this extra data field in the sequence in ascending order. This value shuold be unique in one parent
	 * element. If this is {@code <=} 0, the application will put the element at the end of the extra data fields.
	 * Normalizing will set a correct value. This value cannot be used to recognize the extra data field for it may
	 * change while processing.
	 */
	public int getSort() {
		return Sort;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this Object and returns all fieldnames, with an error, if something is not valid.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (Extra == null) {
			errors.put(path + "Extra", "${Edi3ErrorMissing}");
		}
		return errors;
	}

	/**
	 * If "true", this Object is empty.
	 */
	public abstract boolean isEmpty();

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getText() == null ? "" : " / " + getText());
	}
}
