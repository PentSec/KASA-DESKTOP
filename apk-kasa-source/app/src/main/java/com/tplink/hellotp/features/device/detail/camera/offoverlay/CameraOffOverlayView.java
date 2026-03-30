package com.tplink.hellotp.features.device.detail.camera.offoverlay;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import com.tplink.hellotp.domain.device.common.AuthenticatingIOTDeviceInteractor;
import com.tplink.hellotp.ui.ButtonWithProgressView;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import u7.p;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraOffOverlayView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f13158e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private ButtonWithProgressView f13159f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CameraSnapshotBlurImageView f13160g;

    public CameraOffOverlayView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.offoverlay.b
    public void H1(boolean z11) {
        if (z11) {
            this.f13159f.c();
        } else {
            this.f13159f.a();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a i1() {
        UserContext userContextO = td0.c.o(zd0.a.s(getContext()));
        i iVarU = i.u();
        return new c(userContextO, iVarU.c(), (AuthenticatingIOTDeviceInteractor) iVarU.h().get(AuthenticatingIOTDeviceInteractor.class));
    }

    public void k(DeviceContext deviceContext) {
        this.f13158e.setText(getResources().getString(p.kc_detail_camera_off, deviceContext.getDeviceAlias()));
        this.f13160g.a(deviceContext.getDeviceId());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, android.view.ViewGroup, android.view.View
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
        this.f13158e = (TextView) findViewById(u7.i.camera_off_text_view);
        this.f13159f = (ButtonWithProgressView) findViewById(u7.i.turn_on_button);
        this.f13160g = (CameraSnapshotBlurImageView) findViewById(u7.i.blur_overlay_view);
    }

    public void p(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        if (getPresenter() != null) {
            H1(true);
            getPresenter().O4(deviceContext, androidResponseHandler);
        }
    }

    public void setTurnOnButtonClickListener(View.OnClickListener onClickListener) {
        ButtonWithProgressView buttonWithProgressView = this.f13159f;
        if (buttonWithProgressView != null) {
            buttonWithProgressView.setOnClickListener(onClickListener);
        }
    }

    public CameraOffOverlayView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraOffOverlayView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
