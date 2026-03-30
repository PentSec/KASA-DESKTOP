package com.tplink.hellotp.features.device.detail.zdevice.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TpTime;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceCategory;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.lock.impl.LockDeviceState;
import com.tplinkra.iot.devices.lock.impl.LockState;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SensorStatus;
import u7.i;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class ZDeviceStatusView extends LinearLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14670d = "ZDeviceStatusView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f14671a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f14672b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseIntArray f14673c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14674a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f14674a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14674a[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14674a[DeviceCategory.DEVICE_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ZDeviceStatusView(Context context) {
        super(context);
    }

    private String a(DeviceContext deviceContext) {
        return deviceContext.getDeviceState() == null ? "" : (deviceContext.getDeviceState().getLastUpdateTimestamp() == null || deviceContext.getDeviceState().getLastUpdateTimestamp().intValue() != 0) ? TpTime.b(String.valueOf(((int) (Long.valueOf(System.currentTimeMillis()).longValue() / 1000)) - Utils.J(deviceContext.getDeviceState().getLastUpdateTimestamp(), 0)), getContext()) : "";
    }

    private String b(DeviceState deviceState) {
        Resources resources = getResources();
        return (deviceState == null || !(deviceState instanceof LockDeviceState)) ? "" : ((LockDeviceState) deviceState).getLockState() == LockState.DOOR_LOCK_ON ? resources.getString(this.f14673c.get(ue.a.f90761c)) : resources.getString(this.f14673c.get(ue.a.f90760b));
    }

    private String c(DeviceState deviceState) {
        Resources resources = getResources();
        return (deviceState == null || !(deviceState instanceof SensorDeviceState)) ? "" : ((SensorDeviceState) deviceState).getSensorStatus() == SensorStatus.TRIGGERED ? resources.getString(this.f14673c.get(ue.a.f90760b)) : resources.getString(this.f14673c.get(ue.a.f90761c));
    }

    private String d(DeviceContext deviceContext) {
        Resources resources = getResources();
        return resources == null ? "" : resources.getString(p.device_status_for, a(deviceContext));
    }

    private String e(DeviceContext deviceContext) {
        int i11 = a.f14674a[deviceContext.getDeviceCategory().ordinal()];
        return (i11 == 1 || i11 == 2) ? c(deviceContext.getDeviceState()) : i11 != 3 ? "" : b(deviceContext.getDeviceState());
    }

    private boolean f(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        int i11 = a.f14674a[deviceContext.getDeviceCategory().ordinal()];
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    private void g(DeviceContext deviceContext) {
        ue.a aVar = new ue.a();
        aVar.b(deviceContext.getDeviceCategory());
        this.f14673c = aVar.a();
    }

    public void h(DeviceContext deviceContext) {
        if (!f(deviceContext)) {
            r.b(f14670d, "device is not supported");
            return;
        }
        if (this.f14673c == null) {
            g(deviceContext);
            if (this.f14673c == null) {
                return;
            }
        }
        this.f14671a.setText(String.format(e(deviceContext), ""));
        this.f14672b.setText(d(deviceContext));
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14671a = (TextView) findViewById(i.status_text);
        this.f14672b = (TextView) findViewById(i.status_description);
    }

    public ZDeviceStatusView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZDeviceStatusView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
