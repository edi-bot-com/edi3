package com.edi_bot.edi3.bean;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The extra fields of one message, line, party, tax or parent reference.
 *
 * <p>Six lists, one per kind of value. Texts are words, ids are codes, values are measured numbers,
 * dates are days, amounts are money, and URLs are links. The id of each entry says what the value means.
 * Standard ids are the {@code EXTRA…} constants on {@link Edi3Extra}.
 *
 * <p>For each kind there are three calls. {@code get…} returns the list, or {@code null} when it is missing
 * or empty, which is what you want when you are only reading. {@code find…()} with no id creates the list
 * so you can append. {@code find…(id)} returns the entry with that id, or {@code null}.
 * {@code set…} updates the first entry with that id, or adds one. {@code add…} always appends, so the same
 * id can occur twice. {@link #find(String, int...)} searches every list.
 *
 * @author Copyright edi-bot.com, All rights reserved.
 */
public class Edi3Extras {
	/**
	 * Free-text extras of this parent, such as the article description or a remark.
	 */
	private List<Edi3ExtraText> Texts = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Free-text extras of this parent. Returns {@code null} when there are none, so a reader can skip the list.
	 */
	public List<Edi3ExtraText> getTexts() {
		if (Texts != null && Texts.isEmpty()) {
			return null;
		}
		return Texts;
	}

	/**
	 * Free-text extras of this parent. Never {@code null}: the list is created when it is missing, so you can append.
	 */
	public List<Edi3ExtraText> findTexts() {
		if (Texts == null) {
			Texts = new ArrayList<>();
		}
		return Texts;
	}

	/**
	 * The text extra with this id, or {@code null} when this parent has none. The id match ignores case.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraText findText(String extra, int... index) {
		if (extra == null || Texts == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Texts.size()) {
			if (extra.equalsIgnoreCase(Texts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Texts.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores words under this id. An existing text with the same id is overwritten. Otherwise one is added. Returns {@code null} when the id is missing.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraText setText(String extra, String text, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraText feature = findText(extra);
		if (feature == null) {
			feature = new Edi3ExtraText();
			findTexts().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another text extra, even when this id is already used. Use this when the same remark id occurs twice. Returns {@code null} when the id is missing.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraText addText(String extra, String text, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraText feature = new Edi3ExtraText();
		findTexts().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Identifier extras of this parent, such as a GTIN, a GLN or a second article number.
	 */
	private List<Edi3ExtraId> Ids = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Identifier extras of this parent. Returns {@code null} when there are none.
	 */
	public List<Edi3ExtraId> getIds() {
		if (Ids != null && Ids.isEmpty()) {
			return null;
		}
		return Ids;
	}

	/**
	 * Identifier extras of this parent. Never {@code null}: the list is created when it is missing, so you can append.
	 */
	public List<Edi3ExtraId> findIds() {
		if (Ids == null) {
			Ids = new ArrayList<>();
		}
		return Ids;
	}

	/**
	 * The identifier extra with this id, or {@code null} when this parent has none. The id match ignores case.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraId findId(String extra, int... index) {
		if (extra == null || Ids == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Ids.size()) {
			if (extra.equalsIgnoreCase(Ids.get(i).getExtra())) {
				if (findindex <= 0) {
					return Ids.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores a code under this id, for example a GTIN. An existing entry with the same id is overwritten. Returns {@code null} when the feature id is missing.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param id        The identification.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraId setId(String extra, String text, String id, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraId feature = findId(extra);
		if (feature == null) {
			feature = new Edi3ExtraId();
			findIds().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		feature.setId(id);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another identifier extra, even when this id is already used. Returns {@code null} when the feature id is missing.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param id        The identification.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraId addId(String extra, String text, String id, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraId feature = new Edi3ExtraId();
		findIds().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		feature.setId(id);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Measured numbers of this parent, such as a weight or a lead time. These are not added to the price.
	 */
	private List<Edi3ExtraValue> Values = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Measured numbers of this parent. Returns {@code null} when there are none. Not added to the price.
	 */
	public List<Edi3ExtraValue> getValues() {
		if (Values != null && Values.isEmpty()) {
			return null;
		}
		return Values;
	}

	/**
	 * Measured numbers of this parent. Never {@code null}: the list is created when it is missing, so you can append.
	 */
	public List<Edi3ExtraValue> findValues() {
		if (Values == null) {
			Values = new ArrayList<>();
		}
		return Values;
	}

	/**
	 * The measured number with this id, or {@code null}. A weight or a length lives here. A sum of money is an amount.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraValue findValue(String extra, int... index) {
		if (extra == null || Values == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Values.size()) {
			if (extra.equalsIgnoreCase(Values.get(i).getExtra())) {
				if (findindex <= 0) {
					return Values.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores a measured number under this id. An existing entry with the same id is overwritten. The number is not added to the price.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param value     The value.
	 * @param unit      The unit. If a fixed unit from {@link Edi3Item} is used, the defined unit is assumed.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraValue setValue(String extra, String text, double value, String unit, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraValue feature = findValue(extra);
		if (feature == null) {
			feature = new Edi3ExtraValue();
			findValues().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		feature.setValue(value);
		feature.setUnit(unit);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another measured number, even when this id is already used. The number is not added to the price.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param value     The value.
	 * @param unit      The unit. If a fixed unit from {@link Edi3Item} is used, the defined unit is assumed.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraValue addValue(String extra, String text, double value, String unit, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraValue feature = new Edi3ExtraValue();
		findValues().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		feature.setValue(value);
		feature.setUnit(unit);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Date extras of this parent, such as the day a cumulative quantity was reset.
	 */
	private List<Edi3ExtraDate> Dates = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Date extras of this parent. Returns {@code null} when there are none.
	 */
	public List<Edi3ExtraDate> getDates() {
		if (Dates != null && Dates.isEmpty()) {
			return null;
		}
		return Dates;
	}

	/**
	 * Date extras of this parent. Never {@code null}: the list is created when it is missing. Append with {@link #addDate}.
	 */
	public List<Edi3ExtraDate> findDates() {
		if (Dates == null) {
			Dates = new ArrayList<>();
		}
		return Dates;
	}

	/**
	 * The date extra with this id, or {@code null}.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraDate findDate(String extra, int... index) {
		if (extra == null || Dates == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Dates.size()) {
			if (extra.equalsIgnoreCase(Dates.get(i).getExtra())) {
				if (findindex <= 0) {
					return Dates.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores a day under this id. An existing entry with the same id is overwritten. A missing time of day means the end of that day once the JSON is read back.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param date      The date.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraDate setDate(String extra, String text, Calendar date, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraDate feature = findDate(extra);
		if (feature == null) {
			feature = new Edi3ExtraDate();
			findDates().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		feature.setDate(date);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another date extra, even when this id is already used.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param date      The amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraDate addDate(String extra, String text, Calendar date, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraDate feature = new Edi3ExtraDate();
		findDates().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		feature.setDate(date);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Monetary extras of this parent: freight, a discount, packaging. Added to the net by
	 * {@link com.edi_bot.edi3.util.Edi3Util#calc}. Allowed only on a message or a line, and only when that
	 * message type carries prices.
	 */
	private List<Edi3ExtraAmount> Amounts = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Monetary extras of this parent. Returns {@code null} when there are none.
	 * Allowed only on a message or a line of a message type that carries prices.
	 */
	public List<Edi3ExtraAmount> getAmounts() {
		if (Amounts != null && Amounts.isEmpty()) {
			return null;
		}
		return Amounts;
	}

	/**
	 * Monetary extras of this parent. Never {@code null}: the list is created when it is missing.
	 * Allowed only on a message or a line of a message type that carries prices.
	 */
	public List<Edi3ExtraAmount> findAmounts() {
		if (Amounts == null) {
			Amounts = new ArrayList<>();
		}
		return Amounts;
	}

	/**
	 * The monetary extra with this id, or {@code null}. The sum is added to the net when the document is calculated.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraAmount findAmount(String extra, int... index) {
		if (extra == null || Amounts == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Amounts.size()) {
			if (extra.equalsIgnoreCase(Amounts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Amounts.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores a sum of money under this id, in the currency of the message. An existing entry with the same id is overwritten. The sum is the whole amount, not a unit price.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param amount    The amount.
	 * @param taxid     The id of the tax to apply to this amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraAmount setAmount(String extra, String text, double amount, String taxid, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraAmount feature = findAmount(extra);
		if (feature == null) {
			feature = new Edi3ExtraAmount();
			findAmounts().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		feature.setAmount(amount);
		feature.setTaxId(taxid);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another sum of money, even when this id is already used. Each sum is added to the net.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param amount    The amount.
	 * @param taxid     The id of the tax to apply to this amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraAmount addAmount(String extra, String text, double amount, String taxid, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraAmount feature = new Edi3ExtraAmount();
		findAmounts().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		feature.setAmount(amount);
		feature.setTaxId(taxid);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Links of this parent, such as a drawing file or a tracking page.
	 */
	private List<Edi3ExtraUrl> Urls = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * Links of this parent. Returns {@code null} when there are none.
	 */
	public List<Edi3ExtraUrl> getUrls() {
		if (Urls != null && Urls.isEmpty()) {
			return null;
		}
		return Urls;
	}

	/**
	 * Links of this parent. Never {@code null}: the list is created when it is missing. Append with {@link #addUrl}.
	 */
	public List<Edi3ExtraUrl> findUrls() {
		if (Urls == null) {
			Urls = new ArrayList<>();
		}
		return Urls;
	}

	/**
	 * The link with this id, or {@code null}.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraUrl findUrl(String extra, int... index) {
		if (extra == null || Urls == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Urls.size()) {
			if (extra.equalsIgnoreCase(Urls.get(i).getExtra())) {
				if (findindex <= 0) {
					return Urls.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Stores a link under this id. An existing entry with the same id is overwritten. The PDF prints it as a clickable caption.
	 *
	 * @param extra The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param url       The URL.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraUrl setUrl(String extra, String text, String url, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraUrl feature = findUrl(extra);
		if (feature == null) {
			feature = new Edi3ExtraUrl();
			findUrls().add(feature);
		}
		feature.setExtra(extra);
		feature.setText(text);
		feature.setUrl(url);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Appends another link, even when this id is already used.
	 *
	 * @param extra The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param url       The URL.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraUrl addUrl(String extra, String text, String url, int... sort) {
		if (extra == null) {
			return null;
		}
		Edi3ExtraUrl feature = new Edi3ExtraUrl();
		findUrls().add(feature);
		feature.setExtra(extra);
		feature.setText(text);
		feature.setUrl(url);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The extra with this id, from any of the six lists. Use this when you know the id but not whether it was stored as text, id, value, date, amount or URL. Returns {@code null} when nothing matches. The id match ignores case.
	 *
	 * @param extra The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3Extra find(String extra, int... index) {
		if (extra == null || Amounts == null) {
			return null;
		}
		int i;
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		i = -1;
		while (++i < Texts.size()) {
			if (extra.equalsIgnoreCase(Texts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Texts.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Ids.size()) {
			if (extra.equalsIgnoreCase(Ids.get(i).getExtra())) {
				if (findindex <= 0) {
					return Ids.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Values.size()) {
			if (extra.equalsIgnoreCase(Values.get(i).getExtra())) {
				if (findindex <= 0) {
					return Values.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Dates.size()) {
			if (extra.equalsIgnoreCase(Dates.get(i).getExtra())) {
				if (findindex <= 0) {
					return Dates.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Amounts.size()) {
			if (extra.equalsIgnoreCase(Amounts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Amounts.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Urls.size()) {
			if (extra.equalsIgnoreCase(Urls.get(i).getExtra())) {
				if (findindex <= 0) {
					return Urls.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Checks every extra in these lists.
	 * Each extra needs an id. An amount is an error when {@code withamounts} is {@code false},
	 * because parties, taxes and parent references cannot carry money.
	 * Returns a map that is empty when everything is valid. Keys are field paths. Values are translation keys.
	 *
	 * @param edi         The message, passed on to each extra.
	 * @param withamounts {@code true} on a message or a line, {@code false} on a party, a tax or a parent reference.
	 * @param path        Prefix of the field names, for example {@code Items_0_Extras_}.
	 */
	public Map<String, Object> check(Edi3 edi, boolean withamounts, String path) {
		Map<String, Object> errors = new HashMap<>();
		if (Texts != null && !Texts.isEmpty()) {
			errors.putAll(checkExtra(edi, Texts, path + "_Texts"));
		}
		if (Ids != null && !Ids.isEmpty()) {
			errors.putAll(checkExtra(edi, Ids, path + "_Ids"));
		}
		if (Values != null && !Values.isEmpty()) {
			errors.putAll(checkExtra(edi, Values, path + "_Values"));
		}
		if (Dates != null && !Dates.isEmpty()) {
			errors.putAll(checkExtra(edi, Dates, path + "_Dates"));
		}
		if (Amounts != null && !Amounts.isEmpty()) {
			if (!withamounts) {
				errors.put(path + "Amounts", "${ErrorMismatch}");
			} else {
				errors.putAll(checkExtra(edi, Amounts, path + "_Amounts"));
			}
		}
		if (Urls != null && !Urls.isEmpty()) {
			errors.putAll(checkExtra(edi, Urls, path + "_Urls"));
		}
		return errors;
	}

	/**
	 * Checks one of the six lists. A missing entry is reported. Each entry is checked on its own.
	 *
	 * @param edi      The message.
	 * @param features The list to check.
	 * @param path     Prefix of the field names for this list.
	 */
	protected Map<String, Object> checkExtra(Edi3 edi, List<? extends Edi3Extra> features, String path) {
		Map<String, Object> errors = new HashMap<>();
		int i = -1;
		while (++i < features.size()) {
			if (features.get(i) == null) {
				errors.put(path + i, "${ErrorMissing}");
			} else {
				errors.putAll(features.get(i).check(edi, path + i + "_"));
			}
		}
		return errors;
	}

	/**
	 * {@code true} when every list is missing or empty.
	 * The parent then treats the extras as absent and {@code getExtras()} returns {@code null}.
	 */
	public boolean isEmpty() {
		return (Texts == null || Texts.isEmpty()) && (Ids == null || Ids.isEmpty()) && (Values == null || Values.isEmpty()) && (Dates == null || Dates.isEmpty()) && (Amounts == null || Amounts.isEmpty()) && (Urls == null || Urls.isEmpty());
	}

	/**
	 * Drops empty extras and extras without an id, and assigns a sort position to each remaining one.
	 * Positions that collide are moved up until they are unique.
	 *
	 * @param export When {@code true}, extras whose id starts with {@link Edi3Extra#PREFIXINTERNAL} are removed.
	 *               Pass {@code true} on the copy you send.
	 */
	public void normalize(boolean export) {
		int maxsort = 0;
		Set<Integer> sorts = new HashSet<>();
		if (Texts != null) {
			maxsort = normalizeExtra(export, Texts, maxsort, sorts);
			if (Texts.isEmpty()) {
				Texts = null;
			}
		}
		if (Ids != null) {
			maxsort = normalizeExtra(export, Ids, maxsort, sorts);
			if (Ids.isEmpty()) {
				Ids = null;
			}
		}
		if (Values != null) {
			maxsort = normalizeExtra(export, Values, maxsort, sorts);
			if (Values.isEmpty()) {
				Values = null;
			}
		}
		if (Dates != null) {
			maxsort = normalizeExtra(export, Dates, maxsort, sorts);
			if (Dates.isEmpty()) {
				Dates = null;
			}
		}
		if (Amounts != null) {
			maxsort = normalizeExtra(export, Amounts, maxsort, sorts);
			if (Amounts.isEmpty()) {
				Amounts = null;
			}
		}
		if (Urls != null) {
			maxsort = normalizeExtra(export, Urls, maxsort, sorts);
			if (Urls.isEmpty()) {
				Urls = null;
			}
		}
	}

	/**
	 * Drops empty entries from one list and gives each remaining entry a unique sort position.
	 * Returns the highest position used, so the next list can continue after it.
	 *
	 * @param export   When {@code true}, an id that starts with {@link Edi3Extra#PREFIXINTERNAL} is dropped.
	 * @param features The list to clean.
	 * @param maxsort  Highest position already assigned.
	 * @param sorts    Positions already used.
	 */
	protected int normalizeExtra(boolean export, List<? extends Edi3Extra> features, int maxsort, Set<Integer> sorts) {
		int i = features.size();
		while (--i >= 0) {
			if (features.get(i) == null || features.get(i).getExtra() == null || features.get(i).isEmpty() || (export && features.get(i).getExtra().startsWith(Edi3Extra.PREFIXINTERNAL))) {
				features.remove(i);
			} else {
				if (features.get(i).getSort() != 0) {
					while (sorts.contains(features.get(i).getSort())) {
						features.get(i).setSort(features.get(i).getSort() + 1);
					}
				} else {
					features.get(i).setSort(maxsort + 1);
				}
				sorts.add(features.get(i).getSort());
				if (maxsort < features.get(i).getSort()) {
					maxsort = features.get(i).getSort();
				}
			}
		}
		return maxsort;
	}

	/**
	 * Deep copy of every list. Empty entries are left out. Changing the copy does not change this container.
	 */
	@Override
	public Edi3Extras clone() {
		Edi3Extras result = new Edi3Extras();
		if (Texts != null) {
			int i = -1;
			while (++i < Texts.size() && !Texts.get(i).isEmpty()) {
				if (Texts.get(i) != null) {
					result.findTexts().add(Texts.get(i).clone());
				}
			}
		}
		if (Ids != null) {
			int i = -1;
			while (++i < Ids.size()) {
				if (Ids.get(i) != null && !Ids.get(i).isEmpty()) {
					result.findIds().add(Ids.get(i).clone());
				}
			}
		}
		if (Values != null) {
			int i = -1;
			while (++i < Values.size()) {
				if (Values.get(i) != null && !Values.get(i).isEmpty()) {
					result.findValues().add(Values.get(i).clone());
				}
			}
		}
		if (Dates != null) {
			int i = -1;
			while (++i < Dates.size()) {
				if (Dates.get(i) != null && !Dates.get(i).isEmpty()) {
					result.findDates().add(Dates.get(i).clone());
				}
			}
		}
		if (Amounts != null) {
			int i = -1;
			while (++i < Amounts.size()) {
				if (Amounts.get(i) != null && !Amounts.get(i).isEmpty()) {
					result.findAmounts().add(Amounts.get(i).clone());
				}
			}
		}
		if (Urls != null) {
			int i = -1;
			while (++i < Urls.size()) {
				if (Urls.get(i) != null && !Urls.get(i).isEmpty()) {
					result.findUrls().add(Urls.get(i).clone());
				}
			}
		}
		return result;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * One-line label for logs: the extras of each list, separated by {@code /}.
	 */
	@Override
	public String toString() {
		StringBuilder o = new StringBuilder();
		if (Texts != null && !Texts.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Texts.size());
			o.append(" Texts");
		}
		if (Ids != null && !Ids.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Ids.size());
			o.append(" IDs");
		}
		if (Values != null && !Values.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Values.size());
			o.append(" Values");
		}
		if (Dates != null && !Dates.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Dates.size());
			o.append(" Dates");
		}
		if (Amounts != null && !Amounts.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Amounts.size());
			o.append(" Amounts");
		}
		if (Urls != null && !Urls.isEmpty()) {
			if (o.length() > 0) {
				o.append(" / ");
			}
			o.append(Urls.size());
			o.append(" URLs");
		}
		return o.toString();
	}
}
