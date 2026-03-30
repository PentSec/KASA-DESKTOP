package com.tplink.hellotp.features.kasacare.planview;

import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: KasaCarePlanViewModel.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private DeviceContext f17899a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private String f17900b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private String f17901c;

    /* JADX INFO: compiled from: KasaCarePlanViewModel.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeviceContext f17902a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private String f17903b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private String f17904c;

        public a d() {
            return new a(this);
        }

        public b e(String str) {
            this.f17904c = str;
            return this;
        }

        public b f(DeviceContext deviceContext) {
            this.f17902a = deviceContext;
            return this;
        }

        public b g(String str) {
            this.f17903b = str;
            return this;
        }
    }

    public String a() {
        return this.f17901c;
    }

    public DeviceContext b() {
        return this.f17899a;
    }

    public String c() {
        return this.f17900b;
    }

    private a(b bVar) {
        this.f17899a = bVar.f17902a;
        this.f17900b = bVar.f17903b;
        this.f17901c = bVar.f17904c;
    }
}
