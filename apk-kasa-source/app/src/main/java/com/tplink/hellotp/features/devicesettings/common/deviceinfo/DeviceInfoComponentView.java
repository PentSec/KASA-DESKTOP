package com.tplink.hellotp.features.devicesettings.common.deviceinfo;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplinkra.iot.devices.DeviceContext;
import td0.c;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceInfoComponentView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f16845a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f16846b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TextView f16847c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TextView f16848d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private DeviceContext f16849e;

    public DeviceInfoComponentView(Context context) {
        super(context);
    }

    private View a(int i11, int i12) {
        View viewFindViewById;
        View viewFindViewById2 = findViewById(i11);
        return (viewFindViewById2 != null || (viewFindViewById = findViewById(i12)) == null) ? viewFindViewById2 : viewFindViewById.findViewById(i.text_control_value);
    }

    private void setDeviceInfo(DeviceContext deviceContext) {
        setModelView(deviceContext.getModel());
        setMacAddressView(c.s(deviceContext.getDeviceAddress()));
        TextView textView = this.f16847c;
        if (textView != null) {
            textView.setText(deviceContext.getHardwareVersion());
        }
        if (this.f16848d != null) {
            this.f16848d.setText(FirmwareVersionStringParser.a(deviceContext).parse(deviceContext.getSoftwareVersion()));
        }
    }

    private void setModelView(String str) {
        if (this.f16845a != null) {
            this.f16845a.setText(c.u(str));
        }
    }

    public void b(DeviceContext deviceContext) {
        this.f16849e = deviceContext;
        if (deviceContext != null) {
            setDeviceInfo(deviceContext);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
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
        this.f16845a = (TextView) a(i.model_text, i.layout_model_view);
        this.f16846b = (TextView) a(i.mac_address_text, i.layout_mac_address_view);
        this.f16847c = (TextView) a(i.hardware_version_text, i.layout_hardware_version_view);
        this.f16848d = (TextView) a(i.firmware_version_text, i.layout_firmware_version_view);
    }

    public void setMacAddressView(String str) {
        TextView textView = this.f16846b;
        if (textView != null) {
            textView.setText(str);
        }
    }

    public DeviceInfoComponentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public DeviceInfoComponentView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
