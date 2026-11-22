/**
 * Records of one company as published at the Edi-Bot-3 EDI-BOT-HUB, hub.edi-bot.net.
 *
 * <p>{@link Edi3Hub} is the record of a party. The party id on that record is the id written into
 * {@link com.edi_bot.edi3.bean.Edi3} as the customer or the supplier. The record also carries the postal address,
 * the message types the party accepts, and the channel a sender can use: a web-service URL to push a PDF to, or an
 * e-mail address. The public certificate checks the party's signature and encrypts messages sent to that party.
 * {@link com.edi_bot.edi3.client.Edi3Client} downloads the record and uploads the client's own channel and certificate.
 *
 * <p>{@link Edi3HubExtra} describes one extra field the party uses on the document, a line, a reference to an earlier
 * document, a party or a tax. The description is English text, so another system can map the field. Inbound and
 * outbound say whether the party reads the field, writes it, or both. The type names the
 * {@link com.edi_bot.edi3.bean.Edi3Extra} subclass that holds the value.
 *
 * @see com.edi_bot.edi3.client.Edi3Client
 * @see <a href="https://edi-bot.com/edi3/">https://edi-bot.com/edi3/</a>
 * @see <a href="https://hub.edi-bot.net">https://hub.edi-bot.net</a>
 */
package com.edi_bot.edi3.hub;
