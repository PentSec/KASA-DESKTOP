package com.tplink.hellotp.features.device;

import android.text.TextUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.NetworkType;

/* JADX INFO: compiled from: DeviceOnlineState.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private b f12732a;

    /* JADX INFO: compiled from: DeviceOnlineState.java */
    interface b {
        boolean a();
    }

    /* JADX INFO: compiled from: DeviceOnlineState.java */
    private class c implements b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final DeviceContext f12733a;

        private boolean b() {
            return this.f12733a.isRemote() != null && this.f12733a.isRemote().booleanValue();
        }

        private boolean c() {
            boolean zD = org.apache.commons.lang.b.d(this.f12733a.isLocal());
            boolean z11 = (this.f12733a.getNetworkType() == null || (this.f12733a.getNetworkType() != null && (this.f12733a.getNetworkType() == NetworkType.WIFI2G || this.f12733a.getNetworkType() == NetworkType.WIFI5G))) ? !TextUtils.isEmpty(this.f12733a.getIPAddress()) : true;
            if (zD && z11) {
                return true;
            }
            return zD && DeviceFactory.isChildDevice(this.f12733a);
        }

        @Override // com.tplink.hellotp.features.device.d.b
        public boolean a() {
            return c() || b();
        }

        private c(DeviceContext deviceContext) {
            this.f12733a = deviceContext;
        }
    }

    public d(DeviceContext deviceContext) {
        this.f12732a = new c(deviceContext);
    }

    public boolean a() {
        return this.f12732a.a();
    }
}
