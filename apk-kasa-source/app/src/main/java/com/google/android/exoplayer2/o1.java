package com.google.android.exoplayer2;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: RendererConfiguration.java */
/* JADX INFO: loaded from: classes.dex */
public final class o1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final o1 f5034b = new o1(false);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final boolean f5035a;

    public o1(boolean tunneling) {
        this.f5035a = tunneling;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return obj != null && o1.class == obj.getClass() && this.f5035a == ((o1) obj).f5035a;
    }

    public int hashCode() {
        return !this.f5035a ? 1 : 0;
    }
}
