package com.tplink.hellotp.features.device.devicelist;

import android.content.Context;
import com.tplink.hellotp.model.NextActionItem;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.model.TpTime;
import java.util.Calendar;
import u7.h;
import u7.p;

/* JADX INFO: compiled from: NextActionDisplayResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NextActionItem f14981a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f14982b;

    public b(NextActionItem nextActionItem, long j11) {
        this.f14981a = nextActionItem;
        this.f14982b = j11;
    }

    private String a(Long l11) {
        int iLongValue = (int) (l11.longValue() / 1000);
        int i11 = iLongValue / 60;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        return String.format("%02d:%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf((iLongValue - (i12 * 3600)) - (i13 * 60)));
    }

    private Long f() {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis() - b();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return Long.valueOf((timeInMillis - calendar.getTimeInMillis()) / 1000);
    }

    public long b() {
        return this.f14982b;
    }

    public int c() {
        NextActionItem nextActionItem = this.f14981a;
        if (nextActionItem == null) {
            return -1;
        }
        int type = nextActionItem.getType();
        if (type == 1) {
            return h.schedule_small;
        }
        if (type == 2) {
            return h.timer_small;
        }
        if (type != 3) {
            return -1;
        }
        return h.plane_icon;
    }

    public String d(Context context) {
        NextActionItem nextActionItem = this.f14981a;
        if (nextActionItem == null) {
            return null;
        }
        int type = nextActionItem.getType();
        if (type == 1) {
            return (TpTime.c(this.f14981a.getSchdTime() / 60, context).e(context) + SSLClient.WHITE_SPACE) + e(context);
        }
        if (type != 2) {
            if (type != 3) {
                return null;
            }
            return (TpTime.c(this.f14981a.getSchdTime() / 60, context).e(context) + SSLClient.WHITE_SPACE) + e(context);
        }
        long schdTime = ((long) this.f14981a.getSchdTime()) - f().longValue();
        if (schdTime < -59) {
            while (schdTime < 0) {
                schdTime += 86400;
            }
        } else if (schdTime > 86400) {
            while (schdTime > 86400) {
                schdTime -= 86400;
            }
        }
        if (schdTime < 0) {
            return null;
        }
        String str = (a(Long.valueOf(1000 * schdTime)) + SSLClient.WHITE_SPACE) + e(context);
        if (schdTime > -5 && schdTime <= 0) {
            this.f14981a = null;
        }
        return str;
    }

    public String e(Context context) {
        NextActionItem nextActionItem = this.f14981a;
        if (nextActionItem == null) {
            return "";
        }
        int type = nextActionItem.getType();
        if (type == 1 || type == 2) {
            return this.f14981a.getAction() == 1 ? context.getString(p.device_on_uppercase) : context.getString(p.device_off_uppercase);
        }
        if (type != 3) {
            return null;
        }
        return this.f14981a.getAction() == 1 ? context.getString(p.device_list_away_start) : context.getString(p.device_list_away_end);
    }

    public String g(Context context) {
        return String.format("%02d:%02d:%02d", 0, 0, 0) + SSLClient.WHITE_SPACE + e(context);
    }

    public boolean h() {
        NextActionItem nextActionItem = this.f14981a;
        return nextActionItem != null && nextActionItem.getType() == 2;
    }
}
