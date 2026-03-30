package com.tplink.iot.devices.powerstrip.viewmodel;

import androidx.arch.core.util.Function;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;

/* JADX INFO: compiled from: R8$$SyntheticClass */
/* JADX INFO: loaded from: classes4.dex */
public final /* synthetic */ class b implements Function {
    @Override // androidx.arch.core.util.Function
    public final Object apply(Object obj) {
        return ((BaseALIoTDevice) obj).getDeviceIcon();
    }
}
