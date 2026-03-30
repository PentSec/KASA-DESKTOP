package com.google.android.exoplayer2.audio;

import androidx.annotation.Nullable;

/* JADX INFO: compiled from: AuxEffectInfo.java */
/* JADX INFO: loaded from: classes.dex */
public final class v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4333a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final float f4334b;

    public v(int effectId, float sendLevel) {
        this.f4333a = effectId;
        this.f4334b = sendLevel;
    }

    public boolean equals(@Nullable Object o11) {
        if (this == o11) {
            return true;
        }
        if (o11 == null || v.class != o11.getClass()) {
            return false;
        }
        v vVar = (v) o11;
        return this.f4333a == vVar.f4333a && Float.compare(vVar.f4334b, this.f4334b) == 0;
    }

    public int hashCode() {
        return ((527 + this.f4333a) * 31) + Float.floatToIntBits(this.f4334b);
    }
}
