package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import androidx.annotation.NonNull;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;

/* JADX INFO: compiled from: IoTDeviceRepositoryStores.java */
/* JADX INFO: loaded from: classes6.dex */
public class g {
    /* JADX WARN: Multi-variable type inference failed */
    @NonNull
    public static e a(@NonNull TPBaseDeviceContext tPBaseDeviceContext) {
        return tPBaseDeviceContext instanceof f ? ((f) tPBaseDeviceContext).a() : a.d(tPBaseDeviceContext).a();
    }
}
