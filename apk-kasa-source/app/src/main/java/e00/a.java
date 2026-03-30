package e00;

import android.content.Context;
import android.text.format.DateUtils;
import androidx.annotation.StringRes;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import eg0.d;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.Iterator;
import java.util.Locale;
import java.util.TimeZone;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.collections.d0;
import kotlin.collections.s;
import kotlin.jvm.internal.j;
import rz.i;

/* JADX INFO: compiled from: DateTimeUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u0011\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a*\u0010\u0007\u001a\u00020\u0001*\u00020\u00002\b\u0010\u0002\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u0007\u001a\n\u0010\t\u001a\u00020\b*\u00020\b\u001a\u0019\u0010\f\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\f\u0010\r\u001a\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\nH\u0007¢\u0006\u0004\b\u000f\u0010\r\u001a\u0016\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0010\u001a\u00020\b2\u0006\u0010\u0004\u001a\u00020\u0003\u001a\u000e\u0010\u0013\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\n\u001a\u0013\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u000e\u0010\u0017\u001a\u00020\u00012\u0006\u0010\u0012\u001a\u00020\n\u001a\u0013\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0004\b\u0018\u0010\u0016\u001a\u000e\u0010\u001a\u001a\u00020\u00012\u0006\u0010\u0019\u001a\u00020\n\u001a\u000e\u0010\u001c\u001a\u00020\u00012\u0006\u0010\u001b\u001a\u00020\n\u001a\u0013\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00010\u0014¢\u0006\u0004\b\u001d\u0010\u0016\u001a\u0016\u0010!\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b\u001a\u0016\u0010\"\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b\u001a\u0016\u0010#\u001a\u00020\u00012\u0006\u0010\u001f\u001a\u00020\u001e2\u0006\u0010 \u001a\u00020\b\u001a\u000e\u0010%\u001a\u00020$2\u0006\u0010 \u001a\u00020\b\u001a\u000e\u0010&\u001a\u00020$2\u0006\u0010 \u001a\u00020\b\u001a\u000e\u0010'\u001a\u00020\u00012\u0006\u0010 \u001a\u00020\b¨\u0006("}, d2 = {"Ljava/util/Date;", "", "pattern", "Ljava/util/TimeZone;", "timeZone", "Ljava/util/Locale;", AuthenticationConstants.FACET_LOCALE, "r", "", "t", "", "sec", "k", "(Ljava/lang/Integer;)I", "min", "j", "timestampInMillis", "p", "month", "l", "", "m", "()[Ljava/lang/String;", "e", "f", "dayOfWeek", "g", "weekday", "i", "h", "Landroid/content/Context;", "context", "time", "c", "d", "a", "", "n", "o", "b", "libbaseui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final String a(Context context, long j11) {
        j.h(context, "context");
        if (DateUtils.isToday(j11)) {
            return context.getString(i.today) + ", " + DateUtils.formatDateTime(context, j11, 1);
        }
        if (nb0.a.c(new Date(j11))) {
            return context.getString(i.yesterday) + ", " + DateUtils.formatDateTime(context, j11, 1);
        }
        if (n(j11)) {
            String dateTime = DateUtils.formatDateTime(context, j11, 3);
            j.g(dateTime, "{\n            flags = Da…t, time, flags)\n        }");
            return dateTime;
        }
        if (o(j11)) {
            String dateTime2 = DateUtils.formatDateTime(context, j11, 524305);
            j.g(dateTime2, "{\n            flags = Da…t, time, flags)\n        }");
            return dateTime2;
        }
        String dateTime3 = DateUtils.formatDateTime(context, j11, 524308);
        j.g(dateTime3, "{\n            flags = Da…t, time, flags)\n        }");
        return dateTime3;
    }

    public static final String b(long j11) {
        String str = DateFormat.getDateTimeInstance(2, 2).format(new Date(j11));
        j.g(str, "getDateTimeInstance(Date…rmat.MEDIUM).format(date)");
        return str;
    }

    public static final String c(Context context, long j11) {
        j.h(context, "context");
        if (DateUtils.isToday(j11)) {
            String str = DateFormat.getTimeInstance(3).format(Long.valueOf(j11));
            j.g(str, "{\n            DateFormat…T).format(time)\n        }");
            return str;
        }
        if (nb0.a.c(new Date(j11))) {
            String string = context.getString(i.yesterday);
            j.g(string, "{\n            context.ge…ring.yesterday)\n        }");
            return string;
        }
        if (n(j11)) {
            String dateTime = DateUtils.formatDateTime(context, j11, 2);
            j.g(dateTime, "{\n            DateUtils.…T_SHOW_WEEKDAY)\n        }");
            return dateTime;
        }
        if (o(j11)) {
            String dateTime2 = DateUtils.formatDateTime(context, j11, 24);
            j.g(dateTime2, "{\n            DateUtils.…FORMAT_NO_YEAR)\n        }");
            return dateTime2;
        }
        String dateTime3 = DateUtils.formatDateTime(context, j11, 4);
        j.g(dateTime3, "{\n            DateUtils.…RMAT_SHOW_YEAR)\n        }");
        return dateTime3;
    }

    public static final String d(Context context, long j11) {
        j.h(context, "context");
        if (DateUtils.isToday(j11)) {
            String str = DateFormat.getTimeInstance(3).format(Long.valueOf(j11));
            j.g(str, "{\n            DateFormat…T).format(time)\n        }");
            return str;
        }
        if (nb0.a.c(new Date(j11))) {
            String string = context.getString(i.yesterday);
            j.g(string, "{\n            context.ge…ring.yesterday)\n        }");
            return string;
        }
        if (n(j11)) {
            String dateTime = DateUtils.formatDateTime(context, j11, 2);
            j.g(dateTime, "{\n            DateUtils.…T_SHOW_WEEKDAY)\n        }");
            return dateTime;
        }
        if (o(j11)) {
            String dateTime2 = DateUtils.formatDateTime(context, j11, 524312);
            j.g(dateTime2, "{\n            DateUtils.…MAT_ABBREV_ALL)\n        }");
            return dateTime2;
        }
        String dateTime3 = DateUtils.formatDateTime(context, j11, 524292);
        j.g(dateTime3, "{\n            DateUtils.…MAT_ABBREV_ALL)\n        }");
        return dateTime3;
    }

    public static final String e(int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(2, i11);
        String str = new SimpleDateFormat("MMMM", Locale.getDefault()).format(calendar.getTime());
        j.g(str, "SimpleDateFormat(\"MMMM\",…()).format(calendar.time)");
        return str;
    }

    public static final String[] f() {
        d dVar = new d(0, 11);
        ArrayList arrayList = new ArrayList(s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            arrayList.add(e(((d0) it).nextInt()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final String g(int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(7, i11);
        String str = new SimpleDateFormat("EEEE", Locale.getDefault()).format(calendar.getTime());
        j.g(str, "SimpleDateFormat(\"EEEE\",…()).format(calendar.time)");
        return str;
    }

    public static final String[] h() {
        d dVar = new d(1, 7);
        ArrayList arrayList = new ArrayList(s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            arrayList.add(i(((d0) it).nextInt()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final String i(int i11) {
        boolean z11 = false;
        if (1 <= i11 && i11 < 7) {
            z11 = true;
        }
        return g(z11 ? 1 + i11 : 1);
    }

    @StringRes
    public static final int j(Integer num) {
        return (num == null || num.intValue() > 1) ? i.time_minutes : i.time_minute;
    }

    @StringRes
    public static final int k(Integer num) {
        return (num == null || num.intValue() > 1) ? i.time_seconds : i.time_second;
    }

    public static final String l(int i11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.set(2, i11);
        String str = new SimpleDateFormat("MMM", Locale.getDefault()).format(calendar.getTime());
        j.g(str, "SimpleDateFormat(\"MMM\", …()).format(calendar.time)");
        return str;
    }

    public static final String[] m() {
        d dVar = new d(0, 11);
        ArrayList arrayList = new ArrayList(s.s(dVar, 10));
        Iterator<Integer> it = dVar.iterator();
        while (it.hasNext()) {
            arrayList.add(l(((d0) it).nextInt()));
        }
        return (String[]) arrayList.toArray(new String[0]);
    }

    public static final boolean n(long j11) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(new Date());
        calendar.add(5, -7);
        return calendar.getTime().getTime() < j11;
    }

    public static final boolean o(long j11) {
        Calendar calendar = Calendar.getInstance();
        int i11 = calendar.get(1);
        calendar.setTime(new Date(j11));
        return calendar.get(1) == i11;
    }

    public static final long p(long j11, TimeZone timeZone) {
        j.h(timeZone, "timeZone");
        Date date = new Date(j11);
        Calendar calendar = Calendar.getInstance(timeZone);
        calendar.setTime(date);
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return calendar.getTime().getTime();
    }

    public static final String q(Date date, String str, TimeZone timeZone) {
        j.h(date, "<this>");
        j.h(timeZone, "timeZone");
        return s(date, str, timeZone, null, 4, null);
    }

    public static final String r(Date date, String str, TimeZone timeZone, Locale locale) {
        j.h(date, "<this>");
        j.h(timeZone, "timeZone");
        j.h(locale, "locale");
        if (str == null) {
            return "";
        }
        SimpleDateFormat simpleDateFormat = new SimpleDateFormat(str, locale);
        simpleDateFormat.setTimeZone(timeZone);
        String str2 = simpleDateFormat.format(date);
        j.g(str2, "dateFormat.format(this)");
        return str2;
    }

    public static /* synthetic */ String s(Date date, String str, TimeZone timeZone, Locale locale, int i11, Object obj) {
        if ((i11 & 2) != 0) {
            timeZone = TimeZone.getDefault();
            j.g(timeZone, "getDefault()");
        }
        if ((i11 & 4) != 0) {
            locale = Locale.getDefault();
            j.g(locale, "getDefault()");
        }
        return r(date, str, timeZone, locale);
    }

    public static final long t(long j11) {
        return TimeUnit.SECONDS.toMillis(j11);
    }
}
