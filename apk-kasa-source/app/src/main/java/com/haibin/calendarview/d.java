package com.haibin.calendarview;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: LunarCalendar.java */
/* JADX INFO: loaded from: classes2.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static String[] f9401a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static String[] f9402b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static String[] f9403c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static String[] f9404d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, String[]> f9405e = new HashMap();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static String[] f9406f = null;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    @SuppressLint({"UseSparseArrays"})
    private static final Map<Integer, String[]> f9407g = new HashMap();

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f9408h = {19416, 19168, 42352, 21717, 53856, 55632, 91476, 22176, 39632, 21970, 19168, 42422, 42192, 53840, 119381, 46400, 54944, 44450, 38320, 84343, 18800, 42160, 46261, 27216, 27968, 109396, 11104, 38256, 21234, 18800, 25958, 54432, 59984, 28309, 23248, 11104, 100067, 37600, 116951, 51536, 54432, 120998, 46416, 22176, 107956, 9680, 37584, 53938, 43344, 46423, 27808, 46416, 86869, 19872, 42416, 83315, 21168, 43432, 59728, 27296, 44710, 43856, 19296, 43748, 42352, 21088, 62051, 55632, 23383, 22176, 38608, 19925, 19152, 42192, 54484, 53840, 54616, 46400, 46752, 103846, 38320, 18864, 43380, 42160, 45690, 27216, 27968, 44870, 43872, 38256, 19189, 18800, 25776, 29859, 59984, 27480, 21952, 43872, 38613, 37600, 51552, 55636, 54432, 55888, 30034, 22176, 43959, 9680, 37584, 51893, 43344, 46240, 47780, 44368, 21977, 19360, 42416, 86390, 21168, 43312, 31060, 27296, 44368, 23378, 19296, 42726, 42208, 53856, 60005, 54576, 23200, 30371, 38608, 19195, 19152, 42192, 118966, 53840, 54560, 56645, 46496, 22224, 21938, 18864, 42359, 42160, 43600, 111189, 27936, 44448, 84835, 37744, 18936, 18800, 25776, 92326, 59984, 27424, 108228, 43744, 41696, 53987, 51552, 54615, 54432, 55888, 23893, 22176, 42704, 21972, 21200, 43448, 43344, 46240, 46758, 44368, 21920, 43940, 42416, 21168, 45683, 26928, 29495, 27296, 44368, 84821, 19296, 42352, 21732, 53600, 59752, 54560, 55968, 92838, 22224, 19168, 43476, 41680, 53584, 62034, 54560};

    private static String a(int i11, int i12, int i13) {
        return i11 + f(i12, i13);
    }

    public static int b(int i11, int i12) {
        return (f9408h[i11 + (-1900)] & (65536 >> i12)) == 0 ? 29 : 30;
    }

    private static String c(int i11, int i12, int i13) {
        Map<Integer, String[]> map = f9407g;
        if (!map.containsKey(Integer.valueOf(i11))) {
            map.put(Integer.valueOf(i11), j.j(i11));
        }
        String[] strArr = map.get(Integer.valueOf(i11));
        String str = i11 + f(i12, i13);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    private static String d(int i11, int i12, int i13) {
        Map<Integer, String[]> map = f9405e;
        if (!map.containsKey(Integer.valueOf(i11))) {
            map.put(Integer.valueOf(i11), e(i11));
        }
        String[] strArr = map.get(Integer.valueOf(i11));
        String str = i11 + f(i12, i13);
        for (String str2 : strArr) {
            if (str2.contains(str)) {
                return str2.replace(str, "");
            }
        }
        return "";
    }

    private static String[] e(int i11) {
        String[] strArr = new String[3];
        java.util.Calendar calendar = java.util.Calendar.getInstance();
        calendar.set(i11, 4, 1);
        int i12 = (7 - calendar.get(7)) + 1;
        if (i12 == 7) {
            strArr[0] = a(i11, 5, i12 + 1) + f9404d[0];
        } else {
            strArr[0] = a(i11, 5, i12 + 7 + 1) + f9404d[0];
        }
        calendar.set(i11, 5, 1);
        int i13 = (7 - calendar.get(7)) + 1;
        if (i13 == 7) {
            strArr[1] = a(i11, 6, i13 + 7 + 1) + f9404d[1];
        } else {
            strArr[1] = a(i11, 6, i13 + 7 + 7 + 1) + f9404d[1];
        }
        calendar.set(i11, 10, 1);
        int i14 = (7 - calendar.get(7)) + 1;
        if (i14 <= 2) {
            strArr[2] = a(i11, 11, i14 + 21 + 5) + f9404d[2];
        } else {
            strArr[2] = a(i11, 11, i14 + 14 + 5) + f9404d[2];
        }
        return strArr;
    }

    private static String f(int i11, int i12) {
        String strValueOf;
        Object objValueOf;
        StringBuilder sb2 = new StringBuilder();
        if (i11 >= 10) {
            strValueOf = String.valueOf(i11);
        } else {
            strValueOf = "0" + i11;
        }
        sb2.append(strValueOf);
        if (i12 >= 10) {
            objValueOf = Integer.valueOf(i12);
        } else {
            objValueOf = "0" + i12;
        }
        sb2.append(objValueOf);
        return sb2.toString();
    }

    private static String g(int i11, int i12, int i13) {
        if (i12 == 12 && i13 == b(i11, i12)) {
            return f9402b[0];
        }
        String strF = f(i12, i13);
        for (String str : f9402b) {
            if (str.contains(strF)) {
                return str.replace(strF, "");
            }
        }
        return "";
    }

    private static String h(int i11, int i12) {
        String strF = f(i11, i12);
        for (String str : f9406f) {
            if (str.contains(strF)) {
                return str.replace(strF, "");
            }
        }
        return "";
    }

    static void i(Context context) {
        if (f9401a != null) {
            return;
        }
        k.a(context);
        j.n(context);
        f9401a = context.getResources().getStringArray(f.lunar_first_of_month);
        f9402b = context.getResources().getStringArray(f.tradition_festival);
        f9403c = context.getResources().getStringArray(f.lunar_str);
        f9404d = context.getResources().getStringArray(f.special_festivals);
        f9406f = context.getResources().getStringArray(f.solar_festival);
    }

    private static String j(int i11, int i12, int i13) {
        return i12 == 1 ? k(i11, i13) : f9403c[i12 - 1];
    }

    private static String k(int i11, int i12) {
        if (i12 != 1) {
            return f9401a[i11 - 1];
        }
        return "闰" + f9401a[i11 - 1];
    }

    public static void l(Calendar calendar) {
        int year = calendar.getYear();
        int month = calendar.getMonth();
        int day = calendar.getDay();
        calendar.setWeekend(b.G(calendar));
        calendar.setWeek(b.t(calendar));
        Calendar calendar2 = new Calendar();
        calendar.setLunarCalendar(calendar2);
        int[] iArrC = e.c(year, month, day);
        calendar2.setYear(iArrC[0]);
        calendar2.setMonth(iArrC[1]);
        calendar2.setDay(iArrC[2]);
        calendar.setLeapYear(b.D(year));
        if (iArrC[3] == 1) {
            calendar.setLeapMonth(iArrC[1]);
            calendar2.setLeapMonth(iArrC[1]);
        }
        String strC = c(year, month, day);
        String strH = h(month, day);
        String strG = g(iArrC[0], iArrC[1], iArrC[2]);
        String strJ = j(iArrC[1], iArrC[2], iArrC[3]);
        if (TextUtils.isEmpty(strH)) {
            strH = d(year, month, day);
        }
        calendar.setSolarTerm(strC);
        calendar.setGregorianFestival(strH);
        calendar.setTraditionFestival(strG);
        calendar2.setTraditionFestival(strG);
        calendar2.setSolarTerm(strC);
        if (!TextUtils.isEmpty(strC)) {
            calendar.setLunar(strC);
        } else if (!TextUtils.isEmpty(strH)) {
            calendar.setLunar(strH);
        } else if (TextUtils.isEmpty(strG)) {
            calendar.setLunar(strJ);
        } else {
            calendar.setLunar(strG);
        }
        calendar2.setLunar(strJ);
    }
}
