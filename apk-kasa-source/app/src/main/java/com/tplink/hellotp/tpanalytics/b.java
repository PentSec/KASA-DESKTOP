package com.tplink.hellotp.tpanalytics;

import android.text.TextUtils;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: compiled from: AnalyticsEvent.java */
/* JADX INFO: loaded from: classes3.dex */
public class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f21923a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Map<String, String> f21924b;

    /* JADX INFO: renamed from: com.tplink.hellotp.tpanalytics.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AnalyticsEvent.java */
    public static final class C0352b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private String f21925a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private Map<String, String> f21926b;

        public C0352b c(String str, int i11) {
            e(str, String.valueOf(i11));
            return this;
        }

        public <T> C0352b d(String str, T t11) {
            e(str, String.valueOf(t11));
            return this;
        }

        public C0352b e(String str, String str2) {
            if (this.f21926b == null) {
                this.f21926b = new HashMap();
            }
            if (TextUtils.isEmpty(str2)) {
                return this;
            }
            this.f21926b.put(str, str2);
            return this;
        }

        public C0352b f(String str, boolean z11) {
            e(str, String.valueOf(z11));
            return this;
        }

        public C0352b g(C0352b c0352b) {
            if (this.f21926b == null) {
                this.f21926b = new HashMap();
            }
            Map<String, String> map = c0352b.f21926b;
            if (map == null) {
                return this;
            }
            this.f21926b.putAll(map);
            return this;
        }

        public b h() {
            return new b(this);
        }

        public C0352b i(String str) {
            this.f21925a = str;
            return this;
        }
    }

    public static C0352b c() {
        return new C0352b();
    }

    public <T> void a(String str, T t11) {
        if (this.f21924b == null) {
            this.f21924b = new HashMap();
        }
        this.f21924b.put(str, String.valueOf(t11));
    }

    public void b(b bVar) {
        if (this.f21924b == null) {
            this.f21924b = new HashMap();
        }
        if (bVar == null || bVar.d() == null || bVar.d().isEmpty()) {
            return;
        }
        this.f21924b.putAll(bVar.d());
    }

    public Map<String, String> d() {
        return this.f21924b;
    }

    private b(C0352b c0352b) {
        this.f21923a = c0352b.f21925a;
        this.f21924b = c0352b.f21926b;
    }
}
