package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;
import java.util.Map;

/* JADX INFO: compiled from: EngineKey.java */
/* JADX INFO: loaded from: classes.dex */
class l implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final Object f2921b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final int f2922c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final int f2923d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Class<?> f2924e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Class<?> f2925f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final y.b f2926g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final Map<Class<?>, y.h<?>> f2927h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y.e f2928i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f2929j;

    l(Object obj, y.b bVar, int i11, int i12, Map<Class<?>, y.h<?>> map, Class<?> cls, Class<?> cls2, y.e eVar) {
        this.f2921b = r0.i.d(obj);
        this.f2926g = (y.b) r0.i.e(bVar, "Signature must not be null");
        this.f2922c = i11;
        this.f2923d = i12;
        this.f2927h = (Map) r0.i.d(map);
        this.f2924e = (Class) r0.i.e(cls, "Resource class must not be null");
        this.f2925f = (Class) r0.i.e(cls2, "Transcode class must not be null");
        this.f2928i = (y.e) r0.i.d(eVar);
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        throw new UnsupportedOperationException();
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        return this.f2921b.equals(lVar.f2921b) && this.f2926g.equals(lVar.f2926g) && this.f2923d == lVar.f2923d && this.f2922c == lVar.f2922c && this.f2927h.equals(lVar.f2927h) && this.f2924e.equals(lVar.f2924e) && this.f2925f.equals(lVar.f2925f) && this.f2928i.equals(lVar.f2928i);
    }

    @Override // y.b
    public int hashCode() {
        if (this.f2929j == 0) {
            int iHashCode = this.f2921b.hashCode();
            this.f2929j = iHashCode;
            int iHashCode2 = (((((iHashCode * 31) + this.f2926g.hashCode()) * 31) + this.f2922c) * 31) + this.f2923d;
            this.f2929j = iHashCode2;
            int iHashCode3 = (iHashCode2 * 31) + this.f2927h.hashCode();
            this.f2929j = iHashCode3;
            int iHashCode4 = (iHashCode3 * 31) + this.f2924e.hashCode();
            this.f2929j = iHashCode4;
            int iHashCode5 = (iHashCode4 * 31) + this.f2925f.hashCode();
            this.f2929j = iHashCode5;
            this.f2929j = (iHashCode5 * 31) + this.f2928i.hashCode();
        }
        return this.f2929j;
    }

    public String toString() {
        return "EngineKey{model=" + this.f2921b + ", width=" + this.f2922c + ", height=" + this.f2923d + ", resourceClass=" + this.f2924e + ", transcodeClass=" + this.f2925f + ", signature=" + this.f2926g + ", hashCode=" + this.f2929j + ", transformations=" + this.f2927h + ", options=" + this.f2928i + '}';
    }
}
