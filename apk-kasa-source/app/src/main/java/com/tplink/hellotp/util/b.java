package com.tplink.hellotp.util;

import com.tplink.hellotp.shared.ConnectionStatusEnum;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: AppResponseConfiguration.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f22965a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContext f22966b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Boolean f22967c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f22968d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private cn.e f22969e;

    /* JADX INFO: renamed from: com.tplink.hellotp.util.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AppResponseConfiguration.java */
    public static class C0358b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeviceContext f22970a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private UserContext f22971b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Boolean f22972c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private boolean f22973d = true;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private cn.e f22974e;

        public b f() {
            DeviceContext deviceContext;
            if (Utils.O(this.f22972c, false) && (deviceContext = this.f22970a) != null) {
                cn.e eVar = Utils.O(deviceContext.isLocal(), false) ? new cn.e(ConnectionStatusEnum.UNAVAILABLE_LOCAL, this.f22970a.getDeviceId()) : new cn.e(ConnectionStatusEnum.UNAVAILABLE_CLOUD, this.f22970a.getDeviceId());
                this.f22974e = eVar;
                eVar.c(this.f22970a.getDeviceAddress());
            }
            return new b(this);
        }

        public C0358b g(DeviceContext deviceContext) {
            this.f22970a = deviceContext;
            return this;
        }

        public C0358b h(boolean z11) {
            this.f22973d = z11;
            return this;
        }

        public C0358b i(Boolean bool) {
            this.f22972c = bool;
            return this;
        }

        public C0358b j(UserContext userContext) {
            this.f22971b = userContext;
            return this;
        }
    }

    public static C0358b a() {
        return new C0358b();
    }

    public cn.e b() {
        return this.f22969e;
    }

    public DeviceContext c() {
        return this.f22965a;
    }

    public boolean d() {
        return this.f22968d;
    }

    public UserContext e() {
        return this.f22966b;
    }

    private b(C0358b c0358b) {
        this.f22965a = c0358b.f22970a;
        this.f22966b = c0358b.f22971b;
        this.f22967c = c0358b.f22972c;
        this.f22969e = c0358b.f22974e;
        this.f22968d = c0358b.f22973d;
    }
}
