package com.tplink.hellotp.features.device.detail.light.common;

import androidx.annotation.Nullable;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.LightState;

/* JADX INFO: compiled from: LightCommonDetailContract.java */
/* JADX INFO: loaded from: classes3.dex */
public interface f extends rb.d {
    void I(@Nullable LightState lightState, boolean z11);

    void K1(boolean z11, boolean z12, boolean z13);

    void Z2(boolean z11, boolean z12, boolean z13, boolean z14);

    void l(IOTResponse iOTResponse);
}
