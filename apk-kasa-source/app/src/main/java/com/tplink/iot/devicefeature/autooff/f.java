package com.tplink.iot.devicefeature.autooff;

import com.tplink.libtapoiotnetwork.bean.plug.IoTPlugDevice;
import com.tplink.libtapoiotnetwork.bean.wifiswitch.IoTWiFiSwitchDevice;
import com.tplink.libtpnetwork.IoTNetwork.bean.iotcomponent.AutoOffStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: AutoOffUtils.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\u001a\u0010\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000\u001a\u0010\u0010\u0006\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u001a\u000e\u0010\t\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\u0007\u001a\u000e\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u0007\u001a\u000e\u0010\f\u001a\u00020\n2\u0006\u0010\u0001\u001a\u00020\u0000\u001a\u000e\u0010\r\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u0004¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/plug/IoTPlugDevice;", "plugDevice", "", "e", "Lcom/tplink/libtapoiotnetwork/bean/wifiswitch/IoTWiFiSwitchDevice;", "switchDevice", "f", "", "endTime", "d", "", "a", "b", "c", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class f {
    public static final long a(int i11) {
        long jCurrentTimeMillis = (((long) i11) * 1000) - System.currentTimeMillis();
        qb0.a.q("AutoOff", "calcAutoOffRemainMillis: " + jCurrentTimeMillis);
        return Math.max(0L, jCurrentTimeMillis);
    }

    public static final long b(IoTPlugDevice plugDevice) {
        j.h(plugDevice, "plugDevice");
        return a(plugDevice.getAutoOffEndTime());
    }

    public static final long c(IoTWiFiSwitchDevice switchDevice) {
        j.h(switchDevice, "switchDevice");
        return a(switchDevice.getAutoOffEndTime());
    }

    public static final boolean d(int i11) {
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

    public static final boolean e(IoTPlugDevice ioTPlugDevice) {
        return ioTPlugDevice != null && AutoOffStatus.INSTANCE.isOn(ioTPlugDevice.getAutoOffStatus()) && d(ioTPlugDevice.getAutoOffEndTime());
    }

    public static final boolean f(IoTWiFiSwitchDevice ioTWiFiSwitchDevice) {
        return ioTWiFiSwitchDevice != null && AutoOffStatus.INSTANCE.isOn(ioTWiFiSwitchDevice.getAutoOffStatus()) && d(ioTWiFiSwitchDevice.getAutoOffEndTime());
    }
}
