package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra whose value is a measured number: a weight, a length, a lead time, a stock quantity.
 *
 * <p>Money does not belong here. A price or a surcharge is an {@link Edi3ExtraAmount}, because amounts
 * take part in the tax calculation. A value is descriptive. It is printed, and it is not added to the net.
 * {@link #getUnit()} should be one of the {@code UNIT…} constants on {@link Edi3Item} when the quantity
 * is one of those standard units. Create one through {@link Edi3Extras#setValue} or {@link Edi3Extras#addValue}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraValue extends Edi3Extra {
	/**
	 * The number, in {@link #getUnit()}. Not rounded by this setter, so pass the precision you want to keep.
	 * A weight, a length or a lead time uses this. A sum of money uses {@link Edi3ExtraAmount}.
	 */
	private double Value = 0;

	/**
	 * The number, in {@link #getUnit()}. Not rounded by this setter, so pass the precision you want to keep.
	 * A weight, a length or a lead time uses this. A sum of money uses {@link Edi3ExtraAmount}.
	 */
	public void setValue(double value) {
		Value = value;
	}

	/**
	 * The number, in {@link #getUnit()}. Not rounded by this setter, so pass the precision you want to keep.
	 * A weight, a length or a lead time uses this. A sum of money uses {@link Edi3ExtraAmount}.
	 */
	public double getValue() {
		return Value;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The unit. If a fixed unit from {@link Edi3Item} is used (e.g. {@link Edi3Item#UNITPCE}, always this defined unit
	 * is assumed.
	 */
	private String Unit = null;

	/**
	 * The unit. If a fixed unit from {@link Edi3Item} is used (e.g. {@link Edi3Item#UNITPCE}, always this defined unit
	 * is assumed.
	 */
	public void setUnit(String value) {
		Unit = Edi3Util.toNull(value, 8);
	}

	/**
	 * The unit. If a fixed unit from {@link Edi3Item} is used (e.g. {@link Edi3Item#UNITPCE}, always this defined unit
	 * is assumed.
	 */
	public String getUnit() {
		return Unit;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when the number is 0 and neither a unit nor a text is set.
	 * A real measurement of 0 with a unit is not empty.
	 */
	@Override
	public boolean isEmpty() {
		return getValue() == 0 && getUnit() == null && getText() == null;
	}

	/**
	 * Copy of this value extra, including the unit. The sort position is cleared.
	 */
	@Override
	public Edi3ExtraValue clone() {
		Edi3ExtraValue result = new Edi3ExtraValue();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setValue(getValue());
		result.setUnit(getUnit());
		result.setSort(0);
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the extra id, the number and the unit.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + " / " + Edi3Util.formatDouble(getValue(), 1) + (getUnit() == null ? "" : " " + getUnit());
	}
}
