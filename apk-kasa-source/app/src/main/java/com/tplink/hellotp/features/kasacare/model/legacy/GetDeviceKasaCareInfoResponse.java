package com.tplink.hellotp.features.kasacare.model.legacy;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes3.dex */
@Deprecated
public class GetDeviceKasaCareInfoResponse extends Response {
    DeviceKasaCareInfo deviceKasaCareInfo;

    public DeviceKasaCareInfo getDeviceKasaCareInfo() {
        return this.deviceKasaCareInfo;
    }

    public void setDeviceKasaCareInfo(DeviceKasaCareInfo deviceKasaCareInfo) {
        this.deviceKasaCareInfo = deviceKasaCareInfo;
    }
}
