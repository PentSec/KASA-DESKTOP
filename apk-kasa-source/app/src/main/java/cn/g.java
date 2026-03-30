package cn;

import com.tplink.hellotp.discovery.DeviceListType;
import com.tplink.hellotp.shared.DeviceListEvent;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DeviceListChangedEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class g {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f2113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceListEvent f2114b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceListType f2115c;

    public g(DeviceListEvent deviceListEvent, DeviceContext deviceContext, DeviceListType deviceListType) {
        this.f2113a = deviceContext;
        this.f2114b = deviceListEvent;
        this.f2115c = deviceListType;
    }

    public DeviceContext a() {
        return this.f2113a;
    }

    public DeviceListEvent b() {
        return this.f2114b;
    }

    public DeviceListType c() {
        return this.f2115c;
    }
}
