package com.tplink.libtpnetwork.IoTNetwork.repository.base;

import com.tplink.libbasenetwork.base.TPBaseDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;

/* JADX INFO: compiled from: IoTBaseRootRepository.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b<T extends TPBaseDeviceContext> {
    protected TPIoTClientManager mClientManager;
    protected T mThingContext;

    public b(T t11) {
        this.mThingContext = t11;
        this.mClientManager = (TPIoTClientManager) s7.b.a(t11.getAccountContext(), TPIoTClientManager.class);
    }

    public T getIoTDeviceContext() {
        return this.mThingContext;
    }

    protected abstract void loadCacheData();

    protected abstract void onCleared();

    public void setIoTDeviceContext(T t11) {
        this.mThingContext = t11;
    }
}
