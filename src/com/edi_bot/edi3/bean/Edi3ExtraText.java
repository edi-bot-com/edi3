package com.edi_bot.edi3.bean;

/**
 * An extra whose value is words: the article description, a remark, a delivery instruction.
 *
 * <p>The words live in {@link #getText()}, inherited from {@link Edi3Extra}. There is no further field.
 * Create one through {@link Edi3Extras#setText} or {@link Edi3Extras#addText}.
 * {@link #EXTRAARTICLE} is the usual id for the article description on a line.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3ExtraText extends Edi3Extra {
	/**
	 * {@code true} when {@link #getText()} is empty. The extra id alone does not count as content.
	 */
	@Override
	public boolean isEmpty() {
		return getText() == null;
	}

	/**
	 * Copy of this text extra. The sort position is cleared, so {@link Edi3Extras#normalize} assigns a new one.
	 */
	@Override
	public Edi3ExtraText clone() {
		Edi3ExtraText result = new Edi3ExtraText();
		result.setExtra(getExtra());
		result.setText(getText());
		result.setSort(0);
		return result;
	}
}
