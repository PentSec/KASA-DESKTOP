package com.tplink.hellotp.features.device.devicelist.item.camera;

import android.content.Context;
import com.tplink.libtpmediastatistics.SSLClient;
import java.util.Calendar;
import java.util.concurrent.TimeUnit;
import u7.n;
import u7.p;

/* JADX INFO: compiled from: LastActivityTimeResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Context f15022a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String[] f15023b;

    public d(Context context) {
        this.f15022a = context;
        this.f15023b = new String[]{context.getString(p.january_abbr), context.getString(p.february_abbr), context.getString(p.march_abbr), context.getString(p.april_abbr), context.getString(p.may_abbr), context.getString(p.june_abbr), context.getString(p.july_abbr), context.getString(p.august_abbr), context.getString(p.september_abbr), context.getString(p.october_abbr), context.getString(p.november_abbr), context.getString(p.december_abbr)};
    }

    private String b(Calendar calendar) {
        StringBuilder sb2 = new StringBuilder();
        String str = this.f15023b[calendar.get(2)];
        String string = Integer.toString(calendar.get(5));
        sb2.append(str);
        sb2.append(SSLClient.WHITE_SPACE);
        sb2.append(string);
        return sb2.toString();
    }

    public String a(long j11) {
        Long lValueOf = Long.valueOf(TimeUnit.SECONDS.toMillis(j11));
        long jCurrentTimeMillis = ((System.currentTimeMillis() - lValueOf.longValue()) / 1000) / 60;
        long j12 = jCurrentTimeMillis / 60;
        long j13 = j12 / 24;
        if (jCurrentTimeMillis < 1) {
            return this.f15022a.getString(p.activity_detected_less_than_1_min_ago);
        }
        if (jCurrentTimeMillis < 60) {
            return this.f15022a.getString(p.activity_detected_x_min_ago, Long.valueOf(jCurrentTimeMillis));
        }
        if (j12 < 24) {
            if (j12 < 2) {
                this.f15022a.getString(p.activity_detected_x_hour_ago, Long.valueOf(j12));
            }
            return this.f15022a.getString(p.activity_detected_x_hours_ago, Long.valueOf(j12));
        }
        if (j13 < 7) {
            return j13 < 2 ? this.f15022a.getString(p.activity_detected_x_day_ago, Long.valueOf(j13)) : this.f15022a.getString(p.activity_detected_x_days_ago, Long.valueOf(j13));
        }
        if (j13 >= 31) {
            return this.f15022a.getString(p.no_activity_last_30_days);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(lValueOf.longValue());
        return this.f15022a.getString(p.last_activity_on, b(calendar));
    }

    public String c(long j11) {
        long jCurrentTimeMillis = ((System.currentTimeMillis() - j11) / 1000) / 60;
        long j12 = jCurrentTimeMillis / 60;
        long j13 = j12 / 24;
        if (jCurrentTimeMillis < 60) {
            return jCurrentTimeMillis <= 0 ? this.f15022a.getResources().getString(p.text_less_than_1_min_ago) : this.f15022a.getResources().getQuantityString(n.snapshot_timestamp_min_ago, (int) jCurrentTimeMillis, Long.valueOf(jCurrentTimeMillis));
        }
        if (j12 < 24) {
            return this.f15022a.getResources().getQuantityString(n.snapshot_timestamp_hour_ago, (int) j12, Long.valueOf(j12));
        }
        if (j13 < 7) {
            return this.f15022a.getResources().getQuantityString(n.snapshot_timestamp_day_ago, (int) j13, Long.valueOf(j13));
        }
        if (j13 >= 31) {
            return this.f15022a.getString(p.text_no_refresh_30_days);
        }
        Calendar calendar = Calendar.getInstance();
        calendar.setTimeInMillis(j11);
        return this.f15022a.getString(p.text_on_date, b(calendar));
    }
}
