package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.Map;

/**
 * A sum of money attached to a message or to a line: a freight charge, a discount, a packaging fee.
 *
 * <p>The amount is the whole sum for that parent, in {@link Edi3#getCurrency()}, not a unit price.
 * It is added to the net by {@link com.edi_bot.edi3.util.Edi3Util#calc}. A number that only explains a calculation,
 * such as a weight, is an {@link Edi3ExtraValue} and is not added.
 * Amounts are allowed only on {@link Edi3} and {@link Edi3Item}, and only on message types that carry prices.
 * {@link Edi3Extras#check} reports an amount anywhere else.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraAmount extends Edi3Extra {
	/**
	 * The sum of money for this extra, in {@link Edi3#getCurrency()}. It is the whole amount for the parent,
	 * for example the freight of the line, not a price per piece.
	 * A figure that only explains the calculation belongs in {@link Edi3ExtraValue} and is not added to the net.
	 */
	private double Amount = 0;

	/**
	 * The sum of money for this extra, in {@link Edi3#getCurrency()}. It is the whole amount for the parent,
	 * for example the freight of the line, not a price per piece.
	 * A figure that only explains the calculation belongs in {@link Edi3ExtraValue} and is not added to the net.
	 */
	public void setAmount(double amount) {
		Amount = amount;
	}

	/**
	 * The sum of money for this extra, in {@link Edi3#getCurrency()}. It is the whole amount for the parent,
	 * for example the freight of the line, not a price per piece.
	 * A figure that only explains the calculation belongs in {@link Edi3ExtraValue} and is not added to the net.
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
	 * Checks this amount. The extra id is required. A tax id must name a tax on the message.
	 * {@link #TAXIDITEM} is allowed only on a line, where it means "use the line's own tax".
	 * Returns the map from {@link Edi3Extra#check}, with further entries when the tax id is wrong.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = super.check(edi, path);
		if (TaxId != null) {
			if (TAXIDITEM.equals(TaxId) && !path.startsWith("Items_")) {
				errors.put(path + "TaxId", "${ErrorMismatch}");
			} else if (edi.findTax(TaxId, 0) == null) {
				errors.put(path + "TaxId", "${ErrorNotFound}");
			}
		}
		return errors;
	}

	/**
	 * {@code true} when the amount is 0 and no text is set. A tax id alone does not count as content.
	 */
	@Override
	public boolean isEmpty() {
		return getAmount() == 0 && getText() == null;
	}

	/**
	 * Copy of this amount. The sort position is cleared.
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
	 * One-line label for logs: the extra id and the amount with two decimal places.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + " / " + Edi3Util.formatDouble(getAmount(), 2);
	}
}
