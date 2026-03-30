package le;

import android.content.Context;
import android.os.CountDownTimer;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.common.Action;
import com.tplinkra.iot.devices.common.NextAction;
import java.util.Calendar;
import u7.p;

/* JADX INFO: compiled from: NextScheduledEventDisplayTextResolver.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Context f81814a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private long f81815b = 0;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f81816c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private CountDownTimerC0597a f81817d;

    /* JADX INFO: renamed from: le.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: NextScheduledEventDisplayTextResolver.java */
    private class CountDownTimerC0597a extends CountDownTimer {
        public CountDownTimerC0597a(long j11) {
            super(j11 * 1000, 1000L);
        }

        private void a(long j11) {
            String strD = a.this.d(Long.valueOf(j11));
            if (a.this.f81816c != null) {
                a.this.f81816c.O(strD, j11);
            }
        }

        @Override // android.os.CountDownTimer
        public void onFinish() {
            a.this.f81817d = null;
            a(0L);
        }

        @Override // android.os.CountDownTimer
        public void onTick(long j11) {
            a(j11);
        }
    }

    /* JADX INFO: compiled from: NextScheduledEventDisplayTextResolver.java */
    public interface b {
        void O(String str, long j11);
    }

    public a(Context context) {
        this.f81814a = context.getApplicationContext();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String d(Long l11) {
        int iLongValue = (int) (l11.longValue() / 1000);
        int i11 = iLongValue / 60;
        int i12 = i11 / 60;
        int i13 = i11 % 60;
        return String.format("%02d:%02d:%02d", Integer.valueOf(i12), Integer.valueOf(i13), Integer.valueOf((iLongValue - (i12 * 3600)) - (i13 * 60)));
    }

    private Long e() {
        return Long.valueOf(this.f81815b);
    }

    private Long i() {
        Calendar calendar = Calendar.getInstance();
        long timeInMillis = calendar.getTimeInMillis() - e().longValue();
        calendar.set(11, 0);
        calendar.set(12, 0);
        calendar.set(13, 0);
        calendar.set(14, 0);
        return Long.valueOf((timeInMillis - calendar.getTimeInMillis()) / 1000);
    }

    private long j(NextAction nextAction) {
        long jIntValue = ((long) nextAction.getScheduleTime().intValue()) - i().longValue();
        if (jIntValue < -5) {
            while (jIntValue < 0) {
                jIntValue += 86400;
            }
        } else if (jIntValue > 86400) {
            while (jIntValue > 86400) {
                jIntValue -= 86400;
            }
        }
        return jIntValue;
    }

    private String l(Context context, NextAction nextAction) {
        return nextAction.resolveAction() == Action.ON ? context.getString(p.device_detail_away_mode_starts) : context.getString(p.device_detail_away_mode_ends);
    }

    private String m(Context context, NextAction nextAction) {
        return TpTime.c(nextAction.getScheduleTime().intValue() / 60, context).e(context);
    }

    private String n(Context context) {
        return context.getString(p.device_detail_next_event);
    }

    private String o(NextAction nextAction) {
        long j11 = j(nextAction);
        if (j11 < 0) {
            return null;
        }
        return d(Long.valueOf(j11 * 1000));
    }

    private String p(Context context) {
        return context.getString(p.device_detail_current_timer);
    }

    public String f(NextAction nextAction) {
        if (nextAction == null || nextAction.getAction() == null || nextAction.getType().intValue() == 3) {
            return null;
        }
        if (nextAction.resolveAction() == Action.ON) {
            return this.f81814a.getString(p.device_on);
        }
        if (nextAction.resolveAction() == Action.OFF) {
            return this.f81814a.getString(p.device_off);
        }
        return null;
    }

    public String g(NextAction nextAction) {
        if (nextAction == null) {
            return null;
        }
        return (nextAction.resolveType() == NextAction.Type.SCHEDULE || nextAction.resolveType() == NextAction.Type.AWAY_MODE_SCHEDULE) ? m(this.f81814a, nextAction) : nextAction.resolveType() == NextAction.Type.TIMER ? o(nextAction) : "";
    }

    public String h(NextAction nextAction) {
        if (nextAction == null) {
            return null;
        }
        return nextAction.resolveType() == NextAction.Type.SCHEDULE ? n(this.f81814a) : nextAction.resolveType() == NextAction.Type.TIMER ? p(this.f81814a) : nextAction.resolveType() == NextAction.Type.AWAY_MODE_SCHEDULE ? l(this.f81814a, nextAction) : this.f81814a.getString(p.device_detail_no_event_remain);
    }

    public void k(b bVar, NextAction nextAction) {
        this.f81816c = bVar;
        CountDownTimerC0597a countDownTimerC0597a = this.f81817d;
        if (countDownTimerC0597a != null) {
            countDownTimerC0597a.cancel();
            this.f81817d = null;
        }
        CountDownTimerC0597a countDownTimerC0597a2 = new CountDownTimerC0597a(j(nextAction));
        this.f81817d = countDownTimerC0597a2;
        countDownTimerC0597a2.start();
    }

    public void q(long j11) {
        this.f81815b = j11;
    }

    public void r() {
        this.f81816c = null;
        this.f81817d = null;
    }
}
