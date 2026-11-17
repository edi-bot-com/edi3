package com.edi_bot.edi3.bean;

/**
 * An extra data segment containing just a text.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraText extends Edi3Extra {
	/**
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getText() == null;
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3ExtraText clone() {
		Edi3ExtraText result = new Edi3ExtraText();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setSort(0);
		return result;
	}
}
