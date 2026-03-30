package com.tplink.hellotp.features.device.detail.zdevice.view;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tplinkra.iot.devices.DeviceContext;
import u7.h;
import u7.i;

/* JADX INFO: loaded from: classes3.dex */
public class ZDeviceBatteryView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    ImageView f14664a;

    public ZDeviceBatteryView(Context context) {
        super(context);
    }

    private Drawable a(int i11) {
        Resources resources = getResources();
        return i11 >= 95 ? resources.getDrawable(h.icon_kasa_battery_100) : (i11 < 90 || i11 >= 95) ? (i11 < 80 || i11 >= 90) ? (i11 < 70 || i11 >= 80) ? (i11 < 60 || i11 >= 70) ? (i11 < 50 || i11 >= 60) ? (i11 < 40 || i11 >= 50) ? (i11 < 30 || i11 >= 40) ? (i11 < 20 || i11 >= 30) ? (i11 < 10 || i11 >= 20) ? resources.getDrawable(h.icon_battery_0) : resources.getDrawable(h.icon_battery_10) : resources.getDrawable(h.icon_kasa_battery_20) : resources.getDrawable(h.icon_battery_30) : resources.getDrawable(h.icon_battery_40) : resources.getDrawable(h.icon_kasa_battery_50) : resources.getDrawable(h.icon_battery_60) : resources.getDrawable(h.icon_battery_70) : resources.getDrawable(h.icon_kasa_battery_80) : resources.getDrawable(h.icon_battery_90);
    }

    public void b(DeviceContext deviceContext) {
        if (deviceContext == null || deviceContext.getDeviceState() == null || deviceContext.getDeviceState().getBatteryLevel() == null) {
            return;
        }
        this.f14664a.setImageDrawable(a(deviceContext.getDeviceState().getBatteryLevel().intValue()));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14664a = (ImageView) findViewById(i.battery_status);
    }

    public ZDeviceBatteryView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZDeviceBatteryView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
