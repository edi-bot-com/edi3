package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.Map;

/**
 * An extra data segment containing a monetary amount. Amounts are only allowed when the message type contains monetary
 * amounts and when the parent-object is {@link Edi3} or {@link Edi3Item}.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraAmount extends Edi3Extra {
	/**
	 * The amount. This amount always represents the whole amount of this type for the parent object, If you want to
	 * give amounts to explain your calculation, use ExtraValue to do this. The currency of the ammout can be found in
	 * {@link Edi3#getCurrency()}.
	 */
	private double Amount = 0;

	/**
	 * The amount. This amount always represents the whole amount of this type for the parent object, If you want to
	 * give amounts to explain your calculation, use ExtraValue to do this. The currency of the ammout can be found in
	 * {@link Edi3#getCurrency()}.
	 */
	public void setAmount(double amount) {
		Amount = amount;
	}

	/**
	 * The amount. This amount always represents the whole amount of this type for the parent object, If you want to
	 * give amounts to explain your calculation, use ExtraValue to do this. The currency of the ammout can be found in
	 * {@link Edi3#getCurrency()}.
	 */
	public double getAmount() {
		return Amount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in {@link #getAmount()}.
	 * Leave the field "null", if no tax should be applied to this amount. If the tax of the item should be applied, use
	 * {@link #TAXIDITEM}.
	 */
	private String TaxId = null;

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in {@link #getAmount()}.
	 * Leave the field "null", if no tax should be applied to this amount. If the tax of the item should be applied, use
	 * {@link #TAXIDITEM}.
	 */
	public void setTaxId(String value) {
		TaxId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The tax (refering to {@link Edi3Tax#getTaxId()}) that is applied to the total net amount in {@link #getAmount()}.
	 * Leave the field "null", if no tax should be applied to this amount. If the tax of the item should be applied, use
	 * {@link #TAXIDITEM}.
	 */
	public String getTaxId() {
		return TaxId;
	}

	/**
	 * Take the tax from the item {@link Edi3Item#getTaxId()}.
	 */
	public static final String TAXIDITEM = "TAXIDITEM";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this Object and returns all fieldnames, with an error, if something is not valid.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = super.check(edi, path);
		if (TaxId != null) {
			if (TAXIDITEM.equals(TaxId) && !path.startsWith("Items_")) {
				errors.put(path + "TaxId", "${Edi3ErrorMismatch}");
			} else if (edi.findTax(TaxId, 0) == null) {
				errors.put(path + "TaxId", "${Edi3ErrorNotFound}");
			}
		}
		return errors;
	}

	/**
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getAmount() == 0 && getText() == null;
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3ExtraAmount clone() {
		Edi3ExtraAmount result = new Edi3ExtraAmount();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setAmount(getAmount());
		result.setSort(0);
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + " / " + Edi3Util.formatDouble(getAmount(), 2);
	}
}
