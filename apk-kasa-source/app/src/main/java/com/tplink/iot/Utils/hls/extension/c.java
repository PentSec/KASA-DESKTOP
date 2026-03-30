package com.tplink.iot.Utils.hls.extension;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.source.hls.q;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.q0;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.e0;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import s3.r;

/* JADX INFO: compiled from: ExoHlsChunkSource.java */
/* JADX INFO: loaded from: classes3.dex */
class c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final com.google.android.exoplayer2.source.hls.g f23276a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f23277b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f23278c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f23279d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f23280e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Format[] f23281f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HlsPlaylistTracker f23282g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TrackGroup f23283h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final List<Format> f23284i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f23286k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private IOException f23288m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private Uri f23289n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f23290o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.exoplayer2.trackselection.b f23291p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f23293r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final ExoFullSegmentEncryptionKeyCache f23285j = new ExoFullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f23287l = s0.f6674f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f23292q = -9223372036854775807L;

    /* JADX INFO: compiled from: ExoHlsChunkSource.java */
    private static final class a extends f3.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f23294l;

        public a(com.google.android.exoplayer2.upstream.a aVar, com.google.android.exoplayer2.upstream.b bVar, Format format, int i11, @Nullable Object obj, byte[] bArr) {
            super(aVar, bVar, 3, format, i11, obj, bArr);
        }

        @Override // f3.c
        protected void g(byte[] bArr, int i11) {
            this.f23294l = Arrays.copyOf(bArr, i11);
        }

        @Nullable
        public byte[] j() {
            return this.f23294l;
        }
    }

    /* JADX INFO: compiled from: ExoHlsChunkSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public f3.b f23295a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f23296b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Uri f23297c;

        public b() {
            a();
        }

        public void a() {
            this.f23295a = null;
            this.f23296b = false;
            this.f23297c = null;
        }
    }

    /* JADX INFO: renamed from: com.tplink.iot.Utils.hls.extension.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ExoHlsChunkSource.java */
    @VisibleForTesting
    static final class C0360c extends f3.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<d.e> f23298e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f23299f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f23300g;

        public C0360c(String str, long j11, List<d.e> list) {
            super(0L, list.size() - 1);
            this.f23300g = str;
            this.f23299f = j11;
            this.f23298e = list;
        }

        @Override // f3.e
        public long a() {
            c();
            d.e eVar = this.f23298e.get((int) d());
            return this.f23299f + eVar.f5633e + eVar.f5631c;
        }

        @Override // f3.e
        public long b() {
            c();
            return this.f23299f + this.f23298e.get((int) d()).f5633e;
        }
    }

    /* JADX INFO: compiled from: ExoHlsChunkSource.java */
    private static final class d extends r3.b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f23301h;

        public d(TrackGroup trackGroup, int[] iArr) {
            super(trackGroup, iArr);
            this.f23301h = s(trackGroup.a(iArr[0]));
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        public int d() {
            return this.f23301h;
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        public void i(long j11, long j12, long j13, List<? extends f3.d> list, f3.e[] eVarArr) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (e(this.f23301h, jElapsedRealtime)) {
                for (int i11 = this.f87613b - 1; i11 >= 0; i11--) {
                    if (!e(i11, jElapsedRealtime)) {
                        this.f23301h = i11;
                        return;
                    }
                }
                throw new IllegalStateException();
            }
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        @Nullable
        public Object q() {
            return null;
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        public int t() {
            return 0;
        }
    }

    /* JADX INFO: compiled from: ExoHlsChunkSource.java */
    static final class e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d.e f23302a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f23303b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f23304c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f23305d;

        public e(d.e eVar, long j11, int i11) {
            this.f23302a = eVar;
            this.f23303b = j11;
            this.f23304c = i11;
            this.f23305d = (eVar instanceof d.b) && ((d.b) eVar).f5623r;
        }
    }

    public c(com.google.android.exoplayer2.source.hls.g gVar, HlsPlaylistTracker hlsPlaylistTracker, Uri[] uriArr, Format[] formatArr, com.google.android.exoplayer2.source.hls.f fVar, @Nullable r rVar, q qVar, @Nullable List<Format> list) {
        this.f23276a = gVar;
        this.f23282g = hlsPlaylistTracker;
        this.f23280e = uriArr;
        this.f23281f = formatArr;
        this.f23279d = qVar;
        this.f23284i = list;
        com.google.android.exoplayer2.upstream.a aVarA = fVar.a(1);
        this.f23277b = aVarA;
        if (rVar != null) {
            aVarA.f(rVar);
        }
        this.f23278c = fVar.a(3);
        this.f23283h = new TrackGroup(formatArr);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < uriArr.length; i11++) {
            if ((formatArr[i11].f4030e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        this.f23291p = new d(this.f23283h, Ints.l(arrayList));
    }

    @Nullable
    private static Uri c(com.google.android.exoplayer2.source.hls.playlist.d dVar, @Nullable d.e eVar) {
        String str;
        if (eVar == null || (str = eVar.f5635g) == null) {
            return null;
        }
        return q0.d(dVar.f76318a, str);
    }

    private Pair<Long, Integer> e(@Nullable com.tplink.iot.Utils.hls.extension.e eVar, boolean z11, com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11, long j12) {
        if (eVar != null && !z11) {
            if (!eVar.p()) {
                return new Pair<>(Long.valueOf(eVar.f75643j), Integer.valueOf(eVar.f23312o));
            }
            Long lValueOf = Long.valueOf(eVar.f23312o == -1 ? eVar.g() : eVar.f75643j);
            int i11 = eVar.f23312o;
            return new Pair<>(lValueOf, Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j13 = dVar.f5620u + j11;
        if (eVar != null && !this.f23290o) {
            j12 = eVar.f75638g;
        }
        if (!dVar.f5614o && j12 >= j13) {
            return new Pair<>(Long.valueOf(dVar.f5610k + ((long) dVar.f5617r.size())), -1);
        }
        long j14 = j12 - j11;
        int i12 = 0;
        int iG = s0.g(dVar.f5617r, Long.valueOf(j14), true, !this.f23282g.i() || eVar == null);
        long j15 = ((long) iG) + dVar.f5610k;
        if (iG >= 0) {
            d.C0081d c0081d = dVar.f5617r.get(iG);
            List<d.b> list = j14 < c0081d.f5633e + c0081d.f5631c ? c0081d.f5628r : dVar.f5618s;
            while (true) {
                if (i12 >= list.size()) {
                    break;
                }
                d.b bVar = list.get(i12);
                if (j14 >= bVar.f5633e + bVar.f5631c) {
                    i12++;
                } else if (bVar.f5622q) {
                    j15 += list == dVar.f5618s ? 1L : 0L;
                    i = i12;
                }
            }
        }
        return new Pair<>(Long.valueOf(j15), Integer.valueOf(i));
    }

    @Nullable
    private static e f(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11, int i11) {
        int i12 = (int) (j11 - dVar.f5610k);
        if (i12 == dVar.f5617r.size()) {
            if (i11 == -1) {
                i11 = 0;
            }
            if (i11 < dVar.f5618s.size()) {
                return new e(dVar.f5618s.get(i11), j11, i11);
            }
            return null;
        }
        d.C0081d c0081d = dVar.f5617r.get(i12);
        if (i11 == -1) {
            return new e(c0081d, j11, -1);
        }
        if (i11 < c0081d.f5628r.size()) {
            return new e(c0081d.f5628r.get(i11), j11, i11);
        }
        int i13 = i12 + 1;
        if (i13 < dVar.f5617r.size()) {
            return new e(dVar.f5617r.get(i13), j11 + 1, -1);
        }
        if (dVar.f5618s.isEmpty()) {
            return null;
        }
        return new e(dVar.f5618s.get(0), j11 + 1, 0);
    }

    @VisibleForTesting
    static List<d.e> h(com.google.android.exoplayer2.source.hls.playlist.d dVar, long j11, int i11) {
        int i12 = (int) (j11 - dVar.f5610k);
        if (i12 < 0 || dVar.f5617r.size() < i12) {
            return ImmutableList.of();
        }
        ArrayList arrayList = new ArrayList();
        if (i12 < dVar.f5617r.size()) {
            if (i11 != -1) {
                d.C0081d c0081d = dVar.f5617r.get(i12);
                if (i11 == 0) {
                    arrayList.add(c0081d);
                } else if (i11 < c0081d.f5628r.size()) {
                    List<d.b> list = c0081d.f5628r;
                    arrayList.addAll(list.subList(i11, list.size()));
                }
                i12++;
            }
            List<d.C0081d> list2 = dVar.f5617r;
            arrayList.addAll(list2.subList(i12, list2.size()));
            i11 = 0;
        }
        if (dVar.f5613n != -9223372036854775807L) {
            int i13 = i11 != -1 ? i11 : 0;
            if (i13 < dVar.f5618s.size()) {
                List<d.b> list3 = dVar.f5618s;
                arrayList.addAll(list3.subList(i13, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    private f3.b k(@Nullable Uri uri, int i11) {
        if (uri == null) {
            return null;
        }
        byte[] bArrC = this.f23285j.c(uri);
        if (bArrC != null) {
            this.f23285j.b(uri, bArrC);
            return null;
        }
        return new a(this.f23278c, new b.C0086b().i(uri).b(1).a(), this.f23281f[i11], this.f23291p.t(), this.f23291p.q(), this.f23287l);
    }

    private long r(long j11) {
        long j12 = this.f23292q;
        if (j12 != -9223372036854775807L) {
            return j12 - j11;
        }
        return -9223372036854775807L;
    }

    private void v(com.google.android.exoplayer2.source.hls.playlist.d dVar) {
        this.f23292q = dVar.f5614o ? -9223372036854775807L : dVar.e() - this.f23282g.b();
    }

    public f3.e[] a(@Nullable com.tplink.iot.Utils.hls.extension.e eVar, long j11) {
        int i11;
        int iB = eVar == null ? -1 : this.f23283h.b(eVar.f75635d);
        int length = this.f23291p.length();
        f3.e[] eVarArr = new f3.e[length];
        boolean z11 = false;
        int i12 = 0;
        while (i12 < length) {
            int iA = this.f23291p.a(i12);
            Uri uri = this.f23280e[iA];
            if (this.f23282g.h(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.d dVarL = this.f23282g.l(uri, z11);
                com.google.android.exoplayer2.util.a.e(dVarL);
                long jB = dVarL.f5607h - this.f23282g.b();
                i11 = i12;
                Pair<Long, Integer> pairE = e(eVar, iA != iB ? true : z11, dVarL, jB, j11);
                eVarArr[i11] = new C0360c(dVarL.f76318a, jB, h(dVarL, ((Long) pairE.first).longValue(), ((Integer) pairE.second).intValue()));
            } else {
                eVarArr[i12] = f3.e.f75644a;
                i11 = i12;
            }
            i12 = i11 + 1;
            z11 = false;
        }
        return eVarArr;
    }

    public int b(com.tplink.iot.Utils.hls.extension.e eVar) {
        if (eVar.f23312o == -1) {
            return 1;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVar = (com.google.android.exoplayer2.source.hls.playlist.d) com.google.android.exoplayer2.util.a.e(this.f23282g.l(this.f23280e[this.f23283h.b(eVar.f75635d)], false));
        int i11 = (int) (eVar.f75643j - dVar.f5610k);
        if (i11 < 0) {
            return 1;
        }
        List<d.b> list = i11 < dVar.f5617r.size() ? dVar.f5617r.get(i11).f5628r : dVar.f5618s;
        if (eVar.f23312o >= list.size()) {
            return 2;
        }
        d.b bVar = list.get(eVar.f23312o);
        if (bVar.f5623r) {
            return 0;
        }
        return s0.c(Uri.parse(q0.c(dVar.f76318a, bVar.f5629a)), eVar.f75633b.f6412a) ? 1 : 2;
    }

    public void d(long j11, long j12, List<com.tplink.iot.Utils.hls.extension.e> list, boolean z11, b bVar) {
        com.google.android.exoplayer2.source.hls.playlist.d dVar;
        long jB;
        Uri uri;
        int i11;
        com.tplink.iot.Utils.hls.extension.e eVar = list.isEmpty() ? null : (com.tplink.iot.Utils.hls.extension.e) e0.f(list);
        int iB = eVar == null ? -1 : this.f23283h.b(eVar.f75635d);
        long jMax = j12 - j11;
        long jR = r(j11);
        if (eVar != null && !this.f23290o) {
            long jD = eVar.d();
            jMax = Math.max(0L, jMax - jD);
            if (jR != -9223372036854775807L) {
                jR = Math.max(0L, jR - jD);
            }
        }
        this.f23291p.i(j11, jMax, jR, list, a(eVar, j12));
        int iK = this.f23291p.k();
        boolean z12 = iB != iK;
        Uri uri2 = this.f23280e[iK];
        if (!this.f23282g.h(uri2)) {
            bVar.f23297c = uri2;
            this.f23293r &= uri2.equals(this.f23289n);
            this.f23289n = uri2;
            return;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVarL = this.f23282g.l(uri2, true);
        com.google.android.exoplayer2.util.a.e(dVarL);
        this.f23290o = dVarL.f76320c;
        v(dVarL);
        long jB2 = dVarL.f5607h - this.f23282g.b();
        Pair<Long, Integer> pairE = e(eVar, z12, dVarL, jB2, j12);
        long jLongValue = ((Long) pairE.first).longValue();
        int iIntValue = ((Integer) pairE.second).intValue();
        if (jLongValue >= dVarL.f5610k || eVar == null || !z12) {
            dVar = dVarL;
            jB = jB2;
            uri = uri2;
            i11 = iK;
        } else {
            Uri uri3 = this.f23280e[iB];
            com.google.android.exoplayer2.source.hls.playlist.d dVarL2 = this.f23282g.l(uri3, true);
            com.google.android.exoplayer2.util.a.e(dVarL2);
            jB = dVarL2.f5607h - this.f23282g.b();
            Pair<Long, Integer> pairE2 = e(eVar, false, dVarL2, jB, j12);
            jLongValue = ((Long) pairE2.first).longValue();
            iIntValue = ((Integer) pairE2.second).intValue();
            i11 = iB;
            uri = uri3;
            dVar = dVarL2;
        }
        if (jLongValue < dVar.f5610k) {
            this.f23288m = new BehindLiveWindowException();
            return;
        }
        e eVarF = f(dVar, jLongValue, iIntValue);
        if (eVarF == null) {
            if (!dVar.f5614o) {
                bVar.f23297c = uri;
                this.f23293r &= uri.equals(this.f23289n);
                this.f23289n = uri;
                return;
            } else {
                if (z11 || dVar.f5617r.isEmpty()) {
                    bVar.f23296b = true;
                    return;
                }
                eVarF = new e((d.e) e0.f(dVar.f5617r), (dVar.f5610k + ((long) dVar.f5617r.size())) - 1, -1);
            }
        }
        this.f23293r = false;
        this.f23289n = null;
        Uri uriC = c(dVar, eVarF.f23302a.f5630b);
        f3.b bVarK = k(uriC, i11);
        bVar.f23295a = bVarK;
        if (bVarK != null) {
            return;
        }
        Uri uriC2 = c(dVar, eVarF.f23302a);
        f3.b bVarK2 = k(uriC2, i11);
        bVar.f23295a = bVarK2;
        if (bVarK2 != null) {
            return;
        }
        boolean zW = com.tplink.iot.Utils.hls.extension.e.w(eVar, uri, dVar, eVarF, jB);
        if (zW && eVarF.f23305d) {
            return;
        }
        bVar.f23295a = com.tplink.iot.Utils.hls.extension.e.i(this.f23276a, this.f23277b, this.f23281f[i11], jB, dVar, eVarF, uri, this.f23284i, this.f23291p.t(), this.f23291p.q(), this.f23286k, this.f23279d, eVar, this.f23285j.a(uriC2), this.f23285j.a(uriC), zW);
    }

    public int g(long j11, List<? extends f3.d> list) {
        return (this.f23288m != null || this.f23291p.length() < 2) ? list.size() : this.f23291p.j(j11, list);
    }

    public TrackGroup i() {
        return this.f23283h;
    }

    public com.google.android.exoplayer2.trackselection.b j() {
        return this.f23291p;
    }

    public boolean l(f3.b bVar, long j11) {
        com.google.android.exoplayer2.trackselection.b bVar2 = this.f23291p;
        return bVar2.n(bVar2.g(this.f23283h.b(bVar.f75635d)), j11);
    }

    public void m() throws IOException {
        IOException iOException = this.f23288m;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f23289n;
        if (uri == null || !this.f23293r) {
            return;
        }
        this.f23282g.e(uri);
    }

    public boolean n(Uri uri) {
        return s0.s(this.f23280e, uri);
    }

    public void o(f3.b bVar) {
        if (bVar instanceof a) {
            a aVar = (a) bVar;
            this.f23287l = aVar.h();
            this.f23285j.b(aVar.f75633b.f6412a, (byte[]) com.google.android.exoplayer2.util.a.e(aVar.j()));
        }
    }

    public boolean p(Uri uri, long j11) {
        int iG;
        int i11 = 0;
        while (true) {
            Uri[] uriArr = this.f23280e;
            if (i11 >= uriArr.length) {
                i11 = -1;
                break;
            }
            if (uriArr[i11].equals(uri)) {
                break;
            }
            i11++;
        }
        if (i11 == -1 || (iG = this.f23291p.g(i11)) == -1) {
            return true;
        }
        this.f23293r |= uri.equals(this.f23289n);
        return j11 == -9223372036854775807L || (this.f23291p.n(iG, j11) && this.f23282g.j(uri, j11));
    }

    public void q() {
        this.f23288m = null;
    }

    public void s(boolean z11) {
        this.f23286k = z11;
    }

    public void t(com.google.android.exoplayer2.trackselection.b bVar) {
        this.f23291p = bVar;
    }

    public boolean u(long j11, f3.b bVar, List<? extends f3.d> list) {
        if (this.f23288m != null) {
            return false;
        }
        return this.f23291p.u(j11, bVar, list);
    }
}
