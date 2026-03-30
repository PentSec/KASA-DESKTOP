package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.text.TextUtils;
import android.text.format.DateFormat;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.iot.cloud.enumerate.RuleTimeType;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Formatter;
import java.util.Locale;
import java.util.Objects;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeTransformUtil.java */
/* JADX INFO: loaded from: classes6.dex */
public class y {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static Calendar f64287a = Calendar.getInstance();

    public static String a(Context context, int i11) {
        return b(context, (i11 / 60) % 24, i11 % 60);
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0067  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static java.lang.String b(android.content.Context r13, int r14, int r15) {
        /*
            Method dump skipped, instruction units count: 264
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.utils.y.b(android.content.Context, int, int):java.lang.String");
    }

    public static String c(Context context) {
        return ((SimpleDateFormat) DateFormat.getTimeFormat(context)).toPattern();
    }

    public static String d(Context context, int i11, RuleTimeType ruleTimeType) {
        return ruleTimeType == RuleTimeType.SUNRISE ? context.getResources().getString(rz.i.sunrise) : ruleTimeType == RuleTimeType.SUNSET ? context.getResources().getString(rz.i.sunset) : a(context, i11);
    }

    private static Calendar e() {
        TimeZone timeZone = f64287a.getTimeZone();
        TimeZone timeZone2 = TimeZone.getDefault();
        if (!(timeZone2 == null || TextUtils.equals(timeZone.getID(), timeZone2.getID()))) {
            f64287a.setTimeZone(timeZone2);
        }
        return f64287a;
    }

    public static String f(int i11) {
        StringBuilder sb2 = new StringBuilder();
        int i12 = (i11 % 3600) / 60;
        if (i12 < 10) {
            sb2.append("0");
        }
        sb2.append(i12);
        sb2.append(SSLClient.COLON);
        int i13 = i11 % 60;
        if (i13 < 10) {
            sb2.append("0");
        }
        sb2.append(i13);
        return sb2.toString();
    }

    public static String g(int i11) {
        Formatter formatter = new Formatter();
        int i12 = i11 / 3600;
        if (i12 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format("%d%s", Integer.valueOf(i12), SSLClient.COLON);
        int i13 = (i11 % 3600) / 60;
        if (i13 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format("%d%s", Integer.valueOf(i13), SSLClient.COLON);
        int i14 = i11 % 60;
        if (i14 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i14));
        String string = formatter.toString();
        formatter.close();
        return string;
    }

    public static String h(long j11, String str) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str));
        return simpleDateFormat.format(new Date(j11));
    }

    public static String i(long j11) {
        return new SimpleDateFormat("yyyy-MM-dd").format(new Date(j11));
    }

    public static String j(long j11) {
        return new SimpleDateFormat("MM.dd  EEEE", Locale.getDefault()).format(new Date(j11 * 1000));
    }

    public static String k(String str, int i11) {
        Calendar calendar = Calendar.getInstance();
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault());
        try {
            Date date = simpleDateFormat.parse(str);
            Objects.requireNonNull(date);
            calendar.setTime(date);
            calendar.add(5, i11);
            return simpleDateFormat.format(calendar.getTime());
        } catch (ParseException e11) {
            e11.printStackTrace();
            return "";
        }
    }

    public static long l(long j11) {
        return j11 - ((long) TimeZone.getDefault().getRawOffset());
    }

    public static String m(Context context, long j11) {
        Date date = new Date(j11);
        Calendar calendarE = e();
        calendarE.setTime(date);
        return (calendarE.get(1) == Calendar.getInstance().get(1) ? new SimpleDateFormat("MM/dd ", Locale.getDefault()) : new SimpleDateFormat("yyyy/MM/dd ", Locale.getDefault())).format(date) + a(context, (calendarE.get(11) * 60) + calendarE.get(12));
    }

    public static long n(int i11, String str) {
        TimeZone timeZoneD = z.d(str);
        int rawOffset = timeZoneD.getRawOffset() / 1000;
        if (i11 > 946656000) {
            return ((long) i11) * 1000;
        }
        int i12 = rawOffset + i11;
        if (i12 >= 86400) {
            i12 -= 86400;
        } else if (i12 < 0) {
            i12 += 86400;
        }
        int i13 = i12 % 86400;
        Calendar calendar = Calendar.getInstance(timeZoneD);
        calendar.set(5, calendar.get(5));
        calendar.set(11, i13 / 3600);
        calendar.set(12, (i13 % 3600) / 60);
        calendar.set(13, i13 % 60);
        calendar.set(14, 0);
        return calendar.getTimeInMillis();
    }

    public static int o(long j11) {
        e().setTime(new Date(j11 * 1000));
        return (e().get(11) * 60) + e().get(12);
    }

    public static int p(long j11) {
        e().setTime(new Date(j11));
        return (e().get(11) * 60) + e().get(12);
    }

    public static String q(Context context, int i11) {
        if (i11 == 0) {
            return context.getString(rz.i.no_offset);
        }
        String str = i11 < 0 ? "-" : "+";
        int iAbs = Math.abs(i11);
        int i12 = (iAbs / 60) % 6;
        int i13 = iAbs % 60;
        if (i12 == 0) {
            return str + SSLClient.WHITE_SPACE + i13 + SSLClient.WHITE_SPACE + context.getString(rz.i.plug_time_unit_min);
        }
        if (i13 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(i12);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i12);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i13);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(context.getString(rz.i.plug_time_unit_min));
        return sb3.toString();
    }

    public static String r(Context context, int i11) {
        if (i11 == 0) {
            return context.getString(rz.i.no_offset);
        }
        String str = i11 < 0 ? "-" : "+";
        int iAbs = Math.abs(i11);
        int i12 = (iAbs / 60) % 6;
        int i13 = iAbs % 60;
        if (i12 == 0) {
            return str + i13 + context.getString(rz.i.plug_time_unit_min);
        }
        if (i13 == 0) {
            return str + i12 + context.getString(rz.i.plug_time_unit_hrs);
        }
        return str + i12 + context.getString(rz.i.plug_time_unit_hrs) + i13 + context.getString(rz.i.plug_time_unit_min);
    }

    public static String s(Context context, int i11) {
        if (i11 == 0) {
            return "";
        }
        String str = i11 < 0 ? "-" : "+";
        int iAbs = Math.abs(i11);
        int i12 = (iAbs / 60) % 6;
        int i13 = iAbs % 60;
        if (i12 == 0) {
            return str + SSLClient.WHITE_SPACE + i13 + SSLClient.WHITE_SPACE + context.getString(rz.i.plug_time_unit_min);
        }
        if (i13 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(i12);
            sb2.append(SSLClient.WHITE_SPACE);
            sb2.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i12);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i13);
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(context.getString(rz.i.plug_time_unit_min));
        return sb3.toString();
    }

    public static String t(Context context, int i11) {
        if (i11 == 0) {
            return context.getString(rz.i.no_offset);
        }
        String str = i11 < 0 ? "-" : "+";
        int iAbs = Math.abs(i11);
        int i12 = (iAbs / 60) % 6;
        int i13 = iAbs % 60;
        if (i12 == 0) {
            return str + i13 + context.getString(rz.i.plug_time_unit_min);
        }
        if (i13 == 0) {
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(i12);
            sb2.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
            return sb2.toString();
        }
        StringBuilder sb3 = new StringBuilder();
        sb3.append(str);
        sb3.append(i12);
        sb3.append(context.getString(i12 != 1 ? rz.i.plug_time_unit_hrs : rz.i.common_hr));
        sb3.append(SSLClient.WHITE_SPACE);
        sb3.append(i13);
        sb3.append(context.getString(rz.i.plug_time_unit_min));
        return sb3.toString();
    }

    public static boolean u(Context context) {
        return DateFormat.is24HourFormat(context);
    }

    public static boolean v(Context context) {
        String pattern = ((SimpleDateFormat) DateFormat.getTimeFormat(context)).toPattern();
        return pattern.indexOf(97) == 0 || pattern.indexOf(65) == 0;
    }

    public static boolean w(String str) {
        return str != null && (str.indexOf(97) == 0 || str.indexOf(65) == 0);
    }

    public static boolean x(String str) {
        if (str == null) {
            return false;
        }
        Calendar calendar = Calendar.getInstance();
        Calendar calendar2 = Calendar.getInstance();
        calendar.setTime(new Date());
        int i11 = calendar.get(1);
        try {
            Date date = new SimpleDateFormat("yyyy-MM-dd", Locale.getDefault()).parse(str);
            Objects.requireNonNull(date);
            calendar2.setTime(date);
        } catch (ParseException e11) {
            e11.printStackTrace();
        }
        return i11 == calendar2.get(1) && calendar.get(3) == calendar2.get(3);
    }

    public static String y(long j11) {
        return new SimpleDateFormat("yyyy.MM.dd").format(new Date(j11));
    }

    public static long z(String str, String str2) {
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat("yyyy-MM-dd");
        simpleDateFormat.setTimeZone(TimeZone.getTimeZone(str2));
        try {
            return simpleDateFormat.parse(str).getTime();
        } catch (ParseException e11) {
            e11.printStackTrace();
            return -1L;
        }
    }
}
