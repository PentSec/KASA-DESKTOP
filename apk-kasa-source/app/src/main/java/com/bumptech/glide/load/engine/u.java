package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.nio.ByteBuffer;
import java.security.MessageDigest;

/* JADX INFO: compiled from: ResourceCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class u implements y.b {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final r0.f<Class<?>, byte[]> f2958j = new r0.f<>(50);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a0.b f2959b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.b f2960c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final y.b f2961d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final int f2962e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final int f2963f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final Class<?> f2964g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final y.e f2965h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final y.h<?> f2966i;

    u(a0.b bVar, y.b bVar2, y.b bVar3, int i11, int i12, y.h<?> hVar, Class<?> cls, y.e eVar) {
        this.f2959b = bVar;
        this.f2960c = bVar2;
        this.f2961d = bVar3;
        this.f2962e = i11;
        this.f2963f = i12;
        this.f2966i = hVar;
        this.f2964g = cls;
        this.f2965h = eVar;
    }

    private byte[] c() {
        r0.f<Class<?>, byte[]> fVar = f2958j;
        byte[] bArrG = fVar.g(this.f2964g);
        if (bArrG != null) {
            return bArrG;
        }
        byte[] bytes = this.f2964g.getName().getBytes(y.b.f92954a);
        fVar.k(this.f2964g, bytes);
        return bytes;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        byte[] bArr = (byte[]) this.f2959b.d(8, byte[].class);
        ByteBuffer.wrap(bArr).putInt(this.f2962e).putInt(this.f2963f).array();
        this.f2961d.b(messageDigest);
        this.f2960c.b(messageDigest);
        messageDigest.update(bArr);
        y.h<?> hVar = this.f2966i;
        if (hVar != null) {
            hVar.b(messageDigest);
        }
        this.f2965h.b(messageDigest);
        messageDigest.update(c());
        this.f2959b.put(bArr);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        return this.f2963f == uVar.f2963f && this.f2962e == uVar.f2962e && r0.j.d(this.f2966i, uVar.f2966i) && this.f2964g.equals(uVar.f2964g) && this.f2960c.equals(uVar.f2960c) && this.f2961d.equals(uVar.f2961d) && this.f2965h.equals(uVar.f2965h);
    }

    @Override // y.b
    public int hashCode() {
        int iHashCode = (((((this.f2960c.hashCode() * 31) + this.f2961d.hashCode()) * 31) + this.f2962e) * 31) + this.f2963f;
        y.h<?> hVar = this.f2966i;
        if (hVar != null) {
            iHashCode = (iHashCode * 31) + hVar.hashCode();
        }
        return (((iHashCode * 31) + this.f2964g.hashCode()) * 31) + this.f2965h.hashCode();
    }

    public String toString() {
        return "ResourceCacheKey{sourceKey=" + this.f2960c + ", signature=" + this.f2961d + ", width=" + this.f2962e + ", height=" + this.f2963f + ", decodedResourceClass=" + this.f2964g + ", transformation='" + this.f2966i + "', options=" + this.f2965h + '}';
    }
}
