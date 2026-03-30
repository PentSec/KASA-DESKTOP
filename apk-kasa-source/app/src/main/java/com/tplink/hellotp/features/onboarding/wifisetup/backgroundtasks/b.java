package com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks;

import com.tplink.hellotp.model.AppManager;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.UserContext;
import vm.f;
import vm.h;

/* JADX INFO: compiled from: PostSetupBackgroundTaskExecutorDependency.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private UserContext f19781a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f19782b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private TimeZoneInfo f19783c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private f f19784d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private vm.a f19785e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private li.b f19786f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private h f19787g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private AppManager f19788h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private u8.a f19789i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private com.tplink.hellotp.data.kasacare.d f19790j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.data.kasacare.b f19791k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private com.tplink.hellotp.domain.device.psecertification.a f19792l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private d f19793m;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: PostSetupBackgroundTaskExecutorDependency.java */
    public static final class C0329b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private UserContext f19794a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private zd0.a f19795b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private TimeZoneInfo f19796c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private f f19797d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private vm.a f19798e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private li.b f19799f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private h f19800g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private com.tplink.hellotp.data.kasacare.d f19801h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private u8.a f19802i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private com.tplink.hellotp.domain.device.psecertification.a f19803j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private AppManager f19804k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private com.tplink.hellotp.data.kasacare.b f19805l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        private d f19806m;

        public b n() {
            return new b(this);
        }

        public C0329b o(zd0.a aVar) {
            this.f19795b = aVar;
            return this;
        }

        public C0329b p(AppManager appManager) {
            this.f19804k = appManager;
            return this;
        }

        public C0329b q(vm.a aVar) {
            this.f19798e = aVar;
            return this;
        }

        public C0329b r(com.tplink.hellotp.data.kasacare.d dVar) {
            this.f19801h = dVar;
            return this;
        }

        public C0329b s(com.tplink.hellotp.data.kasacare.b bVar) {
            this.f19805l = bVar;
            return this;
        }

        public C0329b t(f fVar) {
            this.f19797d = fVar;
            return this;
        }

        public C0329b u(h hVar) {
            this.f19800g = hVar;
            return this;
        }

        public C0329b v(com.tplink.hellotp.domain.device.psecertification.a aVar) {
            this.f19803j = aVar;
            return this;
        }

        public C0329b w(u8.a aVar) {
            this.f19802i = aVar;
            return this;
        }

        public C0329b x(d dVar) {
            this.f19806m = dVar;
            return this;
        }

        public C0329b y(li.b bVar) {
            this.f19799f = bVar;
            return this;
        }

        public C0329b z(TimeZoneInfo timeZoneInfo) {
            this.f19796c = timeZoneInfo;
            return this;
        }
    }

    public zd0.a a() {
        return this.f19782b;
    }

    public AppManager b() {
        return this.f19788h;
    }

    public vm.a c() {
        return this.f19785e;
    }

    public com.tplink.hellotp.data.kasacare.b d() {
        return this.f19791k;
    }

    public com.tplink.hellotp.data.kasacare.d e() {
        return this.f19790j;
    }

    public f f() {
        return this.f19784d;
    }

    public h g() {
        return this.f19787g;
    }

    public com.tplink.hellotp.domain.device.psecertification.a h() {
        return this.f19792l;
    }

    public u8.a i() {
        return this.f19789i;
    }

    public d j() {
        return this.f19793m;
    }

    public li.b k() {
        return this.f19786f;
    }

    public TimeZoneInfo l() {
        return this.f19783c;
    }

    private b(C0329b c0329b) {
        this.f19781a = c0329b.f19794a;
        this.f19782b = c0329b.f19795b;
        this.f19783c = c0329b.f19796c;
        this.f19784d = c0329b.f19797d;
        this.f19785e = c0329b.f19798e;
        this.f19786f = c0329b.f19799f;
        this.f19787g = c0329b.f19800g;
        this.f19788h = c0329b.f19804k;
        this.f19789i = c0329b.f19802i;
        this.f19790j = c0329b.f19801h;
        this.f19791k = c0329b.f19805l;
        this.f19792l = c0329b.f19803j;
        this.f19793m = c0329b.f19806m;
    }
}
