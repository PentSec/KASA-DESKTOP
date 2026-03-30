package com.tplink.hellotp.features.device.devicelist;

import com.tplink.hellotp.features.device.d;
import com.tplink.hellotp.model.NextActionItem;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.DeviceState;

/* JADX INFO: loaded from: classes3.dex */
public class DeviceListItemViewModel implements xa.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f14973a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private b f14974b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f14975c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f14976d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f14977e;

    DeviceListItemViewModel(DeviceContext deviceContext) {
        this.f14973a = deviceContext;
    }

    public static DeviceListItemViewModel b(DeviceContext deviceContext, String str, boolean z11, boolean z12) {
        DeviceListItemViewModel deviceListItemViewModel = new DeviceListItemViewModel(deviceContext);
        deviceListItemViewModel.h(str);
        deviceListItemViewModel.i(z11);
        deviceListItemViewModel.g(z12);
        DeviceState deviceStateG = td0.b.g(deviceContext, "traits.devices.Schedule");
        if (deviceStateG != null) {
            NextActionItem nextActionItem = NextActionItem.getNextActionItem(deviceStateG);
            if (deviceStateG.getDeviceTimeDifference() == null) {
                deviceStateG.setDeviceTimeDifference(0L);
            }
            if (nextActionItem != null) {
                deviceListItemViewModel.j(new b(nextActionItem, deviceStateG.getDeviceTimeDifference().longValue()));
            }
        }
        return deviceListItemViewModel;
    }

    @Override // xa.a
    public boolean a() {
        return new d(this.f14973a).a();
    }

    public DeviceContext c() {
        return this.f14973a;
    }

    public String d() {
        return this.f14975c;
    }

    public b e() {
        return this.f14974b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        DeviceContext deviceContext = this.f14973a;
        DeviceContext deviceContext2 = ((DeviceListItemViewModel) obj).f14973a;
        return deviceContext != null ? deviceContext.equals(deviceContext2) : deviceContext2 == null;
    }

    public boolean f() {
        return this.f14976d;
    }

    public void g(boolean z11) {
        this.f14977e = z11;
    }

    @Override // xa.a
    public String getId() {
        return this.f14973a.getDeviceId();
    }

    @Override // xa.a
    public String getName() {
        return this.f14973a.getDeviceAlias();
    }

    public void h(String str) {
        this.f14975c = str;
    }

    public int hashCode() {
        DeviceContext deviceContext = this.f14973a;
        if (deviceContext != null) {
            return deviceContext.hashCode();
        }
        return 0;
    }

    public void i(boolean z11) {
        this.f14976d = z11;
    }

    public void j(b bVar) {
        this.f14974b = bVar;
    }

    public void k(DeviceContext deviceContext) {
        NextActionItem nextActionItem;
        this.f14973a = deviceContext;
        DeviceState deviceStateG = td0.b.g(deviceContext, "traits.devices.Schedule");
        if (deviceStateG == null || (nextActionItem = NextActionItem.getNextActionItem(deviceStateG)) == null) {
            return;
        }
        j(new b(nextActionItem, deviceStateG.getDeviceTimeDifference().longValue()));
    }
}
