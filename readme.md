EDI-BOT/3 data format
=

What it is
-
EDI-BOT/3 is a simple data definition for exchanging business documents like orders, order confirmations and invoices.

Wouldn't it be great to be able to establish digital communication channels to your business partners, without the need
of getting your IT involved? With EDI-BOT/3 and AI this vision is in reach.

The EDI-BOT/3 data format delivers structure that addresses the needs of the involved parties:
- Users can understand the exchanged data because it is embedded in a PDF that looks like a normal busines document.
- Connected ERP system get clear data and if necessary references to other documents. 
- EDI-BOT/3 is embedded in an infrastructure that enables AI agents to understand what your business partner require and
  subsequently build the connection.

As a result EDI-BOT/3 is a simple yet flexible interface between companies.

How it works
-
EDI-BOT/3 embraces new developments in the field of artificial intelligence and tries to unleash the power of this
development to the inter-company-communication.
- Structure:
  - The data format is build like any business document: A message consisting of multiple line items; added by 
    party information, references to previous documents and tax relevant data.
  - There are 24 message types (like order, order confirmation, quotation and invoices) available. Still all have the  
    same structure. Implement it once use it everywhere.
  - The most important values of the business document (article numbers, dates, quantities etc.) have their well-defined 
    fields (so called "basic-fields") in EDI-BOT/3, while the great many of descriptive fields (so called 
    "extra-fields") are put into a flexible segment that can be attached to each segment of the basic structure.
  - Because the structure is rigid but the content of the extra-fields is flexible, it is very easy to find the fields
    needed (especially when AI is used).
  - For most use-cases the extra-fields are just needed to clear the order. After that, the basic-fields should be
    enough to coordinate the business partners by exchanging updated dates, quantities or prices etc.
  - For most participants the basic-fields will be sufficient.
- JSON and PDF
  - EDI-BOT/3 is a JSON data format that is embedded into a readable PDF/A.
  - So technical processes can use the data as well as humans.
  - ... and for archiving you just need to store the PDF/A.
- Central repository for AI agents
  - The repository is the only data source AI agents need to build communications channels between companies.
  - Participants can publish their requirements and possibilities:
    - The message types they receive and send.
    - The extra-fields they require and send.
    - The communication channels they offer.

Why is this a good idea?
-
- Fast setup of intercompany connections without involvment of the IT.
- The flexible data structure with a small kernel can be used for special tasks and still be understood by most of the
  participants.
- With EDI-BOT/3 data extracted by AI from everywhere can be used in processes of the ERP systems.

Hints
-
- The web-site of the project is https://edi-bot.com/edi3
- We tried to use only the essential libraries.
- To compile the project you need the following libraries:
  - gson-2.8.5.jar
    - https://github.com/google/gson/tree/gson-parent-2.8.5
    - https://repo1.maven.org/maven2/com/google/code/gson/gson/2.8.5/gson-2.8.5.jar
  - pdfbox-app-2.0.34.jar
    - https://archive.apache.org/dist/pdfbox/2.0.34/pdfbox-app-2.0.34.jar
  - xmpbox-2.0.34.jar
    - https://archive.apache.org/dist/pdfbox/2.0.34/xmpbox-2.0.34.jar