package com.google.android.exoplayer2;

import android.net.Uri;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.databinding.library.baseAdapters.BR;
import com.google.android.exoplayer2.x0;
import e3.a;

/* JADX INFO: compiled from: Timeline.java */
/* JADX INFO: loaded from: classes.dex */
public abstract class u1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final u1 f5973a = new a();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final h<u1> f5974b = new p();

    /* JADX INFO: compiled from: Timeline.java */
    class a extends u1 {
        a() {
        }

        @Override // com.google.android.exoplayer2.u1
        public int b(Object uid) {
            return -1;
        }

        @Override // com.google.android.exoplayer2.u1
        public b g(int periodIndex, b period, boolean setIds) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.u1
        public int i() {
            return 0;
        }

        @Override // com.google.android.exoplayer2.u1
        public Object m(int periodIndex) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.u1
        public c o(int windowIndex, c window, long defaultPositionProjectionUs) {
            throw new IndexOutOfBoundsException();
        }

        @Override // com.google.android.exoplayer2.u1
        public int p() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public static final h<b> f5975h = new p();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public Object f5976a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Object f5977b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f5978c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f5979d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f5980e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public boolean f5981f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private e3.a f5982g = e3.a.f74899g;

        public int a(int adGroupIndex) {
            return this.f5982g.a(adGroupIndex).f74910b;
        }

        public long b(int adGroupIndex, int adIndexInAdGroup) {
            a.C0461a c0461aA = this.f5982g.a(adGroupIndex);
            if (c0461aA.f74910b != -1) {
                return c0461aA.f74913e[adIndexInAdGroup];
            }
            return -9223372036854775807L;
        }

        public int c() {
            return this.f5982g.f74903b;
        }

        public int d(long positionUs) {
            return this.f5982g.b(positionUs, this.f5979d);
        }

        public int e(long positionUs) {
            return this.f5982g.c(positionUs, this.f5979d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !b.class.equals(obj.getClass())) {
                return false;
            }
            b bVar = (b) obj;
            return com.google.android.exoplayer2.util.s0.c(this.f5976a, bVar.f5976a) && com.google.android.exoplayer2.util.s0.c(this.f5977b, bVar.f5977b) && this.f5978c == bVar.f5978c && this.f5979d == bVar.f5979d && this.f5980e == bVar.f5980e && this.f5981f == bVar.f5981f && com.google.android.exoplayer2.util.s0.c(this.f5982g, bVar.f5982g);
        }

        public long f(int adGroupIndex) {
            return this.f5982g.a(adGroupIndex).f74909a;
        }

        public long g() {
            return this.f5982g.f74904c;
        }

        public long h(int adGroupIndex) {
            return this.f5982g.a(adGroupIndex).f74914f;
        }

        public int hashCode() {
            Object obj = this.f5976a;
            int iHashCode = (BR.videoResolution + (obj == null ? 0 : obj.hashCode())) * 31;
            Object obj2 = this.f5977b;
            int iHashCode2 = (((iHashCode + (obj2 != null ? obj2.hashCode() : 0)) * 31) + this.f5978c) * 31;
            long j11 = this.f5979d;
            int i11 = (iHashCode2 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f5980e;
            return ((((i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31) + (this.f5981f ? 1 : 0)) * 31) + this.f5982g.hashCode();
        }

        public long i() {
            return i.e(this.f5979d);
        }

        public long j() {
            return this.f5979d;
        }

        public int k(int adGroupIndex) {
            return this.f5982g.a(adGroupIndex).c();
        }

        public int l(int adGroupIndex, int lastPlayedAdIndex) {
            return this.f5982g.a(adGroupIndex).d(lastPlayedAdIndex);
        }

        public long m() {
            return i.e(this.f5980e);
        }

        public long n() {
            return this.f5980e;
        }

        public int o() {
            return this.f5982g.f74906e;
        }

        public boolean p(int adGroupIndex) {
            return !this.f5982g.a(adGroupIndex).e();
        }

        public boolean q(int adGroupIndex) {
            return this.f5982g.a(adGroupIndex).f74915g;
        }

        public b r(@Nullable Object id2, @Nullable Object uid, int windowIndex, long durationUs, long positionInWindowUs) {
            return s(id2, uid, windowIndex, durationUs, positionInWindowUs, e3.a.f74899g, false);
        }

        public b s(@Nullable Object id2, @Nullable Object uid, int windowIndex, long durationUs, long positionInWindowUs, e3.a adPlaybackState, boolean isPlaceholder) {
            this.f5976a = id2;
            this.f5977b = uid;
            this.f5978c = windowIndex;
            this.f5979d = durationUs;
            this.f5980e = positionInWindowUs;
            this.f5982g = adPlaybackState;
            this.f5981f = isPlaceholder;
            return this;
        }
    }

    /* JADX INFO: compiled from: Timeline.java */
    public static final class c {

        /* JADX INFO: renamed from: r, reason: collision with root package name */
        public static final Object f5983r = new Object();

        /* JADX INFO: renamed from: s, reason: collision with root package name */
        private static final Object f5984s = new Object();

        /* JADX INFO: renamed from: t, reason: collision with root package name */
        private static final x0 f5985t = new x0.c().h("com.google.android.exoplayer2.Timeline").m(Uri.EMPTY).a();

        /* JADX INFO: renamed from: u, reason: collision with root package name */
        public static final h<c> f5986u = new p();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        @Deprecated
        public Object f5988b;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        @Nullable
        public Object f5990d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public long f5991e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public long f5992f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public long f5993g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public boolean f5994h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public boolean f5995i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        @Deprecated
        public boolean f5996j;

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        @Nullable
        public x0.f f5997k;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        public boolean f5998l;

        /* JADX INFO: renamed from: m, reason: collision with root package name */
        public long f5999m;

        /* JADX INFO: renamed from: n, reason: collision with root package name */
        public long f6000n;

        /* JADX INFO: renamed from: o, reason: collision with root package name */
        public int f6001o;

        /* JADX INFO: renamed from: p, reason: collision with root package name */
        public int f6002p;

        /* JADX INFO: renamed from: q, reason: collision with root package name */
        public long f6003q;

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public Object f5987a = f5983r;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public x0 f5989c = f5985t;

        public long a() {
            return com.google.android.exoplayer2.util.s0.U(this.f5993g);
        }

        public long b() {
            return i.e(this.f5999m);
        }

        public long c() {
            return this.f5999m;
        }

        public long d() {
            return i.e(this.f6000n);
        }

        public long e() {
            return this.f6003q;
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || !c.class.equals(obj.getClass())) {
                return false;
            }
            c cVar = (c) obj;
            return com.google.android.exoplayer2.util.s0.c(this.f5987a, cVar.f5987a) && com.google.android.exoplayer2.util.s0.c(this.f5989c, cVar.f5989c) && com.google.android.exoplayer2.util.s0.c(this.f5990d, cVar.f5990d) && com.google.android.exoplayer2.util.s0.c(this.f5997k, cVar.f5997k) && this.f5991e == cVar.f5991e && this.f5992f == cVar.f5992f && this.f5993g == cVar.f5993g && this.f5994h == cVar.f5994h && this.f5995i == cVar.f5995i && this.f5998l == cVar.f5998l && this.f5999m == cVar.f5999m && this.f6000n == cVar.f6000n && this.f6001o == cVar.f6001o && this.f6002p == cVar.f6002p && this.f6003q == cVar.f6003q;
        }

        public boolean f() {
            com.google.android.exoplayer2.util.a.g(this.f5996j == (this.f5997k != null));
            return this.f5997k != null;
        }

        public c g(Object uid, @Nullable x0 mediaItem, @Nullable Object manifest, long presentationStartTimeMs, long windowStartTimeMs, long elapsedRealtimeEpochOffsetMs, boolean isSeekable, boolean isDynamic, @Nullable x0.f liveConfiguration, long defaultPositionUs, long durationUs, int firstPeriodIndex, int lastPeriodIndex, long positionInFirstPeriodUs) {
            x0.g gVar;
            this.f5987a = uid;
            this.f5989c = mediaItem != null ? mediaItem : f5985t;
            this.f5988b = (mediaItem == null || (gVar = mediaItem.f6853b) == null) ? null : gVar.f6913h;
            this.f5990d = manifest;
            this.f5991e = presentationStartTimeMs;
            this.f5992f = windowStartTimeMs;
            this.f5993g = elapsedRealtimeEpochOffsetMs;
            this.f5994h = isSeekable;
            this.f5995i = isDynamic;
            this.f5996j = liveConfiguration != null;
            this.f5997k = liveConfiguration;
            this.f5999m = defaultPositionUs;
            this.f6000n = durationUs;
            this.f6001o = firstPeriodIndex;
            this.f6002p = lastPeriodIndex;
            this.f6003q = positionInFirstPeriodUs;
            this.f5998l = false;
            return this;
        }

        public int hashCode() {
            int iHashCode = (((BR.videoResolution + this.f5987a.hashCode()) * 31) + this.f5989c.hashCode()) * 31;
            Object obj = this.f5990d;
            int iHashCode2 = (iHashCode + (obj == null ? 0 : obj.hashCode())) * 31;
            x0.f fVar = this.f5997k;
            int iHashCode3 = (iHashCode2 + (fVar != null ? fVar.hashCode() : 0)) * 31;
            long j11 = this.f5991e;
            int i11 = (iHashCode3 + ((int) (j11 ^ (j11 >>> 32)))) * 31;
            long j12 = this.f5992f;
            int i12 = (i11 + ((int) (j12 ^ (j12 >>> 32)))) * 31;
            long j13 = this.f5993g;
            int i13 = (((((((i12 + ((int) (j13 ^ (j13 >>> 32)))) * 31) + (this.f5994h ? 1 : 0)) * 31) + (this.f5995i ? 1 : 0)) * 31) + (this.f5998l ? 1 : 0)) * 31;
            long j14 = this.f5999m;
            int i14 = (i13 + ((int) (j14 ^ (j14 >>> 32)))) * 31;
            long j15 = this.f6000n;
            int i15 = (((((i14 + ((int) (j15 ^ (j15 >>> 32)))) * 31) + this.f6001o) * 31) + this.f6002p) * 31;
            long j16 = this.f6003q;
            return i15 + ((int) (j16 ^ (j16 >>> 32)));
        }
    }

    public int a(boolean shuffleModeEnabled) {
        return q() ? -1 : 0;
    }

    public abstract int b(Object uid);

    public int c(boolean shuffleModeEnabled) {
        if (q()) {
            return -1;
        }
        return p() - 1;
    }

    public final int d(int periodIndex, b period, c window, int repeatMode, boolean shuffleModeEnabled) {
        int i11 = f(periodIndex, period).f5978c;
        if (n(i11, window).f6002p != periodIndex) {
            return periodIndex + 1;
        }
        int iE = e(i11, repeatMode, shuffleModeEnabled);
        if (iE == -1) {
            return -1;
        }
        return n(iE, window).f6001o;
    }

    public int e(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        if (repeatMode == 0) {
            if (windowIndex == c(shuffleModeEnabled)) {
                return -1;
            }
            return windowIndex + 1;
        }
        if (repeatMode == 1) {
            return windowIndex;
        }
        if (repeatMode == 2) {
            return windowIndex == c(shuffleModeEnabled) ? a(shuffleModeEnabled) : windowIndex + 1;
        }
        throw new IllegalStateException();
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u1)) {
            return false;
        }
        u1 u1Var = (u1) obj;
        if (u1Var.p() != p() || u1Var.i() != i()) {
            return false;
        }
        c cVar = new c();
        b bVar = new b();
        c cVar2 = new c();
        b bVar2 = new b();
        for (int i11 = 0; i11 < p(); i11++) {
            if (!n(i11, cVar).equals(u1Var.n(i11, cVar2))) {
                return false;
            }
        }
        for (int i12 = 0; i12 < i(); i12++) {
            if (!g(i12, bVar, true).equals(u1Var.g(i12, bVar2, true))) {
                return false;
            }
        }
        return true;
    }

    public final b f(int periodIndex, b period) {
        return g(periodIndex, period, false);
    }

    public abstract b g(int periodIndex, b period, boolean setIds);

    public b h(Object periodUid, b period) {
        return g(b(periodUid), period, true);
    }

    public int hashCode() {
        c cVar = new c();
        b bVar = new b();
        int iP = BR.videoResolution + p();
        for (int i11 = 0; i11 < p(); i11++) {
            iP = (iP * 31) + n(i11, cVar).hashCode();
        }
        int i12 = (iP * 31) + i();
        for (int i13 = 0; i13 < i(); i13++) {
            i12 = (i12 * 31) + g(i13, bVar, true).hashCode();
        }
        return i12;
    }

    public abstract int i();

    public final Pair<Object, Long> j(c window, b period, int windowIndex, long windowPositionUs) {
        return (Pair) com.google.android.exoplayer2.util.a.e(k(window, period, windowIndex, windowPositionUs, 0L));
    }

    @Nullable
    public final Pair<Object, Long> k(c window, b period, int windowIndex, long windowPositionUs, long defaultPositionProjectionUs) {
        com.google.android.exoplayer2.util.a.c(windowIndex, 0, p());
        o(windowIndex, window, defaultPositionProjectionUs);
        if (windowPositionUs == -9223372036854775807L) {
            windowPositionUs = window.c();
            if (windowPositionUs == -9223372036854775807L) {
                return null;
            }
        }
        int i11 = window.f6001o;
        f(i11, period);
        while (i11 < window.f6002p && period.f5980e != windowPositionUs) {
            int i12 = i11 + 1;
            if (f(i12, period).f5980e > windowPositionUs) {
                break;
            }
            i11 = i12;
        }
        g(i11, period, true);
        return Pair.create(com.google.android.exoplayer2.util.a.e(period.f5977b), Long.valueOf(windowPositionUs - period.f5980e));
    }

    public int l(int windowIndex, int repeatMode, boolean shuffleModeEnabled) {
        if (repeatMode == 0) {
            if (windowIndex == a(shuffleModeEnabled)) {
                return -1;
            }
            return windowIndex - 1;
        }
        if (repeatMode == 1) {
            return windowIndex;
        }
        if (repeatMode == 2) {
            return windowIndex == a(shuffleModeEnabled) ? c(shuffleModeEnabled) : windowIndex - 1;
        }
        throw new IllegalStateException();
    }

    public abstract Object m(int periodIndex);

    public final c n(int windowIndex, c window) {
        return o(windowIndex, window, 0L);
    }

    public abstract c o(int windowIndex, c window, long defaultPositionProjectionUs);

    public abstract int p();

    public final boolean q() {
        return p() == 0;
    }

    public final boolean r(int periodIndex, b period, c window, int repeatMode, boolean shuffleModeEnabled) {
        return d(periodIndex, period, window, repeatMode, shuffleModeEnabled) == -1;
    }
}
