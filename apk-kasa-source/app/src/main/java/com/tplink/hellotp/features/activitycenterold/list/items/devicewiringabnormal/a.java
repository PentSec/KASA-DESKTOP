package com.tplink.hellotp.features.activitycenterold.list.items.devicewiringabnormal;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: DeviceWiringAbnormalViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a implements fa.b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f11933a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f11934b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f11935c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f11936d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f11937e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private long f11938f;

    /* JADX INFO: compiled from: DeviceWiringAbnormalViewModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f11939a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private DeviceContext f11940b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f11941c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private long f11942d;

        public a e() {
            return new a(this);
        }

        public b f(DeviceContext deviceContext) {
            this.f11940b = deviceContext;
            return this;
        }

        public b g(String str) {
            this.f11941c = str;
            return this;
        }

        public b h(String str) {
            this.f11939a = str;
            return this;
        }

        public b i(long j11) {
            this.f11942d = j11;
            return this;
        }
    }

    public DeviceContext a() {
        return this.f11934b;
    }

    @Override // fa.b
    public void b(boolean z11) {
        this.f11937e = z11;
    }

    @Override // fa.b
    public boolean c() {
        return this.f11937e;
    }

    @Override // fa.b
    public boolean d() {
        return this.f11936d;
    }

    @Override // fa.b
    public void e(boolean z11) {
        this.f11936d = z11;
    }

    @Override // fa.b
    public String f() {
        return this.f11935c;
    }

    @Override // fa.b
    public String g() {
        return this.f11933a;
    }

    @Override // fa.b
    public long getTimestamp() {
        return this.f11938f;
    }

    private a(b bVar) {
        this.f11933a = bVar.f11939a;
        this.f11934b = bVar.f11940b;
        this.f11935c = bVar.f11941c;
        this.f11938f = bVar.f11942d;
    }
}
