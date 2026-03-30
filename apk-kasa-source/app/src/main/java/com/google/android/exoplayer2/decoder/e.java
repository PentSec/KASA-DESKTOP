package com.google.android.exoplayer2.decoder;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;

/* JADX INFO: compiled from: DecoderReuseEvaluation.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final String f4412a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final Format f4413b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Format f4414c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4415d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public final int f4416e;

    public e(String decoderName, Format oldFormat, Format newFormat, int result, int discardReasons) {
        com.google.android.exoplayer2.util.a.a(result == 0 || discardReasons == 0);
        this.f4412a = com.google.android.exoplayer2.util.a.d(decoderName);
        this.f4413b = (Format) com.google.android.exoplayer2.util.a.e(oldFormat);
        this.f4414c = (Format) com.google.android.exoplayer2.util.a.e(newFormat);
        this.f4415d = result;
        this.f4416e = discardReasons;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4415d == eVar.f4415d && this.f4416e == eVar.f4416e && this.f4412a.equals(eVar.f4412a) && this.f4413b.equals(eVar.f4413b) && this.f4414c.equals(eVar.f4414c);
    }

    public int hashCode() {
        return ((((((((527 + this.f4415d) * 31) + this.f4416e) * 31) + this.f4412a.hashCode()) * 31) + this.f4413b.hashCode()) * 31) + this.f4414c.hashCode();
    }
}
