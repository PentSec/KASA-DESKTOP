package com.tplink.libkasanetwork.bean;

import com.google.android.gms.common.internal.ImagesContract;
import com.tplinkra.iot.context.DeviceContextImpl;
import z3.c;

/* JADX INFO: compiled from: KasaDeviceCache.java */
/* JADX INFO: loaded from: classes6.dex */
public class b extends com.tplink.libbasenetwork.base.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @c(ImagesContract.LOCAL)
    private DeviceContextImpl f65752a;

    public b() {
    }

    public DeviceContextImpl a() {
        return this.f65752a;
    }

    @Override // com.tplink.libbasenetwork.base.a
    protected boolean isLocalOnly() {
        return this.thingDevice == null;
    }

    public b(ALKasaDevice aLKasaDevice) {
        if (aLKasaDevice != null) {
            this.f65752a = aLKasaDevice.getLocalIoTDevice();
            this.thingDevice = aLKasaDevice.getThingDevice();
            saveDeviceState(aLKasaDevice.getDeviceState());
        }
    }
}
