package com.tplink.hellotp.features.device.detail.camera.upgradefirmware;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.blur.CameraSnapshotBlurImageView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.devices.DeviceContext;
import hc.a;
import hc.b;
import hc.c;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class CameraUpgradeFwView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f13322e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraSnapshotBlurImageView f13323f;

    public CameraUpgradeFwView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a i1() {
        return new c(td0.c.o(zd0.a.s(getContext())), i.u().c());
    }

    public void k(DeviceContext deviceContext) {
        if (this.f13323f == null) {
            this.f13323f = (CameraSnapshotBlurImageView) findViewById(u7.i.blur_overlay_view);
        }
        this.f13323f.a(deviceContext.getDeviceId());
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
        this.f13322e = (TextView) findViewById(u7.i.tv_upgrade_status);
        this.f13323f = (CameraSnapshotBlurImageView) findViewById(u7.i.blur_overlay_view);
    }

    public void p(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        getPresenter().Z(deviceContext, androidResponseHandler);
    }

    @Override // hc.b
    public void ub(int i11) {
        this.f13322e.setText(i11 + "%");
    }

    public CameraUpgradeFwView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraUpgradeFwView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
