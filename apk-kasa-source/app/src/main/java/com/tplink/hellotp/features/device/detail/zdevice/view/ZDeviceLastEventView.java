package com.tplink.hellotp.features.device.detail.zdevice.view;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.util.SparseIntArray;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.tplink.hellotp.util.q;
import com.tplink.hellotp.util.r;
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
public class ZDeviceLastEventView extends FrameLayout {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f14665d = "ZDeviceLastEventView";

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private TextView f14666a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private TextView f14667b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SparseIntArray f14668c;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f14669a;

        static {
            int[] iArr = new int[DeviceCategory.values().length];
            f14669a = iArr;
            try {
                iArr[DeviceCategory.DEVICE_CONTACT_SENSOR.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f14669a[DeviceCategory.DEVICE_MOTION_SENSOR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f14669a[DeviceCategory.DEVICE_LOCK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public ZDeviceLastEventView(Context context) {
        super(context);
    }

    private String a(DeviceContext deviceContext) {
        int i11 = a.f14669a[deviceContext.getDeviceCategory().ordinal()];
        return (i11 == 1 || i11 == 2) ? d(deviceContext.getDeviceState()) : i11 != 3 ? "" : c(deviceContext.getDeviceState());
    }

    private String b(String str, DeviceContext deviceContext) {
        if (getContext() == null) {
            return "";
        }
        return new q(getContext()).b(str, Integer.valueOf(Utils.J(deviceContext.getDeviceState().getLastUpdateTimestamp(), 0)).intValue());
    }

    private String c(DeviceState deviceState) {
        Resources resources = getResources();
        return (deviceState == null || !(deviceState instanceof LockDeviceState)) ? "" : ((LockDeviceState) deviceState).getLockState() == LockState.DOOR_LOCK_ON ? resources.getString(this.f14668c.get(ue.a.f90767i)) : resources.getString(this.f14668c.get(ue.a.f90766h));
    }

    private String d(DeviceState deviceState) {
        Resources resources = getResources();
        return (deviceState == null || !(deviceState instanceof SensorDeviceState)) ? "" : ((SensorDeviceState) deviceState).getSensorStatus() == SensorStatus.TRIGGERED ? resources.getString(this.f14668c.get(ue.a.f90766h)) : resources.getString(this.f14668c.get(ue.a.f90767i));
    }

    private boolean e(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return false;
        }
        int i11 = a.f14669a[deviceContext.getDeviceCategory().ordinal()];
        return i11 == 1 || i11 == 2 || i11 == 3;
    }

    private void f(DeviceContext deviceContext) {
        ue.a aVar = new ue.a();
        aVar.b(deviceContext.getDeviceCategory());
        this.f14668c = aVar.a();
    }

    public void g(DeviceContext deviceContext) {
        if (!e(deviceContext)) {
            r.b(f14665d, "device is not supported");
            return;
        }
        if (this.f14668c == null) {
            f(deviceContext);
            if (this.f14668c == null) {
                return;
            }
        }
        Resources resources = getResources();
        String strB = b(a(deviceContext), deviceContext);
        this.f14666a.setText(resources.getString(p.device_last_event, ""));
        this.f14667b.setText(strB);
    }

    @Override // android.view.View
    protected void onFinishInflate() {
        super.onFinishInflate();
        this.f14666a = (TextView) findViewById(i.last_event_text);
        this.f14667b = (TextView) findViewById(i.event_text);
    }

    public ZDeviceLastEventView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ZDeviceLastEventView(Context context, AttributeSet attributeSet, int i11) {
        super(context, attributeSet, i11);
    }
}
