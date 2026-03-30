package com.tplink.hellotp.features.devicesettings.common.devicecompatibility;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplinkra.iot.devices.DeviceContext;
import nb.b;
import u7.f;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceCompatibilityComponentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f16835a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f16836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f16837c;

    public DeviceCompatibilityComponentView(Context context) {
        super(context);
    }

    private void setCompatibilityDetailTextView(boolean z11) {
        int i11 = p.device_settings_works_with_kasa_unsupported_detail;
        if (z11) {
            i11 = p.device_settings_works_with_kasa_supported_detail;
        }
        this.f16836b.setText(i11);
    }

    private void setCompatibilityTextView(boolean z11) {
        int color = getResources().getColor(f.scarlet);
        int i11 = p.device_settings_works_with_kasa_unsupported;
        if (z11) {
            color = getResources().getColor(f.warm_grey);
            i11 = p.device_settings_works_with_kasa_supported;
        }
        this.f16835a.setTextColor(color);
        this.f16835a.setText(i11);
    }

    public void a(DeviceContext deviceContext) {
        this.f16837c = deviceContext;
        if (deviceContext != null) {
            boolean zA = b.b(deviceContext, getContext()).a(deviceContext, "CERTIFIED_WITH_ROUTER");
            setCompatibilityTextView(zA);
            setCompatibilityDetailTextView(zA);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    protected void onAttachedToWindow() {
        if (isInEditMode()) {
            return;
        }
        super.onAttachedToWindow();
        a(this.f16837c);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f16835a = (TextView) findViewById(i.compatibility_text);
        this.f16836b = (TextView) findViewById(i.compatibility_text_detail);
    }

    public DeviceCompatibilityComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceCompatibilityComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
