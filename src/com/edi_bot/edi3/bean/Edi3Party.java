package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A company or a place named on a message: the customer, the supplier, a ship-to address, a forwarder.
 *
 * <p>The only required field is {@link #getPartyId()}. Reuse the same id for the same location so the
 * recipient can match it. The address, the contact and the tax and bank details are optional and are
 * printed on the PDF. {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} can derive an id from the address
 * when the sender does not have one. Further identifiers, such as a GLN, go into {@link #findExtras()}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Party {
	/**
     * Stable ID of this location in the exchange. 
	 * For {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} this has to be the identification assigned 
	 * to this party by the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally 
	 * resembles the URL of the party's website in upper case and with {@code -} instead of {@code .} (So 
	 * {@code www.edi-bot.com} would become {@code EDI-BOT-COM}.
	 * For all other cases: the sender can choose this ID and should reuse it whenever the same dock, plant or office 
	 * appears, so the recipient can match the party without reading the address. If no ID is given, the function 
	 * {@link Edi3Util#calcPartyId(Edi3Party)} can derive a unique ID from the data in this segment.
     * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
     */
	private String PartyId = null;

	/**
	 * Stable ID of this location in the exchange. 
	 * For {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} this has to be the identification assigned 
	 * to this party by the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally 
	 * resembles the URL of the party's website in upper case and with {@code -} instead of {@code .} (So 
	 * {@code www.edi-bot.com} would become {@code EDI-BOT-COM}.
	 * For all other cases: the sender can choose this ID and should reuse it whenever the same dock, plant or office 
	 * appears, so the recipient can match the party without reading the address. If no ID is given, the function 
	 * {@link Edi3Util#calcPartyId(Edi3Party)} can derive a unique ID from the data in this segment.
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
     */
	public void setPartyId(String value) {
		PartyId = Edi3Util.toId(value, 32);
	}

	/**
	 * Stable ID of this location in the exchange. 
	 * For {@link Edi3#getCustomer()} and {@link Edi3#getSupplier()} this has to be the identification assigned 
	 * to this party by the <a href="https://hub.edi-bot.net">EDI-BOT-HUB (hub.edi-bot.net)</a>. It normally 
	 * resembles the URL of the party's website in upper case and with {@code -} instead of {@code .} (So 
	 * {@code www.edi-bot.com} would become {@code EDI-BOT-COM}.
	 * For all other cases: the sender can choose this ID and should reuse it whenever the same dock, plant or office 
	 * appears, so the recipient can match the party without reading the address. If no ID is given, the function 
	 * {@link Edi3Util#calcPartyId(Edi3Party)} can derive a unique ID from the data in this segment.
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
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
     * Id of the person to talk to, as known inside that company (a personnel number or a short name).
     * The person's name is {@link #getGivenName()} and {@link #getFamilyName()}. Cut to 32 characters.
     */
	private String EmployeeId = null;

	/**
     * Id of the person to talk to, as known inside that company (a personnel number or a short name).
     * The person's name is {@link #getGivenName()} and {@link #getFamilyName()}. Cut to 32 characters.
     */
	public void setEmployeeId(String value) {
		EmployeeId = Edi3Util.toNull(value, 32);
	}

	/**
     * Id of the person to talk to, as known inside that company (a personnel number or a short name).
     * The person's name is {@link #getGivenName()} and {@link #getFamilyName()}. Cut to 32 characters.
     */
	public String getEmployeeId() {
		return EmployeeId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * How to address the contact. {@code true} means Ms., {@code false} means Mr.
     * The default is {@code false}. Leave the name empty when you do not want a salutation printed.
     */
	private boolean Female = false;

	/**
     * How to address the contact. {@code true} means Ms., {@code false} means Mr.
     * The default is {@code false}. Leave the name empty when you do not want a salutation printed.
     */
	public void setFemale(boolean value) {
		Female = value;
	}

	/**
     * How to address the contact. {@code true} means Ms., {@code false} means Mr.
     * The default is {@code false}. Leave the name empty when you do not want a salutation printed.
     */
	public boolean isFemale() {
		return Female;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * First name of the contact person. Printed with {@link #getFamilyName()}.
     * Blank text is stored as {@code null}.
     */
	private String GivenName = null;

	/**
     * First name of the contact person. Printed with {@link #getFamilyName()}.
     * Blank text is stored as {@code null}.
     */
	public void setGivenName(String value) {
		GivenName = Edi3Util.toNull(value, 0);
	}

	/**
     * First name of the contact person. Printed with {@link #getFamilyName()}.
     * Blank text is stored as {@code null}.
     */
	public String getGivenName() {
		return GivenName;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Family name of the contact person.
     * Blank text is stored as {@code null}.
     */
	private String FamilyName = null;

	/**
     * Family name of the contact person.
     * Blank text is stored as {@code null}.
     */
	public void setFamilyName(String value) {
		FamilyName = Edi3Util.toNull(value, 0);
	}

	/**
     * Family name of the contact person.
     * Blank text is stored as {@code null}.
     */
	public String getFamilyName() {
		return FamilyName;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * E-mail of the contact, or of the company when there is no personal address.
     * Several addresses are separated by spaces. The value is stored in lower case.
     * {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} falls back to the domain after {@code @} when the address
     * is not complete enough to hash.
     */
	private String Email = null;

	/**
     * E-mail of the contact, or of the company when there is no personal address.
     * Several addresses are separated by spaces. The value is stored in lower case.
     * {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} falls back to the domain after {@code @} when the address
     * is not complete enough to hash.
     */
	public void setEmail(String value) {
		Email = value == null ? null : Edi3Util.toNull(value.toLowerCase(), 0);
	}

	/**
     * E-mail of the contact, or of the company when there is no personal address.
     * Several addresses are separated by spaces. The value is stored in lower case.
     * {@link com.edi_bot.edi3.util.Edi3Util#calcPartyId} falls back to the domain after {@code @} when the address
     * is not complete enough to hash.
     */
	public String getEmail() {
		return Email;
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
     * IBAN of the account that should be paid, usually on the supplier or on the supplier's billing party.
     * Blank text is stored as {@code null}.
     */
	private String BankIban = null;

	/**
     * IBAN of the account that should be paid, usually on the supplier or on the supplier's billing party.
     * Blank text is stored as {@code null}.
     */
	public void setBankIban(String value) {
		BankIban = Edi3Util.toNull(value, 0);
	}

	/**
     * IBAN of the account that should be paid, usually on the supplier or on the supplier's billing party.
     * Blank text is stored as {@code null}.
     */
	public String getBankIban() {
		return BankIban;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * BIC of the bank that holds {@link #getBankIban()}.
     * Blank text is stored as {@code null}.
     */
	private String BankBic = null;

	/**
     * BIC of the bank that holds {@link #getBankIban()}.
     * Blank text is stored as {@code null}.
     */
	public void setBankBic(String value) {
		BankBic = Edi3Util.toNull(value, 0);
	}

	/**
     * BIC of the bank that holds {@link #getBankIban()}.
     * Blank text is stored as {@code null}.
     */
	public String getBankBic() {
		return BankBic;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Extra fields of this party, for example {@link Edi3Extra#EXTRAGLN}.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 */
	private Edi3Extras Extras = null;

	/**
	 * Extra fields of this party, for example {@link Edi3Extra#EXTRAGLN}.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * Extra fields of this party, for example {@link Edi3Extra#EXTRAGLN}.
	 * Returns {@code null} when there are none. Use {@link #findExtras()} to add one.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * Extra fields of this party. Never {@code null}: the container is created when it is missing.
	 * Amounts are not allowed on a party. {@link Edi3Extras#check} reports them as a mismatch.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this party. {@link #getPartyId()} is required, because without it the recipient cannot match the location.
	 * Returns an empty map when the party is valid.
	 *
	 * @param edi  The message, passed on to the extras.
	 * @param path Prefix of the field names, for example {@code Customer_}.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (PartyId == null) {
			errors.put(path + "PartyId", "${ErrorMissing}"); // No possibility to generate a hash
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, false, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * {@code true} when no id, name, address, contact, tax id, bank detail or extra has been set.
	 * {@link #isFemale()} does not count. {@link Edi3#normalize} removes an empty party.
	 */
	public boolean isEmpty() {
		return (BankIban == null && BankBic == null && City == null && Country == null && Email == null && EmployeeId == null && FamilyName == null && (Extras == null || Extras.isEmpty()) && Geo == null && GivenName == null && Name == null && PartyId == null && PostalCode == null && Region == null && Street == null && TaxPayerId == null);
	}

	/**
	 * Drops empty extras on this party.
	 *
	 * @param export When {@code true}, extras whose id starts with {@link Edi3Extra#PREFIXINTERNAL} are removed.
	 */
	public void normalize(boolean export) {
		if (Extras != null) {
			Extras.normalize(export);
			if (Extras.isEmpty()) {
				Extras = null;
			}
		}
	}

	/**
	 * Deep copy of the party, including the extras.
	 * Changing the copy does not change this party.
	 */
	@Override
	public Edi3Party clone() {
     	Edi3Party result = new Edi3Party();
		result.setBankBic(getBankBic());
		result.setBankIban(getBankIban());
		result.setCity(getCity());
		result.setPartyId(getPartyId());
		result.setCountry(getCountry());
		result.setEmail(getEmail());
		result.setEmployeeId(getEmployeeId());
		result.setExtras(findExtras().clone());
		result.setFemale(isFemale());
		result.setGivenName(getGivenName());
		result.setGeo(getGeo());
		result.setName(getName());
		result.setPostalCode(getPostalCode());
		result.setRegion(getRegion());
		result.setStreet(getStreet());
		result.setFamilyName(getFamilyName());
		result.setTaxPayerId(getTaxPayerId());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the party id and, when set, the company name.
	 */
	@Override
	public String toString() {
		return (getPartyId() == null ? "-" : getPartyId()) + (getName() == null ? "" : " / " + getName());
	}
}
