package com.tplink.libtpmediamanager.vod;

import com.tplink.libtpappcommonmedia.bean.TPMediaDeviceContext;
import com.tplink.libtpmediamanager.base.b;
import com.tplink.libtpmediamanager.d;
import md0.l;

/* JADX INFO: loaded from: classes6.dex */
public abstract class VodMediaBaseRepository extends b {
    public VodMediaBaseRepository(TPMediaDeviceContext deviceContext) {
        super(deviceContext);
    }

    protected l getClient() {
        return d.o().p(this.deviceContext.getDeviceIdMd5());
    }

    @Override // com.tplink.libtpmediamanager.base.b
    public void onCleared() {
    }
}
