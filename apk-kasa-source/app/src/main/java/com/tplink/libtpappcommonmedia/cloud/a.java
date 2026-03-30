package com.tplink.libtpappcommonmedia.cloud;

/* JADX INFO: compiled from: AbstractMediaCloudRepository.java */
/* JADX INFO: loaded from: classes6.dex */
public abstract class a {
    protected c mAccountContext;

    public a(c accountContext) {
        this.mAccountContext = accountContext;
    }

    public boolean isCloudAvailable() {
        return true;
    }

    protected void onCleared() {
    }
}
