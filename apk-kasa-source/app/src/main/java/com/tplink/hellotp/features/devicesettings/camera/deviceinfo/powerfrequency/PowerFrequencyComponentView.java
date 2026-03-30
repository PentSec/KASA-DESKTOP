package com.tplink.hellotp.features.devicesettings.camera.deviceinfo.powerfrequency;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.util.AttributeSet;
import android.util.Log;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.tplink.hellotp.ui.CheckableContainerLayout;
import com.tplink.hellotp.ui.c;
import com.tplink.hellotp.ui.i;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import gh.b;
import kf.b;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class PowerFrequencyComponentView extends AbstractMvpLinearLayout<b, kf.a> implements b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f16342q = "PowerFrequencyComponentView";

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private gh.a f16343e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private gh.a f16344f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CheckableContainerLayout f16345g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private CheckableContainerLayout f16346i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private c f16347k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f16348o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private i f16349p;

    class a implements i<CheckableContainerLayout> {
        a() {
        }

        @Override // com.tplink.hellotp.ui.i
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public void v9(CheckableContainerLayout checkableContainerLayout, boolean z11) {
            int iD = PowerFrequencyComponentView.this.f16347k.d();
            if (iD == u7.i.sixty_hertz_frequency) {
                PowerFrequencyComponentView.this.p(60);
            } else if (iD == u7.i.fifty_hertz_frequency) {
                PowerFrequencyComponentView.this.p(50);
            }
        }
    }

    public PowerFrequencyComponentView(Context context) {
        super(context);
        this.f16349p = new a();
    }

    private Activity getActivityFrom() {
        try {
            Context context = getContext();
            if (context instanceof Activity) {
                return (Activity) context;
            }
            if (context instanceof ContextWrapper) {
                return (Activity) ((ContextWrapper) context).getBaseContext();
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f16342q, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void p(int i11) {
        if (getPresenter() != null) {
            L(true);
            getPresenter().Y5(this.f16348o, i11);
        }
    }

    private void x(boolean z11) {
        this.f16343e.A(z11);
        this.f16344f.A(z11);
    }

    @Override // kf.b
    public void L(boolean z11) {
        Activity activityFrom = getActivityFrom();
        if (activityFrom != null) {
            if (z11) {
                ln.b.b((AppCompatActivity) activityFrom, ln.b.f82009a);
            } else {
                ln.b.g((AppCompatActivity) activityFrom, ln.b.f82009a);
            }
        }
        x(false);
    }

    @Override // kf.b
    public void n(IOTResponse iOTResponse) {
        Toast.makeText(getContext(), getResources().getString(p.error_try_again_later), 0).show();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        CheckableContainerLayout checkableContainerLayout = (CheckableContainerLayout) findViewById(u7.i.fifty_hertz_frequency);
        this.f16345g = checkableContainerLayout;
        gh.a aVar = new gh.a(checkableContainerLayout);
        this.f16343e = aVar;
        aVar.a(new b.C0502b().o("50 Hz").t(getResources().getString(p.device_settings_other_region)).n());
        CheckableContainerLayout checkableContainerLayout2 = (CheckableContainerLayout) findViewById(u7.i.sixty_hertz_frequency);
        this.f16346i = checkableContainerLayout2;
        gh.a aVar2 = new gh.a(checkableContainerLayout2);
        this.f16344f = aVar2;
        aVar2.a(new b.C0502b().o("60 Hz").t(getResources().getString(p.device_settings_america_region)).n());
        c cVar = new c(this.f16345g, this.f16346i);
        this.f16347k = cVar;
        cVar.e(this.f16349p);
    }

    @Override // kf.b
    public void u7(int i11) {
        if (i11 == 50) {
            this.f16347k.i(this.f16345g, true);
        } else if (i11 == 60) {
            this.f16347k.i(this.f16346i, true);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
    public kf.a i1() {
        return new kf.c(zd0.a.s(getContext()));
    }

    public void y(DeviceContext deviceContext) {
        this.f16348o = deviceContext;
        if (getPresenter() != null) {
            x(true);
            getPresenter().U5(deviceContext);
        }
    }

    public PowerFrequencyComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f16349p = new a();
    }

    public PowerFrequencyComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
        this.f16349p = new a();
    }
}
