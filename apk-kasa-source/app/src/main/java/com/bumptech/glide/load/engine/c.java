package com.bumptech.glide.load.engine;

import androidx.annotation.NonNull;
import java.security.MessageDigest;

/* JADX INFO: compiled from: DataCacheKey.java */
/* JADX INFO: loaded from: classes.dex */
final class c implements y.b {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final y.b f2836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final y.b f2837c;

    c(y.b bVar, y.b bVar2) {
        this.f2836b = bVar;
        this.f2837c = bVar2;
    }

    @Override // y.b
    public void b(@NonNull MessageDigest messageDigest) {
        this.f2836b.b(messageDigest);
        this.f2837c.b(messageDigest);
    }

    @Override // y.b
    public boolean equals(Object obj) {
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        return this.f2836b.equals(cVar.f2836b) && this.f2837c.equals(cVar.f2837c);
    }

    @Override // y.b
    public int hashCode() {
        return (this.f2836b.hashCode() * 31) + this.f2837c.hashCode();
    }

    public String toString() {
        return "DataCacheKey{sourceKey=" + this.f2836b + ", signature=" + this.f2837c + '}';
    }
}
