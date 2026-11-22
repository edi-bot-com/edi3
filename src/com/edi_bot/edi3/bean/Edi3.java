package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * One Edi-Bot-3 message: the document a customer and a supplier exchange.
 *
 * <p>Set {@link #setType} to one of the {@code TYPE…} constants, then the parties, the line items and,
 * when the type carries prices, the currency and the taxes. The same class is used for every message type.
 * {@link #getFormat} is always {@link #FORMAT}. A reader uses that URL to recognise the JSON.
 *
 * <p>{@code getCustomer()} and the other {@code get…} party methods return {@code null} when that role was
 * left empty. {@code findCustomer()} and the other {@code find…} methods create the party, so use them when
 * you are about to fill the address. {@link #check()} reports missing required fields.
 * {@link #normalize(boolean)} drops empty parts and, when the argument is {@code true}, drops extras whose id
 * starts with {@code @}. {@link com.edi_bot.edi3.util.Edi3Util#serializeJson} writes the JSON.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3 {
	/**
	 * Identifier of this data format. Required, and always {@link #FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	protected String Format = FORMAT;

	/**
	 * Identifier of this data format. Required, and always {@link #FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	public void setFormat(String value) {
		Format = Edi3Util.toNull(value, 32);
	}

	/**
	 * Identifier of this data format. Required, and always {@link #FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	public String getFormat() {
		return Format;
	}

	/**
	 * The only value allowed in {@link #getFormat()}. It is the address of the format description.
	 */
	public static final String FORMAT = "https://edi-bot.com/edi3";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The type of the document. Required. Restricted to the message types here: {@code #TYPE...}.
	 */
	private String Type = null;

	/**
	 * The type of the document. Required. Restricted to the message types here: {@code #TYPE...}.
	 */
	public void setType(String value) {
		Type = Edi3Util.toId(value, 32);
	}

	/**
	 * The type of the document. Required. Restricted to the message types here: {@code #TYPE...}.
	 */
	public String getType() {
		return Type;
	}

	/**
	 * Contract (sent by the supplier).
	 */
	public static final String TYPECONTRACT = "CONTRACT";

	/**
	 * Request for quotation (sent by the customer).
	 */
	public static final String TYPEREQUESTFORQUOTATION = "REQUESTFORQUOTATION";

	/**
	 * Quotation (sent by the supplier).
	 */
	public static final String TYPEQUOTATION = "QUOTATION";

	/**
	 * Forecast about future purchases (sent by the customer).
	 */
	public static final String TYPEFORECAST = "FORECAST";

	/**
	 * Request to generate an order (sent by the customer).
	 */
	public static final String TYPEORDERREQUEST = "ORDERREQUEST";

	/**
	 * Order or a change order, if a related order was already sent (sent by the customer).
	 */
	public static final String TYPEORDER = "ORDER";

	/**
	 * Confirmation of an order (sent by the supplier).
	 */
	public static final String TYPEORDERCONFIRMATION = "ORDERCONFIRMATION";

	/**
	 * The current inventory of a VMI part (sent by the customer).
	 */
	public static final String TYPEINVENTORYREPORT = "INVENTORYREPORT";

	/**
	 * Inventory of a part of the stock (sent by the forwarder/supplier).
	 */
	public static final String TYPEWAREHOUSEREPORT = "WAREHOUSEREPORT";

	/**
	 * Notification that goods can be dispatched (sent by the supplier).
	 */
	public static final String TYPEREADYFORDISPATCH = "READYFORDISPATCH";

	/**
	 * Notification of the dispatch of goods (sent by the supplier).
	 */
	public static final String TYPEDISPATCHNOTIFICATION = "DISPATCHNOTIFICATION";

	/**
	 * Status of a transport (sent by the forwarder/supplier).
	 */
	public static final String TYPETRANSPORTSTATUS = "TRANSPORTSTATUS";

	/**
	 * Confirmation of the arrival of the goods (sent by the forwarder/supplier).
	 */
	public static final String TYPEPROOFOFDELIVERY = "PROOFOFDELIVERY";

	/**
	 * Confirmation of the arrival of the goods sent by the customer (sent by the customer).
	 */
	public static final String TYPEGOODSRECEIPT = "GOODSRECEIPT";

	/**
	 * Self billing (sent by the customer).
	 */
	public static final String TYPESELFBILLING = "SELFBILLING";

	/**
	 * Invoice (sent by the supplier).
	 */
	public static final String TYPEINVOICE = "INVOICE";

	/**
	 * Credit note (sent by the supplier).
	 */
	public static final String TYPECREDITNOTE = "CREDITNOTE";

	/**
	 * Payment reminder (sent by the supplier).
	 */
	public static final String TYPEPAYMENTREMINDER = "PAYMENTREMINDER";

	/**
	 * Complaint about delivered goods (sent by the customer).
	 */
	public static final String TYPECOMPLAINT = "COMPLAINT";

	/**
	 * Announcement of the return of goods (sent by the customer).
	 */
	public static final String TYPERETURNS = "RETURNS";

	/**
	 * Master data (request sent by the customer).
	 */
	public static final String TYPEMASTERDATACUSTOMER = "MASTERDATACUSTOMER";

	/**
	 * Master data (response sent by the supplier).
	 */
	public static final String TYPEMASTERDATASUPPLIER = "MASTERDATASUPPLIER";

	/**
	 * An unspecified message of the customer.
	 */
	public static final String TYPEMESSAGECUSTOMER = "MESSAGECUSTOMER";

	/**
	 * An unspecified message of the supplier.
	 */
	public static final String TYPEMESSAGESUPPLIER = "MESSAGESUPPLIER";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The ID of the message in the communication between customer and supplier. This ID is chosen by the sender of the
	 * document and may occur more than once, if it is inevitable (nevertheless best practice requires that the ID is
	 * unique). Required.
	 */
	private String MessageId = null;

	/**
	 * The ID of the message in the communication between customer and supplier. This ID is chosen by the sender of the
	 * document and may occur more than once, if it is inevitable (nevertheless best practice requires that the ID is
	 * unique). Required.
	 */
	public void setMessageId(String value) {
		MessageId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The ID of the message in the communication between customer and supplier. This ID is chosen by the sender of the
	 * document and may occur more than once, if it is inevitable (nevertheless best practice requires that the ID is
	 * unique). Required.
	 */
	public String getMessageId() {
		return MessageId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Moment the sender handed the message to the recipient. Required.
	 * This is the document date, not the requested arrival of the goods. Line dates stay on the items.
	 * Stored as a {@link java.util.Calendar}. JSON writes it as {@code yyyy-MM-dd'T'HH:mm:ssZ}.
	 */
	private Calendar Sent = null;

	/**
	 * Moment the sender handed the message to the recipient. Required.
	 * This is the document date, not the requested arrival of the goods. Line dates stay on the items.
	 * Stored as a {@link java.util.Calendar}. JSON writes it as {@code yyyy-MM-dd'T'HH:mm:ssZ}.
	 */
	public void setSent(Calendar value) {
		Sent = value;
	}

	/**
	 * Moment the sender handed the message to the recipient. Required.
	 * This is the document date, not the requested arrival of the goods. Line dates stay on the items.
	 * Stored as a {@link java.util.Calendar}. JSON writes it as {@code yyyy-MM-dd'T'HH:mm:ssZ}.
	 */
	public Calendar getSent() {
		return Sent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Marks a message that must not be posted into the live ERP flow.
	 * Set this to {@code true} for a trial or a sample. Receivers should skip booking when it is set.
	 * The default is {@code false}.
	 */
	private boolean Test = false;

	/**
	 * Marks a message that must not be posted into the live ERP flow.
	 * Set this to {@code true} for a trial or a sample. Receivers should skip booking when it is set.
	 * The default is {@code false}.
	 */
	public void setTest(boolean value) {
		Test = value;
	}

	/**
	 * Marks a message that must not be posted into the live ERP flow.
	 * Set this to {@code true} for a trial or a sample. Receivers should skip booking when it is set.
	 * The default is {@code false}.
	 */
	public boolean isTest() {
		return Test;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values). Cut to 2 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	private String Language = null;

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values). Cut to 2 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public void setLanguage(String value) {
		Language = Edi3Util.toId(value, 2);
	}

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values). Cut to 2 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public String getLanguage() {
		return Language;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Short title printed on the document and stored as the PDF subject, for example the buyer's reference.
	 * Blank text is stored as {@code null}. The value is cut to 64 characters.
	 */
	private String Subject = null;

	/**
	 * Short title printed on the document and stored as the PDF subject, for example the buyer's reference.
	 * Blank text is stored as {@code null}. The value is cut to 64 characters.
	 */
	public void setSubject(String value) {
		Subject = Edi3Util.toNull(value, 64);
	}

	/**
	 * Short title printed on the document and stored as the PDF subject, for example the buyer's reference.
	 * Blank text is stored as {@code null}. The value is cut to 64 characters.
	 */
	public String getSubject() {
		return Subject;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The customer in this exchange. Required on every message, including messages the supplier sends.
	 * This is the company that buys, not necessarily the company that is invoiced or that receives the goods.
	 * Use {@link #getCustomerBilling()}, {@link #getDestination()} and {@link #getOrigin()} when those differ.
	 */
	private Edi3Party Customer = null;

	/**
	 * The customer in this exchange. Required on every message, including messages the supplier sends.
	 * This is the company that buys, not necessarily the company that is invoiced or that receives the goods.
	 * Use {@link #getCustomerBilling()}, {@link #getDestination()} and {@link #getOrigin()} when those differ.
	 */
	public void setCustomer(Edi3Party value) {
		Customer = value;
	}

	/**
	 * The customer in this exchange. Required on every message, including messages the supplier sends.
	 * This is the company that buys, not necessarily the company that is invoiced or that receives the goods.
	 * Use {@link #getCustomerBilling()}, {@link #getDestination()} and {@link #getOrigin()} when those differ.
	 */
	public Edi3Party getCustomer() {
		if (Customer != null && Customer.isEmpty()) {
			return null;
		}
		return Customer;
	}

	/**
	 * The customer in this exchange. Required. Never {@code null}: the party is created when it is missing.
	 * Fill the returned {@link Edi3Party} when you are building the message.
	 * {@link #getCustomer()} is the call that only reads and returns {@code null} while the party is empty.
	 */
	public Edi3Party findCustomer() {
		if (Customer == null) {
			Customer = new Edi3Party();
		}
		return Customer;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Company that pays the invoice. Leave it empty when that company is {@link #getCustomer()}.
	 * Set it when the invoice address, the tax id or the bank account differs from the customer.
	 */
	private Edi3Party CustomerBilling = null;

	/**
	 * Company that pays the invoice. Leave it empty when that company is {@link #getCustomer()}.
	 * Set it when the invoice address, the tax id or the bank account differs from the customer.
	 */
	public void setCustomerBilling(Edi3Party value) {
		CustomerBilling = value;
	}

	/**
	 * Company that pays the invoice. Leave it empty when that company is {@link #getCustomer()}.
	 * Set it when the invoice address, the tax id or the bank account differs from the customer.
	 */
	public Edi3Party getCustomerBilling() {
		if (CustomerBilling != null && CustomerBilling.isEmpty()) {
			return null;
		}
		return CustomerBilling;
	}

	/**
	 * Company that pays the invoice. Never {@code null}: the party is created when it is missing.
	 * Leave the fields empty when {@link #getCustomer()} pays. A reader treats an empty party as "same as the customer".
	 */
	public Edi3Party findCustomerBilling() {
		if (CustomerBilling == null) {
			CustomerBilling = new Edi3Party();
		}
		return CustomerBilling;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The supplier in this exchange. Required on every message, including messages the customer sends.
	 * This is the company that sells, not necessarily the company that issues the invoice or ships the goods.
	 */
	private Edi3Party Supplier = null;

	/**
	 * The supplier in this exchange. Required on every message, including messages the customer sends.
	 * This is the company that sells, not necessarily the company that issues the invoice or ships the goods.
	 */
	public void setSupplier(Edi3Party value) {
		Supplier = value;
	}

	/**
	 * The supplier in this exchange. Required on every message, including messages the customer sends.
	 * This is the company that sells, not necessarily the company that issues the invoice or ships the goods.
	 */
	public Edi3Party getSupplier() {
		if (Supplier != null && Supplier.isEmpty()) {
			return null;
		}
		return Supplier;
	}

	/**
	 * The supplier in this exchange. Required. Never {@code null}: the party is created when it is missing.
	 * Fill the returned {@link Edi3Party} when you are building the message.
	 */
	public Edi3Party findSupplier() {
		if (Supplier == null) {
			Supplier = new Edi3Party();
		}
		return Supplier;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Company that issues the invoice. Leave it empty when that company is {@link #getSupplier()}.
	 * Set it when a different legal entity invoices, for example a billing subsidiary.
	 */
	private Edi3Party SupplierBilling = null;

	/**
	 * Company that issues the invoice. Leave it empty when that company is {@link #getSupplier()}.
	 * Set it when a different legal entity invoices, for example a billing subsidiary.
	 */
	public void setSupplierBilling(Edi3Party value) {
		SupplierBilling = value;
	}

	/**
	 * Company that issues the invoice. Leave it empty when that company is {@link #getSupplier()}.
	 * Set it when a different legal entity invoices, for example a billing subsidiary.
	 */
	public Edi3Party getSupplierBilling() {
		if (SupplierBilling != null && SupplierBilling.isEmpty()) {
			return null;
		}
		return SupplierBilling;
	}

	/**
	 * Company that issues the invoice. Never {@code null}: the party is created when it is missing.
	 * Leave the fields empty when {@link #getSupplier()} invoices.
	 */
	public Edi3Party findSupplierBilling() {
		if (SupplierBilling == null) {
			SupplierBilling = new Edi3Party();
		}
		return SupplierBilling;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Place the goods leave from. Leave it empty when they leave from {@link #getSupplier()}.
	 * Set it for a warehouse, a plant or a forwarder that is not the supplier's own address.
	 */
	private Edi3Party Origin = null;

	/**
	 * Place the goods leave from. Leave it empty when they leave from {@link #getSupplier()}.
	 * Set it for a warehouse, a plant or a forwarder that is not the supplier's own address.
	 */
	public void setOrigin(Edi3Party value) {
		Origin = value;
	}

	/**
	 * Place the goods leave from. Leave it empty when they leave from {@link #getSupplier()}.
	 * Set it for a warehouse, a plant or a forwarder that is not the supplier's own address.
	 */
	public Edi3Party getOrigin() {
		if (Origin != null && Origin.isEmpty()) {
			return null;
		}
		return Origin;
	}

	/**
	 * Place the goods leave from. Never {@code null}: the party is created when it is missing.
	 * Leave the fields empty when the goods leave from {@link #getSupplier()}.
	 */
	public Edi3Party findOrigin() {
		if (Origin == null) {
			Origin = new Edi3Party();
		}
		return Origin;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Place the goods are delivered to. Leave it empty when that place is {@link #getCustomer()}.
	 * Set it for a ship-to address, a construction site or a third-party warehouse.
	 */
	private Edi3Party Destination = null;

	/**
	 * Place the goods are delivered to. Leave it empty when that place is {@link #getCustomer()}.
	 * Set it for a ship-to address, a construction site or a third-party warehouse.
	 */
	public void setDestination(Edi3Party value) {
		Destination = value;
	}

	/**
	 * Place the goods are delivered to. Leave it empty when that place is {@link #getCustomer()}.
	 * Set it for a ship-to address, a construction site or a third-party warehouse.
	 */
	public Edi3Party getDestination() {
		if (Destination != null && Destination.isEmpty()) {
			return null;
		}
		return Destination;
	}

	/**
	 * Place the goods are delivered to. Never {@code null}: the party is created when it is missing.
	 * Leave the fields empty when the goods go to {@link #getCustomer()}.
	 */
	public Edi3Party findDestination() {
		if (Destination == null) {
			Destination = new Edi3Party();
		}
		return Destination;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Carrier that moves the goods, when that company is neither the supplier nor the customer.
	 * Leave it empty when the supplier delivers directly. Dispatch and transport-status messages usually fill it.
	 */
	private Edi3Party Forwarder = null;

	/**
	 * Carrier that moves the goods, when that company is neither the supplier nor the customer.
	 * Leave it empty when the supplier delivers directly. Dispatch and transport-status messages usually fill it.
	 */
	public void setForwarder(Edi3Party value) {
		Forwarder = value;
	}

	/**
	 * Carrier that moves the goods, when that company is neither the supplier nor the customer.
	 * Leave it empty when the supplier delivers directly. Dispatch and transport-status messages usually fill it.
	 */
	public Edi3Party getForwarder() {
		if (Forwarder != null && Forwarder.isEmpty()) {
			return null;
		}
		return Forwarder;
	}

	/**
	 * Carrier that moves the goods. Never {@code null}: the party is created when it is missing.
	 * Leave the fields empty when no forwarder is involved.
	 */
	public Edi3Party findForwarder() {
		if (Forwarder == null) {
			Forwarder = new Edi3Party();
		}
		return Forwarder;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Line items of the document, in the order they should be read.
	 * Returns {@code null} when the message has no items. An empty list is treated the same way, so JSON omits it.
	 * Use {@link #findItems()} when you want to append an {@link Edi3Item}.
	 */
	private List<Edi3Item> Items = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Line items of the document, in the order they should be read.
	 * Returns {@code null} when the message has no items. An empty list is treated the same way, so JSON omits it.
	 * Use {@link #findItems()} when you want to append an {@link Edi3Item}.
	 */
	public List<Edi3Item> getItems() {
		if (Items != null && Items.isEmpty()) {
			return null;
		}
		return Items;
	}

	/**
	 * Line items of the document. Never {@code null}: the list is created when it is missing.
	 * Append {@link Edi3Item} instances here. Each item needs its own {@link Edi3Item#setItemId item id}.
	 */
	public List<Edi3Item> findItems() {
		if (Items == null) {
			Items = new ArrayList<>();
		}
		return Items;
	}

	/**
	 * Find the line item of the given identification in the Edi-Bot-3-message.
	 *
	 * @param itemid The identification of the line item.
	 */
	public Edi3Item findItem(String itemid) {
		itemid = Edi3Util.toId(itemid, 32);
		if (itemid == null || Items == null) {
			return null;
		}
		int i = -1;
		while (++i < Items.size()) {
			if (itemid.equals(Items.get(i).getItemId())) {
				return Items.get(i);
			}
		}
		return null;
	}

	/**
	 * Reference that every line item shares to one earlier document of the given type.
	 * Use it when a confirmation or an invoice answers a single order and you need that order's message id.
	 * Returns {@code null} when no item points at {@code type}, or when the items point at different message ids.
	 * When the message id matches but the line ids differ, the returned parent has no item id.
	 * {@code type} is one of the {@code TYPE…} constants.
	 */
	public Edi3Parent findParent(String type) {
		Edi3Parent result = null;
		int i = -1;
		while (++i < findItems().size()) {
			Edi3Parent parent = findItems().get(i).findParent(type);
			if (parent != null && parent.getMessageId() != null) {
				if (result == null) {
					result = parent.clone();
				} else if (!result.getMessageId().equals(parent.getMessageId())) {
					result = new Edi3Parent(); // Multiple posibilities
				} else if (result.getItemId() != null && !result.getItemId().equals(parent.getItemId())) {
					result.setItemId(null); // No unique item-key
				}
			}
		}
		if (result == null || result.getMessageId() == null) {
			return null;
		}
		return result;
	}

	/**
	 * Latest arrival among the line items: the date by which the whole delivery has reached the destination.
	 * Returns {@code null} when no item has {@link Edi3Item#getArrival()}.
	 * This does not read {@link Edi3Item#getArrivalEarliest()}.
	 */
	public Calendar getArrival() {
		Calendar result = null;
		int i = -1;
		while (++i < findItems().size()) {
			if (findItems().get(i).getArrival() != null && (result == null || result.before(findItems().get(i).getArrival()))) {
				result = findItems().get(i).getArrival();
			}
		}
		return result;
	}

	/**
	 * Earliest of the items' earliest-arrival dates. Use it as the start of the window in which goods may arrive.
	 * Returns {@code null} when no item has {@link Edi3Item#getArrivalEarliest()}.
	 */
	public Calendar getArrivalEarliest() {
		Calendar result = null;
		int i = -1;
		while (++i < findItems().size()) {
			if (findItems().get(i).getArrivalEarliest() != null && (result == null || result.after(findItems().get(i).getArrivalEarliest()))) {
				result = findItems().get(i).getArrivalEarliest();
			}
		}
		return result;
	}

	/**
	 * Latest dispatch among the line items: the date by which the whole shipment has left the origin.
	 * Returns {@code null} when no item has {@link Edi3Item#getDispatch()}.
	 */
	public Calendar getDispatch() {
		Calendar result = null;
		int i = -1;
		while (++i < findItems().size()) {
			if (findItems().get(i).getDispatch() != null && (result == null || result.before(findItems().get(i).getDispatch()))) {
				result = findItems().get(i).getDispatch();
			}
		}
		return result;
	}

	/**
	 * Earliest of the items' earliest-dispatch dates. Use it as the start of the window in which goods may leave.
	 * Returns {@code null} when no item has {@link Edi3Item#getDispatchEarliest()}.
	 */
	public Calendar getDispatchEarliest() {
		Calendar result = null;
		int i = -1;
		while (++i < findItems().size()) {
			if (findItems().get(i).getDispatchEarliest() != null && (result == null || result.after(findItems().get(i).getDispatchEarliest()))) {
				result = findItems().get(i).getDispatchEarliest();
			}
		}
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The currency that is used for the whole message. Values are restricted to the values defined in ISO 4217:2008:
	 * CHF: Swiss Franks, EUR: € European Euros, GBP: £ Great Britain Pounds, USD: $ United States Dollars, ... (see ISO
	 * 4217:2008 for all possible values). Cut to 3 characters. Only digits, characters ({@code A}-{@code Z}) and
	 * {@code -} are allowed.
	 */
	private String Currency = null;

	/**
	 * The currency that is used for the whole message. Values are restricted to the values defined in ISO 4217:2008:
	 * CHF: Swiss Franks, EUR: € European Euros, GBP: £ Great Britain Pounds, USD: $ United States Dollars, ... (see ISO
	 * 4217:2008 for all possible values). Cut to 3 characters. Only digits, characters ({@code A}-{@code Z}) and
	 * {@code -} are allowed.
	 */
	public void setCurrency(String value) {
		Currency = Edi3Util.toId(value, 3);
	}

	/**
	 * The currency that is used for the whole message. Values are restricted to the values defined in ISO 4217:2008:
	 * CHF: Swiss Franks, EUR: € European Euros, GBP: £ Great Britain Pounds, USD: $ United States Dollars, ... (see ISO
	 * 4217:2008 for all possible values). Cut to 3 characters. Only digits, characters ({@code A}-{@code Z}) and
	 * {@code -} are allowed.
	 */
	public String getCurrency() {
		return Currency;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The value in {@link #getCurrency()} of the whole document without taxes.
	 */
	private double NetAmount = 0;

	/**
	 * The value in {@link #getCurrency()}  of the whole document without taxes.
	 */
	public void setNetAmount(double value) {
		NetAmount = Edi3Util.round(value, 6);
	}

	/**
	 * The value in {@link #getCurrency()}  of the whole document without taxes.
	 */
	public double getNetAmount() {
		return NetAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The value in {@link #getCurrency()}  of all the taxes of the whole document.
	 */
	private double TaxAmount = 0;

	/**
	 * The value in {@link #getCurrency()}  of all the taxes of the whole document.
	 */
	public void setTaxAmount(double value) {
		TaxAmount = Edi3Util.round(value, 6);
	}

	/**
	 * The value in {@link #getCurrency()}  of all the taxes of the whole document.
	 */
	public double getTaxAmount() {
		return TaxAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The value in {@link #getCurrency()}  of the whole document including taxes.
	 */
	private double GrossAmount = 0;

	/**
	 * The value in {@link #getCurrency()}  of the whole document including taxes.
	 */
	public void setGrossAmount(double value) {
		GrossAmount = Edi3Util.round(value, 6);
	}

	/**
	 * The value in {@link #getCurrency()}  of the whole document including taxes.
	 */
	public double getGrossAmount() {
		return GrossAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Tax rates used by the line items and by monetary extras.
	 * Unlike {@link #getItems()}, this creates the list when it is missing, so the result is never {@code null}.
	 * A line refers to an entry by {@link Edi3Tax#getTaxId()}. {@link com.edi_bot.edi3.util.Edi3Util#calc} fills the amounts.
	 */
	private List<Edi3Tax> Taxes = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Tax rates used by the line items and by monetary extras.
	 * Unlike {@link #getItems()}, this creates the list when it is missing, so the result is never {@code null}.
	 * A line refers to an entry by {@link Edi3Tax#getTaxId()}. {@link com.edi_bot.edi3.util.Edi3Util#calc} fills the amounts.
	 */
	public List<Edi3Tax> getTaxes() {
		if (Taxes == null) {
			Taxes = new ArrayList<>();
		}
		return Taxes;
	}

	/**
	 * Tax rates used by the line items and by monetary extras.
	 * Unlike {@link #getItems()}, this creates the list when it is missing, so the result is never {@code null}.
	 * A line refers to an entry by {@link Edi3Tax#getTaxId()}. {@link com.edi_bot.edi3.util.Edi3Util#calc} fills the amounts.
	 */
	public List<Edi3Tax> findTaxes() {
		if (Taxes == null) {
			Taxes = new ArrayList<>();
		}
		return Taxes;
	}

	/**
	 * Looks up one tax that is already on the message.
	 * Pass a tax id to find that rate, or pass a {@code null} id and a percentage to find the rate with that percent.
	 * Returns {@code null} when nothing matches, and when both the id is empty and the percent is 0.
	 * The lookup does not create a tax. Use {@link #setTax} for that.
	 */
	public Edi3Tax findTax(String taxid, double percent) {
		taxid = Edi3Util.toId(taxid, 32);
		percent = Edi3Util.round(percent, 3);
		if ((taxid == null && percent == 0) || Taxes == null) {
			return null;
		}
		int i = -1;
		while (++i < Taxes.size()) {
			if (taxid != null) {
				if (taxid.equalsIgnoreCase(Taxes.get(i).getTaxId())) {
					return Taxes.get(i);
				}
			} else {
				if (percent == Edi3Util.round(Taxes.get(i).getPercent(), 3)) {
					return Taxes.get(i);
				}
			}
		}
		return null;
	}

	/**
	 * Adds the tax rate lines will refer to, or updates it when that id or that percentage is already present.
	 * Call this once per rate before you set {@link Edi3Item#setTaxId} on the lines.
	 * A missing id is filled with {@code TAX} plus the percent, so a 19 percent rate becomes {@code X19}.
	 * Returns {@code null} when the id is empty and the percent is 0.
	 *
	 * @param taxid   The identification of the tax. {@code null} means "match on the percentage".
	 * @param percent The percentage added to the net amount. 19 means 19 percent, not 0.19.
	 * @param taxtext Optional wording printed next to the rate, for example "VAT". Kept when a text is already set.
	 */
	public Edi3Tax setTax(String taxid, double percent, String... taxtext) {
		taxid = Edi3Util.toId(taxid, 32);
		percent = Edi3Util.round(percent, 3);
		if (taxid == null && percent == 0) {
			return null;
		}
		Edi3Tax tax = null;
		if (taxid != null) {
			tax = findTax(taxid, 0);
		} else {
			tax = findTax(null, percent);
		}
		if (tax == null) {
			tax = new Edi3Tax();
			findTaxes().add(tax);
		}
		if (percent != 0 && percent != tax.getPercent()) {
			tax.setPercent(percent);
		}
		if (tax.getTaxText() == null && taxtext != null && taxtext.length > 0 && taxtext[0] != null) {
			tax.setTaxText(taxtext[0]);
		}
		if (tax.getTaxId() == null) {
			tax.setTaxId("TAX" + ((int) tax.getPercent()));
		}
		return tax;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Code for the payment terms, chosen by the two companies, for example a term id from the supplier's ERP.
	 * The readable conditions belong in {@link #getPaymentText()}. The date the money is due is {@link #getPaymentDue()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	private String PaymentId = null;

	/**
	 * Code for the payment terms, chosen by the two companies, for example a term id from the supplier's ERP.
	 * The readable conditions belong in {@link #getPaymentText()}. The date the money is due is {@link #getPaymentDue()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	public void setPaymentId(String value) {
		PaymentId = Edi3Util.toNull(value, 32);
	}

	/**
	 * Code for the payment terms, chosen by the two companies, for example a term id from the supplier's ERP.
	 * The readable conditions belong in {@link #getPaymentText()}. The date the money is due is {@link #getPaymentDue()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	public String getPaymentId() {
		return PaymentId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Wording of the payment terms as it should appear on the document: discounts, deadlines, the means of payment.
	 * Use this when a code in {@link #getPaymentId()} is not enough for the reader.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	private String PaymentText = null;

	/**
	 * Wording of the payment terms as it should appear on the document: discounts, deadlines, the means of payment.
	 * Use this when a code in {@link #getPaymentId()} is not enough for the reader.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	public void setPaymentText(String value) {
		PaymentText = Edi3Util.toNull(value, 0);
	}

	/**
	 * Wording of the payment terms as it should appear on the document: discounts, deadlines, the means of payment.
	 * Use this when a code in {@link #getPaymentId()} is not enough for the reader.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	public String getPaymentText() {
		return PaymentText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Date by which the invoiced amount should be paid. Leave it empty when {@link #getPaymentText()} already says when.
	 * The time of day is set to 23:59:59, because a due date without a time means the end of that day.
	 */
	private Calendar PaymentDue = null;

	/**
	 * Date by which the invoiced amount should be paid. Leave it empty when {@link #getPaymentText()} already says when.
	 * The time of day is set to 23:59:59, because a due date without a time means the end of that day.
	 */
	public void setPaymentDue(Calendar value) {
		if (value != null) {
			value.set(Calendar.HOUR_OF_DAY, 23);
			value.set(Calendar.MINUTE, 59);
			value.set(Calendar.SECOND, 59);
			value.set(Calendar.MILLISECOND, 0);
		}
		PaymentDue = value;
	}

	/**
	 * Date by which the invoiced amount should be paid. Leave it empty when {@link #getPaymentText()} already says when.
	 * The time of day is set to 23:59:59, because a due date without a time means the end of that day.
	 */
	public Calendar getPaymentDue() {
		return PaymentDue;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Code for the transport or the freight terms, for example an Incoterm the two companies have agreed on.
	 * The place and the free-text description belong in {@link #getTransportText()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	private String TransportId = null;

	/**
	 * Code for the transport or the freight terms, for example an Incoterm the two companies have agreed on.
	 * The place and the free-text description belong in {@link #getTransportText()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	public void setTransportId(String value) {
		TransportId = Edi3Util.toNull(value, 32);
	}

	/**
	 * Code for the transport or the freight terms, for example an Incoterm the two companies have agreed on.
	 * The place and the free-text description belong in {@link #getTransportText()}.
	 * Cut to 32 characters. Blank text is stored as {@code null}.
	 */
	public String getTransportId() {
		return TransportId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Where the freight terms apply, and any wording the carrier or the recipient needs.
	 * Typical contents are the Incoterm place ("FCA Stuttgart") or delivery instructions.
	 * Blank text is stored as {@code null}.
	 */
	private String TransportText = null;

	/**
	 * Where the freight terms apply, and any wording the carrier or the recipient needs.
	 * Typical contents are the Incoterm place ("FCA Stuttgart") or delivery instructions.
	 * Blank text is stored as {@code null}.
	 */
	public void setTransportText(String value) {
		TransportText = Edi3Util.toNull(value, 0);
	}

	/**
	 * Where the freight terms apply, and any wording the carrier or the recipient needs.
	 * Typical contents are the Incoterm place ("FCA Stuttgart") or delivery instructions.
	 * Blank text is stored as {@code null}.
	 */
	public String getTransportText() {
		return TransportText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Extra fields that belong to the whole message rather than to one line: a remark, a link, a header surcharge.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 * Monetary extras on the message are included in {@link com.edi_bot.edi3.util.Edi3Util#calc}.
	 */
	private Edi3Extras Extras = null;

	/**
	 * Extra fields that belong to the whole message rather than to one line: a remark, a link, a header surcharge.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 * Monetary extras on the message are included in {@link com.edi_bot.edi3.util.Edi3Util#calc}.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * Extra fields that belong to the whole message rather than to one line: a remark, a link, a header surcharge.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 * Monetary extras on the message are included in {@link com.edi_bot.edi3.util.Edi3Util#calc}.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * Extra fields of the whole message. Never {@code null}: the container is created when it is missing.
	 * Add a remark, a link or a header amount through the {@code set…} and {@code add…} methods of {@link Edi3Extras}.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks the message before it is sent.
	 * Returns {@code null} when the type, the message id, the customer, the supplier, the lines and the taxes are valid.
	 * Otherwise the map key is a field path such as {@code Items_0_ItemId} or {@code Customer_PartyId},
	 * and the value is a translation key such as <code>${ErrorMissing}</code> or <code>${ErrorNotFound}</code>.
	 * Pass the key to {@link com.edi_bot.edi3.util.Edi3Util#translate} for a sentence in the reader's language.
	 */
	public Map<String, Object> check() {
		Map<String, Object> errors = new HashMap<>();
		int i;
		if (Type == null) {
			errors.put("Type", "${ErrorMissing}");
		}
		if (MessageId == null) {
			errors.put("MessageId", "${ErrorMissing}");
		}
		errors.putAll(findCustomer().check(this, "Customer_"));
		if (CustomerBilling != null && !CustomerBilling.isEmpty()) {
			errors.putAll(CustomerBilling.check(this, "CustomerBilling_"));
		}
		errors.putAll(findSupplier().check(this, "Supplier_"));
		if (SupplierBilling != null && !SupplierBilling.isEmpty()) {
			errors.putAll(SupplierBilling.check(this, "SupplierBilling_"));
		}
		if (Origin != null && !Origin.isEmpty()) {
			errors.putAll(Origin.check(this, "Origin_"));
		}
		if (Destination != null && !Destination.isEmpty()) {
			errors.putAll(Destination.check(this, "Destination_"));
		}
		if (Forwarder != null && !Forwarder.isEmpty()) {
			errors.putAll(Forwarder.check(this, "Forwarder_"));
		}
		i = -1;
		while (++i < findItems().size()) {
			errors.putAll(findItems().get(i).check(this, "Items_" + i + "_"));
		}
		i = -1;
		while (++i < findTaxes().size()) {
			errors.putAll(findTaxes().get(i).check(this, "Taxes_" + i + "_"));
		}
		if (Extras != null) {
			errors.putAll(Extras.check(this, true, "Extras_"));
		}
		return errors.isEmpty() ? null : errors;
	}

	/**
	 * {@code true} when the message still has nothing a recipient could book: no type, no ids, no parties, no lines, no amounts.
	 * The fixed format URL and {@link #isTest()} do not count, so a freshly constructed message is empty.
	 * Callers use this to drop a placeholder instead of sending it.
	 */
	public boolean isEmpty() {
		return Currency == null && ((Customer == null || Customer.isEmpty()) && (CustomerBilling == null || CustomerBilling.isEmpty()) && (Destination == null || Destination.isEmpty()) && (Extras == null || Extras.isEmpty()) && (Forwarder == null || Forwarder.isEmpty()) && GrossAmount == 0 && (Items == null || Items.isEmpty()) && Language == null && MessageId == null && NetAmount == 0 && (Origin == null || Origin.isEmpty()) && PaymentDue == null && PaymentId == null && PaymentText == null && Sent == null && Subject == null && (Supplier == null || Supplier.isEmpty()) && (SupplierBilling == null || SupplierBilling.isEmpty()) && TaxAmount == 0 && (Taxes == null || Taxes.isEmpty()) && TransportId == null && TransportText == null && Type == null);
	}

	/**
	 * Makes the message safe to write. Empty parties, empty lines and empty taxes are removed.
	 * Lines without an item id, or with an id that is already used, receive the next free integer id.
	 *
	 * @param export When {@code true}, extras whose id starts with {@link Edi3Extra#PREFIXINTERNAL} are removed.
	 *               Pass {@code true} on the copy you send. Pass {@code false} when you still need those private extras.
	 */
	public void normalize(boolean export) {
		if (Customer != null) {
			Customer.normalize(export);
			if (Customer.isEmpty()) {
				Customer = null;
			}
		}
		if (CustomerBilling != null) {
			CustomerBilling.normalize(export);
			if (CustomerBilling.isEmpty()) {
				CustomerBilling = null;
			}
		}
		if (Supplier != null) {
			Supplier.normalize(export);
			if (Supplier.isEmpty()) {
				Supplier = null;
			}
		}
		if (SupplierBilling != null) {
			SupplierBilling.normalize(export);
			if (SupplierBilling.isEmpty()) {
				SupplierBilling = null;
			}
		}
		if (Origin != null) {
			Origin.normalize(export);
			if (Origin.isEmpty()) {
				Origin = null;
			}
		}
		if (Destination != null) {
			Destination.normalize(export);
			if (Destination.isEmpty()) {
				Destination = null;
			}
		}
		if (Forwarder != null) {
			Forwarder.normalize(export);
			if (Forwarder.isEmpty()) {
				Forwarder = null;
			}
		}
		if (Items != null) {
			int maxitemid = 0;
			Set<String> itemids = new HashSet<>();
			int i = Items.size();
			while (--i >= 0) {
				if (Items.get(i) == null) {
					Items.remove(i);
				} else {
					Items.get(i).normalize(export);
					if (Items.get(i).isEmpty()) {
						Items.remove(i);
					} else {
						if (Items.get(i).getItemId() != null) {
							if (itemids.contains(Items.get(i).getItemId())) {
								Items.get(i).setItemId(null);
							} else {
								itemids.add(Items.get(i).getItemId());
								int itemid = Edi3Util.toInt(Items.get(i).getItemId());
								if (maxitemid < itemid) {
									maxitemid = itemid;
								}
							}
						}
					}
				}
			}
			i = -1;
			while (++i < Items.size()) {
				if (Items.get(i).getItemId() == null) {
					maxitemid++;
					Items.get(i).setItemId("" + maxitemid);
				}
			}
			if (Items.isEmpty()) {
				Items = null;
			}
		}
		if (Taxes != null) {
			int i = Taxes.size();
			while (--i >= 0) {
				if (Taxes.get(i) == null) {
					Taxes.remove(i);
				} else {
					Taxes.get(i).normalize(export);
					if (Taxes.get(i).isEmpty()) {
						Taxes.remove(i);
					}
				}
			}
			if (Taxes.isEmpty()) {
				Taxes = null;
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
	 * Deep copy of the message, including parties, lines, taxes and extras.
	 * Changing the copy does not change this message. Dates are copied as well.
	 */
	@Override
	public Edi3 clone() {
		Edi3 result = new Edi3();
		result.setCurrency(getCurrency());
		result.setCustomer(getCustomer() == null ? null : getCustomer().clone());
		result.setCustomerBilling(getCustomerBilling() == null ? null : getCustomerBilling().clone());
		result.setDestination(getDestination() == null ? null : getDestination().clone());
		result.setExtras(findExtras().clone());
		result.setFormat(getFormat());
		result.setForwarder(getForwarder() == null ? null : getForwarder().clone());
		result.setGrossAmount(getGrossAmount());
		if (getItems() != null) {
			int i = -1;
			while (++i < getItems().size()) {
				if (getItems().get(i) != null) {
					result.getItems().add(getItems().get(i).clone());
				}
			}
		}
		result.setLanguage(getLanguage());
		result.setMessageId(getMessageId());
		result.setNetAmount(getNetAmount());
		result.setOrigin(getOrigin() == null ? null : getOrigin().clone());
		result.setPaymentDue(getPaymentDue() == null ? null : (Calendar) getPaymentDue().clone());
		result.setPaymentId(getPaymentId());
		result.setPaymentText(getPaymentText());
		result.setSent(getSent() == null ? null : (Calendar) getSent().clone());
		result.setSubject(getSubject());
		result.setSupplier(getSupplier() == null ? null : getSupplier().clone());
		result.setSupplierBilling(getSupplierBilling() == null ? null : getSupplierBilling().clone());
		result.setTaxAmount(getTaxAmount());
		if (getTaxes() != null) {
			int i = -1;
			while (++i < getTaxes().size()) {
				if (getTaxes().get(i) != null) {
					result.getTaxes().add(getTaxes().get(i).clone());
				}
			}
		}
		result.setTest(isTest());
		result.setTransportId(getTransportId());
		result.setTransportText(getTransportText());
		result.setType(getType());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs and lists: the message type as a <code>${Edi3TypeOption…}</code> placeholder, then the message id.
	 * Pass the result through {@link com.edi_bot.edi3.util.Edi3Util#translate} when you need the words instead of the placeholder.
	 */
	@Override
	public String toString() {
		return (getType() == null ? "" : "${" + Edi3Util.OPTIONTYPE + getType() + "} ") + (getMessageId() == null ? "-" : getMessageId());
	}
}
