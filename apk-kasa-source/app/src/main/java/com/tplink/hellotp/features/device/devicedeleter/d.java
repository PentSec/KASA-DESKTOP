package com.tplink.hellotp.features.device.devicedeleter;

import androidx.annotation.NonNull;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DeviceDeleter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final zd0.a f14888a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f14889b;

    /* JADX INFO: compiled from: DeviceDeleter.java */
    public interface a<T> {
        void N9();

        void jc(IOTResponse iOTResponse, T t11);

        void v1();
    }

    public d(zd0.a aVar, b bVar) {
        this.f14888a = aVar;
        this.f14889b = bVar;
    }

    @NonNull
    public <T> c<T> a(DeviceContext deviceContext) {
        b bVar = this.f14889b;
        if (td0.b.g0(deviceContext)) {
            return new g(bVar, this.f14888a);
        }
        if (mb.a.d(deviceContext)) {
            return new f(bVar, this.f14888a);
        }
        DeviceType deviceTypeFrom = DeviceType.getDeviceTypeFrom(deviceContext);
        return (deviceTypeFrom == DeviceType.SMART_ROUTER || deviceTypeFrom == DeviceType.IP_CAMERA || deviceTypeFrom == DeviceType.HUB) ? new com.tplink.hellotp.features.device.devicedeleter.a(bVar, new e(bVar, this.f14888a), this.f14888a) : new e(bVar, this.f14888a);
    }
}
