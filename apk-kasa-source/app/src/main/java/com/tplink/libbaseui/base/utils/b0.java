package com.tplink.libbaseui.base.utils;

import java.sql.Timestamp;
import java.util.Calendar;
import java.util.Date;

/* JADX INFO: compiled from: TimestampUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b0 {
    public static int a(Timestamp timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(timestamp.getTime()));
        return calendar.get(5);
    }

    public static int b(Timestamp timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(timestamp.getTime()));
        return calendar.get(2);
    }

    public static int c(Timestamp timestamp) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date(timestamp.getTime()));
        return calendar.get(1);
    }

    public static boolean d(Timestamp timestamp, Timestamp timestamp2) {
        return ((long) (c(timestamp) - c(timestamp2))) == 0 && ((long) (b(timestamp) - b(timestamp2))) == 0 && ((long) (a(timestamp) - a(timestamp2))) == 0;
    }

    public static boolean e(Timestamp timestamp) {
        return d(new Timestamp(System.currentTimeMillis()), timestamp);
    }

    public static boolean f(Timestamp timestamp) {
        Timestamp timestamp2 = new Timestamp(System.currentTimeMillis());
        return ((long) (c(timestamp2) - c(timestamp))) == 0 && ((long) (b(timestamp2) - b(timestamp))) == 0 && ((long) (a(timestamp2) - a(timestamp))) == 1;
    }
}
