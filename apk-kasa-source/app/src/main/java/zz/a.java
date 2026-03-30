package zz;

import android.content.Context;
import androidx.annotation.NonNull;
import com.tplink.libtpmediastatistics.SSLClient;
import java.text.DateFormatSymbols;
import java.util.Calendar;
import java.util.Iterator;
import java.util.Locale;
import java.util.Set;
import rz.c;
import rz.i;

/* JADX INFO: compiled from: WeekDayUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final String[] f94034a = e00.a.h();

    public static int[] a(int i11) {
        int[] iArr = new int[7];
        if (i11 > 0 && i11 <= 127) {
            int length = Integer.toBinaryString(i11).length();
            for (int i12 = 0; i12 < length; i12++) {
                iArr[(7 - length) + i12] = r5.charAt(i12) - '0';
            }
        }
        return iArr;
    }

    public static int b(Set<Integer> set) {
        Iterator<Integer> it = set.iterator();
        int iIntValue = 0;
        while (it.hasNext()) {
            iIntValue += 1 << ((7 - it.next().intValue()) - 1);
        }
        return iIntValue;
    }

    public static String c(@NonNull Context context, int i11) {
        if (i11 == 0) {
            return context.getString(i.plug_schedule_one_time);
        }
        if (i11 == 127) {
            return context.getString(i.schedule_every_day);
        }
        if (i11 == 62) {
            return context.getString(i.schedule_every_weekday);
        }
        if (i11 == 65) {
            return context.getString(i.schedule_every_weekend);
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append(context.getString(i.mode_edit_every));
        sb2.append(SSLClient.WHITE_SPACE);
        String[] weekdays = DateFormatSymbols.getInstance(Locale.getDefault()).getWeekdays();
        int i12 = 1;
        boolean z11 = true;
        for (int i13 = 1; i13 < weekdays.length; i13++) {
            if ((i11 & i12) == i12) {
                if (z11) {
                    sb2.append(weekdays[i13]);
                    z11 = false;
                } else {
                    sb2.append(", ");
                    sb2.append(weekdays[i13]);
                }
            }
            i12 <<= 1;
        }
        return sb2.toString();
    }

    public static String d(@NonNull Context context, int i11) {
        if (i11 == 0) {
            return context.getString(i.plug_schedule_one_time);
        }
        if (i11 == 127) {
            return context.getString(i.schedule_every_day);
        }
        if (i11 == 62) {
            return context.getString(i.schedule_every_weekday);
        }
        if (i11 == 65) {
            return context.getString(i.schedule_every_weekend);
        }
        StringBuilder sb2 = new StringBuilder();
        int i12 = 1;
        boolean z11 = true;
        for (String str : context.getResources().getStringArray(c.weekday_array)) {
            if ((i11 & i12) == i12) {
                if (z11) {
                    sb2.append(str);
                    z11 = false;
                } else {
                    sb2.append(", ");
                    sb2.append(str);
                }
            }
            i12 <<= 1;
        }
        return sb2.toString();
    }

    public static boolean e(int i11) {
        Calendar calendar = Calendar.getInstance();
        boolean z11 = calendar.getFirstDayOfWeek() == 1;
        int i12 = calendar.get(7);
        if (z11) {
            i12--;
        } else if (i12 == 7) {
            i12 = 0;
        }
        return ((i11 >>> i12) & 1) == 1;
    }
}
