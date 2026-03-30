package com.google.android.exoplayer2.util;

import android.util.SparseBooleanArray;
import androidx.annotation.Nullable;

/* JADX INFO: compiled from: FlagSet.java */
/* JADX INFO: loaded from: classes.dex */
public final class l {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseBooleanArray f6631a;

    /* JADX INFO: compiled from: FlagSet.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final SparseBooleanArray f6632a = new SparseBooleanArray();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f6633b;

        public b a(int flag) {
            com.google.android.exoplayer2.util.a.g(!this.f6633b);
            this.f6632a.append(flag, true);
            return this;
        }

        public b b(l flags) {
            for (int i11 = 0; i11 < flags.d(); i11++) {
                a(flags.c(i11));
            }
            return this;
        }

        public b c(int... flags) {
            for (int i11 : flags) {
                a(i11);
            }
            return this;
        }

        public b d(int flag, boolean condition) {
            return condition ? a(flag) : this;
        }

        public l e() {
            com.google.android.exoplayer2.util.a.g(!this.f6633b);
            this.f6633b = true;
            return new l(this.f6632a);
        }
    }

    public boolean a(int flag) {
        return this.f6631a.get(flag);
    }

    public boolean b(int... flags) {
        for (int i11 : flags) {
            if (a(i11)) {
                return true;
            }
        }
        return false;
    }

    public int c(int index) {
        com.google.android.exoplayer2.util.a.c(index, 0, d());
        return this.f6631a.keyAt(index);
    }

    public int d() {
        return this.f6631a.size();
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 instanceof l) {
            return this.f6631a.equals(((l) o11).f6631a);
        }
        return false;
    }

    public int hashCode() {
        return this.f6631a.hashCode();
    }

    private l(SparseBooleanArray flags) {
        this.f6631a = flags;
    }
}
