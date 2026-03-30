package com.tplink.hellotp.features.devicesettings.camera.activityzone;

import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.DetectArea;
import java.util.List;

/* JADX INFO: compiled from: KCActivityZoneContract.java */
/* JADX INFO: loaded from: classes3.dex */
interface a extends com.tplink.hellotp.ui.mvp.b<b> {
    void A1(DeviceContext deviceContext, Integer num);

    void T4(DeviceContext deviceContext, List<DetectArea> list, Integer num);

    void d(DeviceContext deviceContext, Integer num);

    void h5(DeviceContext deviceContext, List<DetectArea> list, Integer num);
}
