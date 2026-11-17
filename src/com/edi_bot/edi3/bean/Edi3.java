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
 * An EDI-BOT message (version 3).
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3 {
	/**
	 * The data-format, fix for this format. Required.
	 */
	protected String Format = FORMAT;

	/**
	 * The data-format, fix for this format. Required.
	 */
	public void setFormat(String value) {
		Format = Edi3Util.toNull(value, 32);
	}

	/**
	 * The data-format, fix for this format. Required.
	 */
	public String getFormat() {
		return Format;
	}

	/**
	 * The only data-format allowed for this data-format.
	 */
	public static final String FORMAT = "https://edi-bot.com/edi3";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The type of the document. Required. Restricted to the message types listed below.
	 */
	private String Type = null;

	/**
	 * The type of the document. Required. Restricted to the message types listed below.
	 */
	public void setType(String value) {
		Type = Edi3Util.toId(value, 32);
	}

	/**
	 * The type of the document. Required. Restricted to the message types listed below.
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
	 * The time and date when the document was sent. Required.
	 */
	private Calendar Sent = null;

	/**
	 * The time and date when the document was sent. Required.
	 */
	public void setSent(Calendar value) {
		Sent = value;
	}

	/**
	 * The time and date when the document was sent. Required.
	 */
	public Calendar getSent() {
		return Sent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If the message is for testing only, the value of this field should be "true".
	 */
	private boolean Test = false;

	/**
	 * If the message is for testing only, the value of this field should be "true".
	 */
	public void setTest(boolean value) {
		Test = value;
	}

	/**
	 * If the message is for testing only, the value of this field should be "true".
	 */
	public boolean isTest() {
		return Test;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values).
	 */
	private String Language = null;

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values).
	 */
	public void setLanguage(String value) {
		Language = Edi3Util.toId(value, 2);
	}

	/**
	 * The uppercase 2-digit code of the language that is used all over the message. Values are restricted to the values
	 * defined in ISO 639-1:2002: DE: German, EN: English, ES: Spanish, FR: French, ... (see ISO 639-1:2002 for all
	 * possible values).
	 */
	public String getLanguage() {
		return Language;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The subject of the message.
	 */
	private String Subject = null;

	/**
	 * The subject of the message.
	 */
	public void setSubject(String value) {
		Subject = Edi3Util.toNull(value, 64);
	}

	/**
	 * The subject of the message.
	 */
	public String getSubject() {
		return Subject;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The party of the customer. Required.
	 */
	private Edi3Party Customer = null;

	/**
	 * The party of the customer. Required.
	 */
	public void setCustomer(Edi3Party value) {
		Customer = value;
	}

	/**
	 * The party of the customer. Required.
	 */
	public Edi3Party getCustomer() {
		if (Customer != null && Customer.isEmpty()) {
			return null;
		}
		return Customer;
	}

	/**
	 * The party of the customer. Required. Never null.
	 */
	public Edi3Party findCustomer() {
		if (Customer == null) {
			Customer = new Edi3Party();
		}
		return Customer;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The party that will be billed. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	private Edi3Party CustomerBilling = null;

	/**
	 * The party that will be billed. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	public void setCustomerBilling(Edi3Party value) {
		CustomerBilling = value;
	}

	/**
	 * The party that will be billed. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	public Edi3Party getCustomerBilling() {
		if (CustomerBilling != null && CustomerBilling.isEmpty()) {
			return null;
		}
		return CustomerBilling;
	}

	/**
	 * The party that will be billed. If empty, the {@link #getCustomer()} is assumed to have this role. Never null.
	 */
	public Edi3Party findCustomerBilling() {
		if (CustomerBilling == null) {
			CustomerBilling = new Edi3Party();
		}
		return CustomerBilling;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The party of the supplier. Required.
	 */
	private Edi3Party Supplier = null;

	/**
	 * The party of the supplier. Required.
	 */
	public void setSupplier(Edi3Party value) {
		Supplier = value;
	}

	/**
	 * The party of the supplier. Required.
	 */
	public Edi3Party getSupplier() {
		if (Supplier != null && Supplier.isEmpty()) {
			return null;
		}
		return Supplier;
	}

	/**
	 * The party of the supplier. Required. Never null.
	 */
	public Edi3Party findSupplier() {
		if (Supplier == null) {
			Supplier = new Edi3Party();
		}
		return Supplier;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The party that issues the invoice. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	private Edi3Party SupplierBilling = null;

	/**
	 * The party that issues the invoice. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	public void setSupplierBilling(Edi3Party value) {
		SupplierBilling = value;
	}

	/**
	 * The party that issues the invoice. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	public Edi3Party getSupplierBilling() {
		if (SupplierBilling != null && SupplierBilling.isEmpty()) {
			return null;
		}
		return SupplierBilling;
	}

	/**
	 * The party that issues the invoice. If empty, the {@link #getSupplier()} is assumed to have this role. Never null.
	 */
	public Edi3Party findSupplierBilling() {
		if (SupplierBilling == null) {
			SupplierBilling = new Edi3Party();
		}
		return SupplierBilling;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The starting point of the delivery. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	private Edi3Party Origin = null;

	/**
	 * The starting point of the delivery. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	public void setOrigin(Edi3Party value) {
		Origin = value;
	}

	/**
	 * The starting point of the delivery. If empty, the {@link #getSupplier()} is assumed to have this role.
	 */
	public Edi3Party getOrigin() {
		if (Origin != null && Origin.isEmpty()) {
			return null;
		}
		return Origin;
	}

	/**
	 * The starting point of the delivery. If empty, the {@link #getSupplier()} is assumed to have this role. Never
	 * null.
	 */
	public Edi3Party findOrigin() {
		if (Origin == null) {
			Origin = new Edi3Party();
		}
		return Origin;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The destination of the goods. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	private Edi3Party Destination = null;

	/**
	 * The destination of the goods. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	public void setDestination(Edi3Party value) {
		Destination = value;
	}

	/**
	 * The destination of the goods. If empty, the {@link #getCustomer()} is assumed to have this role.
	 */
	public Edi3Party getDestination() {
		if (Destination != null && Destination.isEmpty()) {
			return null;
		}
		return Destination;
	}

	/**
	 * The destination of the goods. If empty, the {@link #getCustomer()} is assumed to have this role. Never null.
	 */
	public Edi3Party findDestination() {
		if (Destination == null) {
			Destination = new Edi3Party();
		}
		return Destination;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The forwarder of the goods.
	 */
	private Edi3Party Forwarder = null;

	/**
	 * The forwarder of the goods.
	 */
	public void setForwarder(Edi3Party value) {
		Forwarder = value;
	}

	/**
	 * The forwarder of the goods.
	 */
	public Edi3Party getForwarder() {
		if (Forwarder != null && Forwarder.isEmpty()) {
			return null;
		}
		return Forwarder;
	}

	/**
	 * The forwarder of the goods. Never null.
	 */
	public Edi3Party findForwarder() {
		if (Forwarder == null) {
			Forwarder = new Edi3Party();
		}
		return Forwarder;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * This element contains the list of the line items.
	 */
	private List<Edi3Item> Items = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * This element contains the list of the line items.
	 */
	public List<Edi3Item> getItems() {
		if (Items != null && Items.isEmpty()) {
			return null;
		}
		return Items;
	}

	/**
	 * This element contains the list of the line items. Never null.
	 */
	public List<Edi3Item> findItems() {
		if (Items == null) {
			Items = new ArrayList<>();
		}
		return Items;
	}

	/**
	 * Returns a parent of the given type, that is the same for all the items in this message.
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
	 * Returns the latest arrival.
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
	 * Returns the earliest arrival.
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
	 * Returns the latest dispatch.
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
	 * Returns the earliest dispatch.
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
	 * 4217:2008 for all possible values).
	 */
	private String Currency = null;

	/**
	 * The currency that is used for the whole message. Values are restricted to the values defined in ISO 4217:2008:
	 * CHF: Swiss Franks, EUR: € European Euros, GBP: £ Great Britain Pounds, USD: $ United States Dollars, ... (see ISO
	 * 4217:2008 for all possible values).
	 */
	public void setCurrency(String value) {
		Currency = Edi3Util.toId(value, 3);
	}

	/**
	 * The currency that is used for the whole message. Values are restricted to the values defined in ISO 4217:2008:
	 * CHF: Swiss Franks, EUR: € European Euros, GBP: £ Great Britain Pounds, USD: $ United States Dollars, ... (see ISO
	 * 4217:2008 for all possible values).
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
	 * The list of taxes in this document.
	 */
	private List<Edi3Tax> Taxes = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of taxes in this document.
	 */
	public List<Edi3Tax> getTaxes() {
		if (Taxes == null) {
			Taxes = new ArrayList<>();
		}
		return Taxes;
	}

	/**
	 * The list of taxes in this document.
	 */
	public List<Edi3Tax> findTaxes() {
		if (Taxes == null) {
			Taxes = new ArrayList<>();
		}
		return Taxes;
	}

	/**
	 * Find a tax either by ID or by the percentage.
	 */
	public Edi3Tax findTax(String taxid, double percent) {
		taxid = Edi3Util.toNull(taxid, 32);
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
	 * Sets or generates the tax with the given criteria.
	 *
	 * @param taxid   The identification of the tax.
	 * @param percent The percentage of a value that has to be added for this tax.
	 * @param taxtext The (optional) description of this tax.
	 */
	public Edi3Tax setTax(String taxid, double percent, String... taxtext) {
		taxid = Edi3Util.toNull(taxid, 32);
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
			tax.setTaxId("X" + ((int) tax.getPercent()));
		}
		return tax;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The identification of the type of the payment terms.
	 */
	private String PaymentId = null;

	/**
	 * The identification of the type of the payment terms.
	 */
	public void setPaymentId(String value) {
		PaymentId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The identification of the type of the payment terms.
	 */
	public String getPaymentId() {
		return PaymentId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The description of the payment (including conditions and deadlines).
	 */
	private String PaymentText = null;

	/**
	 * The description of the payment (including conditions and deadlines).
	 */
	public void setPaymentText(String value) {
		PaymentText = Edi3Util.toNull(value, 0);
	}

	/**
	 * The description of the payment (including conditions and deadlines).
	 */
	public String getPaymentText() {
		return PaymentText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The due-date for the payment (empty=see the description of the payment).
	 */
	private Calendar PaymentDue = null;

	/**
	 * The due-date for the payment (empty=see the description of the payment).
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
	 * The due-date for the payment (empty=see the description of the payment).
	 */
	public Calendar getPaymentDue() {
		return PaymentDue;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The identification of the type of the transport or the freight terms.
	 */
	private String TransportId = null;

	/**
	 * The identification of the type of the transport or the freight terms.
	 */
	public void setTransportId(String value) {
		TransportId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The identification of the type of the transport or the freight terms.
	 */
	public String getTransportId() {
		return TransportId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The description of the transport or the location for the freight terms.
	 */
	private String TransportText = null;

	/**
	 * The description of the transport or the location for the freight terms.
	 */
	public void setTransportText(String value) {
		TransportText = Edi3Util.toNull(value, 0);
	}

	/**
	 * The description of the transport or the location for the freight terms.
	 */
	public String getTransportText() {
		return TransportText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The additional features of this object.
	 */
	private Edi3Extras Extras = null;

	/**
	 * The additional features of this object.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * The additional features of this object.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * The additional features of this object. Never null.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this Object and returns all fieldnames, with an error, if something is not valid.
	 */
	public Map<String, Object> check() {
		Map<String, Object> errors = new HashMap<>();
		int i;
		if (Type == null) {
			errors.put("Type", "${Edi3ErrorMissing}");
		}
		if (MessageId == null) {
			errors.put("MessageId", "${Edi3ErrorMissing}");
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
	 * If "true", this Object is empty.
	 */
	public boolean isEmpty() {
		return Currency == null && ((Customer == null || Customer.isEmpty()) && (CustomerBilling == null || CustomerBilling.isEmpty()) && (Destination == null || Destination.isEmpty()) && (Extras == null || Extras.isEmpty()) && (Forwarder == null || Forwarder.isEmpty()) && GrossAmount == 0 && (Items == null || Items.isEmpty()) && Language == null && MessageId == null && NetAmount == 0 && (Origin == null || Origin.isEmpty()) && PaymentDue == null && PaymentId == null && PaymentText == null && Sent == null && Subject == null && (Supplier == null || Supplier.isEmpty()) && (SupplierBilling == null || SupplierBilling.isEmpty()) && TaxAmount == 0 && (Taxes == null || Taxes.isEmpty()) && TransportId == null && TransportText == null && Type == null);
	}

	/**
	 * Normalizes this object.
	 *
	 * @param export If "true", all internal features are removed.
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
	 * Clones this.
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
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getType() == null ? "" : "${" + Edi3Util.OPTIONTYPE + getType() + "} ") + (getMessageId() == null ? "-" : getMessageId());
	}
}
