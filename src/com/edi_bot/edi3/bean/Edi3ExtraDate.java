package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.text.SimpleDateFormat;
import java.util.Calendar;

/**
 * An extra whose value is a date: when a cumulative quantity was reset, when a document was sent.
 *
 * <p>The date is a {@link java.util.Calendar}. JSON writes it as {@code yyyy-MM-dd'T'HH:mm:ssZ}.
 * A date without a time is stored as 23:59:59 of that day by {@link com.edi_bot.edi3.util.Edi3Util}.
 * Create one through {@link Edi3Extras#setDate} or {@link Edi3Extras#addDate}.
 * Arrival and dispatch of a line are not extras. They are fields of {@link Edi3Item}.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraDate extends Edi3Extra {
	/**
	 * The timestamp this extra talks about. A missing time of day means the end of that day once the JSON is read back.
	 * Which day it is (a reset, a send date or other) is decided by {@link #getExtra()}.
	 */
	private Calendar Date = null;

	/**
	 * The timestamp this extra talks about. A missing time of day means the end of that day once the JSON is read back.
	 * Which day it is (a reset, a send date or other) is decided by {@link #getExtra()}.
	 */
	public void setDate(Calendar date) {
		Date = date;
	}

	/**
	 * The timestamp this extra talks about. A missing time of day means the end of that day once the JSON is read back.
	 * Which day it is (a reset, a send date or other) is decided by {@link #getExtra()}.
	 */
	public Calendar getDate() {
		return Date;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * {@code true} when no date and no text are set.
	 */
	@Override
	public boolean isEmpty() {
		return getDate() == null && getText() == null;
	}

	/**
	 * Copy of this date extra. The sort position is cleared.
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
	 * One-line label for logs: the extra id and the date in the exchange format.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra()) + (getDate() == null ? "" : " / " + new SimpleDateFormat(Edi3Util.FORMATDATETIME).format(getDate().getTime()));
	}
}
