package com.tplink.hellotp.features.devicesettings.camera.rotation;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class KCRotationSettingItemView extends AbstractMvpLinearLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private TextView f16582e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Integer f16583f;

    public KCRotationSettingItemView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.rotation.b
    public void c0(Integer num) {
        this.f16583f = num;
        this.f16582e.setVisibility(0);
        int iIntValue = num.intValue();
        if (iIntValue == 0) {
            this.f16582e.setText(getContext().getString(p.kc_video_rotation_normal));
        } else {
            if (iIntValue != 180) {
                return;
            }
            this.f16582e.setText(getContext().getString(p.kc_video_rotation_upside_down));
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpLinearLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a td() {
        return new c(zd0.a.s(getContext()));
    }

    public Integer getRotationDegree() {
        return this.f16583f;
    }

    public void k(DeviceContext deviceContext) {
        if (getPresenter() != null) {
            getPresenter().E0(deviceContext);
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        setPresenter(td());
        if (this.f16582e == null) {
            this.f16582e = (TextView) findViewById(i.text_control_value);
        }
    }

    public KCRotationSettingItemView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public KCRotationSettingItemView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
