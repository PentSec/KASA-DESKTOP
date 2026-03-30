package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.e;
import com.google.android.exoplayer2.source.hls.playlist.d;
import com.google.android.exoplayer2.upstream.b;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.q0;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import java.io.EOFException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;

/* JADX INFO: compiled from: HlsMediaChunk.java */
/* JADX INFO: loaded from: classes.dex */
final class i extends f3.d {
    private static final AtomicInteger L = new AtomicInteger();
    private final boolean A;
    private final boolean B;
    private j C;
    private p D;
    private int E;
    private boolean F;
    private volatile boolean G;
    private boolean H;
    private ImmutableList<Integer> I;
    private boolean J;
    private boolean K;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final int f5437k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final int f5438l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final Uri f5439m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final boolean f5440n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final int f5441o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.upstream.a f5442p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    @Nullable
    private final com.google.android.exoplayer2.upstream.b f5443q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    @Nullable
    private final j f5444r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final boolean f5445s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private final boolean f5446t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private final o0 f5447u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final g f5448v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    @Nullable
    private final List<Format> f5449w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private final DrmInitData f5450x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final z2.b f5451y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final d0 f5452z;

    private i(g extractorFactory, com.google.android.exoplayer2.upstream.a mediaDataSource, com.google.android.exoplayer2.upstream.b dataSpec, Format format, boolean mediaSegmentEncrypted, @Nullable com.google.android.exoplayer2.upstream.a initDataSource, @Nullable com.google.android.exoplayer2.upstream.b initDataSpec, boolean initSegmentEncrypted, Uri playlistUrl, @Nullable List<Format> muxedCaptionFormats, int trackSelectionReason, @Nullable Object trackSelectionData, long startTimeUs, long endTimeUs, long chunkMediaSequence, int partIndex, boolean isPublished, int discontinuitySequenceNumber, boolean hasGapTag, boolean isMasterTimestampSource, o0 timestampAdjuster, @Nullable DrmInitData drmInitData, @Nullable j previousExtractor, z2.b id3Decoder, d0 scratchId3Data, boolean shouldSpliceIn) {
        super(mediaDataSource, dataSpec, format, trackSelectionReason, trackSelectionData, startTimeUs, endTimeUs, chunkMediaSequence);
        this.A = mediaSegmentEncrypted;
        this.f5441o = partIndex;
        this.K = isPublished;
        this.f5438l = discontinuitySequenceNumber;
        this.f5443q = initDataSpec;
        this.f5442p = initDataSource;
        this.F = initDataSpec != null;
        this.B = initSegmentEncrypted;
        this.f5439m = playlistUrl;
        this.f5445s = isMasterTimestampSource;
        this.f5447u = timestampAdjuster;
        this.f5446t = hasGapTag;
        this.f5448v = extractorFactory;
        this.f5449w = muxedCaptionFormats;
        this.f5450x = drmInitData;
        this.f5444r = previousExtractor;
        this.f5451y = id3Decoder;
        this.f5452z = scratchId3Data;
        this.f5440n = shouldSpliceIn;
        this.I = ImmutableList.of();
        this.f5437k = L.getAndIncrement();
    }

    private static com.google.android.exoplayer2.upstream.a h(com.google.android.exoplayer2.upstream.a dataSource, @Nullable byte[] fullSegmentEncryptionKey, @Nullable byte[] encryptionIv) {
        if (fullSegmentEncryptionKey == null) {
            return dataSource;
        }
        com.google.android.exoplayer2.util.a.e(encryptionIv);
        return new a(dataSource, fullSegmentEncryptionKey, encryptionIv);
    }

    public static i i(g extractorFactory, com.google.android.exoplayer2.upstream.a dataSource, Format format, long startOfPlaylistInPeriodUs, com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist, e.C0079e segmentBaseHolder, Uri playlistUrl, @Nullable List<Format> muxedCaptionFormats, int trackSelectionReason, @Nullable Object trackSelectionData, boolean isMasterTimestampSource, q timestampAdjusterProvider, @Nullable i previousChunk, @Nullable byte[] mediaSegmentKey, @Nullable byte[] initSegmentKey, boolean shouldSpliceIn) {
        boolean z11;
        com.google.android.exoplayer2.upstream.a aVarH;
        com.google.android.exoplayer2.upstream.b bVar;
        boolean z12;
        z2.b bVar2;
        d0 d0Var;
        j jVar;
        d.e eVar = segmentBaseHolder.f5430a;
        com.google.android.exoplayer2.upstream.b bVarA = new b.C0086b().i(q0.d(mediaPlaylist.f76318a, eVar.f5629a)).h(eVar.f5637k).g(eVar.f5638o).b(segmentBaseHolder.f5433d ? 8 : 0).a();
        boolean z13 = mediaSegmentKey != null;
        com.google.android.exoplayer2.upstream.a aVarH2 = h(dataSource, mediaSegmentKey, z13 ? k((String) com.google.android.exoplayer2.util.a.e(eVar.f5636i)) : null);
        d.C0081d c0081d = eVar.f5630b;
        if (c0081d != null) {
            boolean z14 = initSegmentKey != null;
            byte[] bArrK = z14 ? k((String) com.google.android.exoplayer2.util.a.e(c0081d.f5636i)) : null;
            z11 = z13;
            bVar = new com.google.android.exoplayer2.upstream.b(q0.d(mediaPlaylist.f76318a, c0081d.f5629a), c0081d.f5637k, c0081d.f5638o);
            aVarH = h(dataSource, initSegmentKey, bArrK);
            z12 = z14;
        } else {
            z11 = z13;
            aVarH = null;
            bVar = null;
            z12 = false;
        }
        long j11 = startOfPlaylistInPeriodUs + eVar.f5633e;
        long j12 = j11 + eVar.f5631c;
        int i11 = mediaPlaylist.f5609j + eVar.f5632d;
        if (previousChunk != null) {
            com.google.android.exoplayer2.upstream.b bVar3 = previousChunk.f5443q;
            boolean z15 = bVar == bVar3 || (bVar != null && bVar3 != null && bVar.f6412a.equals(bVar3.f6412a) && bVar.f6418g == previousChunk.f5443q.f6418g);
            boolean z16 = playlistUrl.equals(previousChunk.f5439m) && previousChunk.H;
            bVar2 = previousChunk.f5451y;
            d0Var = previousChunk.f5452z;
            jVar = (z15 && z16 && !previousChunk.J && previousChunk.f5438l == i11) ? previousChunk.C : null;
        } else {
            bVar2 = new z2.b();
            d0Var = new d0(10);
            jVar = null;
        }
        return new i(extractorFactory, aVarH2, bVarA, format, z11, aVarH, bVar, z12, playlistUrl, muxedCaptionFormats, trackSelectionReason, trackSelectionData, j11, j12, segmentBaseHolder.f5431b, segmentBaseHolder.f5432c, !segmentBaseHolder.f5433d, i11, eVar.f5639p, isMasterTimestampSource, timestampAdjusterProvider.a(i11), eVar.f5634f, jVar, bVar2, d0Var, shouldSpliceIn);
    }

    private void j(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec, boolean dataIsEncrypted) throws IOException {
        com.google.android.exoplayer2.upstream.b bVarE;
        long position;
        long j11;
        if (dataIsEncrypted) {
            z = this.E != 0;
            bVarE = dataSpec;
        } else {
            bVarE = dataSpec.e(this.E);
        }
        try {
            k2.e eVarU = u(dataSource, bVarE);
            if (z) {
                eVarU.l(this.E);
            }
            while (!this.G && this.C.a(eVarU)) {
                try {
                    try {
                    } catch (EOFException e11) {
                        if ((this.f75635d.f4030e & 16384) == 0) {
                            throw e11;
                        }
                        this.C.c();
                        position = eVarU.getPosition();
                        j11 = dataSpec.f6418g;
                    }
                } catch (Throwable th2) {
                    this.E = (int) (eVarU.getPosition() - dataSpec.f6418g);
                    throw th2;
                }
            }
            position = eVarU.getPosition();
            j11 = dataSpec.f6418g;
            this.E = (int) (position - j11);
        } finally {
            s0.m(dataSource);
        }
    }

    private static byte[] k(String ivString) {
        if (com.google.common.base.a.e(ivString).startsWith("0x")) {
            ivString = ivString.substring(2);
        }
        byte[] byteArray = new BigInteger(ivString, 16).toByteArray();
        byte[] bArr = new byte[16];
        int length = byteArray.length > 16 ? byteArray.length - 16 : 0;
        System.arraycopy(byteArray, length, bArr, (16 - byteArray.length) + length, byteArray.length - length);
        return bArr;
    }

    private static boolean o(e.C0079e segmentBaseHolder, com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist) {
        d.e eVar = segmentBaseHolder.f5430a;
        return eVar instanceof d.b ? ((d.b) eVar).f5622q || (segmentBaseHolder.f5432c == 0 && mediaPlaylist.f76320c) : mediaPlaylist.f76320c;
    }

    private void r() throws IOException {
        try {
            this.f5447u.h(this.f5445s, this.f75638g);
            j(this.f75640i, this.f75633b, this.A);
        } catch (InterruptedException unused) {
            throw new InterruptedIOException();
        }
    }

    private void s() throws IOException {
        if (this.F) {
            com.google.android.exoplayer2.util.a.e(this.f5442p);
            com.google.android.exoplayer2.util.a.e(this.f5443q);
            j(this.f5442p, this.f5443q, this.B);
            this.E = 0;
            this.F = false;
        }
    }

    private long t(k2.i input) throws IOException {
        input.i();
        try {
            this.f5452z.L(10);
            input.g(this.f5452z.d(), 0, 10);
        } catch (EOFException unused) {
        }
        if (this.f5452z.G() != 4801587) {
            return -9223372036854775807L;
        }
        this.f5452z.Q(3);
        int iC = this.f5452z.C();
        int i11 = iC + 10;
        if (i11 > this.f5452z.b()) {
            byte[] bArrD = this.f5452z.d();
            this.f5452z.L(i11);
            System.arraycopy(bArrD, 0, this.f5452z.d(), 0, 10);
        }
        input.g(this.f5452z.d(), 10, iC);
        Metadata metadataE = this.f5451y.e(this.f5452z.d(), iC);
        if (metadataE == null) {
            return -9223372036854775807L;
        }
        int iD = metadataE.d();
        for (int i12 = 0; i12 < iD; i12++) {
            Metadata.Entry entryC = metadataE.c(i12);
            if (entryC instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) entryC;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.f4952b)) {
                    System.arraycopy(privFrame.f4953c, 0, this.f5452z.d(), 0, 8);
                    this.f5452z.P(0);
                    this.f5452z.O(8);
                    return this.f5452z.w() & 8589934591L;
                }
            }
        }
        return -9223372036854775807L;
    }

    private k2.e u(com.google.android.exoplayer2.upstream.a dataSource, com.google.android.exoplayer2.upstream.b dataSpec) throws IOException {
        k2.e eVar = new k2.e(dataSource, dataSpec.f6418g, dataSource.a(dataSpec));
        if (this.C == null) {
            long jT = t(eVar);
            eVar.i();
            j jVar = this.f5444r;
            j jVarF = jVar != null ? jVar.f() : this.f5448v.a(dataSpec.f6412a, this.f75635d, this.f5449w, this.f5447u, dataSource.b(), eVar);
            this.C = jVarF;
            if (jVarF.e()) {
                this.D.m0(jT != -9223372036854775807L ? this.f5447u.b(jT) : this.f75638g);
            } else {
                this.D.m0(0L);
            }
            this.D.Y();
            this.C.b(this.D);
        }
        this.D.j0(this.f5450x);
        return eVar;
    }

    public static boolean w(@Nullable i previousChunk, Uri playlistUrl, com.google.android.exoplayer2.source.hls.playlist.d mediaPlaylist, e.C0079e segmentBaseHolder, long startOfPlaylistInPeriodUs) {
        if (previousChunk == null) {
            return false;
        }
        if (playlistUrl.equals(previousChunk.f5439m) && previousChunk.H) {
            return false;
        }
        return !o(segmentBaseHolder, mediaPlaylist) || startOfPlaylistInPeriodUs + segmentBaseHolder.f5430a.f5633e < previousChunk.f75639h;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void a() throws IOException {
        j jVar;
        com.google.android.exoplayer2.util.a.e(this.D);
        if (this.C == null && (jVar = this.f5444r) != null && jVar.d()) {
            this.C = this.f5444r;
            this.F = false;
        }
        s();
        if (this.G) {
            return;
        }
        if (!this.f5446t) {
            r();
        }
        this.H = !this.G;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void c() {
        this.G = true;
    }

    public int l(int sampleQueueIndex) {
        com.google.android.exoplayer2.util.a.g(!this.f5440n);
        if (sampleQueueIndex >= this.I.size()) {
            return 0;
        }
        return this.I.get(sampleQueueIndex).intValue();
    }

    public void m(p output, ImmutableList<Integer> sampleQueueWriteIndices) {
        this.D = output;
        this.I = sampleQueueWriteIndices;
    }

    public void n() {
        this.J = true;
    }

    public boolean p() {
        return this.H;
    }

    public boolean q() {
        return this.K;
    }

    public void v() {
        this.K = true;
    }
}
