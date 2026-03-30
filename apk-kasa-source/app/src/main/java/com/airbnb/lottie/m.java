package com.airbnb.lottie;

import androidx.annotation.Nullable;
import java.util.Arrays;

/* JADX INFO: compiled from: LottieResult.java */
/* JADX INFO: loaded from: classes.dex */
public final class m<V> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final V f2399a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final Throwable f2400b;

    public m(V v11) {
        this.f2399a = v11;
        this.f2400b = null;
    }

    @Nullable
    public Throwable a() {
        return this.f2400b;
    }

    @Nullable
    public V b() {
        return this.f2399a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (b() != null && b().equals(mVar.b())) {
            return true;
        }
        if (a() == null || mVar.a() == null) {
            return false;
        }
        return a().toString().equals(a().toString());
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{b(), a()});
    }

    public m(Throwable th2) {
        this.f2400b = th2;
        this.f2399a = null;
    }
}
