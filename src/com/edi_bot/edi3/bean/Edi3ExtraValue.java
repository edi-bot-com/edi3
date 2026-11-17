package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra data segment containing a value.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraValue extends Edi3Extra {
	/**
	 * The value.
	 */
	private double Value = 0;

	/**
	 * The value.
	 */
	public void setValue(double value) {
		Value = value;
	}

	/**
	 * The value.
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
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getValue() == 0 && getUnit() == null && getText() == null;
	}

	/**
	 * Clones this.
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
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + " / " + Edi3Util.formatDouble(getValue(), 1) + (getUnit() == null ? "" : " " + getUnit());
	}
}
