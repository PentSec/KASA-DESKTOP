package com.tplink.smarthome.model;

import android.annotation.SuppressLint;
import android.content.Context;
import android.text.format.DateFormat;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.SimpleDateFormat;
import java.util.Date;
import u7.p;

/* JADX INFO: loaded from: classes6.dex */
public class TpTime {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public int f71898a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f71899b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public int f71900c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private long f71901d;

    public static TpTime a(long j11) {
        TpTime tpTime = new TpTime();
        tpTime.f71899b = (int) (j11 % 60);
        int i11 = (int) (j11 / 60);
        tpTime.f71898a = i11;
        tpTime.f71900c = 1;
        if (i11 > 11) {
            tpTime.f71900c = 2;
        }
        if (i11 == 0) {
            tpTime.f71898a = 12;
        }
        int i12 = tpTime.f71898a;
        if (i12 > 12) {
            tpTime.f71898a = i12 - 12;
        }
        tpTime.f71901d = j11;
        return tpTime;
    }

    public static String b(String str, Context context) {
        int i11;
        boolean z11;
        try {
            i11 = Integer.parseInt(str.trim());
            z11 = true;
        } catch (Exception e11) {
            e11.printStackTrace();
            i11 = 0;
            z11 = false;
        }
        if (!z11) {
            return str;
        }
        if (i11 < 60) {
            return "< 1 " + context.getString(p.re_client_list_time_unit_min);
        }
        if (i11 < 3600 && i11 >= 60) {
            return (i11 / 60) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_min);
        }
        if (i11 < 86400 && i11 >= 3600) {
            return (i11 / 3600) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_hr) + SSLClient.WHITE_SPACE + ((i11 % 3600) / 60) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_min);
        }
        if (i11 < 90000 && i11 >= 86400) {
            return (i11 / 86400) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_day) + SSLClient.WHITE_SPACE + ((i11 % 86400) / 60) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_min);
        }
        if (i11 <= 90000) {
            return "< 1 " + context.getString(p.re_client_list_time_unit_min);
        }
        return (i11 / 86400) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_day) + SSLClient.WHITE_SPACE + ((i11 % 86400) / 3600) + SSLClient.WHITE_SPACE + context.getString(p.re_client_list_time_unit_hr);
    }

    public static TpTime c(long j11, Context context) {
        TpTime tpTime = new TpTime();
        tpTime.f71899b = (int) (j11 % 60);
        tpTime.f71898a = (int) (j11 / 60);
        tpTime.f71900c = 1;
        if (DateFormat.is24HourFormat(context)) {
            int i11 = tpTime.f71898a;
            if (i11 > 11) {
                tpTime.f71900c = 2;
            }
            if (i11 > 12) {
                tpTime.f71898a = i11 - 12;
            }
        } else {
            int i12 = tpTime.f71898a;
            if (i12 > 11) {
                tpTime.f71900c = 2;
            }
            if (i12 == 0) {
                tpTime.f71898a = 12;
            }
            int i13 = tpTime.f71898a;
            if (i13 > 12) {
                tpTime.f71898a = i13 - 12;
            }
        }
        tpTime.f71901d = j11;
        return tpTime;
    }

    public static Date d(long j11) {
        return new Date(j11 * 1000);
    }

    public static String f(Date date, Context context) {
        return new SimpleDateFormat(((SimpleDateFormat) DateFormat.getDateFormat(context)).toLocalizedPattern() + "  " + ((SimpleDateFormat) DateFormat.getTimeFormat(context)).toLocalizedPattern()).format(date);
    }

    public String e(Context context) {
        int i11;
        if (!DateFormat.is24HourFormat(context)) {
            String str = String.format("%02d:%02d", Integer.valueOf(this.f71898a), Integer.valueOf(this.f71899b));
            StringBuilder sb2 = new StringBuilder();
            sb2.append(str);
            sb2.append(this.f71900c == 1 ? " am" : " pm");
            return sb2.toString();
        }
        if (this.f71900c == 2 && (i11 = this.f71898a) != 12) {
            this.f71898a = i11 + 12;
        }
        if (this.f71898a == 24) {
            this.f71898a = 0;
        }
        return String.format("%02d:%02d", Integer.valueOf(this.f71898a), Integer.valueOf(this.f71899b));
    }

    public long getMins() {
        return this.f71901d;
    }

    @SuppressLint({"DefaultLocale"})
    public String toString() {
        return String.format("%01d:%02d", Integer.valueOf(this.f71898a), Integer.valueOf(this.f71899b));
    }
}
