package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A tax.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3Tax {
	/**
     * The identification of the tax. Required.
     */
	private String TaxId = null;

	/**
     * The identification of the tax. Required.
     */
	public void setTaxId(String value) {
		TaxId = Edi3Util.toNull(value, 32);
	}

	/**
     * The identification of the tax. Required.
     */
	public String getTaxId() {
		return TaxId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The description of this tax.
     */
	private String TaxText = null;

	/**
     * The description of this tax.
     */
	public void setTaxText(String value) {
		TaxText = Edi3Util.toNull(value, 0);
	}

	/**
     * The description of this tax.
     */
	public String getTaxText() {
		return TaxText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The percentage of a value that has to be added for this tax.
     */
	private double Percent = 0;

	/**
     * The percentage of a value that has to be added for this tax.
     */
	public void setPercent(double value) {
		Percent = Edi3Util.round(value, 6);
	}

	/**
     * The percentage of a value that has to be added for this tax.
     */
	public double getPercent() {
		return Percent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The base-amount in {@link Edi3#getCurrency()} for the calculation.
     */
	private double NetAmount = 0;

	/**
     * The base-amount in {@link Edi3#getCurrency()} for the calculation.
     */
	public void setNetAmount(double value) {
		NetAmount = Edi3Util.round(value, 6);
	}

	/**
     * The base-amount in {@link Edi3#getCurrency()} for the calculation.
     */
	public double getNetAmount() {
		return NetAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The value in {@link Edi3#getCurrency()} of this tax across the whole document.
     */
	private double TaxAmount = 0;

	/**
     * The value in {@link Edi3#getCurrency()} of this tax across the whole document.
     */
	public void setTaxAmount(double value) {
		TaxAmount = Edi3Util.round(value, 6);
	}

	/**
     * The value in {@link Edi3#getCurrency()} of this tax across the whole document.
     */
	public double getTaxAmount() {
		return TaxAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * The extra data segments of this object.
     */
	private Edi3Extras Extras = null;

	/**
	 * The extra data segments of this object.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * The extra data segments of this object.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * The extra data segments of this object. Never null.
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
		if (TaxId == null) {
			errors.put(path + "TaxId", "${Edi3ErrorMissing}");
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
		return (findExtras().isEmpty() && Percent == 0 && TaxId == null && TaxText == null && TaxAmount == 0);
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
	public Edi3Tax clone() {
		Edi3Tax result = new Edi3Tax();
		result.setExtras(findExtras().clone());
		result.setPercent(getPercent());
		result.setTaxId(getTaxId());
		result.setTaxText(getTaxText());
		result.setNetAmount(getNetAmount());
		result.setTaxAmount(getTaxAmount());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getTaxId() == null ? "" : getTaxId() + " / ") + (new DecimalFormat("0.0")).format(getPercent()) + "%";
	}
}
