package com.google.android.exoplayer2.source.hls;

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

/* JADX INFO: compiled from: HlsChunkSource.java */
/* JADX INFO: loaded from: classes.dex */
class e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final g f5404a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f5405b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.a f5406c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final q f5407d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final Uri[] f5408e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final Format[] f5409f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final HlsPlaylistTracker f5410g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final TrackGroup f5411h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    @Nullable
    private final List<Format> f5412i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private boolean f5414k;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private IOException f5416m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    @Nullable
    private Uri f5417n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private boolean f5418o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.google.android.exoplayer2.trackselection.b f5419p;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f5421r;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private final FullSegmentEncryptionKeyCache f5413j = new FullSegmentEncryptionKeyCache(4);

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f5415l = s0.f6674f;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f5420q = -9223372036854775807L;

    /* JADX INFO: compiled from: HlsChunkSource.java */
    private static final class a extends f3.c {

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private byte[] f5422l;

        public a(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec, Format trackFormat, int trackSelectionReason, @Nullable Object trackSelectionData, byte[] scratchSpace) {
            super(dataSource, dataSpec, 3, trackFormat, trackSelectionReason, trackSelectionData, scratchSpace);
        }

        @Override // f3.c
        protected void g(byte[] data, int limit) {
            this.f5422l = Arrays.copyOf(data, limit);
        }

        @Nullable
        public byte[] j() {
            return this.f5422l;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        @Nullable
        public f3.b f5423a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public boolean f5424b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        @Nullable
        public Uri f5425c;

        public b() {
            a();
        }

        public void a() {
            this.f5423a = null;
            this.f5424b = false;
            this.f5425c = null;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    @VisibleForTesting
    static final class c extends f3.a {

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final List<d.e> f5426e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final long f5427f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final String f5428g;

        public c(String playlistBaseUri, long startOfPlaylistInPeriodUs, List<d.e> segmentBases) {
            super(0L, segmentBases.size() - 1);
            this.f5428g = playlistBaseUri;
            this.f5427f = startOfPlaylistInPeriodUs;
            this.f5426e = segmentBases;
        }

        @Override // f3.e
        public long a() {
            c();
            d.e eVar = this.f5426e.get((int) d());
            return this.f5427f + eVar.f5633e + eVar.f5631c;
        }

        @Override // f3.e
        public long b() {
            c();
            return this.f5427f + this.f5426e.get((int) d()).f5633e;
        }
    }

    /* JADX INFO: compiled from: HlsChunkSource.java */
    private static final class d extends r3.b {

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f5429h;

        public d(TrackGroup group, int[] tracks) {
            super(group, tracks);
            this.f5429h = s(group.a(tracks[0]));
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        public int d() {
            return this.f5429h;
        }

        @Override // com.google.android.exoplayer2.trackselection.b
        public void i(long playbackPositionUs, long bufferedDurationUs, long availableDurationUs, List<? extends f3.d> queue, f3.e[] mediaChunkIterators) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            if (e(this.f5429h, jElapsedRealtime)) {
                for (int i11 = this.f87613b - 1; i11 >= 0; i11--) {
                    if (!e(i11, jElapsedRealtime)) {
                        this.f5429h = i11;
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

    /* JADX INFO: renamed from: com.google.android.exoplayer2.source.hls.e$e, reason: collision with other inner class name */
    /* JADX INFO: compiled from: HlsChunkSource.java */
    static final class C0079e {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final d.e f5430a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final long f5431b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f5432c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final boolean f5433d;

        public C0079e(d.e segmentBase, long mediaSequence, int partIndex) {
            this.f5430a = segmentBase;
            this.f5431b = mediaSequence;
            this.f5432c = partIndex;
            this.f5433d = (segmentBase instanceof d.b) && ((d.b) segmentBase).f5623r;
        }
    }

    public e(g extractorFactory, HlsPlaylistTracker playlistTracker, Uri[] playlistUrls, Format[] playlistFormats, f dataSourceFactory, @Nullable s3.r mediaTransferListener, q timestampAdjusterProvider, @Nullable List<Format> muxedCaptionFormats) {
        this.f5404a = extractorFactory;
        this.f5410g = playlistTracker;
        this.f5408e = playlistUrls;
        this.f5409f = playlistFormats;
        this.f5407d = timestampAdjusterProvider;
        this.f5412i = muxedCaptionFormats;
        com.google.android.exoplayer2.upstream.a aVarA = dataSourceFactory.a(1);
        this.f5405b = aVarA;
        if (mediaTransferListener != null) {
            aVarA.f(mediaTransferListener);
        }
        this.f5406c = dataSourceFactory.a(3);
        this.f5411h = new TrackGroup(playlistFormats);
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < playlistUrls.length; i11++) {
            if ((playlistFormats[i11].f4030e & 16384) == 0) {
                arrayList.add(Integer.valueOf(i11));
            }
        }
        this.f5419p = new d(this.f5411h, Ints.l(arrayList));
    }

    @Nullable
    private static Uri c(com.google.android.exoplayer2.source.hls.playlist.d playlist, @Nullable d.e segmentBase) {
        String str;
        if (segmentBase == null || (str = segmentBase.f5635g) == null) {
            return null;
        }
        return q0.d(playlist.f76318a, str);
    }

    private Pair<Long, Integer> e(@Nullable i previous, boolean switchingTrack, com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist, long startOfPlaylistInPeriodUs, long loadPositionUs) {
        if (previous != null && !switchingTrack) {
            if (!previous.p()) {
                return new Pair<>(Long.valueOf(previous.f75643j), Integer.valueOf(previous.f5441o));
            }
            Long lValueOf = Long.valueOf(previous.f5441o == -1 ? previous.g() : previous.f75643j);
            int i11 = previous.f5441o;
            return new Pair<>(lValueOf, Integer.valueOf(i11 != -1 ? i11 + 1 : -1));
        }
        long j11 = mediaPlaylist.f5620u + startOfPlaylistInPeriodUs;
        if (previous != null && !this.f5418o) {
            loadPositionUs = previous.f75638g;
        }
        if (!mediaPlaylist.f5614o && loadPositionUs >= j11) {
            return new Pair<>(Long.valueOf(mediaPlaylist.f5610k + ((long) mediaPlaylist.f5617r.size())), -1);
        }
        long j12 = loadPositionUs - startOfPlaylistInPeriodUs;
        int i12 = 0;
        int iG = s0.g(mediaPlaylist.f5617r, Long.valueOf(j12), true, !this.f5410g.i() || previous == null);
        long j13 = ((long) iG) + mediaPlaylist.f5610k;
        if (iG >= 0) {
            d.C0081d c0081d = mediaPlaylist.f5617r.get(iG);
            List<d.b> list = j12 < c0081d.f5633e + c0081d.f5631c ? c0081d.f5628r : mediaPlaylist.f5618s;
            while (true) {
                if (i12 >= list.size()) {
                    break;
                }
                d.b bVar = list.get(i12);
                if (j12 >= bVar.f5633e + bVar.f5631c) {
                    i12++;
                } else if (bVar.f5622q) {
                    j13 += list == mediaPlaylist.f5618s ? 1L : 0L;
                    i = i12;
                }
            }
        }
        return new Pair<>(Long.valueOf(j13), Integer.valueOf(i));
    }

    @Nullable
    private static C0079e f(com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist, long nextMediaSequence, int nextPartIndex) {
        int i11 = (int) (nextMediaSequence - mediaPlaylist.f5610k);
        if (i11 == mediaPlaylist.f5617r.size()) {
            if (nextPartIndex == -1) {
                nextPartIndex = 0;
            }
            if (nextPartIndex < mediaPlaylist.f5618s.size()) {
                return new C0079e(mediaPlaylist.f5618s.get(nextPartIndex), nextMediaSequence, nextPartIndex);
            }
            return null;
        }
        d.C0081d c0081d = mediaPlaylist.f5617r.get(i11);
        if (nextPartIndex == -1) {
            return new C0079e(c0081d, nextMediaSequence, -1);
        }
        if (nextPartIndex < c0081d.f5628r.size()) {
            return new C0079e(c0081d.f5628r.get(nextPartIndex), nextMediaSequence, nextPartIndex);
        }
        int i12 = i11 + 1;
        if (i12 < mediaPlaylist.f5617r.size()) {
            return new C0079e(mediaPlaylist.f5617r.get(i12), nextMediaSequence + 1, -1);
        }
        if (mediaPlaylist.f5618s.isEmpty()) {
            return null;
        }
        return new C0079e(mediaPlaylist.f5618s.get(0), nextMediaSequence + 1, 0);
    }

    @VisibleForTesting
    static List<d.e> h(com.google.android.exoplayer2.source.hls.playlist.d playlist, long mediaSequence, int partIndex) {
        int i11 = (int) (mediaSequence - playlist.f5610k);
        if (i11 < 0 || playlist.f5617r.size() < i11) {
            return ImmutableList.of();
        }
        ArrayList arrayList = new ArrayList();
        if (i11 < playlist.f5617r.size()) {
            if (partIndex != -1) {
                d.C0081d c0081d = playlist.f5617r.get(i11);
                if (partIndex == 0) {
                    arrayList.add(c0081d);
                } else if (partIndex < c0081d.f5628r.size()) {
                    List<d.b> list = c0081d.f5628r;
                    arrayList.addAll(list.subList(partIndex, list.size()));
                }
                i11++;
            }
            List<d.C0081d> list2 = playlist.f5617r;
            arrayList.addAll(list2.subList(i11, list2.size()));
            partIndex = 0;
        }
        if (playlist.f5613n != -9223372036854775807L) {
            int i12 = partIndex != -1 ? partIndex : 0;
            if (i12 < playlist.f5618s.size()) {
                List<d.b> list3 = playlist.f5618s;
                arrayList.addAll(list3.subList(i12, list3.size()));
            }
        }
        return Collections.unmodifiableList(arrayList);
    }

    @Nullable
    private f3.b k(@Nullable Uri keyUri, int selectedTrackIndex) {
        if (keyUri == null) {
            return null;
        }
        byte[] bArrC = this.f5413j.c(keyUri);
        if (bArrC != null) {
            this.f5413j.b(keyUri, bArrC);
            return null;
        }
        return new a(this.f5406c, new b.C0086b().i(keyUri).b(1).a(), this.f5409f[selectedTrackIndex], this.f5419p.t(), this.f5419p.q(), this.f5415l);
    }

    private long r(long playbackPositionUs) {
        long j11 = this.f5420q;
        if (j11 != -9223372036854775807L) {
            return j11 - playbackPositionUs;
        }
        return -9223372036854775807L;
    }

    private void v(com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist) {
        this.f5420q = mediaPlaylist.f5614o ? -9223372036854775807L : mediaPlaylist.e() - this.f5410g.b();
    }

    public f3.e[] a(@Nullable i previous, long loadPositionUs) {
        int i11;
        int iB = previous == null ? -1 : this.f5411h.b(previous.f75635d);
        int length = this.f5419p.length();
        f3.e[] eVarArr = new f3.e[length];
        boolean z11 = false;
        int i12 = 0;
        while (i12 < length) {
            int iA = this.f5419p.a(i12);
            Uri uri = this.f5408e[iA];
            if (this.f5410g.h(uri)) {
                com.google.android.exoplayer2.source.hls.playlist.d dVarL = this.f5410g.l(uri, z11);
                com.google.android.exoplayer2.util.a.e(dVarL);
                long jB = dVarL.f5607h - this.f5410g.b();
                i11 = i12;
                Pair<Long, Integer> pairE = e(previous, iA != iB ? true : z11, dVarL, jB, loadPositionUs);
                eVarArr[i11] = new c(dVarL.f76318a, jB, h(dVarL, ((Long) pairE.first).longValue(), ((Integer) pairE.second).intValue()));
            } else {
                eVarArr[i12] = f3.e.f75644a;
                i11 = i12;
            }
            i12 = i11 + 1;
            z11 = false;
        }
        return eVarArr;
    }

    public int b(i mediaChunk) {
        if (mediaChunk.f5441o == -1) {
            return 1;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVar = (com.google.android.exoplayer2.source.hls.playlist.d) com.google.android.exoplayer2.util.a.e(this.f5410g.l(this.f5408e[this.f5411h.b(mediaChunk.f75635d)], false));
        int i11 = (int) (mediaChunk.f75643j - dVar.f5610k);
        if (i11 < 0) {
            return 1;
        }
        List<d.b> list = i11 < dVar.f5617r.size() ? dVar.f5617r.get(i11).f5628r : dVar.f5618s;
        if (mediaChunk.f5441o >= list.size()) {
            return 2;
        }
        d.b bVar = list.get(mediaChunk.f5441o);
        if (bVar.f5623r) {
            return 0;
        }
        return s0.c(Uri.parse(q0.c(dVar.f76318a, bVar.f5629a)), mediaChunk.f75633b.f6412a) ? 1 : 2;
    }

    public void d(long playbackPositionUs, long loadPositionUs, List<i> queue, boolean allowEndOfStream, b out) {
        com.google.android.exoplayer2.source.hls.playlist.d dVar;
        long jB;
        Uri uri;
        int i11;
        i iVar = queue.isEmpty() ? null : (i) e0.f(queue);
        int iB = iVar == null ? -1 : this.f5411h.b(iVar.f75635d);
        long jMax = loadPositionUs - playbackPositionUs;
        long jR = r(playbackPositionUs);
        if (iVar != null && !this.f5418o) {
            long jD = iVar.d();
            jMax = Math.max(0L, jMax - jD);
            if (jR != -9223372036854775807L) {
                jR = Math.max(0L, jR - jD);
            }
        }
        this.f5419p.i(playbackPositionUs, jMax, jR, queue, a(iVar, loadPositionUs));
        int iK = this.f5419p.k();
        boolean z11 = iB != iK;
        Uri uri2 = this.f5408e[iK];
        if (!this.f5410g.h(uri2)) {
            out.f5425c = uri2;
            this.f5421r &= uri2.equals(this.f5417n);
            this.f5417n = uri2;
            return;
        }
        com.google.android.exoplayer2.source.hls.playlist.d dVarL = this.f5410g.l(uri2, true);
        com.google.android.exoplayer2.util.a.e(dVarL);
        this.f5418o = dVarL.f76320c;
        v(dVarL);
        long jB2 = dVarL.f5607h - this.f5410g.b();
        Pair<Long, Integer> pairE = e(iVar, z11, dVarL, jB2, loadPositionUs);
        long jLongValue = ((Long) pairE.first).longValue();
        int iIntValue = ((Integer) pairE.second).intValue();
        if (jLongValue >= dVarL.f5610k || iVar == null || !z11) {
            dVar = dVarL;
            jB = jB2;
            uri = uri2;
            i11 = iK;
        } else {
            Uri uri3 = this.f5408e[iB];
            com.google.android.exoplayer2.source.hls.playlist.d dVarL2 = this.f5410g.l(uri3, true);
            com.google.android.exoplayer2.util.a.e(dVarL2);
            jB = dVarL2.f5607h - this.f5410g.b();
            Pair<Long, Integer> pairE2 = e(iVar, false, dVarL2, jB, loadPositionUs);
            jLongValue = ((Long) pairE2.first).longValue();
            iIntValue = ((Integer) pairE2.second).intValue();
            i11 = iB;
            uri = uri3;
            dVar = dVarL2;
        }
        if (jLongValue < dVar.f5610k) {
            this.f5416m = new BehindLiveWindowException();
            return;
        }
        C0079e c0079eF = f(dVar, jLongValue, iIntValue);
        if (c0079eF == null) {
            if (!dVar.f5614o) {
                out.f5425c = uri;
                this.f5421r &= uri.equals(this.f5417n);
                this.f5417n = uri;
                return;
            } else {
                if (allowEndOfStream || dVar.f5617r.isEmpty()) {
                    out.f5424b = true;
                    return;
                }
                c0079eF = new C0079e((d.e) e0.f(dVar.f5617r), (dVar.f5610k + ((long) dVar.f5617r.size())) - 1, -1);
            }
        }
        this.f5421r = false;
        this.f5417n = null;
        Uri uriC = c(dVar, c0079eF.f5430a.f5630b);
        f3.b bVarK = k(uriC, i11);
        out.f5423a = bVarK;
        if (bVarK != null) {
            return;
        }
        Uri uriC2 = c(dVar, c0079eF.f5430a);
        f3.b bVarK2 = k(uriC2, i11);
        out.f5423a = bVarK2;
        if (bVarK2 != null) {
            return;
        }
        boolean zW = i.w(iVar, uri, dVar, c0079eF, jB);
        if (zW && c0079eF.f5433d) {
            return;
        }
        out.f5423a = i.i(this.f5404a, this.f5405b, this.f5409f[i11], jB, dVar, c0079eF, uri, this.f5412i, this.f5419p.t(), this.f5419p.q(), this.f5414k, this.f5407d, iVar, this.f5413j.a(uriC2), this.f5413j.a(uriC), zW);
    }

    public int g(long playbackPositionUs, List<? extends f3.d> queue) {
        return (this.f5416m != null || this.f5419p.length() < 2) ? queue.size() : this.f5419p.j(playbackPositionUs, queue);
    }

    public TrackGroup i() {
        return this.f5411h;
    }

    public com.google.android.exoplayer2.trackselection.b j() {
        return this.f5419p;
    }

    public boolean l(f3.b chunk, long exclusionDurationMs) {
        com.google.android.exoplayer2.trackselection.b bVar = this.f5419p;
        return bVar.n(bVar.g(this.f5411h.b(chunk.f75635d)), exclusionDurationMs);
    }

    public void m() throws IOException {
        IOException iOException = this.f5416m;
        if (iOException != null) {
            throw iOException;
        }
        Uri uri = this.f5417n;
        if (uri == null || !this.f5421r) {
            return;
        }
        this.f5410g.e(uri);
    }

    public boolean n(Uri playlistUrl) {
        return s0.s(this.f5408e, playlistUrl);
    }

    public void o(f3.b chunk) {
        if (chunk instanceof a) {
            a aVar = (a) chunk;
            this.f5415l = aVar.h();
            this.f5413j.b(aVar.f75633b.f6412a, (byte[]) com.google.android.exoplayer2.util.a.e(aVar.j()));
        }
    }

    public boolean p(Uri playlistUrl, long exclusionDurationMs) {
        int iG;
        int i11 = 0;
        while (true) {
            Uri[] uriArr = this.f5408e;
            if (i11 >= uriArr.length) {
                i11 = -1;
                break;
            }
            if (uriArr[i11].equals(playlistUrl)) {
                break;
            }
            i11++;
        }
        if (i11 == -1 || (iG = this.f5419p.g(i11)) == -1) {
            return true;
        }
        this.f5421r |= playlistUrl.equals(this.f5417n);
        return exclusionDurationMs == -9223372036854775807L || (this.f5419p.n(iG, exclusionDurationMs) && this.f5410g.j(playlistUrl, exclusionDurationMs));
    }

    public void q() {
        this.f5416m = null;
    }

    public void s(boolean isTimestampMaster) {
        this.f5414k = isTimestampMaster;
    }

    public void t(com.google.android.exoplayer2.trackselection.b trackSelection) {
        this.f5419p = trackSelection;
    }

    public boolean u(long playbackPositionUs, f3.b loadingChunk, List<? extends f3.d> queue) {
        if (this.f5416m != null) {
            return false;
        }
        return this.f5419p.u(playbackPositionUs, loadingChunk, queue);
    }
}
