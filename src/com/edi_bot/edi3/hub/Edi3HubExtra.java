package com.edi_bot.edi3.hub;

import com.edi_bot.edi3.bean.Edi3Extra;
import com.edi_bot.edi3.util.Edi3Util;

/**
 * The definition of an extra field that is used by a party in the EDI-BOT-HUB.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3HubExtra {
	/**
	 * Id of the extra field described here.
	 */
	private String Extra = null;

	/**
	 * Id of the extra field described here.
	 */
	public void setExtra(String value) throws Exception {
		if (value != null && value.startsWith(Edi3Extra.PREFIXINTERNAL)) {
			throw new Exception("${ErrorMismatch|'" + Edi3Extra.PREFIXINTERNAL + "'}");
		}
		Extra = Edi3Util.toId(value, 128);
	}

	/**
	 * Id of the extra field described here.
	 */
	public String getExtra() {
		return Extra;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * An English description of what the extra field described here contains. This description is intended to be used
	 * by AI bot to better understand to content of this extra field. So an automatic mapping can be applied.
	 */
	private String Description = null;

	/**
	 * An English description of what the extra field described here contains. This description is intended to be used
	 * by AI bot to better understand to content of this extra field. So an automatic mapping can be applied.
	 */
	public void setDescription(String value) {
		Description = Edi3Util.toNull(value, 0);
	}

	/**
	 * An English description of what the extra field described here contains. This description is intended to be used
	 * by AI bot to better understand to content of this extra field. So an automatic mapping can be applied.
	 */
	public String getDescription() {
		return Description;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The type of the extra field. Required.
	 */
	private String Type = null;

	/**
	 * The type of the extra field. Required.
	 */
	public void setType(String value) {
		Type = value == null ? null : Edi3Util.toNull(value.toUpperCase(), 32);
	}

	/**
	 * The type of the extra field. Required.
	 */
	public String getType() {
		return Type;
	}

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraAmount}.
	 */
	public final static String TYPEAMOUNT = "AMOUNT";

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraDate}.
	 */
	public final static String TYPEDATE = "DATE";

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraId}.
	 */
	public final static String TYPEID = "ID";

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraText}.
	 */
	public final static String TYPETEXT = "TEXT";

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraUrl}.
	 */
	public final static String TYPEURL = "URL";

	/**
	 * The extra field is of the type {@link com.edi_bot.edi3.bean.Edi3ExtraValue}.
	 */
	public final static String TYPEVALUE = "VALUE";

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If {@code true}, this extra field is used in inbound processes (when this party receives a message).
	 */
	private boolean Inbound = false;

	/**
	 * If {@code true}, this extra field is used in inbound processes (when this party receives a message).
	 */
	public void setInbound(boolean value) {
		Inbound = value;
	}

	/**
	 * If {@code true}, this extra field is used in inbound processes (when this party receives a message).
	 */
	public boolean isInbound() {
		return Inbound;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If {@code true}, this extra field is used in outbound processes (when this party sends a message).
	 */
	private boolean Outbound = false;

	/**
	 * If {@code true}, this extra field is used in outbound processes (when this party sends a message).
	 */
	public void setOutbound(boolean value) {
		Outbound = value;
	}

	/**
	 * If {@code true}, this extra field is used in outbound processes (when this party sends a message).
	 */
	public boolean isOutbound() {
		return Outbound;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The label for this Object.
	 */
	@Override
	public String toString() {
		return (getExtra() == null ? "-" : getExtra());
	}
}
