package com.tplink.iot.Utils;

import android.content.Context;
import com.tplink.kasa_android.R;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.DateFormatSymbols;
import java.util.Locale;

/* JADX INFO: compiled from: ScheduleUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class u0 {
    public static String a(Context context, int i11) {
        return b(context, i11, false);
    }

    public static String b(Context context, int i11, boolean z11) {
        if (i11 == 0) {
            return z11 ? context.getString(R.string.schedule_invalid) : context.getString(R.string.plug_schedule_one_time);
        }
        if (i11 == 127) {
            return context.getString(R.string.schedule_every_day);
        }
        if (i11 == 62) {
            return context.getString(R.string.schedule_every_weekday);
        }
        if (i11 == 65) {
            return context.getString(R.string.schedule_every_weekend);
        }
        StringBuilder sb2 = new StringBuilder();
        String[] shortWeekdays = DateFormatSymbols.getInstance(Locale.getDefault()).getShortWeekdays();
        int i12 = 1;
        for (int i13 = 1; i13 < shortWeekdays.length; i13++) {
            if ((i11 & i12) == i12) {
                sb2.append(shortWeekdays[i13]);
                sb2.append(SSLClient.WHITE_SPACE);
            }
            i12 <<= 1;
        }
        return sb2.toString();
    }
}
