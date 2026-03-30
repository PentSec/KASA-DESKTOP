package com.tplink.libkasanetwork.bean;

import androidx.annotation.Nullable;
import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import com.tplink.libbasenetwork.base.TPBaseDeviceContext;

/* JADX INFO: loaded from: classes6.dex */
public class KasaDeviceContext extends TPBaseDeviceContext<ALKasaDevice> {

    @Nullable
    private ThingModel thingModel;

    public KasaDeviceContext(String str, n7.b bVar) {
        super(str, bVar);
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    @Nullable
    public ThingModel getThingModel() {
        return this.thingModel;
    }

    @Override // com.tplink.libbasenetwork.base.TPBaseDeviceContext
    @Nullable
    public String getThingModelId() {
        T t11 = this.iotDevice;
        if (t11 != 0) {
            return ((ALKasaDevice) t11).getThingModelId();
        }
        return null;
    }

    public KasaDeviceContext(n7.b bVar, ALKasaDevice aLKasaDevice) {
        this.tcAccountContext = bVar;
        if (aLKasaDevice != null) {
            this.deviceIdMD5 = aLKasaDevice.getDeviceIdMD5();
            this.iotDevice = aLKasaDevice;
        }
    }
}
