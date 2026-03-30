package com.tplink.common;

import java.util.Calendar;

/* JADX INFO: compiled from: DateUtil.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static int a(Calendar calendar) {
        return calendar.get(5);
    }

    public static int b(int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.set(2, i11 - 1);
        calendar.set(5, 1);
        calendar.roll(5, -1);
        return calendar.get(5);
    }

    public static int c(Calendar calendar) {
        return calendar.get(7) - 1;
    }

    public static int d(Calendar calendar) {
        return calendar.get(2) + 1;
    }

    public static Calendar e(int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(calendar.getTimeInMillis() + ((long) (i11 * 24 * 3600 * 1000)));
        return calendar;
    }

    public static int f(Calendar calendar) {
        return calendar.get(1);
    }

    public static boolean g(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }
}
