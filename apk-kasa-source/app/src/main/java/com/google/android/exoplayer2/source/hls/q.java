package com.google.android.exoplayer2.source.hls;

import android.util.SparseArray;
import com.google.android.exoplayer2.util.o0;

/* JADX INFO: compiled from: TimestampAdjusterProvider.java */
/* JADX INFO: loaded from: classes.dex */
public final class q {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final SparseArray<o0> f5645a = new SparseArray<>();

    public o0 a(int discontinuitySequence) {
        o0 o0Var = this.f5645a.get(discontinuitySequence);
        if (o0Var != null) {
            return o0Var;
        }
        o0 o0Var2 = new o0(9223372036854775806L);
        this.f5645a.put(discontinuitySequence, o0Var2);
        return o0Var2;
    }

    public void b() {
        this.f5645a.clear();
    }
}
