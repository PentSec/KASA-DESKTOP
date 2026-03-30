package com.tplink.hellotp.features.devicesettings.camera.nightvision.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.Nullable;
import com.google.android.material.snackbar.Snackbar;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.i;
import com.tplinkra.iot.devices.camera.DayNightMode;
import com.tplinkra.iot.devices.camera.NightVisionMode;
import gh.b;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCNightVisionModeChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableContainerLayout f16451a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f16452b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16453c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private View f16454d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private NightVisionMode f16455e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    com.tplink.hellotp.ui.c f16456f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f16457g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private DayNightMode f16458i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private i f16459k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private View.OnClickListener f16460o;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCNightVisionModeChoiceView.this.f(KCNightVisionModeChoiceView.this.f16456f.d());
            if (KCNightVisionModeChoiceView.this.f16457g != null) {
                KCNightVisionModeChoiceView.this.f16457g.a(KCNightVisionModeChoiceView.this.getMode());
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (DayNightMode.DAY == KCNightVisionModeChoiceView.this.f16458i) {
                KCNightVisionModeChoiceView kCNightVisionModeChoiceView = KCNightVisionModeChoiceView.this;
                Snackbar.make(kCNightVisionModeChoiceView, kCNightVisionModeChoiceView.getContext().getString(p.day_mode_select_msg), -1).show();
            }
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16463a;

        static {
            int[] iArr = new int[NightVisionMode.values().length];
            f16463a = iArr;
            try {
                iArr[NightVisionMode.IR_LED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16463a[NightVisionMode.LAMP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16463a[NightVisionMode.MOTION_LAMP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public interface d {
        void a(NightVisionMode nightVisionMode);
    }

    public KCNightVisionModeChoiceView(Context context) {
        super(context);
        this.f16459k = new a();
        this.f16460o = new b();
    }

    private void e() {
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.radio_auto);
        this.f16451a = checkableContainerLayout;
        gh.a aVar = new gh.a(checkableContainerLayout);
        CheckableContainerLayout checkableContainerLayout2 = (CheckableContainerLayout) findViewById(u7.i.radio_night_off);
        this.f16452b = checkableContainerLayout2;
        gh.a aVar2 = new gh.a(checkableContainerLayout2);
        CheckableContainerLayout checkableContainerLayout3 = (CheckableContainerLayout) findViewById(u7.i.radio_night_always);
        this.f16453c = checkableContainerLayout3;
        gh.a aVar3 = new gh.a(checkableContainerLayout3);
        aVar.a(new b.C0502b().o(getResources().getString(p.infrared_night_vision_mode_title)).t(getResources().getString(p.infrared_night_vision_subtitle)).p(this.f16460o).n());
        aVar2.a(new b.C0502b().o(getResources().getString(p.full_color_night_vision_mode_title)).t(getResources().getString(p.full_color_night_vision_subtitle)).p(this.f16460o).n());
        aVar3.a(new b.C0502b().o(getResources().getString(p.smart_night_vision_mode_title)).t(getResources().getString(p.smart_vision_night_vision_subtitle)).p(this.f16460o).n());
        com.tplink.hellotp.ui.c cVar = new com.tplink.hellotp.ui.c(this.f16451a, this.f16452b, this.f16453c);
        this.f16456f = cVar;
        cVar.e(this.f16459k);
        View viewFindViewById = findViewById(u7.i.choice_view);
        this.f16454d = viewFindViewById;
        viewFindViewById.setOnClickListener(this.f16460o);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void f(int i11) {
        if (i11 == u7.i.radio_auto) {
            h();
        } else if (i11 == u7.i.radio_night_off) {
            g();
        } else if (i11 == u7.i.radio_night_always) {
            i();
        }
    }

    private void g() {
        this.f16452b.setChecked(true);
        this.f16455e = NightVisionMode.LAMP;
    }

    private void h() {
        this.f16451a.setChecked(true);
        this.f16455e = NightVisionMode.IR_LED;
    }

    private void i() {
        this.f16453c.setChecked(true);
        this.f16455e = NightVisionMode.MOTION_LAMP;
    }

    public void d(boolean z11) {
        this.f16451a.w(z11);
        this.f16452b.w(z11);
        this.f16453c.w(z11);
    }

    public NightVisionMode getMode() {
        return this.f16455e;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        e();
    }

    public void setDayNightMode(DayNightMode dayNightMode) {
        this.f16458i = dayNightMode;
        d(DayNightMode.DAY != dayNightMode);
    }

    public void setMode(NightVisionMode nightVisionMode) {
        if (nightVisionMode == null) {
            return;
        }
        int i11 = c.f16463a[nightVisionMode.ordinal()];
        if (i11 == 1) {
            h();
        } else if (i11 == 2) {
            g();
        } else {
            if (i11 != 3) {
                return;
            }
            i();
        }
    }

    public void setModeChangeListener(d dVar) {
        this.f16457g = dVar;
    }

    public KCNightVisionModeChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16459k = new a();
        this.f16460o = new b();
    }

    public KCNightVisionModeChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16459k = new a();
        this.f16460o = new b();
    }
}
