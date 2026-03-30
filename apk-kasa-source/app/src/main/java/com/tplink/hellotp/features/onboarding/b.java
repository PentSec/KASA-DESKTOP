package com.tplink.hellotp.features.onboarding;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplinkra.iot.devices.common.APInfo;

/* JADX INFO: compiled from: OnboardingContext.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b<DATA> {
    @NonNull
    AddDeviceViewType e0();

    @Nullable
    String f0();

    @Nullable
    String g0();

    @Nullable
    DATA getData();

    @Nullable
    String getModel();

    @NonNull
    String getType();

    @Nullable
    Boolean h0();

    @Nullable
    APInfo i0();

    @Nullable
    ScanNetwork j0();

    @Nullable
    OnboardingStep k0();
}
