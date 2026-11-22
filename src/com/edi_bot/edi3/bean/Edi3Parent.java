package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.LinkedHashMap;
import java.util.Map;

/**
 * A pointer from a line to the earlier document it belongs to.
 *
 * <p>An invoice line points at the order it settles. A dispatch line points at the order it ships.
 * {@link #getType()} is the message type of that earlier document, {@link #getMessageId()} is its
 * {@link Edi3#getMessageId()}, and {@link #getItemId()} is the line id in that document.
 * Leave the line id empty when the reference is to the whole document.
 * Build these through {@link Edi3Item#setParent} or {@link Edi3Item#addParent} rather than by hand.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Parent {
	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}.
	 */
	private String Type = null;

	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}.
	 */
	public void setType(String value) {
		Type = Edi3Util.toId(value, 32);
	}

	/**
	 * The type of the parent document. Required. Restricted to the message types listed in {@link Edi3}.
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
	 * The identification of the line item in the previous document to which the current line item relates to. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	private String ItemId = null;

	/**
	 * The identification of the line item in the previous document to which the current line item relates to. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public void setItemId(String value) {
		ItemId = Edi3Util.toId(value, 32);
	}

	/**
	 * The identification of the line item in the previous document to which the current line item relates to. 
	 * Required. Cut to 32 characters. Only digits, characters ({@code A}-{@code Z}) and {@code -} are allowed.
	 */
	public String getItemId() {
		return ItemId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Extra fields that belong to this reference, for a remark about why the line points at that document.
	 * Returns {@code null} when there are none.
	 */
	private Edi3Extras Extras = null;

	/**
	 * Extra fields that belong to this reference, for a remark about why the line points at that document.
	 * Returns {@code null} when there are none.
	 */
	public void setExtras(Edi3Extras value) {
		Extras = value;
	}

	/**
	 * Extra fields that belong to this reference, for a remark about why the line points at that document.
	 * Returns {@code null} when there are none.
	 */
	public Edi3Extras getExtras() {
		if (Extras != null && Extras.isEmpty()) {
			return null;
		}
		return Extras;
	}

	/**
	 * Extra fields of this reference. Never {@code null}: the container is created when it is missing.
	 */
	public Edi3Extras findExtras() {
		if (Extras == null) {
			Extras = new Edi3Extras();
		}
		return Extras;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks this reference. The document type and the message id are required. The line id may be empty.
	 * Returns an empty map when the reference is valid.
	 *
	 * @param edi  The message, passed on to the extras.
	 * @param path Prefix of the field names, for example {@code Items_0_Parents_0_}.
	 */
	public Map<String, Object> check(Edi3 edi, String path) {
		Map<String, Object> errors = new LinkedHashMap<>();
		if (Type == null) {
			errors.put(path + "Type", "${ErrorMissing}");
		}
		if (MessageId == null) {
			errors.put(path + "MessageId", "${ErrorMissing}");
		}
		if (Extras != null) {
			errors.putAll(Extras.check(edi, false, path + "Extras_"));
		}
		return errors;
	}

	/**
	 * {@code true} when no type, message id, line id or extra has been set.
	 * {@link Edi3Item#normalize} removes such a reference.
	 */
	public boolean isEmpty() {
		return ((Extras == null || Extras.isEmpty()) && ItemId == null && MessageId == null && Type == null);
	}

	/**
	 * Drops empty extras on this reference.
	 *
	 * @param export When {@code true}, extras whose id starts with {@link Edi3Extra#PREFIXINTERNAL} are removed.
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
	 * Deep copy of the reference, including the extras.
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
	 * One-line label for logs: the document type as a <code>${Edi3TypeOption…}</code> placeholder, the message id and the line id.
	 */
	@Override
	public String toString() {
		return (getType() == null ? "" : "${" + Edi3Util.OPTIONTYPE + getType() + "} ") + (getMessageId() == null ? "-" : getMessageId()) + (getItemId() == null ? "" : " / " + getItemId());
	}
}
