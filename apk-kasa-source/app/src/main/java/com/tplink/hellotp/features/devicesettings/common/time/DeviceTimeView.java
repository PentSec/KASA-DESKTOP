package com.tplink.hellotp.features.devicesettings.common.time;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.Date;
import kg.a;
import kg.b;
import kg.c;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeView extends AbstractMvpFrameLayout<c, b> implements c {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f16950e;

    public DeviceTimeView(Context context) {
        super(context);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public b i1() {
        zd0.c.i();
        return new a(zd0.a.r());
    }

    public void k(DeviceContext deviceContext) {
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        getPresenter().D3(deviceContext);
    }

    @Override // kg.c
    public void n2(Date date) {
        if (getContext() == null) {
            return;
        }
        String strF = TpTime.f(date, getContext());
        if (TextUtils.isEmpty(strF)) {
            return;
        }
        this.f16950e.setText(strF);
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
        super.onFinishInflate();
        this.f16950e = (TextView) findViewById(i.text_control_value);
    }

    public DeviceTimeView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceTimeView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
