package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra data segment containing a URL.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraUrl extends Edi3Extra {
	/**
	 * The URL. Required.
	 */
	private String Url = null;

	/**
	 * The URL. Required.
	 */
	public void setUrl(String value) {
		Url = Edi3Util.toNull(value, 0);
	}

	/**
	 * The URL. Required.
	 */
	public String getUrl() {
		return Url;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getUrl() == null && getText() == null;
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3ExtraUrl clone() {
		Edi3ExtraUrl result = new Edi3ExtraUrl();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setUrl(getUrl());
		result.setSort(0);
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getUrl() == null ? "" : " / " + getUrl());
	}
}
