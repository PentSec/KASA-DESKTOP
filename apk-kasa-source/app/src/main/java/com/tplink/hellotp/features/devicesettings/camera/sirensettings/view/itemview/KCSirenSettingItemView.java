package com.tplink.hellotp.features.devicesettings.camera.sirensettings.view.itemview;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import cg.a;
import cg.b;
import cg.c;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.CameraSirenConfig;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCSirenSettingItemView extends AbstractMvpLinearLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16781e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private CameraSirenConfig f16782f;

    public KCSirenSettingItemView(Context context) {
        super(context);
    }

    private void k(boolean z11) {
        if (z11) {
            this.f16781e.setText(getContext().getString(p.camera_kc200_setting_siren_enable));
        } else {
            this.f16781e.setText(getContext().getString(p.camera_kc200_setting_siren_disable));
        }
    }

    private void w(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState;
        if (deviceContext == null || (cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class)) == null || cameraDeviceState.getSirenEnabled() == null) {
            return;
        }
        k(Utils.O(cameraDeviceState.getSirenEnabled(), false));
    }

    @Override // cg.b
    public void U4(CameraSirenConfig cameraSirenConfig) {
        this.f16782f = cameraSirenConfig;
        this.f16781e.setVisibility(0);
        k(cameraSirenConfig.isEnabled());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public a td() {
        return new c(zd0.a.s(getContext()));
    }

    public CameraSirenConfig getCameraSirenConfig() {
        return this.f16782f;
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(i1());
        TextView textView = (TextView) findViewById(i.text_control_value);
        this.f16781e = textView;
        textView.setVisibility(0);
    }

    public void p(DeviceContext deviceContext) {
        w(deviceContext);
        if (getPresenter() != null) {
            getPresenter().A7(deviceContext);
        }
    }

    public KCSirenSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KCSirenSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
