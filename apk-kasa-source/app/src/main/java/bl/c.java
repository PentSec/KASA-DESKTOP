package bl;

import com.tplink.hellotp.features.onboarding.wifisetup.networklist.NetworkListAdapter;
import com.tplink.hellotp.network.SignalStrength;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.AccessPointKeyType;
import u7.h;

/* JADX INFO: compiled from: NetworkItemViewImpl.java */
/* JADX INFO: loaded from: classes3.dex */
public class c implements d<String, AccessPoint> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f1320a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private AccessPoint f1321b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f1322c;

    public c(DeviceContext deviceContext, AccessPoint accessPoint, Boolean bool) {
        this.f1320a = deviceContext;
        this.f1321b = accessPoint;
        this.f1322c = bool;
    }

    private Boolean h(DeviceContext deviceContext) {
        return Boolean.valueOf(DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType()));
    }

    @Override // bl.d
    public int a() {
        AccessPoint accessPoint = this.f1321b;
        return (accessPoint == null || accessPoint.getRssi() == null) ? this.f1321b != null ? h.icon_wifi_good : h.icon_add_black : SignalStrength.c(this.f1321b.getRssi().intValue());
    }

    @Override // bl.d
    public int b() {
        Boolean bool;
        AccessPoint accessPoint = this.f1321b;
        return accessPoint != null ? accessPoint.getKeyType() == AccessPointKeyType.NONE ? h(this.f1320a).booleanValue() ? NetworkListAdapter.f19893d : NetworkListAdapter.f19892c : (this.f1321b.getKeyType() != AccessPointKeyType.WPA3 || (bool = this.f1322c) == null || bool.booleanValue()) ? NetworkListAdapter.f19894e : NetworkListAdapter.f19895f : NetworkListAdapter.f19896g;
    }

    @Override // bl.d
    public int d() {
        if (this.f1321b != null) {
            return 0;
        }
        return h.icon_arrow_right;
    }

    @Override // bl.d
    public int e() {
        AccessPoint accessPoint = this.f1321b;
        if (accessPoint == null || accessPoint.getKeyType() == AccessPointKeyType.NONE) {
            return 0;
        }
        return h.icon_lock_black;
    }

    @Override // bl.d
    /* JADX INFO: renamed from: f, reason: merged with bridge method [inline-methods] */
    public AccessPoint getData() {
        return this.f1321b;
    }

    @Override // bl.d
    /* JADX INFO: renamed from: g, reason: merged with bridge method [inline-methods] */
    public String c() {
        AccessPoint accessPoint = this.f1321b;
        if (accessPoint != null) {
            return accessPoint.getSsid();
        }
        return null;
    }
}
