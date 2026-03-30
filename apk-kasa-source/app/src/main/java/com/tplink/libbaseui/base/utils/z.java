package com.tplink.libbaseui.base.utils;

import android.content.Context;
import android.text.TextUtils;
import com.google.android.material.timepicker.TimeModel;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Formatter;
import java.util.TimeZone;

/* JADX INFO: compiled from: TimeTransformUtilV2.java */
/* JADX INFO: loaded from: classes6.dex */
public class z {
    public static String a(Context context, int i11) {
        return y.a(context, i11);
    }

    public static int b(int i11, boolean z11, String str) {
        if (z11) {
            return i11;
        }
        int rawOffset = i11 - (d(str).getRawOffset() / 60000);
        if (rawOffset > 1440) {
            rawOffset -= 1440;
        } else if (rawOffset < 0) {
            rawOffset += 1440;
        }
        return rawOffset % 1440;
    }

    public static int c(int i11, boolean z11, String str) {
        if (z11) {
            return i11;
        }
        int rawOffset = i11 + (d(str).getRawOffset() / 60000);
        if (rawOffset >= 1440) {
            rawOffset -= 1440;
        } else if (rawOffset < 0) {
            rawOffset += 1440;
        }
        return rawOffset % 1440;
    }

    public static TimeZone d(String str) {
        if (TextUtils.isEmpty(str)) {
            return TimeZone.getDefault();
        }
        try {
            return TimeZone.getTimeZone(str);
        } catch (Exception unused) {
            return TimeZone.getDefault();
        }
    }

    public static String e(String str) {
        TimeZone timeZoneD = d(str);
        TimeZone timeZone = TimeZone.getDefault();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (timeZoneD.getOffset(jCurrentTimeMillis) == timeZone.getOffset(jCurrentTimeMillis)) {
            return "";
        }
        n.a(true);
        int offset = timeZoneD.getOffset(System.currentTimeMillis()) / 60000;
        int iAbs = Math.abs(offset);
        int i11 = iAbs / 60;
        int i12 = iAbs % 60;
        Formatter formatter = new Formatter();
        if (i11 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format("%d%s", Integer.valueOf(i11), SSLClient.COLON);
        if (i12 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i12));
        String string = formatter.toString();
        formatter.close();
        return offset >= 0 ? String.format("(UTC+%s)", string) : String.format("(UTC-%s)", string);
    }

    public static String f(String str, boolean z11) {
        TimeZone timeZoneD = d(str);
        TimeZone timeZone = TimeZone.getDefault();
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (timeZoneD.getOffset(jCurrentTimeMillis) == timeZone.getOffset(jCurrentTimeMillis) && !z11) {
            return "";
        }
        n.a(true);
        int offset = timeZoneD.getOffset(System.currentTimeMillis()) / 60000;
        int iAbs = Math.abs(offset);
        int i11 = iAbs / 60;
        int i12 = iAbs % 60;
        Formatter formatter = new Formatter();
        if (i11 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format("%d%s", Integer.valueOf(i11), SSLClient.COLON);
        if (i12 < 10) {
            formatter.format(TimeModel.NUMBER_FORMAT, 0);
        }
        formatter.format(TimeModel.NUMBER_FORMAT, Integer.valueOf(i12));
        String string = formatter.toString();
        formatter.close();
        return offset >= 0 ? String.format("(UTC+%s)", string) : String.format("(UTC-%s)", string);
    }
}
