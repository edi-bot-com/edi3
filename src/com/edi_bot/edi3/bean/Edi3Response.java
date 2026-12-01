package com.edi_bot.edi3.bean;

import com.edi_bot.edi3.util.Edi3Util;
import java.util.Calendar;

/**
 * A Edi-Bot-3 acknowledgement: the answer to sending a Edi-Bot-3-message via web service, sending via e-mail doesn't
 * yield a response.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Response {
	/**
	 * Identifier of this data format. Required, and always {@link Edi3#FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	protected String Format = Edi3.FORMAT;

	/**
	 * Identifier of this data format. Required, and always {@link Edi3#FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	public void setFormat(String value) {
		Format = Edi3Util.toNull(value, 32);
	}

	/**
	 * Identifier of this data format. Required, and always {@link Edi3#FORMAT}.
	 * Writers set it so a reader can tell an Edi-Bot-3 document from any other JSON.
	 * The value is cut to 32 characters.
	 */
	public String getFormat() {
		return Format;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The type of the acknowledged document. Copied from the message sent. Required.
	 */
	private String Type = null;

	/**
	 * The type of the acknowledged document. Copied from the message sent. Required.
	 */
	public void setType(String value) {
		Type = Edi3Util.toIdUpper(value, 32);
	}

	/**
	 * The type of the acknowledged document. Copied from the message sent. Required.
	 */
	public String getType() {
		return Type;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The ID of the acknowledged message. Copied from the message sent. Required.
	 */
	private String MessageId = null;

	/**
	 * The ID of the acknowledged message. Copied from the message sent. Required.
	 */
	public void setMessageId(String value) {
		MessageId = Edi3Util.toNull(value, 32);
	}

	/**
	 * The ID of the acknowledged message. Copied from the message sent. Required.
	 */
	public String getMessageId() {
		return MessageId;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Moment the sender handed the acknowledged message to the recipient. Copied from the message sent. Required.
	 */
	private Calendar Sent = null;

	/**
	 * Moment the sender handed the acknowledged message to the recipient. Copied from the message sent. Required.
	 */
	public void setSent(Calendar value) {
		Sent = value;
	}

	/**
	 * Moment the sender handed the acknowledged message to the recipient. Copied from the message sent. Required.
	 */
	public Calendar getSent() {
		return Sent;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If {@code true}, the acknowledged message was for a trial or a sample. opied from the message sent. Required.
	 */
	private boolean Test = false;

	/**
	 * If {@code true}, the acknowledged message was for a trial or a sample. opied from the message sent. Required.
	 */
	public void setTest(boolean value) {
		Test = value;
	}

	/**
	 * If {@code true}, the acknowledged message was for a trial or a sample. opied from the message sent. Required.
	 */
	public boolean isTest() {
		return Test;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * If {@code true}, the acknowledged message was not processed.
	 */
	private boolean Error = false;

	/**
	 * If {@code true}, the acknowledged message was not processed.
	 */
	public void setError(boolean value) {
		Error = value;
	}

	/**
	 * If {@code true}, the acknowledged message was not processed.
	 */
	public boolean isError() {
		return Error;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Additional information about the processing of the acknowledged message.
	 */
	private String Message = null;

	/**
	 * Additional information about the processing of the acknowledged message.
	 */
	public void setMessage(String value) {
		Message = Edi3Util.toNull(value, 0);
	}

	/**
	 * Additional information about the processing of the acknowledged message.
	 */
	public String getMessage() {
		return Message;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs and lists: the message type as a <code>${Edi3TypeOption…}</code> placeholder, then the message id.
	 * Pass the result through {@link Edi3Util#translate} when you need the words instead of the placeholder.
	 */
	@Override
	public String toString() {
		return (isError() ? "${Error}" : "${Edi3Success}") + " / " + (getType() == null ? "" : "${" + Edi3Util.OPTIONTYPE + getType() + "} ") + (getMessageId() == null ? "-" : getMessageId());
	}
}
