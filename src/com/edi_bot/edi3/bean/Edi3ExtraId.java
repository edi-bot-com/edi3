package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;

/**
 * An extra whose value is another identifier: a second article number, a GLN, a GTIN, a drawing number.
 *
 * <p>The caption is {@link #getText()}. The identifier itself is {@link #getId()}.
 * Use this rather than {@link Edi3ExtraText} when the value is a code another system will match on.
 * Create one through {@link Edi3Extras#setId} or {@link Edi3Extras#addId}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraId extends Edi3Extra {
	/**
	 * The code this extra carries, for example the GTIN or the drawing number. Required for a useful extra.
	 * Blank text is stored as {@code null}. The text is not cut. The kind of code is {@link #getExtra()}.
	 */
	private String Id = null;

	/**
	 * The code this extra carries, for example the GTIN or the drawing number. Required for a useful extra.
	 * Blank text is stored as {@code null}. The text is not cut. The kind of code is {@link #getExtra()}.
	 */
	public void setId(String value) {
		Id = Edi3Util.toNull(value, 0);
	}

	/**
	 * The code this extra carries, for example the GTIN or the drawing number. Required for a useful extra.
	 * Blank text is stored as {@code null}. The text is not cut. The kind of code is {@link #getExtra()}.
	 */
	public String getId() {
		return Id;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when both the id and the text are empty.
	 */
	@Override
	public boolean isEmpty() {
		return getId() == null && getText() == null;
	}

	/**
	 * Copy of this id extra. The sort position is cleared.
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
	 * One-line label for logs: the extra id and the identifier.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getId() == null ? "" : " / " + getId());
	}
}
