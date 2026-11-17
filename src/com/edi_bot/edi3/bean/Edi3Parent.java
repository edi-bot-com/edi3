package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * Relation to line items in previous documents
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3Parent {
	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}. Required.
	 */
	private String Type = null;

	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}. Required.
	 */
	public void setType(String value) {
		Type = value == null ? null : Edi3Util.toNull(value.toUpperCase(), 32);
	}

	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}. Required.
	 */
	public String getType() {
		return Type;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The identification of the previous document in the communication. Required. It must be an exact match to {@link
	 * Edi3#getMessageId()} of the previous document. Required.
	 */
	private String MessageId = null;

	/**
	 * The identification of the previous document in the communication. Required. It must be an exact match to {@link
	 * Edi3#getMessageId()} of the previous document. Required.
	 */
	public void setMessageId(String value) {
		MessageId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The identification of the previous document in the communication. Required. It must be an exact match to {@link
	 * Edi3#getMessageId()} of the previous document. Required.
	 */
	public String getMessageId() {
		return MessageId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The identification of the line item in the previous document to which the current line item relates to. It must
	 * be an exact match to {@link Edi3Item#getItemId()} of the item in the previous document.
	 */
	private String ItemId = null;

	/**
	 * The identification of the line item in the previous document to which the current line item relates to. It must
	 * be an exact match to {@link Edi3Item#getItemId()} of the item in the previous document.
	 */
	public void setItemId(String value) {
		int i = Edi3Util.toInt(value);
		if (i != 0 && value != null && !value.contains(".")) {
			value = "" + i; // Make sure it is an integer
		}
		ItemId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The identification of the line item in the previous document to which the current line item relates to. It must
	 * be an exact match to {@link Edi3Item#getItemId()} of the item in the previous document.
	 */
	public String getItemId() {
		return ItemId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The additional features of this object.
	 */
	private Edi3Extras Extras = null;

	/**
	 * The additional features of this object.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * The additional features of this object.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * The additional features of this object. Never null.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this Object and returns all fieldnames, with an error, if something is not valid.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (Type == null) {
			errors.put(path + "Type", "${Edi3ErrorMissing}");
		}
		if (MessageId == null) {
			errors.put(path + "MessageId", "${Edi3ErrorMissing}");
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, false, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * If "true", this Object is empty.
	 */
	public boolean isEmpty() {
		return ((Extras == null || Extras.isEmpty()) && ItemId == null && MessageId == null && Type == null);
	}

	/**
	 * Normalizes this object.
	 */
	public void normalize(boolean export) {
		if (Extras != null) {
			Extras.normalize(export);
			if (Extras.isEmpty()) {
				Extras = null;
			}
		}
	}

	/**
	 * Clones this.
	 */
	@Override
	public Edi3Parent clone() {
		Edi3Parent result = new Edi3Parent();
		result.setExtras(findExtras().clone());
		result.setItemId(getItemId());
		result.setMessageId(getMessageId());
		result.setType(getType());
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Returns the name of this bean (may contain '${...}').
	 */
	@Override
	public String toString() {
		return (getType() == null ? "" : "${" + Edi3Util.OPTIONTYPE + getType() + "} ") + (getMessageId() == null ? "-" : getMessageId()) + (getItemId() == null ? "" : " / " + getItemId());
	}
}
