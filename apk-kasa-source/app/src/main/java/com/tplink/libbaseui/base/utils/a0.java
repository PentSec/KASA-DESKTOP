package com.tplink.libbaseui.base.utils;

import com.tplink.libtpmediastatistics.SSLClient;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a0 {
    private static long a(long j11) {
        return Long.toString(j11).length() == 10 ? j11 * 1000 : j11;
    }

    public static String b(int i11) {
        String str = i11 + ":00";
        if (i11 >= 10) {
            return str;
        }
        return 0 + str;
    }

    public static String c(String str) {
        if (str == null) {
            return "";
        }
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        if (strArrSplit.length == 2) {
            String[] strArrSplit2 = strArrSplit[1].split(SSLClient.COLON);
            if (strArrSplit2.length == 3) {
                return strArrSplit2[0] + SSLClient.COLON + strArrSplit2[1];
            }
        }
        return "";
    }

    public static long d() {
        return System.currentTimeMillis();
    }

    public static long e(long j11, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j11);
        calendar.set(11, 23);
        calendar.set(12, 59);
        calendar.set(13, 59);
        return calendar.getTimeInMillis();
    }

    public static long f(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static long g(long j11, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j11);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static int h(long j11) {
        return w(j11).get(2);
    }

    public static String i(Date date) {
        Calendar calendar = Calendar.getInstance(TimeZone.getDefault());
        calendar.setTime(date);
        return String.valueOf(calendar.get(1));
    }

    public static boolean j(Calendar calendar, Calendar calendar2) {
        return calendar != null && calendar2 != null && calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }

    public static boolean k(Date date, Date date2) {
        return l(date, date2, TimeZone.getDefault());
    }

    public static boolean l(Date date, Date date2, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date2);
        return j(calendar, calendar2);
    }

    public static boolean m(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2);
    }

    public static boolean n(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return m(calendar, calendar2);
    }

    public static boolean o(Date date) {
        return p(date, TimeZone.getDefault());
    }

    public static boolean p(Date date, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2);
    }

    public static boolean q(Date date) {
        return r(date, TimeZone.getDefault());
    }

    public static boolean r(Date date, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date);
        return calendar.get(1) == calendar2.get(1) && calendar.get(3) == calendar2.get(3);
    }

    public static boolean s(Date date) {
        return t(date, TimeZone.getDefault());
    }

    public static boolean t(Date date, TimeZone timeZone) {
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(new Date());
        Calendar calendar2 = Calendar.getInstance(timeZone);
        calendar2.setTime(date);
        return calendar.get(1) == calendar2.get(1);
    }

    public static boolean u(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) <= calendar2.get(5);
    }

    public static boolean v(Date date, TimeZone timeZone) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(timeZone);
        try {
            Date date2 = simpleDateFormat.parse(simpleDateFormat.format(new Date()));
            Date date3 = simpleDateFormat.parse(simpleDateFormat.format(date));
            if (date2 != null && date3 != null) {
                return date2.getTime() - date3.getTime() == 86400000;
            }
        } catch (ParseException e11) {
            e11.printStackTrace();
        }
        return false;
    }

    private static Calendar w(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(a(j11));
        x(calendar);
        return calendar;
    }

    private static void x(Calendar calendar) {
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
    }
}
