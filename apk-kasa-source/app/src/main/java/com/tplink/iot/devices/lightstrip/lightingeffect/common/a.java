package com.tplink.iot.devices.lightstrip.lightingeffect.common;

import java.util.List;

/* JADX INFO: compiled from: KasaLightStateGroup.java */
/* JADX INFO: loaded from: classes4.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f40201a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f40202b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f40203c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private String f40204d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private List<KasaLightState> f40205e;

    /* JADX INFO: compiled from: KasaLightStateGroup.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private Integer f40206a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Integer f40207b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private Integer f40208c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private String f40209d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private List<KasaLightState> f40210e;

        public a f() {
            return new a(this);
        }

        public b g(List<KasaLightState> list) {
            this.f40210e = list;
            return this;
        }

        public b h(Integer num) {
            this.f40208c = num;
            return this;
        }

        private b() {
        }
    }

    public static b a() {
        return new b();
    }

    public List<KasaLightState> b() {
        return this.f40205e;
    }

    public Integer c() {
        return this.f40203c;
    }

    public void d(Integer num) {
        this.f40201a = num;
    }

    public void e(List<KasaLightState> list) {
        this.f40205e = list;
    }

    public void f(String str) {
        this.f40204d = str;
    }

    public void g(Integer num) {
        this.f40203c = num;
    }

    public void h(Integer num) {
        this.f40202b = num;
    }

    public a() {
    }

    private a(b bVar) {
        d(bVar.f40206a);
        h(bVar.f40207b);
        g(bVar.f40208c);
        f(bVar.f40209d);
        e(bVar.f40210e);
    }
}
