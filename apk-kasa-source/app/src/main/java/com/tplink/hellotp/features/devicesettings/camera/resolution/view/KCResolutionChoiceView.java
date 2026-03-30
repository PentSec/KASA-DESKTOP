package com.tplink.hellotp.features.devicesettings.camera.resolution.view;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.Nullable;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;
import gh.b;
import u7.h;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCResolutionChoiceView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private CheckableContainerLayout f16568a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private CheckableContainerLayout f16569b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private CheckableContainerLayout f16570c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ImageView f16571d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16572e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private VideoResolution f16573f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private gh.a f16574g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private gh.a f16575i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private gh.a f16576k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private c f16577o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f16578p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private i f16579q;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            KCResolutionChoiceView.this.d(KCResolutionChoiceView.this.f16577o.d());
        }
    }

    static /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f16581a;

        static {
            int[] iArr = new int[VideoResolution.values().length];
            f16581a = iArr;
            try {
                iArr[VideoResolution.RESOLUTION_2560x1440.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f16581a[VideoResolution.RESOLUTION_2304x1296.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f16581a[VideoResolution.RESOLUTION_1080P.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f16581a[VideoResolution.RESOLUTION_720P.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f16581a[VideoResolution.RESOLUTION_360P.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public KCResolutionChoiceView(Context context) {
        super(context);
        this.f16579q = new a();
    }

    private void c() {
        this.f16574g.a(new b.C0502b().o(getResources().getString(p.kc_resolution_1080p)).t(getResources().getString(p.kc_resolution_1080p_desc)).n());
        this.f16575i.a(new b.C0502b().o(getResources().getString(p.kc_resolution_720p)).t(getResources().getString(p.kc_resolution_720p_desc)).n());
        this.f16576k.a(new b.C0502b().o(getResources().getString(p.kc_resolution_360p)).n());
        TextView textView = this.f16572e;
        if (textView != null) {
            textView.setVisibility(0);
            this.f16572e.setText(getResources().getString(p.kc_resolution_360p_tag));
        }
        c cVar = new c(this.f16568a, this.f16569b, this.f16570c);
        this.f16577o = cVar;
        cVar.e(this.f16579q);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void d(int i11) {
        if (i11 == u7.i.best_quality) {
            e();
            f();
        } else if (i11 == u7.i.better_quality) {
            g();
            h();
        } else if (i11 == u7.i.good_quality) {
            i();
            j();
        }
    }

    private void e() {
        this.f16571d.setImageResource(h.best_quality_preview);
        this.f16568a.setChecked(true);
    }

    private void f() {
        if (td0.b.T(this.f16578p)) {
            this.f16573f = VideoResolution.RESOLUTION_2560x1440;
        } else if (td0.b.S(this.f16578p)) {
            this.f16573f = VideoResolution.RESOLUTION_2304x1296;
        } else {
            this.f16573f = VideoResolution.RESOLUTION_1080P;
        }
    }

    private void g() {
        this.f16571d.setImageResource(h.better_quality_preview);
        this.f16569b.setChecked(true);
    }

    private void h() {
        if (td0.b.G(this.f16578p)) {
            this.f16573f = VideoResolution.RESOLUTION_1080P;
        } else {
            this.f16573f = VideoResolution.RESOLUTION_720P;
        }
    }

    private void i() {
        this.f16571d.setImageResource(h.good_quality_preview);
        this.f16570c.setChecked(true);
    }

    private void j() {
        if (td0.b.G(this.f16578p)) {
            this.f16573f = VideoResolution.RESOLUTION_720P;
        } else {
            this.f16573f = VideoResolution.RESOLUTION_360P;
        }
    }

    private void k() {
        DeviceContext deviceContext = this.f16578p;
        if (deviceContext == null || TextUtils.isEmpty(deviceContext.getModel())) {
            return;
        }
        if (td0.b.G(this.f16578p)) {
            if (td0.b.T(this.f16578p)) {
                this.f16574g.a(new b.C0502b().o(getResources().getString(p.kc_resolution_2k_qhd)).t(getResources().getString(p.kc_resolution_2k_value)).n());
            } else if (td0.b.S(this.f16578p)) {
                this.f16574g.a(new b.C0502b().o(getResources().getString(p.kc_resolution_2k)).t(getResources().getString(p.kc_resolution_3mp_value)).n());
            }
            this.f16575i.a(new b.C0502b().o(getResources().getString(p.kc_resolution_1080p)).t(getResources().getString(p.kc_resolution_1080p_desc)).n());
            this.f16576k.a(new b.C0502b().o(getResources().getString(p.kc_resolution_720p)).t(getResources().getString(p.kc_resolution_720p_desc)).n());
            TextView textView = this.f16572e;
            if (textView != null) {
                textView.setVisibility(0);
                this.f16572e.setText(getResources().getString(p.kc_resolution_720p_tag));
            }
        }
        c cVar = new c(this.f16568a, this.f16569b, this.f16570c);
        this.f16577o = cVar;
        cVar.e(this.f16579q);
    }

    public VideoResolution getResolution() {
        return this.f16573f;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        if (isInEditMode()) {
            return;
        }
        this.f16568a = (CheckableContainerLayout) findViewById(u7.i.best_quality);
        this.f16569b = (CheckableContainerLayout) findViewById(u7.i.better_quality);
        this.f16570c = (CheckableContainerLayout) findViewById(u7.i.good_quality);
        this.f16571d = (ImageView) findViewById(u7.i.image_preview);
        this.f16574g = new gh.a(this.f16568a);
        this.f16575i = new gh.a(this.f16569b);
        this.f16576k = new gh.a(this.f16570c);
        this.f16572e = (TextView) this.f16570c.findViewById(u7.i.text_control_name_tag);
        c();
    }

    public void setResolution(VideoResolution videoResolution, DeviceContext deviceContext) {
        if (videoResolution == null || deviceContext == null) {
            return;
        }
        this.f16578p = deviceContext;
        this.f16573f = videoResolution;
        k();
        int i11 = b.f16581a[videoResolution.ordinal()];
        if (i11 == 1 || i11 == 2) {
            e();
            return;
        }
        if (i11 == 3) {
            if (td0.b.G(this.f16578p)) {
                g();
                return;
            } else {
                e();
                return;
            }
        }
        if (i11 != 4) {
            if (i11 != 5) {
                return;
            }
            i();
        } else if (td0.b.G(this.f16578p)) {
            i();
        } else {
            g();
        }
    }

    public KCResolutionChoiceView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16579q = new a();
    }

    public KCResolutionChoiceView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16579q = new a();
    }
}
