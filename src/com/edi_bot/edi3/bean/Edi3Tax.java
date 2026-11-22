package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.text.DecimalFormat;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * One tax rate on a message, for example VAT at 19 percent.
 *
 * <p>Create it with {@link Edi3#setTax}. A line or a monetary extra points at it through its tax id.
 * {@link com.edi_bot.edi3.util.Edi3Util#calc} then sets {@link #setNetAmount} to the sum of those nets and
 * {@link #setTaxAmount} to that sum times {@link #getPercent()} / 100. The percent is a percentage point:
 * 19 means 19 percent, not 0.19.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Tax {
	/**
     * Id of this rate inside the message. Required. Lines store the same id in their tax field.
     * {@link Edi3#setTax} fills {@code X} plus the percent when the caller passes no id, so 19 becomes {@code X19}.
     * Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
     */
	private String TaxId = null;

	/**
     * Id of this rate inside the message. Required. Lines store the same id in their tax field.
     * {@link Edi3#setTax} fills {@code X} plus the percent when the caller passes no id, so 19 becomes {@code X19}.
     * Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
     */
	public void setTaxId(String value) {
		TaxId = Edi3Util.toId(value, 32);
	}

	/**
     * Id of this rate inside the message. Required. Lines store the same id in their tax field.
     * {@link Edi3#setTax} fills {@code X} plus the percent when the caller passes no id, so 19 becomes {@code X19}.
     * Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
     */
	public String getTaxId() {
		return TaxId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Wording printed next to the rate, for example "VAT" or "reduced rate".
     * Blank text is stored as {@code null}. The percentage is still {@link #getPercent()}.
     */
	private String TaxText = null;

	/**
     * Wording printed next to the rate, for example "VAT" or "reduced rate".
     * Blank text is stored as {@code null}. The percentage is still {@link #getPercent()}.
     */
	public void setTaxText(String value) {
		TaxText = Edi3Util.toNull(value, 0);
	}

	/**
     * Wording printed next to the rate, for example "VAT" or "reduced rate".
     * Blank text is stored as {@code null}. The percentage is still {@link #getPercent()}.
     */
	public String getTaxText() {
		return TaxText;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Rate in percentage points. 19 means nineteen percent. 0 is allowed and means no tax is added.
     * Rounded to 6 decimal places.
     */
	private double Percent = 0;

	/**
     * Rate in percentage points. 19 means nineteen percent. 0 is allowed and means no tax is added.
     * Rounded to 6 decimal places.
     */
	public void setPercent(double value) {
		Percent = Edi3Util.round(value, 6);
	}

	/**
     * Rate in percentage points. 19 means nineteen percent. 0 is allowed and means no tax is added.
     * Rounded to 6 decimal places.
     */
	public double getPercent() {
		return Percent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Net amount, in {@link Edi3#getCurrency()}, on which this rate is calculated.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} overwrites this with the sum of the lines and extras that use this tax id.
     */
	private double NetAmount = 0;

	/**
     * Net amount, in {@link Edi3#getCurrency()}, on which this rate is calculated.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} overwrites this with the sum of the lines and extras that use this tax id.
     */
	public void setNetAmount(double value) {
		NetAmount = Edi3Util.round(value, 6);
	}

	/**
     * Net amount, in {@link Edi3#getCurrency()}, on which this rate is calculated.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} overwrites this with the sum of the lines and extras that use this tax id.
     */
	public double getNetAmount() {
		return NetAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Tax amount for this rate across the whole document, in {@link Edi3#getCurrency()}.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} sets it to the net amount times the percent, divided by 100.
     */
	private double TaxAmount = 0;

	/**
     * Tax amount for this rate across the whole document, in {@link Edi3#getCurrency()}.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} sets it to the net amount times the percent, divided by 100.
     */
	public void setTaxAmount(double value) {
		TaxAmount = Edi3Util.round(value, 6);
	}

	/**
     * Tax amount for this rate across the whole document, in {@link Edi3#getCurrency()}.
     * {@link com.edi_bot.edi3.util.Edi3Util#calc} sets it to the net amount times the percent, divided by 100.
     */
	public double getTaxAmount() {
		return TaxAmount;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
     * Extra fields attached to this tax rate, for a remark the invoice must show next to the rate.
     */
	private Edi3Extras Extras = null;

	/**
	 * Replaces the extra fields of this tax rate.
	 * Use this when you already have an {@link Edi3Extras}. Otherwise call {@link #findExtras()} and add to that.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * Extra fields of this tax rate. Returns {@code null} when there are none or the container is empty.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * Extra fields of this tax rate. Never {@code null}: the container is created when it is missing.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this rate. The tax id is required. Extras are checked as well.
	 * Returns an empty map when the rate is valid.
	 *
	 * @param edi  The message, passed on to the extras.
	 * @param path Prefix of the field names, for example {@code Taxes_0_}.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (TaxId == null) {
			errors.put(path + "TaxId", "${ErrorMissing}");
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, false, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * {@code true} when the rate has no id, no text, no percent, no tax amount and no extras.
	 * {@link Edi3#normalize} removes such a rate. A rate of 0 with an id is not empty.
	 */
	public boolean isEmpty() {
		return (findExtras().isEmpty() && Percent == 0 && TaxId == null && TaxText == null && TaxAmount == 0);
	}

	/**
	 * Drops empty extras on this rate.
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
	 * Deep copy of the rate, including the amounts and the extras.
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
	 * One-line label for logs: the tax id and the percent, for example {@code X19 / 19.0%}.
	 */
	@Override
	public String toString() {
		return (getTaxId() == null ? "" : getTaxId() + " / ") + (new DecimalFormat("0.0")).format(getPercent()) + "%";
	}
}
