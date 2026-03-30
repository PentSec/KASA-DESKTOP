package com.tplink.hellotp.features.device.detail.light.common;

import com.tplink.hellotp.features.device.detail.light.common.f;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: compiled from: LightCommonDetailContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface e<V extends f> extends rb.c<V> {
    void H2(DeviceContext deviceContext);

    void f(DeviceContext deviceContext, LightState lightState, boolean z11);

    void p(DeviceContext deviceContext, boolean z11);
}
