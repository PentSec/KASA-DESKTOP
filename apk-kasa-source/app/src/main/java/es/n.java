package es;

import android.text.format.DateUtils;
import com.tplink.hellotp.util.a0;
import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import com.tplink.libbaseui.base.utils.y;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;
import java.util.TimeZone;
import kotlin.Metadata;

/* JADX INFO: compiled from: Utils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\u0004\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0002\u001a\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0000\u001a\u000e\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\u0000\u001a\u0016\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u00042\u0006\u0010\u000e\u001a\u00020\r\u001a\u000e\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000f\u001a\u000e\u0010\u0014\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u000f\u001a\u0016\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0016\u001a\u00020\u000f\u001a\u000e\u0010\u0019\u001a\u00020\u00022\u0006\u0010\u0018\u001a\u00020\u0000\u001a\n\u0010\u001b\u001a\u00020\u001a*\u00020\u0000\u001a\n\u0010\u001c\u001a\u00020\u001a*\u00020\u001a\u001a\n\u0010\u001d\u001a\u00020\u001a*\u00020\u0000¨\u0006\u001e"}, d2 = {"", "seconds", "", "g", "", "timestamp", "pattern", "e", "timeToEndSecond", "i", "totalTime", "b", "localTimeUTC", "Ljava/util/TimeZone;", "timeZone", "Ljava/util/Calendar;", "j", "calendar", "", "l", "k", "calendar1", "calendar2", "a", "durationSeconds", "h", "", "d", "c", "m", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class n {
    public static final int a(Calendar calendar1, Calendar calendar2) {
        kotlin.jvm.internal.j.h(calendar1, "calendar1");
        kotlin.jvm.internal.j.h(calendar2, "calendar2");
        Object objClone = calendar1.clone();
        kotlin.jvm.internal.j.f(objClone, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar = (Calendar) objClone;
        Object objClone2 = calendar2.clone();
        kotlin.jvm.internal.j.f(objClone2, "null cannot be cast to non-null type java.util.Calendar");
        Calendar calendar3 = (Calendar) objClone2;
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.set(14, 0);
        return (int) (Math.abs(calendar.getTimeInMillis() - calendar3.getTimeInMillis()) / ((long) 86400000));
    }

    public static final String b(int i11) {
        String str;
        String str2;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        if (i12 > 0) {
            str = i12 + q.b(R.string.unit_hours);
        } else {
            str = "";
        }
        if (i12 <= 0 || i13 >= 10) {
            str2 = i13 + q.b(R.string.unit_minutes2);
        } else {
            str2 = '0' + i13 + q.b(R.string.unit_minutes2);
        }
        if (i12 <= 0 || i13 <= 0) {
            return str + str2;
        }
        return str + str2;
    }

    public static final float c(float f11) {
        return a0.d(f11);
    }

    public static final float d(int i11) {
        return a0.e(i11);
    }

    public static final String e(long j11, String pattern) {
        kotlin.jvm.internal.j.h(pattern, "pattern");
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(pattern, Locale.getDefault());
        simpleDateFormat.setTimeZone(TimeZone.getDefault());
        String str = simpleDateFormat.format(new Date(j11));
        kotlin.jvm.internal.j.g(str, "simpleDateFormat.format(Date(timestamp))");
        return str;
    }

    public static /* synthetic */ String f(long j11, String str, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            str = "HH:mm";
        }
        return e(j11, str);
    }

    public static final String g(int i11) {
        return f(System.currentTimeMillis() + (((long) i11) * 1000), null, 2, null);
    }

    public static final String h(int i11) {
        int i12 = i11 / 60;
        String strB = i12 < 60 ? q.b(R.string.unit_minutes2) : q.b(R.string.unit_hours);
        if (i12 < 60) {
            return i12 + strB;
        }
        return (i12 / 60) + strB;
    }

    public static final String i(int i11) {
        if (i11 >= 3600) {
            String strG = y.g(i11);
            kotlin.jvm.internal.j.g(strG, "{\n    TimeTransformUtil.…imeStr(timeToEndSecond)\n}");
            return strG;
        }
        String strF = y.f(i11);
        kotlin.jvm.internal.j.g(strF, "{\n    TimeTransformUtil.…MSSStr(timeToEndSecond)\n}");
        return strF;
    }

    public static final Calendar j(long j11, TimeZone timeZone) {
        kotlin.jvm.internal.j.h(timeZone, "timeZone");
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTimeInMillis(j11);
        calendar.set(12, (calendar.get(12) / 15) * 15);
        kotlin.jvm.internal.j.g(calendar, "calendar");
        return calendar;
    }

    public static final boolean k(Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "calendar");
        Calendar calendar2 = Calendar.getInstance();
        calendar2.add(5, -29);
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    public static final boolean l(Calendar calendar) {
        kotlin.jvm.internal.j.h(calendar, "calendar");
        return DateUtils.isToday(calendar.getTime().getTime());
    }

    public static final float m(int i11) {
        return a0.n(i11);
    }
}
