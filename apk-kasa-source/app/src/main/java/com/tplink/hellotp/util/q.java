package com.tplink.hellotp.util;

import android.content.Context;
import android.content.res.Resources;
import android.text.format.DateFormat;
import java.text.Format;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: LastEventStringResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    Resources f23014a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    Format f23015b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    Format f23016c;

    public q(Context context) {
        this.f23014a = context.getResources();
        this.f23015b = a(context);
        this.f23016c = g(context);
    }

    private Format a(Context context) {
        return DateFormat.getDateFormat(context);
    }

    private String c(String str, Calendar calendar) {
        return this.f23014a.getString(u7.p.sensor_action_at_time, str, this.f23016c.format(calendar.getTime()));
    }

    private String d(String str, Calendar calendar) {
        return this.f23014a.getString(u7.p.sensor_action_yesterday_at_time, str, this.f23016c.format(calendar.getTime()));
    }

    private String e(String str, Calendar calendar) {
        return this.f23014a.getString(u7.p.sensor_action_on_date_at_time, str, this.f23015b.format(calendar.getTime()), this.f23016c.format(calendar.getTime()));
    }

    private String f(String str, Calendar calendar) {
        return this.f23014a.getString(u7.p.sensor_action_on_day_of_week_at_time, str, k(calendar.get(7)), this.f23016c.format(calendar.getTime()));
    }

    private Format g(Context context) {
        return DateFormat.getTimeFormat(context);
    }

    private static boolean h(Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.add(6, -1);
        return i(calendar3, calendar2);
    }

    private static boolean i(Calendar calendar, Calendar calendar2) {
        return calendar.get(1) == calendar2.get(1) && calendar.get(6) == calendar2.get(6);
    }

    private static boolean j(Calendar calendar, Calendar calendar2) {
        Calendar calendar3 = (Calendar) calendar.clone();
        calendar3.set(11, 0);
        calendar3.set(12, 0);
        calendar3.set(13, 0);
        calendar3.add(6, -6);
        return calendar2.getTimeInMillis() - calendar3.getTimeInMillis() > 0;
    }

    private String k(int i11) {
        Resources resources = this.f23014a;
        if (resources == null) {
            return "";
        }
        switch (i11) {
        }
        return "";
    }

    private String l(String str, Calendar calendar, Calendar calendar2) {
        return i(calendar, calendar2) ? c(str, calendar2) : h(calendar, calendar2) ? d(str, calendar2) : j(calendar, calendar2) ? f(str, calendar2) : e(str, calendar2);
    }

    public String b(String str, long j11) {
        if (this.f23014a == null) {
            return "";
        }
        Long lValueOf = Long.valueOf(TimeUnit.SECONDS.toMillis(j11));
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(lValueOf.longValue());
        return l(str, Calendar.getInstance(), calendar);
    }
}
