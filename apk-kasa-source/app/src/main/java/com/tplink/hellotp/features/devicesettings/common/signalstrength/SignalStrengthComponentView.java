package com.tplink.hellotp.features.devicesettings.common.signalstrength;

import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.smarthome.model.SmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import zd0.c;

/* JADX INFO: loaded from: classes3.dex */
public class SignalStrengthComponentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f16935a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f16936b;

    public SignalStrengthComponentView(Context context) {
        super(context);
    }

    private void a() {
        SmartDevice smartDeviceB = c.i().b();
        if (smartDeviceB != null) {
            this.f16935a = smartDeviceB.getDeviceContext();
        }
    }

    private void setSignalStrengthValue(Integer num) {
        if (this.f16936b == null || num == null) {
            return;
        }
        String string = Integer.toString(num.intValue());
        if (TextUtils.isEmpty(string)) {
            return;
        }
        this.f16936b.setText(string + " dBm");
    }

    public void b(DeviceContext deviceContext) {
        this.f16935a = deviceContext;
        if (deviceContext != null) {
            setSignalStrengthValue(deviceContext.getRSSI());
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        b(this.f16935a);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f16936b = (TextView) findViewById(i.signalStrengthValue);
        a();
    }

    public SignalStrengthComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public SignalStrengthComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
