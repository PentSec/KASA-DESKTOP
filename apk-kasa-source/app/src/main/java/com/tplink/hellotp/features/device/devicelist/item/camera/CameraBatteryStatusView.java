package com.tplink.hellotp.features.device.devicelist.item.camera;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraChargeMode;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraPowerMode;
import u7.h;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class CameraBatteryStatusView extends LinearLayout {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ImageView f15007a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f15008b;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f15009a;

        static {
            int[] iArr = new int[CameraChargeMode.values().length];
            f15009a = iArr;
            try {
                iArr[CameraChargeMode.CHARGING_NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f15009a[CameraChargeMode.CHARGING_QUICK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f15009a[CameraChargeMode.CHARGING_DISABLE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f15009a[CameraChargeMode.CHARGING_HALT.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f15009a[CameraChargeMode.NOT_CHARGING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public CameraBatteryStatusView(Context context) {
        super(context);
    }

    private void a(boolean z11) {
        this.f15007a.setVisibility(z11 ? 0 : 8);
        this.f15008b.setVisibility(z11 ? 0 : 8);
    }

    private void b(@Nullable Integer num) {
        if (num == null) {
            a(false);
            return;
        }
        a(true);
        this.f15007a.setImageDrawable(g(num));
        this.f15008b.setText(getResources().getString(p.kc_battery_percent, num));
    }

    private void c() {
        a(true);
        this.f15007a.setImageDrawable(getResources().getDrawable(h.ic_kasa_battery_charge_disabled));
        this.f15008b.setText(p.kc_battery_charge_disable);
    }

    private void d(@Nullable Integer num) {
        if (num == null) {
            a(false);
            return;
        }
        a(true);
        if (num.intValue() >= 100) {
            e();
        } else {
            this.f15007a.setImageDrawable(getResources().getDrawable(h.ic_kasa_battery_charging));
            this.f15008b.setText(getResources().getString(p.kc_battery_percent, num));
        }
    }

    private void e() {
        a(true);
        this.f15007a.setImageDrawable(getResources().getDrawable(h.ic_kasa_battery_full_charging));
        this.f15008b.setText(getResources().getString(p.kc_battery_percent, 100));
    }

    private Drawable g(@NonNull Integer num) {
        Resources resources = getResources();
        return (15 >= num.intValue() || num.intValue() > 100) ? resources.getDrawable(h.icon_kasa_battery_20) : (15 >= num.intValue() || num.intValue() > 50) ? (50 >= num.intValue() || num.intValue() > 75) ? resources.getDrawable(h.icon_kasa_battery_100) : resources.getDrawable(h.icon_kasa_battery_80) : resources.getDrawable(h.icon_kasa_battery_50);
    }

    public void f(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState == null || cameraDeviceState.getChargeMode() == null) {
            a(false);
            return;
        }
        Integer batteryLevel = cameraDeviceState.getBatteryLevel();
        setVisibility(0);
        int i11 = a.f15009a[cameraDeviceState.getChargeMode().ordinal()];
        if (i11 == 1 || i11 == 2) {
            d(cameraDeviceState.getBatteryLevel());
            return;
        }
        if (i11 == 3 || i11 == 4) {
            c();
            return;
        }
        if (i11 != 5) {
            if (batteryLevel == null || batteryLevel.intValue() < 0) {
                return;
            }
            if (batteryLevel.intValue() == 100 && cameraDeviceState.getPowerMode() != null && (cameraDeviceState.getPowerMode() == CameraPowerMode.ADAPTER || cameraDeviceState.getPowerMode() == CameraPowerMode.SOLAR)) {
                e();
                return;
            } else {
                b(cameraDeviceState.getBatteryLevel());
                return;
            }
        }
        if (batteryLevel.intValue() == 100 && cameraDeviceState.getPowerMode() != CameraPowerMode.BATTERY) {
            e();
            return;
        }
        if (batteryLevel.intValue() == 0 && cameraDeviceState.getPowerMode() != null && (cameraDeviceState.getPowerMode() == CameraPowerMode.ADAPTER || cameraDeviceState.getPowerMode() == CameraPowerMode.SOLAR)) {
            a(false);
        } else {
            b(cameraDeviceState.getBatteryLevel());
        }
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        if (isInEditMode()) {
            return;
        }
        super.onFinishInflate();
        this.f15007a = (ImageView) findViewById(i.iv_battery);
        this.f15008b = (TextView) findViewById(i.tv_battery_status);
    }

    public CameraBatteryStatusView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public CameraBatteryStatusView(Context context, @Nullable AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
