/**
 * Beans that make up one EDI-BOT-3 message: the document, its parties, its line items, its taxes and its extra fields.
 *
 * <p>Start with {@link Edi3}. It is one document exchanged between a customer and a supplier,
 * such as an order, a dispatch note or an invoice. The document type is one of the {@code TYPE…} constants on that
 * class. The same shape is used for every type, so a reader implements the structure once.
 *
 * <p>The fixed kernel is small on purpose. Parties, quantities, prices, dates and tax are fields of their own.
 * Anything else (a drawing number, a weight, a barcode, a second article number, a remark) is an
 * {@link com.edi_bot.edi3.bean.Edi3Extra} stored on {@link com.edi_bot.edi3.bean.Edi3Extras}. Pick the subclass
 * from the kind of value: text, identifier, number with a unit, date, money amount, or URL.
 * The id of an extra is either one of the {@code EXTRA…} constants or an id agreed between the two companies.
 * An id that starts with {@link com.edi_bot.edi3.bean.Edi3Extra#PREFIXINTERNAL} is private to the sender and is
 * removed by {@link Edi3#normalize(boolean) normalize(true)} before the message is sent.
 *
 * <p>{@code get…} returns the value as it is stored, and returns {@code null} for a party or a list that was never
 * filled. {@code find…} returns the same value and creates it when it is missing, so it is the call to use before
 * adding a line, a tax or an extra. {@code set…} on a list replaces the first entry with that id.
 * {@code add…} always appends another entry, which is what you want when the same extra id occurs more than once.
 *
 * <p>Call {@link Edi3#check()} before sending. It returns {@code null} when the required
 * fields are present. Otherwise the keys are paths such as {@code Items_0_ItemId} and the values are translation
 * keys such as <code>${ErrorMissing}</code>. {@link com.edi_bot.edi3.util.Edi3Util#calc(Edi3, int) Edi3Util.calc} fills the net, tax and
 * gross amounts from the line items.
 *
 * @see <a href="https://edi-bot.com/edi3/">https://edi-bot.com/edi3/</a>
 */
package com.edi_bot.edi3.bean;
