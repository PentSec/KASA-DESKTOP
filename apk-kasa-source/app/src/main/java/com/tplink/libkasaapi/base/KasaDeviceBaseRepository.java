package com.tplink.libkasaapi.base;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import b20.a;
import com.tplink.libkasanetwork.bean.KasaDeviceContext;
import com.tplink.libtpnetwork.IoTNetwork.repository.base.b;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes6.dex */
public class KasaDeviceBaseRepository extends b<KasaDeviceContext> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @NonNull
    protected a f65690a;

    public KasaDeviceBaseRepository(KasaDeviceContext kasaDeviceContext) {
        super(kasaDeviceContext);
        a aVarB1 = this.mClientManager.B1(kasaDeviceContext.getDeviceIdMD5());
        this.f65690a = aVarB1;
        if (aVarB1 == null) {
            this.f65690a = new a();
        }
    }

    @Nullable
    public DeviceContext r() {
        T t11 = this.mThingContext;
        if (t11 == 0 || ((KasaDeviceContext) t11).getIoTDevice() == null) {
            return null;
        }
        return ((KasaDeviceContext) this.mThingContext).getIoTDevice().getDeviceContext();
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void loadCacheData() {
    }

    @Override // com.tplink.libtpnetwork.IoTNetwork.repository.base.b
    protected void onCleared() {
    }
}
