package com.tplink.hellotp.features.device.detail.camera.siren;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.Toast;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import java.util.concurrent.TimeUnit;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SirenPrimedComponentView extends AbstractMvpFrameLayout<gc.b, gc.a> implements gc.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f13313e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private SirenPrimedButtonView f13314f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private c f13315g;

    class a extends AnimatorListenerAdapter {
        a() {
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationCancel(Animator animator) {
            super.onAnimationCancel(animator);
            SirenPrimedComponentView.this.f13314f.setOn(false);
            if (SirenPrimedComponentView.this.f13315g != null) {
                SirenPrimedComponentView.this.f13315g.a(false, 0L);
            }
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SirenPrimedComponentView.this.w9(true);
            boolean zB = SirenPrimedComponentView.this.f13314f.B();
            SirenPrimedComponentView sirenPrimedComponentView = SirenPrimedComponentView.this;
            sirenPrimedComponentView.E(sirenPrimedComponentView.f13313e, zB);
        }
    }

    public interface c {
        void a(boolean z11, long j11);
    }

    public SirenPrimedComponentView(Context context) {
        super(context);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E(DeviceContext deviceContext, boolean z11) {
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        getPresenter().Q0(deviceContext, z11);
    }

    public void A(DeviceContext deviceContext) {
        this.f13313e = deviceContext;
        if (((CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class)) != null) {
            setSirenDuration(Utils.J(r3.getSirenDuration(), SirenDuration.SHORT.getValue()));
        }
    }

    public void B(DeviceContext deviceContext, boolean z11, long j11) {
        A(deviceContext);
        this.f13314f.setOn(z11);
        if (z11) {
            G(j11);
        }
    }

    public void G(long j11) {
        if (!this.f13314f.A() || j11 <= 0) {
            return;
        }
        this.f13314f.setTimeProgress(TimeUnit.SECONDS.toMillis(j11));
    }

    @Override // gc.b
    public void ic(boolean z11) {
        this.f13314f.setOn(z11);
        SirenDuration sirenDuration = SirenDuration.SHORT;
        long value = sirenDuration.getValue();
        if (z11) {
            CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f13313e, CameraDeviceState.class);
            if (cameraDeviceState != null) {
                value = Utils.J(cameraDeviceState.getSirenDuration(), sirenDuration.getValue());
            }
            setSirenDuration(value);
            G(value);
        }
        c cVar = this.f13315g;
        if (cVar != null) {
            cVar.a(z11, value);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(i1());
        SirenPrimedButtonView sirenPrimedButtonView = (SirenPrimedButtonView) findViewById(i.button_siren_primed_view);
        this.f13314f = sirenPrimedButtonView;
        sirenPrimedButtonView.setTimeProgressListener(new a());
        this.f13314f.setOnClickListener(new b());
    }

    public void setListener(c cVar) {
        this.f13315g = cVar;
    }

    public void setSirenDuration(long j11) {
        this.f13314f.setSirenDuration(TimeUnit.SECONDS.toMillis(j11));
    }

    @Override // gc.b
    public void t7(IOTResponse iOTResponse) {
        Toast.makeText(getContext(), getResources().getString(p.request_failed_dialog_message), 1).show();
    }

    @Override // gc.b
    public void w9(boolean z11) {
        this.f13314f.E(z11);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: x, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public gc.a td() {
        x7.i iVarU = x7.i.u();
        return new com.tplink.hellotp.features.device.detail.camera.siren.a((com.tplink.hellotp.domain.device.alertsound.a) iVarU.h().get(com.tplink.hellotp.domain.device.alertsound.a.class), (i8.a) iVarU.h().get(i8.a.class));
    }

    public void y() {
        if (getPresenter() != null) {
            getPresenter().W1();
        }
    }

    public SirenPrimedComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SirenPrimedComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
