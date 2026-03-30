package com.tplink.hellotp.features.devicesettings.common.time.timezone;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.TextView;
import com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout;
import com.tplinkra.iot.devices.DeviceContext;
import mg.a;
import mg.b;
import x7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceTimeZoneView extends AbstractMvpFrameLayout<b, a> implements b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    TextView f16957e;

    public DeviceTimeZoneView(Context context) {
        super(context);
    }

    @Override // mg.b
    public void b7(String str) {
        this.f16957e.setText(str);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpFrameLayout, q4.e
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public a i1() {
        c.i();
        return new mg.c(zd0.a.r(), i.u().i().a());
    }

    public void k(DeviceContext deviceContext) {
        if (deviceContext == null || getPresenter() == null) {
            return;
        }
        getPresenter().p3(deviceContext);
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
        this.f16957e = (TextView) findViewById(u7.i.text_control_value);
    }

    public DeviceTimeZoneView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceTimeZoneView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
