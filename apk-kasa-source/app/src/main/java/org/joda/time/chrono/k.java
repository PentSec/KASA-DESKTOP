package org.joda.time.chrono;

import java.text.DateFormatSymbols;
import java.util.Comparator;
import java.util.Locale;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;
import org.joda.time.DateTimeFieldType;
import org.joda.time.IllegalFieldValueException;

/* JADX INFO: compiled from: GJLocaleSymbols.java */
/* JADX INFO: loaded from: classes8.dex */
class k {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static ConcurrentMap<Locale, k> f85583p = new ConcurrentHashMap();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String[] f85584a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String[] f85585b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String[] f85586c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final String[] f85587d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final String[] f85588e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final String[] f85589f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final TreeMap<String, Integer> f85590g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TreeMap<String, Integer> f85591h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final TreeMap<String, Integer> f85592i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final int f85593j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final int f85594k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final int f85595l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final int f85596m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f85597n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final int f85598o;

    private k(Locale locale) {
        DateFormatSymbols dateFormatSymbolsD = org.joda.time.c.d(locale);
        this.f85584a = dateFormatSymbolsD.getEras();
        this.f85585b = u(dateFormatSymbolsD.getWeekdays());
        this.f85586c = u(dateFormatSymbolsD.getShortWeekdays());
        this.f85587d = v(dateFormatSymbolsD.getMonths());
        this.f85588e = v(dateFormatSymbolsD.getShortMonths());
        this.f85589f = dateFormatSymbolsD.getAmPmStrings();
        Integer[] numArr = new Integer[13];
        for (int i11 = 0; i11 < 13; i11++) {
            numArr[i11] = Integer.valueOf(i11);
        }
        Comparator comparator = String.CASE_INSENSITIVE_ORDER;
        TreeMap<String, Integer> treeMap = new TreeMap<>((Comparator<? super String>) comparator);
        this.f85590g = treeMap;
        b(treeMap, this.f85584a, numArr);
        if ("en".equals(locale.getLanguage())) {
            treeMap.put("BCE", numArr[0]);
            treeMap.put("CE", numArr[1]);
        }
        TreeMap<String, Integer> treeMap2 = new TreeMap<>((Comparator<? super String>) comparator);
        this.f85591h = treeMap2;
        b(treeMap2, this.f85585b, numArr);
        b(treeMap2, this.f85586c, numArr);
        a(treeMap2, 1, 7, numArr);
        TreeMap<String, Integer> treeMap3 = new TreeMap<>((Comparator<? super String>) comparator);
        this.f85592i = treeMap3;
        b(treeMap3, this.f85587d, numArr);
        b(treeMap3, this.f85588e, numArr);
        a(treeMap3, 1, 12, numArr);
        this.f85593j = q(this.f85584a);
        this.f85594k = q(this.f85585b);
        this.f85595l = q(this.f85586c);
        this.f85596m = q(this.f85587d);
        this.f85597n = q(this.f85588e);
        this.f85598o = q(this.f85589f);
    }

    private static void a(TreeMap<String, Integer> treeMap, int i11, int i12, Integer[] numArr) {
        while (i11 <= i12) {
            treeMap.put(String.valueOf(i11).intern(), numArr[i11]);
            i11++;
        }
    }

    private static void b(TreeMap<String, Integer> treeMap, String[] strArr, Integer[] numArr) {
        int length = strArr.length;
        while (true) {
            length--;
            if (length < 0) {
                return;
            }
            String str = strArr[length];
            if (str != null) {
                treeMap.put(str, numArr[length]);
            }
        }
    }

    static k h(Locale locale) {
        if (locale == null) {
            locale = Locale.getDefault();
        }
        k kVar = f85583p.get(locale);
        if (kVar != null) {
            return kVar;
        }
        k kVar2 = new k(locale);
        k kVarPutIfAbsent = f85583p.putIfAbsent(locale, kVar2);
        return kVarPutIfAbsent != null ? kVarPutIfAbsent : kVar2;
    }

    private static int q(String[] strArr) {
        int length;
        int length2 = strArr.length;
        int i11 = 0;
        while (true) {
            length2--;
            if (length2 < 0) {
                return i11;
            }
            String str = strArr[length2];
            if (str != null && (length = str.length()) > i11) {
                i11 = length;
            }
        }
    }

    private static String[] u(String[] strArr) {
        String[] strArr2 = new String[8];
        int i11 = 1;
        while (i11 < 8) {
            strArr2[i11] = strArr[i11 < 7 ? i11 + 1 : 1];
            i11++;
        }
        return strArr2;
    }

    private static String[] v(String[] strArr) {
        String[] strArr2 = new String[13];
        for (int i11 = 1; i11 < 13; i11++) {
            strArr2[i11] = strArr[i11 - 1];
        }
        return strArr2;
    }

    public int c(String str) {
        Integer num = this.f85591h.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalFieldValueException(DateTimeFieldType.dayOfWeek(), str);
    }

    public String d(int i11) {
        return this.f85586c[i11];
    }

    public String e(int i11) {
        return this.f85585b[i11];
    }

    public int f(String str) {
        Integer num = this.f85590g.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalFieldValueException(DateTimeFieldType.era(), str);
    }

    public String g(int i11) {
        return this.f85584a[i11];
    }

    public int i() {
        return this.f85595l;
    }

    public int j() {
        return this.f85594k;
    }

    public int k() {
        return this.f85593j;
    }

    public int l() {
        return this.f85598o;
    }

    public int m() {
        return this.f85597n;
    }

    public int n() {
        return this.f85596m;
    }

    public int o(String str) {
        String[] strArr = this.f85589f;
        int length = strArr.length;
        do {
            length--;
            if (length < 0) {
                throw new IllegalFieldValueException(DateTimeFieldType.halfdayOfDay(), str);
            }
        } while (!strArr[length].equalsIgnoreCase(str));
        return length;
    }

    public String p(int i11) {
        return this.f85589f[i11];
    }

    public int r(String str) {
        Integer num = this.f85592i.get(str);
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalFieldValueException(DateTimeFieldType.monthOfYear(), str);
    }

    public String s(int i11) {
        return this.f85588e[i11];
    }

    public String t(int i11) {
        return this.f85587d[i11];
    }
}
