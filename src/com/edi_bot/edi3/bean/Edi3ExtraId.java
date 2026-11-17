package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra data segment containing an identification.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraId extends Edi3Extra {
	/**
	 * The identification. Required.
	 */
	private String Id = null;

	/**
	 * The identification. Required.
	 */
	public void setId(String value) {
		Id = Edi3Util.toNull(value, 0);
	}

	/**
	 * The identification. Required.
	 */
	public String getId() {
		return Id;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getId() == null && getText() == null;
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3ExtraId clone() {
		Edi3ExtraId result = new Edi3ExtraId();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setId(getId());
		result.setSort(0);
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getId() == null ? "" : " / " + getId());
	}
}
