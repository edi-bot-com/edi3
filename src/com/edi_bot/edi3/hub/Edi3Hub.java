package com.edi_bot.edi3.hub;

import com.edi_bot.edi3.bean.Edi3;
import com.edi_bot.edi3.util.Edi3Util;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.List;

/**
 * The information about a party that can be retrieved from the 
 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Hub {
	/**
	 * Stable ID of this party in the exchange.
	 * This ID has to be used in {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} to uniquely identify customer 
	 * and supplier. The identification is assigned to the party by the 
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally resembles the URL of the 
	 * party's website in upper case and with {@code -} instead of {@code .} (So {@code www.edi-bot.com} would become 
	 * {@code EDI-BOT-COM}).
	 * Required. Cut to 32 characters. Only digits, upper case characters and {@code -} ar allowed.
	 */
	private String PartyId = null;

	/**
	 * Stable ID of this party in the exchange.
	 * This ID has to be used in {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} to uniquely identify customer 
	 * and supplier. The identification is assigned to the party by the 
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally resembles the URL of the 
	 * party's website in upper case and with {@code -} instead of {@code .} (So {@code www.edi-bot.com} would become 
	 * {@code EDI-BOT-COM}).
	 * Required. Cut to 32 characters. Only digits, upper case characters and {@code -} ar allowed.
	 */
	public void setPartyId(String value) {
		PartyId = Edi3Util.toId(value, 32);
	}

	/**
	 * Stable ID of this party in the exchange.
	 * This ID has to be used in {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} to uniquely identify customer 
	 * and supplier. The identification is assigned to the party by the 
	 * <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally resembles the URL of the 
	 * party's website in upper case and with {@code -} instead of {@code .} (So {@code www.edi-bot.com} would become 
	 * {@code EDI-BOT-COM}).
	 * Required. Cut to 32 characters. Only digits, upper case characters and {@code -} ar allowed.
	 */
	public String getPartyId() {
		return PartyId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Legal or trading name printed on the document.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	private String Name = null;

	/**
	 * Legal or trading name printed on the document.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	public void setName(String value) {
		Name = Edi3Util.toNull(value, 0);
	}

	/**
	 * Legal or trading name printed on the document.
	 * Blank text is stored as {@code null}. The text is not cut.
	 */
	public String getName() {
		return Name;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Street and house number, or a P.O. box. Printed with the postal code and the city.
	 * Blank text is stored as {@code null}.
	 */
	private String Street = null;

	/**
	 * Street and house number, or a P.O. box. Printed with the postal code and the city.
	 * Blank text is stored as {@code null}.
	 */
	public void setStreet(String value) {
		Street = Edi3Util.toNull(value, 0);
	}

	/**
	 * Street and house number, or a P.O. box. Printed with the postal code and the city.
	 * Blank text is stored as {@code null}.
	 */
	public String getStreet() {
		return Street;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Postal code, without the country prefix. Kept together with {@link #getCity()} and {@link #getCountry()}.
	 * Blank text is stored as {@code null}.
	 */
	private String PostalCode = null;

	/**
	 * Postal code, without the country prefix. Kept together with {@link #getCity()} and {@link #getCountry()}.
	 * Blank text is stored as {@code null}.
	 */
	public void setPostalCode(String value) {
		PostalCode = Edi3Util.toNull(value, 0);
	}

	/**
	 * Postal code, without the country prefix. Kept together with {@link #getCity()} and {@link #getCountry()}.
	 * Blank text is stored as {@code null}.
	 */
	public String getPostalCode() {
		return PostalCode;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * City or town. Used on the document and, together with the street, when an id is derived from the address.
	 * Blank text is stored as {@code null}.
	 */
	private String City = null;

	/**
	 * City or town. Used on the document and, together with the street, when an id is derived from the address.
	 * Blank text is stored as {@code null}.
	 */
	public void setCity(String value) {
		City = Edi3Util.toNull(value, 0);
	}

	/**
	 * City or town. Used on the document and, together with the street, when an id is derived from the address.
	 * Blank text is stored as {@code null}.
	 */
	public String getCity() {
		return City;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Region, state or canton, when the country needs it to tell two cities apart.
	 * Blank text is stored as {@code null}.
	 */
	private String Region = null;

	/**
	 * Region, state or canton, when the country needs it to tell two cities apart.
	 * Blank text is stored as {@code null}.
	 */
	public void setRegion(String value) {
		Region = Edi3Util.toNull(value, 0);
	}

	/**
	 * Region, state or canton, when the country needs it to tell two cities apart.
	 * Blank text is stored as {@code null}.
	 */
	public String getRegion() {
		return Region;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The uppercase 2-digit code of the country of the company. Values are restricted to the values defined in ISO
	 * 3166:2001: AT: Austria, CH: Swiss, DE: Germany, ES: Spain, FR: France, GB: Great Britain, US: USA, ... (see ISO
	 * 3166:2001 for all possible values).
	 */
	private String Country = null;

	/**
	 * The uppercase 2-digit code of the country of the company. Values are restricted to the values defined in ISO
	 * 3166:2001: AT: Austria, CH: Swiss, DE: Germany, ES: Spain, FR: France, GB: Great Britain, US: USA, ... (see ISO
	 * 3166:2001 for all possible values).
	 */
	public void setCountry(String value) {
		Country = value == null ? null : Edi3Util.toNull(value.toUpperCase(), 2);
	}

	/**
	 * The uppercase 2-digit code of the country of the company. Values are restricted to the values defined in ISO
	 * 3166:2001: AT: Austria, CH: Swiss, DE: Germany, ES: Spain, FR: France, GB: Great Britain, US: USA, ... (see ISO
	 * 3166:2001 for all possible values).
	 */
	public String getCountry() {
		return Country;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Geographic position as latitude, longitude and an optional altitude, separated by semicolons.
	 * Example: {@code 48.7758;9.1829}. The PDF can print this next to the address. Blank text is stored as {@code null}.
	 */
	private String Geo = null;

	/**
	 * Geographic position as latitude, longitude and an optional altitude, separated by semicolons.
	 * Example: {@code 48.7758;9.1829}. The PDF can print this next to the address. Blank text is stored as {@code null}.
	 */
	public void setGeo(String value) {
		Geo = Edi3Util.toNull(value, 0);
	}

	/**
	 * Geographic position as latitude, longitude and an optional altitude, separated by semicolons.
	 * Example: {@code 48.7758;9.1829}. The PDF can print this next to the address. Blank text is stored as {@code null}.
	 */
	public String getGeo() {
		return Geo;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Tax identifier of the company, such as a VAT number. Printed on invoices.
	 * Also used as a last resort when {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} cannot hash the address.
	 */
	private String TaxPayerId = null;

	/**
	 * Tax identifier of the company, such as a VAT number. Printed on invoices.
	 * Also used as a last resort when {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} cannot hash the address.
	 */
	public void setTaxPayerId(String value) {
		TaxPayerId = Edi3Util.toNull(value, 0);
	}

	/**
	 * Tax identifier of the company, such as a VAT number. Printed on invoices.
	 * Also used as a last resort when {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} cannot hash the address.
	 */
	public String getTaxPayerId() {
		return TaxPayerId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The E-mail of the company. Contact this e-mail if verbal communication is necessary. Several addresses are 
	 * separated by spaces. The value is stored in lower case.
	 */
	private String Email = null;

	/**
	 * The E-mail of the company. Contact this e-mail if verbal communication is necessary. Several addresses are 
	 * separated by spaces. The value is stored in lower case.
	 */
	public void setEmail(String value) {
		Email = value == null ? null : Edi3Util.toNull(value.toLowerCase(), 0);
	}

	/**
	 * The E-mail of the company. Contact this e-mail if verbal communication is necessary. Several addresses are 
	 * separated by spaces. The value is stored in lower case.
	 */
	public String getEmail() {
		return Email;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * A space separted list of all message types that can be sent to this partner (see {@code Edi3.TYPE...} for
	 * allowed types; {@code null} => no types allowed for the client at the moment).
	 */
	private String Types = null;

	/**
	 * A space separted list of all message types that can be sent to this partner (see {@code Edi3.TYPE...} for
	 * allowed types).
	 */
	public void setTypes(String value) {
		Types = Edi3Util.toNull(value, 0);
	}

	/**
	 * A space separted list of all message types that can be sent to this partner (see {@code Edi3.TYPE...} for
	 * allowed types).
	 */
	public String getTypes() {
		return Types;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The URL of the web service, where the EDI-BOT-3-message should be pushed to. If EDI-BOT-3-messages cannot be sent 
	 * via web services to this party at the moment this field is {@code null}.
	 */
	private String PushUrl = null;

	/**
	 * The URL of the web service, where the EDI-BOT-3-message should be pushed to. If EDI-BOT-3-messages cannot be sent 
	 * via web services to this party at the moment this field is {@code null}.
	 */
	public void setPushUrl(String value) {
		PushUrl = Edi3Util.toNull(value, 0);
	}

	/**
	 * The URL of the web service, where the EDI-BOT-3-message should be pushed to. If EDI-BOT-3-messages cannot be sent 
	 * via web services to this party at the moment this field is {@code null}.
	 */
	public String getPushUrl() {
		return PushUrl;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) username for the URL.
	 */
	private String PushUsername = null;

	/**
	 * The (optional) username for the URL.
	 */
	public void setPushUsername(String value) {
		PushUsername = Edi3Util.toNull(value, 0);
	}

	/**
	 * The (optional) username for the URL.
	 */
	public String getPushUsername() {
		return PushUsername;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The (optional) password for the URL.
	 */
	private String PushPassword = null;

	/**
	 * The (optional) password for the URL.
	 */
	public void setPushPassword(String value) {
		PushPassword = Edi3Util.toNull(value, 0);
	}

	/**
	 * The (optional) password for the URL.
	 */
	public String getPushPassword() {
		return PushPassword;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * A space-separated list of IP addresses, the party is using to receive and to send EDI-BOT-3 messages. This value
	 * can be used to adjust the firewall of the client.
	 */
	private String PushIps = null;

	/**
	 * A space-separated list of IP addresses, the party is using to receive and to send EDI-BOT-3 messages. This value
	 * can be used to adjust the firewall of the client.
	 */
	public void setPushIps(String value) {
		PushIps = Edi3Util.toNull(value, 0);
	}

	/**
	 * A space-separated list of IP addresses, the party is using to receive and to send EDI-BOT-3 messages. This value
	 * can be used to adjust the firewall of the client.
	 */
	public String getPushIps() {
		return PushIps;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The e-mail-address, where the EDI-BOT-3-messages should be sent too. Multiple e-mail-addresses can be separated by 
	 * a space. If EDI-BOT-3-messages cannot be sent via e-mail to this party at the moment this field is {@code null}.
	 */
	private String ReceiveEmail = null;

	/**
	 * The e-mail-address, where the EDI-BOT-3-messages should be sent too. Multiple e-mail-addresses can be separated by 
	 * a space. If EDI-BOT-3-messages cannot be sent via e-mail to this party at the moment this field is {@code null}.
	 */
	public void setReceiveEmail(String value) {
		ReceiveEmail = Edi3Util.toNull(value, 0);
	}

	/**
	 * The e-mail-address, where the EDI-BOT-3-messages should be sent too. Multiple e-mail-addresses can be separated by 
	 * a space. If EDI-BOT-3-messages cannot be sent via e-mail to this party at the moment this field is {@code null}.
	 */
	public String getReceiveEmail() {
		return ReceiveEmail;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The currently valid, public certificate to check the signatures of this party on EDI-BOT-3-messages the party 
	 * sent and to encrypt EDI-BOT-3 messages that are sent to this party.
	 * The contents should look like "-----BEGIN CERTIFICATE-----\n...\n-----END CERTIFICATE-----".
	 */
	private String PublicPem = null;

	/**
	 * The public certificate to check the signatures of this party on EDI-BOT-3-messages the party sent and to encrypt
	 * EDI-BOT-3 messages that are sent to this party.
	 * The contents should look like "-----BEGIN CERTIFICATE-----\n...\n-----END CERTIFICATE-----".
	 */
	public void setPublicPem(String value) {
		PublicPem = Edi3Util.toNull(value, 0);
	}

	/**
	 * The public certificate to check the signatures of this party on EDI-BOT-3-messages the party sent and to encrypt
	 * EDI-BOT-3 messages that are sent to this party.
	 * The contents should look like "-----BEGIN CERTIFICATE-----\n...\n-----END CERTIFICATE-----".
	 */
	public String getPublicPem() {
		return PublicPem;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra fields used by this party in the {@link Edi3}.
	 */
	private List<Edi3HubExtra> BodyExtras = null;

	/**
	 * The extra fields used by this party in the {@link Edi3}.
	 */
	public List<Edi3HubExtra> getBodyExtras() {
		if (BodyExtras != null && BodyExtras.isEmpty()) {
			return null;
		}
		return BodyExtras;
	}

	/**
	 * The extra fields used by this party in the {@link Edi3}. Never {@code null}.
	 */
	public List<Edi3HubExtra> findBodyExtras() {
		if (BodyExtras == null) {
			BodyExtras = new ArrayList<>();
		}
		return BodyExtras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Item}.
	 */
	private List<Edi3HubExtra> ItemExtras = null;

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Item}.
	 */
	public List<Edi3HubExtra> getItemExtras() {
		if (ItemExtras != null && ItemExtras.isEmpty()) {
			return null;
		}
		return ItemExtras;
	}

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Item}. Never {@code null}.
	 */
	public List<Edi3HubExtra> findItemExtras() {
		if (ItemExtras == null) {
			ItemExtras = new ArrayList<>();
		}
		return ItemExtras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Parent}.
	 */
	private List<Edi3HubExtra> ParentExtras = null;

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Parent}.
	 */
	public List<Edi3HubExtra> getParentExtras() {
		if (ParentExtras != null && ParentExtras.isEmpty()) {
			return null;
		}
		return ParentExtras;
	}

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Parent}. Never {@code null}.
	 */
	public List<Edi3HubExtra> findParentExtras() {
		if (ParentExtras == null) {
			ParentExtras = new ArrayList<>();
		}
		return ParentExtras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Party}.
	 */
	private List<Edi3HubExtra> PartyExtras = null;

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Party}.
	 */
	public List<Edi3HubExtra> getPartyExtras() {
		if (PartyExtras != null && PartyExtras.isEmpty()) {
			return null;
		}
		return PartyExtras;
	}

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Party}. Never {@code null}.
	 */
	public List<Edi3HubExtra> findPartyExtras() {
		if (PartyExtras == null) {
			PartyExtras = new ArrayList<>();
		}
		return PartyExtras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Tax}.
	 */
	private List<Edi3HubExtra> TaxExtras = null;

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Tax}.
	 */
	public List<Edi3HubExtra> getTaxExtras() {
		if (TaxExtras != null && TaxExtras.isEmpty()) {
			return null;
		}
		return TaxExtras;
	}

	/**
	 * The extra fields used by this party in the {@link com.edi_bot.edi3.bean.Edi3Tax}. Never {@code null}.
	 */
	public List<Edi3HubExtra> findTaxExtras() {
		if (TaxExtras == null) {
			TaxExtras = new ArrayList<>();
		}
		return TaxExtras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Time of the last change of this record.
	 */
	private Calendar Version = null;

	/**
	 * Time of the last change of this record.
	 */
	public void setVersion(Calendar version) {
		Version = version;
	}

	/**
	 * Time of the last change of this record.
	 */
	public Calendar getVersion() {
		return Version;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the document type as a <code>${Edi3TypeOption…}</code> placeholder, the message id and the line id.
	 */
	@Override
	public String toString() {
		return (getPartyId() == null ? "-" : getPartyId()) + (getName() == null ? "" : " / " + getName());
	}
}
