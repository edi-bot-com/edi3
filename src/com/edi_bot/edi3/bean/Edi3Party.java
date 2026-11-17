package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A company.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3Party {
	/**
     * The ID of the location. Required.
     */
	private String PartyId = null;

	/**
     * The ID of the location. Required.
     */
	public void setPartyId(String value) {
		PartyId = Edi3Util.toNull(value, 32);
	}

	/**
     * The ID of the location. Required.
     */
	public String getPartyId() {
		return PartyId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The name of the company.
     */
	private String Name = null;

	/**
     * The name of the company.
     */
	public void setName(String value) {
		Name = Edi3Util.toNull(value, 0);
	}

	/**
     * The name of the company.
     */
	public String getName() {
		return Name;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The street and house number or p.o. box of the company.
     */
	private String Street = null;

	/**
     * The street and house number or p.o. box of the company.
     */
	public void setStreet(String value) {
		Street = Edi3Util.toNull(value, 0);
	}

	/**
     * The street and house number or p.o. box of the company.
     */
	public String getStreet() {
		return Street;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The postal code of the company.
     */
	private String PostalCode = null;

	/**
     * The postal code of the company.
     */
	public void setPostalCode(String value) {
		PostalCode = Edi3Util.toNull(value, 0);
	}

	/**
     * The postal code of the company.
     */
	public String getPostalCode() {
		return PostalCode;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The city of the company.
     */
	private String City = null;

	/**
     * The city of the company.
     */
	public void setCity(String value) {
		City = Edi3Util.toNull(value, 0);
	}

	/**
     * The city of the company.
     */
	public String getCity() {
		return City;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The identification of the region or state of the company.
     */
	private String Region = null;

	/**
     * The identification of the region or state of the company.
     */
	public void setRegion(String value) {
		Region = Edi3Util.toNull(value, 0);
	}

	/**
     * The identification of the region or state of the company.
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
     * The geo location of the company (Lat;Lon[;Alt]).
     */
	private String Geo = null;

	/**
     * The geo location of the company (Lat;Lon[;Alt]).
     */
	public void setGeo(String value) {
		Geo = Edi3Util.toNull(value, 0);
	}

	/**
     * The geo location of the company (Lat;Lon[;Alt]).
     */
	public String getGeo() {
		return Geo;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The ID of the contact person within the company.
     */
	private String EmployeeId = null;

	/**
     * The ID of the contact person within the company.
     */
	public void setEmployeeId(String value) {
		EmployeeId = Edi3Util.toNull(value, 32);
	}

	/**
     * The ID of the contact person within the company.
     */
	public String getEmployeeId() {
		return EmployeeId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * "true"=Ms. / "false"=Mr. of the contact.
     */
	private boolean Female = false;

	/**
     * "true"=Ms. / "false"=Mr. of the contact.
     */
	public void setFemale(boolean value) {
		Female = value;
	}

	/**
     * "true"=Ms. / "false"=Mr. of the contact.
     */
	public boolean isFemale() {
		return Female;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The given name of the contact.
     */
	private String GivenName = null;

	/**
     * The given name of the contact.
     */
	public void setGivenName(String value) {
		GivenName = Edi3Util.toNull(value, 0);
	}

	/**
     * The given name of the contact.
     */
	public String getGivenName() {
		return GivenName;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The family of the contact.
     */
	private String FamilyName = null;

	/**
     * The family of the contact.
     */
	public void setFamilyName(String value) {
		FamilyName = Edi3Util.toNull(value, 0);
	}

	/**
     * The family of the contact.
     */
	public String getFamilyName() {
		return FamilyName;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The e-mail address of the contact or, if none is available, the e-mail address of the company. Spaces can
     * seperate multiple e-mail-adresses.
     */
	private String Email = null;

	/**
     * The e-mail address of the contact or, if none is available, the e-mail address of the company. Spaces can
     * seperate multiple e-mail-adresses.
     */
	public void setEmail(String value) {
		Email = value == null ? null : Edi3Util.toNull(value.toLowerCase(), 0);
	}

	/**
     * The e-mail address of the contact or, if none is available, the e-mail address of the company. Spaces can
     * seperate multiple e-mail-adresses.
     */
	public String getEmail() {
		return Email;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The telephone number of the contact or, if none is available, the number of the company.
     */
	private String Phone = null;

	/**
     * The telephone number of the contact or, if none is available, the number of the company.
     */
	public void setPhone(String value) {
		Phone = Edi3Util.toNull(value, 0);
	}

	/**
     * The telephone number of the contact or, if none is available, the number of the company.
     */
	public String getPhone() {
		return Phone;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The identification of the company when paying taxes.
     */
	private String TaxPayerKey = null;

	/**
     * The identification of the company when paying taxes.
     */
	public void setTaxPayerKey(String value) {
		TaxPayerKey = Edi3Util.toNull(value, 0);
	}

	/**
     * The identification of the company when paying taxes.
     */
	public String getTaxPayerKey() {
		return TaxPayerKey;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The IBAN of the primary bank of this company.
     */
	private String BankIban = null;

	/**
     * The IBAN of the primary bank of this company.
     */
	public void setBankIban(String value) {
		BankIban = Edi3Util.toNull(value, 0);
	}

	/**
     * The IBAN of the primary bank of this company.
     */
	public String getBankIban() {
		return BankIban;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The BIC of the primary bank of this company.
     */
	private String BankBic = null;

	/**
     * The BIC of the primary bank of this company.
     */
	public void setBankBic(String value) {
		BankBic = Edi3Util.toNull(value, 0);
	}

	/**
     * The BIC of the primary bank of this company.
     */
	public String getBankBic() {
		return BankBic;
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
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (PartyId == null) {
			errors.put(path + "PartyId", "${Edi3ErrorMissing}"); // No possibility to generate a hash
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, false, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * If "true", this Object is empty.
	 */
	public boolean isEmpty() {
		return (BankIban == null && BankBic == null && City == null && Country == null && Email == null && EmployeeId == null && FamilyName == null && (Extras == null || Extras.isEmpty()) && Geo == null && GivenName == null && Name == null && PartyId == null && PostalCode == null && Region == null && Street == null && TaxPayerKey == null);
	}

	/**
	 * Normalizes this object.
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
	 * Clones this.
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
		result.setPhone(getPhone());
		result.setPostalCode(getPostalCode());
		result.setRegion(getRegion());
		result.setStreet(getStreet());
		result.setFamilyName(getFamilyName());
		result.setTaxPayerKey(getTaxPayerKey());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getPartyId() == null ? "-" : getPartyId()) + (getName() == null ? "" : " / " + getName());
	}
}
