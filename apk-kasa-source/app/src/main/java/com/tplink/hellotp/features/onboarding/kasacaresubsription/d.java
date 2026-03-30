package com.tplink.hellotp.features.onboarding.kasacaresubsription;

import java.util.Comparator;
import java.util.Currency;
import java.util.Locale;
import java.util.SortedMap;
import java.util.TreeMap;

/* JADX INFO: compiled from: KCCurrencySymbolUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static SortedMap<Currency, Locale> f19151a = new TreeMap(new a());

    /* JADX INFO: compiled from: KCCurrencySymbolUtils.java */
    class a implements Comparator<Currency> {
        a() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(Currency currency, Currency currency2) {
            return currency.getCurrencyCode().compareTo(currency2.getCurrencyCode());
        }
    }

    static {
        for (Locale locale : Locale.getAvailableLocales()) {
            try {
                f19151a.put(Currency.getInstance(locale), locale);
            } catch (Exception unused) {
            }
        }
    }

    public static String a(String str) {
        Currency currency = Currency.getInstance(str);
        try {
            return currency.getSymbol(f19151a.get(currency));
        } catch (Exception unused) {
            return "$";
        }
    }
}
