/**
 * Tools that read and write an Edi-Bot-3 message as JSON and render the same message as a PDF.
 *
 * <p>{@link Edi3Util} is the library most callers need first.
 * {@link Edi3Util#serializeJson(Edi3) serializeJson} and
 * {@link Edi3Util#deserializeJson(java.lang.String) deserializeJson} convert an
 * {@link Edi3} to the JSON that is exchanged.
 * The {@code to…} methods trim text, turn free text into an id, and parse dates and numbers the way the setters do.
 * {@link Edi3Util#translate(java.lang.String, java.lang.String) translate} looks up a label in {@code language.json}
 * (English, German, French, Italian). The {@code to…Verbal} methods build the <code>${…}</code> placeholder that translation expects.
 * {@link Edi3Util#isCustomerOut(java.lang.String) isCustomerOut} tells you which side sends a given message type.
 * {@link Edi3Util#calc(Edi3, int) calc} rolls line prices and extra amounts up to the document totals.
 *
 * <p>{@link Edi3Pdf} prints that message as a PDF/A-3 that a person can read.
 * The JSON is attached to the PDF, so archiving the PDF keeps the data.
 * {@link Edi3Pdf#serialize(Edi3, byte[], boolean) serialize} is the call that builds the file.
 * The {@code embed…} and {@code retrieve…} methods put the JSON, earlier originals and other attachments into a
 * PDF and read them back.
 *
 * @see <a href="https://edi-bot.com/edi3/">https://edi-bot.com/edi3/</a>
 */
package com.edi_bot.edi3.util;

import com.edi_bot.edi3.bean.Edi3;
