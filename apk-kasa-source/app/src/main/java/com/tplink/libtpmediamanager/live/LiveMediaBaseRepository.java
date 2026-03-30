package com.tplink.libtpmediamanager.live;

import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediamanager.StreamDisplayManager;
import com.tplink.libtpmediamanager.base.b;
import s70.v;

/* JADX INFO: loaded from: classes6.dex */
public abstract class LiveMediaBaseRepository extends b {
    public LiveMediaBaseRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
    }

    protected v getClient() {
        return StreamDisplayManager.l().n(this.deviceContext.getDeviceIdMd5());
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void onCleared() {
    }
}
