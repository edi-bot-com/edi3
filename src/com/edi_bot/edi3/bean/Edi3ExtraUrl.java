package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra whose value is a link: a drawing file, a portal page, a tracking page.
 *
 * <p>The PDF prints the link so a person can open it. The URL itself is {@link #getUrl()}.
 * {@link #getText()} is the caption. Create one through {@link Edi3Extras#setUrl} or {@link Edi3Extras#addUrl}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraUrl extends Edi3Extra {
	/**
	 * Absolute link this extra points at. Required for a useful extra.
	 * Blank text is stored as {@code null}. The kind of link is {@link #getExtra()}, and the caption is {@link #getText()}.
	 */
	private String Url = null;

	/**
	 * Absolute link this extra points at. Required for a useful extra.
	 * Blank text is stored as {@code null}. The kind of link is {@link #getExtra()}, and the caption is {@link #getText()}.
	 */
	public void setUrl(String value) {
		Url = Edi3Util.toNull(value, 0);
	}

	/**
	 * Absolute link this extra points at. Required for a useful extra.
	 * Blank text is stored as {@code null}. The kind of link is {@link #getExtra()}, and the caption is {@link #getText()}.
	 */
	public String getUrl() {
		return Url;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when both the URL and the text are empty.
	 */
	@Override
	public boolean isEmpty() {
		return getUrl() == null && getText() == null;
	}

	/**
	 * Copy of this URL extra. The sort position is cleared.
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
	 * One-line label for logs: the extra id and the URL.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getUrl() == null ? "" : " / " + getUrl());
	}
}
