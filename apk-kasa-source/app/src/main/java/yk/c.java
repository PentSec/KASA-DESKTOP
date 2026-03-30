package yk;

import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;

/* JADX INFO: compiled from: WifiSetupInterface.java */
/* JADX INFO: loaded from: classes3.dex */
public interface c {
    void G7(AccessPoint accessPoint);

    void P2();

    void Qb();

    AddDeviceViewType e0();

    void g5();

    DeviceContext getDeviceContext();

    ScanNetwork getNetwork();

    void h4(AccessPoint accessPoint);

    void k2();

    boolean z9();
}
