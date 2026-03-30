package com.tplink.hellotp.features.device.detail.smartre.network;

import com.tplink.hellotp.features.locationassistant.model.LocationAssistantEnum;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.WirelessBand;

/* JADX INFO: compiled from: SmartRENetworkDetailContract.java */
/* JADX INFO: loaded from: classes3.dex */
interface b extends com.tplink.hellotp.ui.mvp.c {
    void Fd(LocationAssistantEnum locationAssistantEnum);

    void I9(int i11);

    void R(IOTResponse iOTResponse);

    void Vg(AccessPoint accessPoint, WirelessBand wirelessBand);
}
