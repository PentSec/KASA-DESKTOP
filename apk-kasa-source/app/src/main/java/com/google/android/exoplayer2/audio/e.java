package com.google.android.exoplayer2.audio;

import android.media.AudioAttributes;
import androidx.annotation.Nullable;
import androidx.annotation.RequiresApi;
import com.google.android.exoplayer2.util.s0;

/* JADX INFO: compiled from: AudioAttributes.java */
/* JADX INFO: loaded from: classes.dex */
public final class e {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public static final e f4168f = new b().a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public static final com.google.android.exoplayer2.h<e> f4169g = new com.google.android.exoplayer2.p();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f4170a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final int f4171b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final int f4172c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f4173d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private AudioAttributes f4174e;

    /* JADX INFO: compiled from: AudioAttributes.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private int f4175a = 0;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private int f4176b = 0;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private int f4177c = 1;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f4178d = 1;

        public e a() {
            return new e(this.f4175a, this.f4176b, this.f4177c, this.f4178d);
        }
    }

    @RequiresApi(21)
    public AudioAttributes a() {
        if (this.f4174e == null) {
            AudioAttributes.Builder usage = new AudioAttributes.Builder().setContentType(this.f4170a).setFlags(this.f4171b).setUsage(this.f4172c);
            if (s0.f6669a >= 29) {
                usage.setAllowedCapturePolicy(this.f4173d);
            }
            this.f4174e = usage.build();
        }
        return this.f4174e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || e.class != obj.getClass()) {
            return false;
        }
        e eVar = (e) obj;
        return this.f4170a == eVar.f4170a && this.f4171b == eVar.f4171b && this.f4172c == eVar.f4172c && this.f4173d == eVar.f4173d;
    }

    public int hashCode() {
        return ((((((527 + this.f4170a) * 31) + this.f4171b) * 31) + this.f4172c) * 31) + this.f4173d;
    }

    private e(int contentType, int flags, int usage, int allowedCapturePolicy) {
        this.f4170a = contentType;
        this.f4171b = flags;
        this.f4172c = usage;
        this.f4173d = allowedCapturePolicy;
    }
}
