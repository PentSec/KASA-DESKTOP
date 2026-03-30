package com.tplink.libbaseui.base.utils;

import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatus;
import kotlin.Metadata;

/* JADX INFO: compiled from: AutoOffUtils.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0006\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007\u001a\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007\u001a\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004\u001a\u000e\u0010\u000f\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "plugDevice", "", "f", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "switchDevice", "g", "", "endTime", "e", "", "a", "b", "c", "millis", "d", "libbaseui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final long a(int i11) {
        long jCurrentTimeMillis = (((long) i11) * 1000) - System.currentTimeMillis();
        qb0.a.q("AutoOff", "calcAutoOffRemainMillis: " + jCurrentTimeMillis);
        return Math.max(0L, jCurrentTimeMillis);
    }

    public static final long b(IoTPlugDevice plugDevice) {
        kotlin.jvm.internal.j.h(plugDevice, "plugDevice");
        return a(plugDevice.getAutoOffEndTime());
    }

    public static final long c(IoTWiFiSwitchDevice switchDevice) {
        kotlin.jvm.internal.j.h(switchDevice, "switchDevice");
        return a(switchDevice.getAutoOffEndTime());
    }

    public static final int d(long j11) {
        if (j11 <= 0) {
            return 0;
        }
        return (int) Math.ceil(j11 / 1000.0f);
    }

    public static final boolean e(int i11) {
        if (i11 == 0) {
            return false;
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("isAutoOffEndTimeInFuture endTime: ");
        long j11 = ((long) i11) * 1000;
        sb2.append(j11);
        sb2.append(" systemTime: ");
        sb2.append(System.currentTimeMillis());
        qb0.a.q("AutoOff", sb2.toString());
        return j11 > System.currentTimeMillis();
    }

    public static final boolean f(IoTPlugDevice ioTPlugDevice) {
        return ioTPlugDevice != null && AutoOffStatus.INSTANCE.isOn(ioTPlugDevice.getAutoOffStatus()) && e(ioTPlugDevice.getAutoOffEndTime());
    }

    public static final boolean g(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        return ioTWiFiSwitchDevice != null && AutoOffStatus.INSTANCE.isOn(ioTWiFiSwitchDevice.getAutoOffStatus()) && e(ioTWiFiSwitchDevice.getAutoOffEndTime());
    }
}
