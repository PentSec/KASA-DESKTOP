package com.tplink.iot.Utils.iot;

import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import kotlin.Metadata;

/* JADX INFO: compiled from: KasaDeviceUtils.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u000e\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¨\u0006\u0004"}, d2 = {"", "deviceidMd5", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class x {
    public static final boolean a(String deviceidMd5) {
        kotlin.jvm.internal.j.h(deviceidMd5, "deviceidMd5");
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(deviceidMd5);
        return baseALIoTDeviceW0 != null && baseALIoTDeviceW0.isKasa();
    }
}
