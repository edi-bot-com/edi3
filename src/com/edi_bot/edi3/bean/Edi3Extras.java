package com.edi_bot.edi3.bean;

import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

/**
 * The extra data of a parent-object.
 *
 * @author Copyright phitera.com, All rights reserved.
 */
public class Edi3Extras {
	/**
	 * The list of texts.
	 */
	private List<Edi3ExtraText> Texts = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of texts.
	 */
	public List<Edi3ExtraText> getTexts() {
		if (Texts != null && Texts.isEmpty()) {
			return null;
		}
		return Texts;
	}

	/**
	 * The list of texts.
	 */
	public List<Edi3ExtraText> findTexts() {
		if (Texts == null) {
			Texts = new ArrayList<>();
		}
		return Texts;
	}

	/**
	 * Find a text using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraText findText(String featureid, int... index) {
		if (featureid == null || Texts == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Texts.size()) {
			if (featureid.equalsIgnoreCase(Texts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Texts.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets a text. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraText setText(String featureid, String text, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraText feature = findText(featureid);
		if (feature == null) {
			feature = new Edi3ExtraText();
			findTexts().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds a text.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraText addText(String featureid, String text, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraText feature = new Edi3ExtraText();
		findTexts().add(feature);
		feature.setExtra(featureid);
		feature.setText(text);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The list of IDs.
	 */
	private List<Edi3ExtraId> Ids = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of IDs.
	 */
	public List<Edi3ExtraId> getIds() {
		if (Ids != null && Ids.isEmpty()) {
			return null;
		}
		return Ids;
	}

	/**
	 * The list of IDs.
	 */
	public List<Edi3ExtraId> findIds() {
		if (Ids == null) {
			Ids = new ArrayList<>();
		}
		return Ids;
	}

	/**
	 * Find an ID using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraId findId(String featureid, int... index) {
		if (featureid == null || Ids == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Ids.size()) {
			if (featureid.equalsIgnoreCase(Ids.get(i).getExtra())) {
				if (findindex <= 0) {
					return Ids.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets an ID. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param id        The identification.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraId setId(String featureid, String text, String id, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraId feature = findId(featureid);
		if (feature == null) {
			feature = new Edi3ExtraId();
			findIds().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setId(id);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds an ID.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param id        The identification.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraId addId(String featureid, String text, String id, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraId feature = new Edi3ExtraId();
		findIds().add(feature);
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setId(id);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The list of values.
	 */
	private List<Edi3ExtraValue> Values = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of values.
	 */
	public List<Edi3ExtraValue> getValues() {
		if (Values != null && Values.isEmpty()) {
			return null;
		}
		return Values;
	}

	/**
	 * The list of values.
	 */
	public List<Edi3ExtraValue> findValues() {
		if (Values == null) {
			Values = new ArrayList<>();
		}
		return Values;
	}

	/**
	 * Find a value using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraValue findValue(String featureid, int... index) {
		if (featureid == null || Values == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Values.size()) {
			if (featureid.equalsIgnoreCase(Values.get(i).getExtra())) {
				if (findindex <= 0) {
					return Values.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets a value. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param value     The value.
	 * @param unit      The unit. If a fixed unit from {@link Edi3Item} is used, the defined unit is assumed.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraValue setValue(String featureid, String text, double value, String unit, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraValue feature = findValue(featureid);
		if (feature == null) {
			feature = new Edi3ExtraValue();
			findValues().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setValue(value);
		feature.setUnit(unit);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds a value.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param value     The value.
	 * @param unit      The unit. If a fixed unit from {@link Edi3Item} is used, the defined unit is assumed.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraValue addValue(String featureid, String text, double value, String unit, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraValue feature = new Edi3ExtraValue();
		findValues().add(feature);
		feature.setExtra(featureid);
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
	 * The list of dates.
	 */
	private List<Edi3ExtraDate> Dates = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of dates.
	 */
	public List<Edi3ExtraDate> getDates() {
		if (Dates != null && Dates.isEmpty()) {
			return null;
		}
		return Dates;
	}

	/**
	 * The list of dates. Never null.
	 */
	public List<Edi3ExtraDate> findDates() {
		if (Dates == null) {
			Dates = new ArrayList<>();
		}
		return Dates;
	}

	/**
	 * Find a date using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraDate findDate(String featureid, int... index) {
		if (featureid == null || Dates == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Dates.size()) {
			if (featureid.equalsIgnoreCase(Dates.get(i).getExtra())) {
				if (findindex <= 0) {
					return Dates.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets a date. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param date      The date.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraDate setDate(String featureid, String text, Calendar date, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraDate feature = findDate(featureid);
		if (feature == null) {
			feature = new Edi3ExtraDate();
			findDates().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setDate(date);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds a date.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param date      The amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraDate addDate(String featureid, String text, Calendar date, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraDate feature = new Edi3ExtraDate();
		findDates().add(feature);
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setDate(date);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * The list of amounts. Amounts are only allowed when the message type contains monetary amounts and when the
	 * parent-object is {@link Edi3} or {@link Edi3Item}.
	 */
	private List<Edi3ExtraAmount> Amounts = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of amounts. Amounts are only allowed when the message type contains monetary amounts and when the
	 * parent-object is {@link Edi3} or {@link Edi3Item}.
	 */
	public List<Edi3ExtraAmount> getAmounts() {
		if (Amounts != null && Amounts.isEmpty()) {
			return null;
		}
		return Amounts;
	}

	/**
	 * The list of amounts. Amounts are only allowed when the message type contains monetary amounts and when the
	 * parent-object is {@link Edi3} or {@link Edi3Item}. Never null.
	 */
	public List<Edi3ExtraAmount> findAmounts() {
		if (Amounts == null) {
			Amounts = new ArrayList<>();
		}
		return Amounts;
	}

	/**
	 * Find an amount using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraAmount findAmount(String featureid, int... index) {
		if (featureid == null || Amounts == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Amounts.size()) {
			if (featureid.equalsIgnoreCase(Amounts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Amounts.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets an amount. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param amount    The amount.
	 * @param taxid     The id of the tax to apply to this amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraAmount setAmount(String featureid, String text, double amount, String taxid, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraAmount feature = findAmount(featureid);
		if (feature == null) {
			feature = new Edi3ExtraAmount();
			findAmounts().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setAmount(amount);
		feature.setTaxId(taxid);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds an amount.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param amount    The amount.
	 * @param taxid     The id of the tax to apply to this amount.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraAmount addAmount(String featureid, String text, double amount, String taxid, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraAmount feature = new Edi3ExtraAmount();
		findAmounts().add(feature);
		feature.setExtra(featureid);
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
	 * The list of URLs.
	 */
	private List<Edi3ExtraUrl> Urls = null; // Don't use "= new ArrayList<>()" for JSON might fill it with "null" anyway

	/**
	 * The list of URLs.
	 */
	public List<Edi3ExtraUrl> getUrls() {
		if (Urls != null && Urls.isEmpty()) {
			return null;
		}
		return Urls;
	}

	/**
	 * The list of URLs. Never null.
	 */
	public List<Edi3ExtraUrl> findUrls() {
		if (Urls == null) {
			Urls = new ArrayList<>();
		}
		return Urls;
	}

	/**
	 * Find a URL using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3ExtraUrl findUrl(String featureid, int... index) {
		if (featureid == null || Urls == null) {
			return null;
		}
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		int i = -1;
		while (++i < Urls.size()) {
			if (featureid.equalsIgnoreCase(Urls.get(i).getExtra())) {
				if (findindex <= 0) {
					return Urls.get(i);
				}
				findindex--;
			}
		}
		return null;
	}

	/**
	 * Sets a URL. If the ID of the feature exists, it will be replaced, otherwise this feature is added.
	 *
	 * @param featureid The ID of the feature to set (case-insensitive).
	 * @param text      The verbal description of this feature.
	 * @param url       The URL.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraUrl setUrl(String featureid, String text, String url, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraUrl feature = findUrl(featureid);
		if (feature == null) {
			feature = new Edi3ExtraUrl();
			findUrls().add(feature);
		}
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setUrl(url);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	/**
	 * Adds a URL.
	 *
	 * @param featureid The ID of the feature to add.
	 * @param text      The verbal description of this feature.
	 * @param url       The URL.
	 * @param sort      The (optional) index of this feature in the sequence in ascending order.
	 */
	public Edi3ExtraUrl addUrl(String featureid, String text, String url, int... sort) {
		if (featureid == null) {
			return null;
		}
		Edi3ExtraUrl feature = new Edi3ExtraUrl();
		findUrls().add(feature);
		feature.setExtra(featureid);
		feature.setText(text);
		feature.setUrl(url);
		if (sort != null && sort.length > 0 && sort[0] > 0) {
			feature.setSort(sort[0]);
		}
		return feature;
	}

	// - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - - -

	/**
	 * Find a feature over all included features using the ID of the feature and the optional index.
	 *
	 * @param featureid The ID of the feature to find (case-insensitive).
	 * @param index     If there are several candidates, return the candidate at this index (starting at 0).
	 */
	public Edi3Extra find(String featureid, int... index) {
		if (featureid == null || Amounts == null) {
			return null;
		}
		int i;
		int findindex = (index == null || index.length == 0 ? 0 : index[0]);
		i = -1;
		while (++i < Texts.size()) {
			if (featureid.equalsIgnoreCase(Texts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Texts.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Ids.size()) {
			if (featureid.equalsIgnoreCase(Ids.get(i).getExtra())) {
				if (findindex <= 0) {
					return Ids.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Values.size()) {
			if (featureid.equalsIgnoreCase(Values.get(i).getExtra())) {
				if (findindex <= 0) {
					return Values.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Dates.size()) {
			if (featureid.equalsIgnoreCase(Dates.get(i).getExtra())) {
				if (findindex <= 0) {
					return Dates.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Amounts.size()) {
			if (featureid.equalsIgnoreCase(Amounts.get(i).getExtra())) {
				if (findindex <= 0) {
					return Amounts.get(i);
				}
				findindex--;
			}
		}
		i = -1;
		while (++i < Urls.size()) {
			if (featureid.equalsIgnoreCase(Urls.get(i).getExtra())) {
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
	 * Checks this Object and returns all fieldnames, with an error, if something is not valid.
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
				errors.put(path + "Amounts", "${Edi3ErrorMismatch}");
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
	 * Normalizes this list of features.
	 */
	protected Map<String, Object> checkExtra(Edi3 edi, List<? extends Edi3Extra> features, String path) {
		Map<String, Object> errors = new HashMap<>();
		int i = -1;
		while (++i < features.size()) {
			if (features.get(i) == null) {
				errors.put(path + i, "${Edi3ErrorMissing}");
			} else {
				errors.putAll(features.get(i).check(edi, path + i + "_"));
			}
		}
		return errors;
	}

	/**
	 * If "true", this Object is empty.
	 */
	public boolean isEmpty() {
		return (Texts == null || Texts.isEmpty()) && (Ids == null || Ids.isEmpty()) && (Values == null || Values.isEmpty()) && (Dates == null || Dates.isEmpty()) && (Amounts == null || Amounts.isEmpty()) && (Urls == null || Urls.isEmpty());
	}

	/**
	 * Normalizes this object.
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
	 * Normalizes this list of features.
	 */
	protected int normalizeExtra(boolean export, List<? extends Edi3Extra> features, int maxsort, Set<Integer> sorts) {
		int i = features.size();
		while (--i >= 0) {
			if (features.get(i) == null || features.get(i).getExtra() == null || features.get(i).isEmpty() || (export && features.get(i).getExtra().startsWith(Edi3Extra.EXTRAINTERNAL))) {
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
	 * Clones this.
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
	 * Returns the name of this bean (may contain '${...}').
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
