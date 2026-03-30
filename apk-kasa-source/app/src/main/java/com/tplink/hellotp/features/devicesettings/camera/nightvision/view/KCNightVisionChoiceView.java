package com.tplink.hellotp.features.devicesettings.camera.nightvision.view;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.camera.nightvision.view.KCNightVisionModeChoiceView;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import gh.b;
import nf.g;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCNightVisionChoiceView extends LinearLayout implements KCNightVisionModeChoiceView.d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableContainerLayout f16432a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f16433b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16434c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f16435d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private LinearLayout f16436e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private KCNightVisionModeChoiceView f16437f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private TextView f16438g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DayNightMode f16439i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private NightVisionMode f16440k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f16441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private gh.a f16442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private gh.a f16443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private gh.a f16444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    c f16445s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f16446v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private i f16447w;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCNightVisionChoiceView.this.d(KCNightVisionChoiceView.this.f16445s.d());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16449a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f16450b;

        static {
            int[] iArr = new int[NightVisionMode.values().length];
            f16450b = iArr;
            try {
                iArr[NightVisionMode.IR_LED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16450b[NightVisionMode.LAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16450b[NightVisionMode.MOTION_LAMP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[DayNightMode.values().length];
            f16449a = iArr2;
            try {
                iArr2[DayNightMode.AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16449a[DayNightMode.DAY.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f16449a[DayNightMode.NIGHT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public KCNightVisionChoiceView(Context context) {
        super(context);
        this.f16441o = true;
        this.f16447w = new a();
    }

    private void c() {
        this.f16442p.a(new b.C0502b().o(getResources().getString(p.kc_vision_mode_auto)).t(getResources().getString(p.night_vision_automatic_desc)).n());
        this.f16443q.a(new b.C0502b().o(getResources().getString(p.night_vision_off)).t(getResources().getString(p.night_vision_off_desc)).n());
        this.f16444r.a(new b.C0502b().o(getResources().getString(p.night_vision_always_on)).t(getResources().getString(p.night_vision_always_on_desc)).n());
        c cVar = new c(this.f16432a, this.f16433b, this.f16434c);
        this.f16445s = cVar;
        cVar.e(this.f16447w);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i11) {
        if (i11 == u7.i.radio_auto) {
            e();
        } else if (i11 == u7.i.radio_night_off) {
            f();
        } else if (i11 == u7.i.radio_night_always) {
            g();
        }
    }

    private void e() {
        this.f16432a.setChecked(true);
        this.f16439i = DayNightMode.AUTO;
        j();
        h();
    }

    private void f() {
        this.f16433b.setChecked(true);
        this.f16439i = DayNightMode.DAY;
        j();
        h();
    }

    private void g() {
        this.f16434c.setChecked(true);
        this.f16439i = DayNightMode.NIGHT;
        j();
        h();
    }

    private void h() {
        DayNightMode dayNightMode;
        NightVisionMode nightVisionMode = this.f16440k;
        if (nightVisionMode == null || (dayNightMode = this.f16439i) == null) {
            return;
        }
        if (dayNightMode == DayNightMode.DAY) {
            this.f16438g.setVisibility(8);
            return;
        }
        if (nightVisionMode != NightVisionMode.MOTION_LAMP) {
            this.f16438g.setVisibility(8);
        } else if (this.f16441o) {
            this.f16438g.setVisibility(8);
        } else {
            this.f16438g.setVisibility(0);
        }
    }

    private void j() {
        DayNightMode dayNightMode = this.f16439i;
        if (dayNightMode == null) {
            return;
        }
        this.f16437f.setDayNightMode(dayNightMode);
        NightVisionMode nightVisionMode = this.f16440k;
        if (nightVisionMode == null) {
            int i11 = b.f16449a[this.f16439i.ordinal()];
            if (i11 == 1) {
                this.f16435d.setImageResource(h.infrared_auto);
                return;
            } else if (i11 == 2) {
                this.f16435d.setImageResource(h.night_vision_off);
                return;
            } else {
                if (i11 != 3) {
                    return;
                }
                this.f16435d.setImageResource(h.infrared_on);
                return;
            }
        }
        int i12 = b.f16450b[nightVisionMode.ordinal()];
        if (i12 == 1) {
            DayNightMode dayNightMode2 = this.f16439i;
            if (dayNightMode2 == DayNightMode.AUTO) {
                this.f16435d.setImageResource(h.infrared_auto);
                return;
            } else if (dayNightMode2 == DayNightMode.DAY) {
                this.f16435d.setImageResource(h.night_vision_off);
                return;
            } else {
                this.f16435d.setImageResource(h.infrared_on);
                return;
            }
        }
        if (i12 == 2) {
            DayNightMode dayNightMode3 = this.f16439i;
            if (dayNightMode3 == DayNightMode.AUTO) {
                this.f16435d.setImageResource(h.full_color_auto_and_on);
                return;
            } else if (dayNightMode3 == DayNightMode.DAY) {
                this.f16435d.setImageResource(h.night_vision_off);
                return;
            } else {
                this.f16435d.setImageResource(h.full_color_auto_and_on);
                return;
            }
        }
        if (i12 != 3) {
            return;
        }
        DayNightMode dayNightMode4 = this.f16439i;
        if (dayNightMode4 == DayNightMode.AUTO) {
            this.f16435d.setImageResource(h.smart_auto_and_on);
        } else if (dayNightMode4 == DayNightMode.DAY) {
            this.f16435d.setImageResource(h.night_vision_off);
        } else {
            this.f16435d.setImageResource(h.smart_auto_and_on);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.nightvision.view.KCNightVisionModeChoiceView.d
    public void a(NightVisionMode nightVisionMode) {
        this.f16440k = nightVisionMode;
        j();
        h();
    }

    public DayNightMode getMode() {
        return this.f16439i;
    }

    public NightVisionMode getNightVisionMode() {
        return this.f16440k;
    }

    public void i(boolean z11) {
        LinearLayout linearLayout = this.f16436e;
        if (linearLayout != null) {
            linearLayout.setVisibility(z11 ? 0 : 8);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.radio_auto);
        this.f16432a = checkableContainerLayout;
        this.f16442p = new gh.a(checkableContainerLayout);
        CheckableContainerLayout checkableContainerLayout2 = (CheckableContainerLayout) findViewById(u7.i.radio_night_off);
        this.f16433b = checkableContainerLayout2;
        this.f16443q = new gh.a(checkableContainerLayout2);
        CheckableContainerLayout checkableContainerLayout3 = (CheckableContainerLayout) findViewById(u7.i.radio_night_always);
        this.f16434c = checkableContainerLayout3;
        this.f16444r = new gh.a(checkableContainerLayout3);
        this.f16435d = (ImageView) findViewById(u7.i.image_preview);
        this.f16436e = (LinearLayout) findViewById(u7.i.view_night_version_mode_container);
        KCNightVisionModeChoiceView kCNightVisionModeChoiceView = (KCNightVisionModeChoiceView) findViewById(u7.i.view_night_version_mode_panel);
        this.f16437f = kCNightVisionModeChoiceView;
        kCNightVisionModeChoiceView.setModeChangeListener(this);
        this.f16438g = (TextView) findViewById(u7.i.motion_detection_off_indicator);
        c();
    }

    public void setMode(DayNightMode dayNightMode) {
        if (dayNightMode == null) {
            return;
        }
        int i11 = b.f16449a[dayNightMode.ordinal()];
        if (i11 == 1) {
            e();
        } else if (i11 == 2) {
            f();
        } else {
            if (i11 != 3) {
                return;
            }
            g();
        }
    }

    public void setMotionEnabled(boolean z11) {
        this.f16441o = z11;
        h();
    }

    public void setNightVisionMode(NightVisionMode nightVisionMode, boolean z11) {
        if (nightVisionMode != null) {
            this.f16440k = nightVisionMode;
            this.f16437f.setMode(nightVisionMode);
            this.f16441o = z11;
            j();
            h();
        }
    }

    public void setNightVisionModeClickedListener(g gVar) {
        if (gVar != null) {
            this.f16446v = gVar;
        }
    }

    public void setSupportNightVisionMode(boolean z11) {
        if (z11) {
            this.f16443q.h(getResources().getString(p.day_mode));
            this.f16443q.r(getResources().getString(p.day_mode_subtitle));
            this.f16444r.h(getResources().getString(p.night_mode));
            this.f16444r.r(getResources().getString(p.night_mode_subtitle));
            this.f16437f.setVisibility(0);
        }
    }

    public KCNightVisionChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16441o = true;
        this.f16447w = new a();
    }

    public KCNightVisionChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16441o = true;
        this.f16447w = new a();
    }
}
