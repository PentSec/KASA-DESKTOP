package com.tplink.libtpmediamanager.base;

import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;

/* JADX INFO: compiled from: MediaBaseRootRepository.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class b {
    protected TPMediaDeviceContext deviceContext;

    public b(TPMediaDeviceContext deviceContext) {
        this.deviceContext = deviceContext;
    }

    public abstract void loadCacheData();

    public abstract void onCleared();
}
