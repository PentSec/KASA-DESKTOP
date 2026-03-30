package yd;

import com.tplink.hellotp.model.BaseDeviceUpdateInfo;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;

/* JADX INFO: compiled from: FirmwareUpdateFragmentContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void G6();

    void M3(DeviceContext deviceContext);

    void v1(DeviceContext deviceContext, List<DeviceContext> list, List<BaseDeviceUpdateInfo> list2);
}
