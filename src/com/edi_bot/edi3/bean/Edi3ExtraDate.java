package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * An extra data segment containing a date.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3ExtraDate extends Edi3Extra {
	/**
	 * The date of this feature.
	 */
	private Calendar Date = null;

	/**
	 * The date of this feature.
	 */
	public void setDate(Calendar date) {
		Date = date;
	}

	/**
	 * The date of this feature.
	 */
	public Calendar getDate() {
		return Date;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If "true", this Object is empty.
	 */
	@Override
	public boolean isEmpty() {
		return getDate() == null && getText() == null;
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3ExtraDate clone() {
		Edi3ExtraDate result = new Edi3ExtraDate();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setDate((Calendar) getDate().clone());
		result.setSort(0);
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getDate() == null ? "" : " / " + new SimpleDateFormat(Edi3Util.FORMATDATETIME).format(getDate().getTime()));
	}
}
