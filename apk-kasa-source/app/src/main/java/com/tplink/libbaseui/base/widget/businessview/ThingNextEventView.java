package com.tplink.libbaseui.base.widget.businessview;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.NextEvent;
import com.tplink.libbaseui.base.utils.f;
import com.tplink.libbaseui.base.utils.m;
import com.tplink.libbaseui.base.utils.y;
import com.tplink.libbaseui.base.utils.z;
import com.tplink.libbaseui.base.widget.businessview.ThingNextEventView;
import com.tplink.libbaseui.base.widget.colorbulb.ColorPointView;
import com.tplink.libbaseui.base.widget.lightstrip.LightingEffectPointView;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.DesiredStatesBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.result.BulbNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.plug.result.PlugNextEvent;
import com.tplink.libtpnetwork.IoTNetwork.bean.trv.result.TRVNextEvent;
import g80.l;
import java.util.Calendar;
import java.util.Date;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import rz.g;
import rz.i;

/* JADX INFO: loaded from: classes6.dex */
public class ThingNextEventView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Timer f64803a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Timer f64804b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private b f64805c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private c f64806d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private long f64807e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f64808f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f64809g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Context f64810i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private TextView f64811k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private TextView f64812o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private TextView f64813p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private TextView f64814q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private ImageView f64815r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private ColorPointView f64816s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private LightingEffectPointView f64817v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private d f64818w;

    private class b extends TimerTask {

        class a implements Runnable {
            a() {
            }

            @Override // java.lang.Runnable
            public void run() {
                int iCurrentTimeMillis = (int) ((ThingNextEventView.this.f64807e - System.currentTimeMillis()) / 1000);
                if (iCurrentTimeMillis >= 0) {
                    ThingNextEventView.this.f64811k.setText(y.g(iCurrentTimeMillis));
                } else {
                    ThingNextEventView.this.h();
                    ThingNextEventView.this.setVisibility(8);
                }
            }
        }

        private b() {
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ThingNextEventView.this.f64809g == null) {
                return;
            }
            ThingNextEventView.this.f64809g.postDelayed(new a(), 0L);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    class c extends TimerTask {
        private c() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ String b() {
            return "NextEventEndTask run";
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (ThingNextEventView.this.f64818w != null) {
                l.b(new yf0.a() { // from class: com.tplink.libbaseui.base.widget.businessview.a
                    @Override // yf0.a
                    public final Object invoke() {
                        return ThingNextEventView.c.b();
                    }
                });
                ThingNextEventView.this.f64818w.a();
            }
        }
    }

    public interface d {
        void a();
    }

    public ThingNextEventView(Context context) {
        this(context, null);
    }

    private long getTodayEndTimeStamp() {
        Calendar calendar = Calendar.getInstance();
        calendar.set(calendar.get(1), calendar.get(2), calendar.get(5), 23, 59, 59);
        return calendar.getTimeInMillis();
    }

    private void i() {
        c cVar = this.f64806d;
        if (cVar != null) {
            cVar.cancel();
            this.f64806d = null;
        }
        Timer timer = this.f64804b;
        if (timer != null) {
            timer.cancel();
            this.f64804b = null;
        }
    }

    private String j(Context context, long j11, String str) {
        Calendar calendar = Calendar.getInstance(z.d(str));
        calendar.setTime(new Date(j11));
        int i11 = calendar.get(11);
        int i12 = calendar.get(12);
        String strE = j11 > getTodayEndTimeStamp() ? f.e(context, calendar.get(7)) : "";
        StringBuilder sb2 = new StringBuilder();
        sb2.append(z.a(context, (i11 * 60) + i12));
        if (!TextUtils.isEmpty(strE)) {
            strE = SSLClient.WHITE_SPACE + strE;
        }
        sb2.append(strE);
        sb2.append(z.e(str));
        return sb2.toString();
    }

    private void k() {
        this.f64816s.setVisibility(8);
        this.f64813p.setVisibility(8);
        this.f64817v.setVisibility(8);
        this.f64814q.setVisibility(8);
    }

    private void l(Context context) {
        this.f64810i = context;
        LayoutInflater.from(context).inflate(g.view_next_event_layout, (ViewGroup) this, true);
        this.f64815r = (ImageView) findViewById(rz.f.iv_next_event_type);
        this.f64811k = (TextView) findViewById(rz.f.tv_next_event_time);
        this.f64812o = (TextView) findViewById(rz.f.tv_next_event_action);
        this.f64814q = (TextView) findViewById(rz.f.tv_next_event_desc);
        this.f64816s = (ColorPointView) findViewById(rz.f.color_point_view);
        this.f64817v = (LightingEffectPointView) findViewById(rz.f.lighting_effect_point_view);
        this.f64813p = (TextView) findViewById(rz.f.tv_brightness);
        this.f64809g = new Handler();
        setVisibility(8);
        k();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ String m() {
        return "startEndTimer";
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ String n() {
        return "mTimeStamp: " + this.f64808f + " currentTimestamp: " + System.currentTimeMillis();
    }

    private void o(NextEvent nextEvent, boolean z11) {
        Context context;
        int i11;
        this.f64815r.setImageResource(m.a(nextEvent.getType()));
        if (nextEvent.getType() != 3) {
            setNextEventAction(nextEvent);
            return;
        }
        k();
        TextView textView = this.f64812o;
        if (z11) {
            context = this.f64810i;
            i11 = i.away_mode_ends;
        } else {
            context = this.f64810i;
            i11 = i.away_mode_starts;
        }
        textView.setText(context.getString(i11));
    }

    private void p(String str) {
        this.f64813p.setVisibility(0);
        this.f64813p.setText(str);
    }

    private void q() {
        this.f64803a = new Timer();
        b bVar = new b();
        this.f64805c = bVar;
        this.f64803a.schedule(bVar, 0L, 1000L);
    }

    private void r() {
        l.b(new yf0.a() { // from class: q00.b
            @Override // yf0.a
            public final Object invoke() {
                return ThingNextEventView.m();
            }
        });
        this.f64804b = new Timer();
        c cVar = new c();
        this.f64806d = cVar;
        this.f64804b.schedule(cVar, new Date(this.f64808f));
    }

    private void setNextEventAction(NextEvent nextEvent) {
        k();
        boolean zIsOn = false;
        if (!(nextEvent instanceof BulbNextEvent)) {
            if (nextEvent instanceof PlugNextEvent) {
                PlugNextEvent plugNextEvent = (PlugNextEvent) nextEvent;
                if (plugNextEvent.getFormatDesiredStates() != null) {
                    zIsOn = plugNextEvent.getFormatDesiredStates().isOn();
                } else if (nextEvent.getAction() == 1) {
                    zIsOn = true;
                }
                this.f64812o.setText(zIsOn ? this.f64810i.getString(i.turn_device_on) : this.f64810i.getString(i.turn_device_off));
                return;
            }
            if (nextEvent instanceof TRVNextEvent) {
                this.f64813p.setVisibility(8);
                TRVNextEvent tRVNextEvent = (TRVNextEvent) nextEvent;
                if (tRVNextEvent.getDesiredStatesBean() != null) {
                    if (!(!tRVNextEvent.getDesiredStatesBean().isFrostProtectionOn())) {
                        this.f64812o.setText(this.f64810i.getString(i.smart_action_device_turn_off));
                        this.f64814q.setText("");
                        this.f64814q.setVisibility(8);
                        return;
                    } else {
                        this.f64812o.setText(this.f64810i.getString(i.smart_action_set_temperature_to_temp, tRVNextEvent.getDesiredStatesBean().getTargetTemp() + tRVNextEvent.getDesiredStatesBean().getTempUnit()));
                        this.f64814q.setText("");
                        this.f64814q.setVisibility(0);
                        return;
                    }
                }
                return;
            }
            return;
        }
        BulbNextEvent bulbNextEvent = (BulbNextEvent) nextEvent;
        Map<String, Object> desiredStates = bulbNextEvent.getDesiredStates();
        DesiredStatesBean formatDesiredStates = bulbNextEvent.getFormatDesiredStates();
        if (desiredStates == null || formatDesiredStates == null || !formatDesiredStates.isOn()) {
            this.f64812o.setText(this.f64810i.getString(i.turn_device_off));
            return;
        }
        Object obj = desiredStates.get(DefaultStatesBean.KEY_BRIGHTNESS);
        Object obj2 = desiredStates.get("color_temp");
        Object obj3 = desiredStates.get("hue");
        Object obj4 = desiredStates.get("lighting_effect");
        this.f64812o.setText(this.f64810i.getString(i.turn_device_on));
        if (formatDesiredStates.isAuto()) {
            this.f64812o.setText(com.tplink.libbaseui.base.utils.b.b(this.f64810i, formatDesiredStates.getAutoMode()));
            return;
        }
        if (obj4 != null) {
            LightingEffectData lightingEffectData = formatDesiredStates.getLightingEffectData();
            this.f64817v.setVisibility(0);
            this.f64817v.h(1);
            Integer num = lightingEffectData.brightness;
            if (num != null) {
                p(String.format("%d%s", num, "%"));
                return;
            }
            return;
        }
        if (obj2 == null && obj3 == null) {
            if (obj != null) {
                p(String.format("%d%%", Integer.valueOf(formatDesiredStates.getBrightness())));
                return;
            }
            return;
        }
        if (obj != null) {
            String strE = com.tplink.libbaseui.base.utils.b.e(formatDesiredStates.getColorTemp());
            if (n00.a.d(getContext())) {
                strE = com.tplink.libbaseui.base.utils.b.f(formatDesiredStates.getColorTemp());
            }
            p(String.format("%d%s%s", Integer.valueOf(formatDesiredStates.getBrightness()), "%", strE));
        }
        this.f64816s.setVisibility(0);
        this.f64816s.setInnerCircleColor(com.tplink.libbaseui.base.utils.b.c(formatDesiredStates.getColorTemp(), formatDesiredStates.getHue(), formatDesiredStates.getSaturation()));
    }

    public void g() {
        h();
        i();
        Handler handler = this.f64809g;
        if (handler != null) {
            handler.removeCallbacksAndMessages(null);
            this.f64809g = null;
        }
    }

    public void h() {
        b bVar = this.f64805c;
        if (bVar != null) {
            bVar.cancel();
            this.f64805c = null;
        }
        Timer timer = this.f64803a;
        if (timer != null) {
            timer.cancel();
            this.f64803a = null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0075  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void s(com.tplink.iot.cloud.bean.thing.common.NextEvent r11, java.lang.String r12) {
        /*
            r10 = this;
            r10.i()
            r10.h()
            r0 = 8
            r10.setVisibility(r0)
            if (r11 == 0) goto L8b
            int r0 = r11.getType()
            boolean r0 = com.tplink.libbaseui.base.utils.m.b(r0)
            if (r0 == 0) goto L8b
            int r0 = r11.getType()
            boolean r0 = com.tplink.libbaseui.base.utils.m.b(r0)
            r1 = 1
            r2 = 3
            r3 = 0
            if (r0 == 0) goto L48
            int r0 = r11.getStartTime()
            long r4 = com.tplink.libbaseui.base.utils.y.n(r0, r12)
            int r0 = r11.getType()
            if (r0 != r2) goto L44
            long r6 = java.lang.System.currentTimeMillis()
            int r0 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r0 >= 0) goto L44
            int r0 = r11.getEndTime()
            long r4 = com.tplink.libbaseui.base.utils.y.n(r0, r12)
            r0 = r1
            goto L45
        L44:
            r0 = r3
        L45:
            r10.f64808f = r4
            goto L4b
        L48:
            r4 = 0
            r0 = r3
        L4b:
            q00.a r6 = new q00.a
            r6.<init>()
            g80.l.b(r6)
            long r6 = r10.f64808f
            long r8 = java.lang.System.currentTimeMillis()
            int r6 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r6 <= 0) goto L60
            r10.r()
        L60:
            r10.o(r11, r0)
            int r11 = r11.getType()
            if (r11 == r1) goto L75
            r0 = 2
            if (r11 == r0) goto L6f
            if (r11 == r2) goto L75
            goto L80
        L6f:
            r10.f64807e = r4
            r10.q()
            goto L80
        L75:
            android.widget.TextView r11 = r10.f64811k
            android.content.Context r0 = r10.f64810i
            java.lang.String r12 = r10.j(r0, r4, r12)
            r11.setText(r12)
        L80:
            long r11 = java.lang.System.currentTimeMillis()
            int r11 = (r4 > r11 ? 1 : (r4 == r11 ? 0 : -1))
            if (r11 <= 0) goto L8b
            r10.setVisibility(r3)
        L8b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.libbaseui.base.widget.businessview.ThingNextEventView.s(com.tplink.iot.cloud.bean.thing.common.NextEvent, java.lang.String):void");
    }

    public void setOnNextEventCallback(d dVar) {
        this.f64818w = dVar;
    }

    public ThingNextEventView(Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public ThingNextEventView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f64807e = 0L;
        this.f64808f = 0L;
        l(context);
    }
}
