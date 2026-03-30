package jm;

import com.tplink.hellotp.model.WirelessBand;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.common.AccessPoint;

/* JADX INFO: compiled from: SmartREReconfigContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e extends com.tplink.hellotp.ui.mvp.b<f> {
    void E3(AccessPoint accessPoint);

    void G2(WirelessBand wirelessBand, String str);

    DeviceContextImpl getDeviceContext();

    void k(WirelessBand wirelessBand);
}
