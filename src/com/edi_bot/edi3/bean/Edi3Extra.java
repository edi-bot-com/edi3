package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * One extra field: a value that has no column of its own on the message, the line, the party or the tax.
 *
 * <p>The id in {@link #getExtra()} says what the value means. Use an {@code EXTRA…} constant when there is one
 * ({@link #EXTRAARTICLE}, {@link #EXTRADRAWING}, {@link #EXTRAWEIGHT}, …) so the other side and the PDF know the label.
 * Any other id is allowed when the two companies have agreed on it. An id that starts with {@link #PREFIXINTERNAL}
 * is private to the sender. It is not printed and {@code normalize(true)} removes it before the message is sent.
 * The same id may occur more than once. {@link #getSort()} controls the order on the PDF.
 *
 * <p>Do not construct this class. Pick the subclass from the kind of value:
 * {@link Edi3ExtraText} for words, {@link Edi3ExtraId} for a second identifier, {@link Edi3ExtraValue} for a measured
 * number, {@link Edi3ExtraDate} for a day, {@link Edi3ExtraAmount} for money, {@link Edi3ExtraUrl} for a link.
 * {@link Edi3Extras} is the list that holds them, and its {@code set…} / {@code add…} methods create the right subclass.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public abstract class Edi3Extra {
	/**
	 * Id of this extra, so the other system knows which fact it is. Required.
	 * Use an {@code EXTRA…} constant, or an id both companies have agreed. The same id may occur more than once
	 * in one list, which is why {@link Edi3Extras} can {@code add} as well as {@code set}.
	 * An id that starts with {@link #PREFIXINTERNAL} stays on the sender's side.
	 * Cut to 128 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	private String Extra = null;

	/**
	 * Id of this extra, so the other system knows which fact it is. Required.
	 * Use an {@code EXTRA…} constant, or an id both companies have agreed. The same id may occur more than once
	 * in one list, which is why {@link Edi3Extras} can {@code add} as well as {@code set}.
	 * An id that starts with {@link #PREFIXINTERNAL} stays on the sender's side.
	 * Cut to 128 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public void setExtra(String value) {
		Extra = Edi3Util.toId(value, 128);
	}

	/**
	 * Id of this extra, so the other system knows which fact it is. Required.
	 * Use an {@code EXTRA…} constant, or an id both companies have agreed. The same id may occur more than once
	 * in one list, which is why {@link Edi3Extras} can {@code add} as well as {@code set}.
	 * An id that starts with {@link #PREFIXINTERNAL} stays on the sender's side.
	 * Cut to 128 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public String getExtra() {
		return Extra;
	}

	/**
	 * If the identification of the extra-data starts with this, the extra data field is only internally used and not
	 * printed out or passed on to the business-partner.
	 */
	public final static String PREFIXINTERNAL = "-";

	/**
	 * If the identification of the extra-data starts with this, a namespace follows until th next {@code -}. 
	 * Namespaces are used to define extra-fields globally (not only for one company). All namespaces must be registered
	 * with the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a> to avoid collisions in the
	 * identification of the extra-field. Contact <a href="mailto:namespace@edi-bot.net">namespace@edi-bot.net</a> to
	 * get your own namespace.
	 */
	public final static String PREFIXNAMESPACE = "X-";

	/**
	 * This is the prefix for the Edi-Bot-3-namespace.
	 */
	public final static String PREFIXNAMESPACEEDI3 = PREFIXNAMESPACE + "EDI3-";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the description of the article.
	 */
	public final static String EXTRAARTICLE = PREFIXNAMESPACEEDI3 + "ARTICLE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commission.
	 */
	public final static String EXTRACOMMISION = PREFIXNAMESPACEEDI3 + "COMMISION";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commodity code that the government of the
	 * supplier has assigned to the goods.
	 */
	public final static String EXTRACOMMODITYCODE = PREFIXNAMESPACEEDI3 + "COMMODITYCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the commodity group of the article. Sub-groups
	 * may be separated by spaces.
	 */
	public final static String EXTRACOMMODITYGROUP = PREFIXNAMESPACEEDI3 + "COMMODITYGROUP";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the uppercase 2-digit code of the country of the
	 * origin of the goods. Values are restricted to the values defined in ISO 3166:2001.
	 */
	public final static String EXTRACOUNTRYOFORIGIN = PREFIXNAMESPACEEDI3 + "COUNTRYOFORIGIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cumulated quantity of the article.
	 */
	public final static String EXTRACUMULATEDQUANTITY = PREFIXNAMESPACEEDI3 + "CUMULATEDQUANTITY";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the date when the cumulated quantity was reset.
	 */
	public final static String EXTRACUMULATEDRESET = PREFIXNAMESPACEEDI3 + "CUMULATEDRESET";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cumulated quantity before the cumulation was
	 * reset.
	 */
	public final static String EXTRACUMULATEDRESETQUANTITY = PREFIXNAMESPACEEDI3 + "CUMULATEDRESETQUANTITY";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the second ID, the customer has assigned to the
	 * article.
	 */
	public final static String EXTRACUSTOMERARTICLEID2 = PREFIXNAMESPACEEDI3 + "CUSTOMERARTICLEID2";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the content of this field has to be printed as
	 * barcode on every label applied on goods relating to this line item that are sent to the customer. The customer is
	 * responsible to fill this field in the communication before a label is sent to him.
	 */
	public final static String EXTRACUSTOMERBARCODE = PREFIXNAMESPACEEDI3 + "CUSTOMERBARCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cost-center of the customer.
	 */
	public final static String EXTRACUSTOMERCOSTCENTER = PREFIXNAMESPACEEDI3 + "CUSTOMERCOSTCENTER";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the export certificate of the goods for the
	 * customs administration.
	 */
	public final static String EXTRACUSTOMSCERTIFICATE = PREFIXNAMESPACEEDI3 + "CUSTOMSCERTIFICATE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the preference indicator of the goods for the
	 * customs administration.
	 */
	public final static String EXTRACUSTOMSPREFERENCE = PREFIXNAMESPACEEDI3 + "CUSTOMSPREFERENCE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the customs tariff of the goods in this line
	 * item.
	 */
	public final static String EXTRACUSTOMSTARIFF = PREFIXNAMESPACEEDI3 + "CUSTOMSTARIFF";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the identification of a drawing (the version of
	 * the drawing can be added after a space).
	 */
	public final static String EXTRADRAWING = PREFIXNAMESPACEEDI3 + "DRAWING";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the DUNS of the party.
	 */
	public final static String EXTRADUNS = PREFIXNAMESPACEEDI3 + "DUNS";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the eCl@ss of the article (the used version of
	 * the eCl@ss can be added after a space).
	 */
	public final static String EXTRAECLASS = PREFIXNAMESPACEEDI3 + "ECLASS";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the ID of the end-customer of the goods.
	 */
	public final static String EXTRAENDCUSTOMERID = PREFIXNAMESPACEEDI3 + "ENDCUSTOMERID";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the message identification of the order of the
	 * end-customer.
	 */
	public final static String EXTRAENDCUSTOMERORDERID = PREFIXNAMESPACEEDI3 + "ENDCUSTOMERORDERID";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the GLN of the party.
	 */
	public final static String EXTRAGLN = PREFIXNAMESPACEEDI3 + "GLN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the GTIN of the article.
	 */
	public final static String EXTRAGTIN = PREFIXNAMESPACEEDI3 + "GTIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the height of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRAHEIGHT = PREFIXNAMESPACEEDI3 + "HEIGHT";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the default lead time.
	 */
	public final static String EXTRALEADTIME = PREFIXNAMESPACEEDI3 + "LEADTIME";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the length of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRALENGTH = PREFIXNAMESPACEEDI3 + "LENGTH";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is a phone number of a contact or of the company 
	 * switchboard. The phone number should start with international prefix.
	 */
	public final static String EXTRAPHONE = PREFIXNAMESPACEEDI3 + "PHONE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the number of the trade restriction AL
	 * ("Ausfuhrliste").
	 */
	public final static String EXTRARESTRICTIONAL = PREFIXNAMESPACEEDI3 + "RESTRICTIONAL";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the number of the trade restriction ECCN
	 * ("Export Control Classification Number").
	 */
	public final static String EXTRARESTRICTIONECCN = PREFIXNAMESPACEEDI3 + "RESTRICTIONECCN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the date when a document was sent.
	 */
	public final static String EXTRASENT = PREFIXNAMESPACEEDI3 + "SEND";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is ID on the transport label.
	 */
	public final static String EXTRASSCC = PREFIXNAMESPACEEDI3 + "SSCC";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the place in the stock, where the goods should
	 * be stored.
	 */
	public final static String EXTRASTOCKDESTINATION = PREFIXNAMESPACEEDI3 + "STOCKDESTINATION";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the maximum quantity allowed in stock (for
	 * vendor managed inventories).
	 */
	public final static String EXTRASTOCKMAX = PREFIXNAMESPACEEDI3 + "STOCKMAX";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the minimum quantity that should be in stock
	 * (for vendor managed inventories).
	 */
	public final static String EXTRASTOCKMIN = PREFIXNAMESPACEEDI3 + "STOCKMIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the place in the stock, where the goods come
	 * from.
	 */
	public final static String EXTRASTOCKORIGIN = PREFIXNAMESPACEEDI3 + "STOCKORIGIN";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the second ID, the supplier has assigned to the
	 * article.
	 */
	public final static String EXTRASUPPLIERARTICLEID2 = PREFIXNAMESPACEEDI3 + "SUPPLIERARTICLEID2";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the content of this field has to be printed as
	 * barcode on every label applied on goods relating to this line item that are returned to the supplier. The
	 * supplier is responsible to fill this field in the communication before a label is sent to him.
	 */
	public final static String EXTRASUPPLIERBARCODE = PREFIXNAMESPACEEDI3 + "SUPPLIERBARCODE";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the cost-center of the supplier.
	 */
	public final static String EXTRASUPPLIERCOSTCENTER = PREFIXNAMESPACEEDI3 + "SUPPLIERCOSTCENTER";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the Chinese Unified Social Credit Code.
	 */
	public final static String EXTRAUSCC = PREFIXNAMESPACEEDI3 + "USCC";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the net weight of {@link Edi3Item#getQuantity()}
	 * {@link Edi3Item#getUnit()} articles of a line item.
	 */
	public final static String EXTRAWEIGHT = PREFIXNAMESPACEEDI3 + "WEIGHT";

	/**
	 * The identification of the extra-data {@link #getExtra()} that is the width of {@link Edi3Item#getBaseQuantity()}
	 * {@link Edi3Item#getUnit()} articles.
	 */
	public final static String EXTRAWIDTH = PREFIXNAMESPACEEDI3 + "WIDTH";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Words printed with this extra. A colon in the text separates a caption from the value when you want both
	 * in one string, for example {@code Colour: red}. The text of {@code [*]} is replaced with the content of this
	 * Extra (e.g. the Amount). If no text is given, the value of {@link #getExtra()} or it's standard translation is 
	 * used follow by a colon and the content. Blank text is stored as {@code null}.
	 */
	private String Text = null;

	/**
	 * Words printed with this extra. A colon in the text separates a caption from the value when you want both
	 * in one string, for example {@code Colour: red}. The text of {@code [*]} is replaced with the content of this
	 * Extra (e.g. the Amount). If no text is given, the value of {@link #getExtra()} or it's standard translation is 
	 * used follow by a colon and the content. Blank text is stored as {@code null}.
	 */
	public void setText(String value) {
		Text = Edi3Util.toNull(value, 0);
	}

	/**
	 * Words printed with this extra. A colon in the text separates a caption from the value when you want both
	 * in one string, for example {@code Colour: red}. The text of {@code [*]} is replaced with the content of this
	 * Extra (e.g. the Amount). If no text is given, the value of {@link #getExtra()} or it's standard translation is 
	 * used follow by a colon and the content. Blank text is stored as {@code null}.
	 */
	public String getText() {
		return Text;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Position of this extra among the extras of the same parent. Lower numbers are printed first.
	 * The number should be unique on that parent. A value of 0 or less means "put it at the end".
	 * {@link Edi3Extras#normalize} assigns a real position, and that position can change, so do not use it as an id.
	 * The id is {@link #getExtra()}.
	 */
	private int Sort = 0;

	/**
	 * Position of this extra among the extras of the same parent. Lower numbers are printed first.
	 * The number should be unique on that parent. A value of 0 or less means "put it at the end".
	 * {@link Edi3Extras#normalize} assigns a real position, and that position can change, so do not use it as an id.
	 * The id is {@link #getExtra()}.
	 */
	public void setSort(int sort) {
		Sort = sort;
	}

	/**
	 * Position of this extra among the extras of the same parent. Lower numbers are printed first.
	 * The number should be unique on that parent. A value of 0 or less means "put it at the end".
	 * {@link Edi3Extras#normalize} assigns a real position, and that position can change, so do not use it as an id.
	 * The id is {@link #getExtra()}.
	 */
	public int getSort() {
		return Sort;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this extra. The id is required.
	 * Returns a map that is empty when the id is present. Subclasses add their own checks, for example the tax id
	 * on an amount. Keys end with {@code Extra} or another field name. Values are translation keys.
	 *
	 * @param edi  The message this extra belongs to.
	 * @param path Prefix of the field names, for example {@code Items_0_Extras__Texts0_}.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (Extra == null) {
			errors.put(path + "Extra", "${ErrorMissing}");
		}
		return errors;
	}

	/**
	 * {@code true} when this extra carries no value a recipient could read.
	 * Each subclass decides what "no value" means. An empty extra is dropped by {@link Edi3Extras#normalize}.
	 */
	public abstract boolean isEmpty();

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the extra id and, when set, the text.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getText() == null ? "" : " / " + getText());
	}
}
