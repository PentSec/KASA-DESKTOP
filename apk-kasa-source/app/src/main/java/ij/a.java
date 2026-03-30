package ij;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: SelectHubItemViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final DeviceContext f78571a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final String f78572b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final String f78573c;

    public a(DeviceContext deviceContext) {
        this.f78571a = deviceContext;
        this.f78572b = deviceContext.getDeviceName();
        this.f78573c = deviceContext.getDeviceAddress();
    }

    public DeviceContext a() {
        return this.f78571a;
    }

    public String b() {
        return this.f78573c;
    }

    public String c() {
        return this.f78572b;
    }
}
