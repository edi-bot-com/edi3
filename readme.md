EDI-BOT-3 data format
=

What it is
-
EDI-BOT-3 is a simple definition of the business documents that two companies exchange, such as orders, order
confirmations and invoices.

The aim is a connection to a business partner without a project for the IT department. When a company says "we
communicate via EDI-BOT-3", the format and the transmission channels are already decided.

Three kinds of reader use the same EDI-BOT-3-document:

- A person reads a PDF that looks like an ordinary business document.
- An ERP system reads the same content as data, including the references to earlier documents.
- An AI agent reads, in the EDI-BOT-HUB, what the partner requires, and can then build the connection.

EDI-BOT-3 is a small interface between companies, and it still has room for the fields that one partnership needs.

How it works
-
- Structure:
  - A message has the parts of a business document: the parties, the line items, the references to earlier documents
    and the tax.
  - There are 24 message types, for example order, order confirmation, quotation and invoice. Every type has the same
    structure, so the structure is implemented once.
  - Values that almost every document has, such as article numbers, dates and quantities, are basic fields. Each of
    them has a fixed place in the message without redundandencies.
  - Every other value, such as a drawing number, a weight or a remark, is an extra field. Extra fields can be attached
    to each part of the message.
  - The fixed places make the basic fields easy to find, which also helps an AI agent. The extra fields carry all the
    individual data two companies want to exchange.
  - Extra fields are mostly needed while the business is being set up, for example to clear an order. After that, the
    basic fields are enough to exchange updated dates, quantities and prices.
  - For many participants the basic fields are enough on their own.
- JSON and PDF:
  - The message is JSON inside a PDF/A that a person can read. A program uses the JSON. An archive stores the PDF/A.
  - On the way to the partner, the PDF/A can be encrypted with the public key that the partner has published in the
    EDI-BOT-HUB.
  - The sender signs the PDF/A. The partner checks the signature with the sender's public key from the EDI-BOT-HUB.
  - A digital signature ensures that a received document was issued by the sender.
  - Through the build-in public key / private key infrastructure trust can be established easily.
- The EDI-BOT-3-message travels by web service or by e-mail.
  - A REST web service receives the signed PDF. When the receiver has published a public key, that PDF is encrypted.
  - By e-mail, the same PDF is the attachment.
  - Both channels are configured in the same way for every participant.
- The clients to the EDI-BOT-3-network are open source.
  - Download: https://github.com/edi-bot-com/edi3
  - The languages so far are Java 11 and Python 3.

The central EDI-BOT-HUB
-
A central EDI-BOT-HUB at https://hub.edi-bot.net coordinates the connection between the participants.

- It holds all the communication parameters for every EDI-BOT-3 participant.
- These communication parameters are available only through white-listing. So only an accepted partner can read them.
- Further more very company chooses how it appears:
  - Hidden: the company is not listed. A partner that is already white-listed can still read its parameters.
  - Visible: the company is listed. A new partner asks the company itself before it is put on the white list.
  - Open: the company is listed and publishes an e-mail address where a new partner can ask to be connected.
- After a partner is white-listed, a web service or an AI agent (via MCP) can download the parameters and open the
  connection.
- A company publishes:
  - the message types it processes and the message types it sends
  - the extra fields it processes and the extra fields it sends
  - the channels it offers, a web service, e-mail, or both
  - the public key that others use to encrypt messages to it and to check its signatures
- A new public key or a new address, for example the mailbox that receives the messages, is published together with the
  time from which it is valid. A partner then uses the configuration that is valid when it sends.
- A client checks the parameters before it sends, and so it uses the current key and the current address.
- For an AI agent, the EDI-BOT-HUB is the source it needs in order to build a channel and the mapping of the
  extra-fields.
- Use of https://hub.edi-bot.net is free of charge.
- A company onboards itself.

Why is this a good idea?
-

- A connection can be set up without an IT project.
- The kernel of the message is small. Extra fields cover the special cases, and other participants can still read the
  basic fields.
- Data that an AI system has taken from somewhere else can be written into an EDI-BOT-3 message and then taken over by
  an ERP system.
- One reader handles all 24 message types, because an order, a dispatch note and an invoice have the same shape.
- A PDF/A is the message. Embedded in it a JSON holds the data for technical processes. The PDF has as digital signature
  that ensures it's origin.
- The same file is sent to a web service or by e-mail. A partner that can only receive mail uses the same format as a
  partner with a web service.
- Each participant has a fixed party id, so both sides always name the same companies.
- A line can point at the earlier document it belongs to. An invoice line can name its order line, and the link
  between the two documents is part of the data.
- The extra fields a partner uses are published in the EDI-BOT-HUB, with an English description and a direction:
  inbound, outbound, or both. An agent maps the fields from that description. A private field whose id starts with "-"
  are removed before the message is sent, and the private note stays with the sender.
- The EDI-BOT-HUB publishes the certificate and the parameters of the transmission channel with a validity period.
- A client checks the EDI-BOT-HUB before it sends, so it always uses the key and the address that are valid.
- Security is paramount. So communication parameters are given only to white-listed partners.
- The EDI-BOT-HUB is free of charge, and a company onboards itself.
- The data-standard is very small, if only the basic fields are used.

Hints
-

- The website of the project is https://edi-bot.com/edi3
- The GitHub EDI-BOT-HUB is https://github.com/edi-bot-com/edi3
- We tried to use only the essential libraries.
- To compile the project you need the following libraries:
  - gson-2.8.5.jar
    - https://github.com/google/gson/tree/gson-parent-2.8.5
    - https://repo1.maven.org/maven2/com/google/code/gson/gson/2.8.5/gson-2.8.5.jar
  - pdfbox-app-2.0.34.jar
    - https://archive.apache.org/dist/pdfbox/2.0.34/pdfbox-app-2.0.34.jar
  - xmpbox-2.0.34.jar
    - https://archive.apache.org/dist/pdfbox/2.0.34/xmpbox-2.0.34.jar
  - javax.mail.jar (JavaMail 1.6)
    - https://repo1.maven.org/maven2/com/sun/mail/javax.mail/1.6.2/javax.mail-1.6.2.jar
  - activation.jar (required by JavaMail on Java 11)
    - https://repo1.maven.org/maven2/javax/activation/activation/1.1.1/activation-1.1.1.jar
