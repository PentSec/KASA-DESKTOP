package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import androidx.annotation.Nullable;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.q;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.e;
import com.google.android.exoplayer2.source.l;
import com.google.android.exoplayer2.source.v;
import com.google.android.exoplayer2.source.w;
import com.google.android.exoplayer2.u0;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.i;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.e0;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import k2.y;

/* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
/* JADX INFO: loaded from: classes.dex */
final class p implements Loader.b<f3.b>, Loader.f, w, k2.j, v.d {

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final Set<Integer> f5478m4 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

    @Nullable
    private f3.b A;
    private d[] B;
    private Set<Integer> I;
    private SparseIntArray L;
    private y M;
    private boolean[] M1;
    private int P;
    private int Q;
    private boolean[] V1;
    private long V2;
    private boolean W;
    private boolean X;
    private int Y;
    private Format Z;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f5479a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f5480b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f5481b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f5482b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final e f5483c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s3.b f5484d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Format f5485e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.google.android.exoplayer2.drm.r f5486f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q.a f5487g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f5488i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TrackGroupArray f5489i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private long f5490i2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l.a f5492o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f5493p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private Format f5494p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Set<TrackGroup> f5495p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f5496p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @Nullable
    private DrmInitData f5497p3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<i> f5499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<i> f5500s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f5501v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int[] f5502v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f5503v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @Nullable
    private i f5504v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f5505w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Handler f5506x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f5507x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f5508x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ArrayList<l> f5509y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f5510y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f5511y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Map<String, DrmInitData> f5512z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Loader f5491k = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final e.b f5498q = new e.b();
    private int[] H = new int[0];

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    public interface b extends w.a<p> {
        void b();

        void g(Uri playlistUrl);
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    private static class c implements y {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Format f5513g = new Format.b().e0("application/id3").E();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Format f5514h = new Format.b().e0("application/x-emsg").E();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x2.a f5515a = new x2.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f5516b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Format f5517c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Format f5518d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f5519e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f5520f;

        public c(y delegate, int metadataType) {
            this.f5516b = delegate;
            if (metadataType == 1) {
                this.f5517c = f5513g;
            } else {
                if (metadataType != 3) {
                    StringBuilder sb2 = new StringBuilder(33);
                    sb2.append("Unknown metadataType: ");
                    sb2.append(metadataType);
                    throw new IllegalArgumentException(sb2.toString());
                }
                this.f5517c = f5514h;
            }
            this.f5519e = new byte[0];
            this.f5520f = 0;
        }

        private boolean g(EventMessage emsg) {
            Format formatE = emsg.E();
            return formatE != null && s0.c(this.f5517c.f4038q, formatE.f4038q);
        }

        private void h(int requiredLength) {
            byte[] bArr = this.f5519e;
            if (bArr.length < requiredLength) {
                this.f5519e = Arrays.copyOf(bArr, requiredLength + (requiredLength / 2));
            }
        }

        private d0 i(int size, int offset) {
            int i11 = this.f5520f - offset;
            d0 d0Var = new d0(Arrays.copyOfRange(this.f5519e, i11 - size, i11));
            byte[] bArr = this.f5519e;
            System.arraycopy(bArr, i11, bArr, 0, offset);
            this.f5520f = offset;
            return d0Var;
        }

        @Override // k2.y
        public void a(long timeUs, int flags, int size, int offset, @Nullable y.a cryptoData) {
            com.google.android.exoplayer2.util.a.e(this.f5518d);
            d0 d0VarI = i(size, offset);
            if (!s0.c(this.f5518d.f4038q, this.f5517c.f4038q)) {
                if (!"application/x-emsg".equals(this.f5518d.f4038q)) {
                    String strValueOf = String.valueOf(this.f5518d.f4038q);
                    s.h("EmsgUnwrappingTrackOutput", strValueOf.length() != 0 ? "Ignoring sample for unsupported format: ".concat(strValueOf) : new String("Ignoring sample for unsupported format: "));
                    return;
                } else {
                    EventMessage eventMessageC = this.f5515a.c(d0VarI);
                    if (!g(eventMessageC)) {
                        s.h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f5517c.f4038q, eventMessageC.E()));
                        return;
                    }
                    d0VarI = new d0((byte[]) com.google.android.exoplayer2.util.a.e(eventMessageC.z()));
                }
            }
            int iA = d0VarI.a();
            this.f5516b.b(d0VarI, iA);
            this.f5516b.a(timeUs, flags, iA, offset, cryptoData);
        }

        @Override // k2.y
        public int c(s3.f input, int length, boolean allowEndOfInput, int sampleDataPart) throws IOException {
            h(this.f5520f + length);
            int i11 = input.read(this.f5519e, this.f5520f, length);
            if (i11 != -1) {
                this.f5520f += i11;
                return i11;
            }
            if (allowEndOfInput) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // k2.y
        public void d(Format format) {
            this.f5518d = format;
            this.f5516b.d(this.f5517c);
        }

        @Override // k2.y
        public void f(d0 data, int length, int sampleDataPart) {
            h(this.f5520f + length);
            data.j(this.f5519e, this.f5520f, length);
            this.f5520f += length;
        }
    }

    /* JADX INFO: compiled from: HlsSampleStreamWrapper.java */
    private static final class d extends v {
        private final Map<String, DrmInitData> I;

        @Nullable
        private DrmInitData J;

        @Nullable
        private Metadata b0(@Nullable Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int iD = metadata.d();
            int i11 = 0;
            int i12 = 0;
            while (true) {
                if (i12 >= iD) {
                    i12 = -1;
                    break;
                }
                Metadata.Entry entryC = metadata.c(i12);
                if ((entryC instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) entryC).f4952b)) {
                    break;
                }
                i12++;
            }
            if (i12 == -1) {
                return metadata;
            }
            if (iD == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[iD - 1];
            while (i11 < iD) {
                if (i11 != i12) {
                    entryArr[i11 < i12 ? i11 : i11 - 1] = metadata.c(i11);
                }
                i11++;
            }
            return new Metadata(entryArr);
        }

        @Override // com.google.android.exoplayer2.source.v, k2.y
        public void a(long timeUs, int flags, int size, int offset, @Nullable y.a cryptoData) {
            super.a(timeUs, flags, size, offset, cryptoData);
        }

        public void c0(@Nullable DrmInitData drmInitData) {
            this.J = drmInitData;
            D();
        }

        public void d0(i chunk) {
            Z(chunk.f5437k);
        }

        @Override // com.google.android.exoplayer2.source.v
        public Format t(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.J;
            if (drmInitData2 == null) {
                drmInitData2 = format.f4041v;
            }
            if (drmInitData2 != null && (drmInitData = this.I.get(drmInitData2.f4506c)) != null) {
                drmInitData2 = drmInitData;
            }
            Metadata metadataB0 = b0(format.f4035o);
            if (drmInitData2 != format.f4041v || metadataB0 != format.f4035o) {
                format = format.a().L(drmInitData2).X(metadataB0).E();
            }
            return super.t(format);
        }

        private d(s3.b allocator, Looper playbackLooper, com.google.android.exoplayer2.drm.r drmSessionManager, q.a eventDispatcher, Map<String, DrmInitData> overridingDrmInitData) {
            super(allocator, playbackLooper, drmSessionManager, eventDispatcher);
            this.I = overridingDrmInitData;
        }
    }

    public p(int trackType, b callback, e chunkSource, Map<String, DrmInitData> overridingDrmInitData, s3.b allocator, long positionUs, @Nullable Format muxedAudioFormat, com.google.android.exoplayer2.drm.r drmSessionManager, q.a drmEventDispatcher, com.google.android.exoplayer2.upstream.i loadErrorHandlingPolicy, l.a mediaSourceEventDispatcher, int metadataType) {
        this.f5479a = trackType;
        this.f5480b = callback;
        this.f5483c = chunkSource;
        this.f5512z = overridingDrmInitData;
        this.f5484d = allocator;
        this.f5485e = muxedAudioFormat;
        this.f5486f = drmSessionManager;
        this.f5487g = drmEventDispatcher;
        this.f5488i = loadErrorHandlingPolicy;
        this.f5492o = mediaSourceEventDispatcher;
        this.f5493p = metadataType;
        Set<Integer> set = f5478m4;
        this.I = new HashSet(set.size());
        this.L = new SparseIntArray(set.size());
        this.B = new d[0];
        this.V1 = new boolean[0];
        this.M1 = new boolean[0];
        ArrayList<i> arrayList = new ArrayList<>();
        this.f5499r = arrayList;
        this.f5500s = Collections.unmodifiableList(arrayList);
        this.f5509y = new ArrayList<>();
        this.f5501v = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.m
            @Override // java.lang.Runnable
            public final void run() {
                this.f5475a.S();
            }
        };
        this.f5505w = new Runnable() { // from class: com.google.android.exoplayer2.source.hls.n
            @Override // java.lang.Runnable
            public final void run() {
                this.f5476a.b0();
            }
        };
        this.f5506x = s0.w();
        this.f5482b2 = positionUs;
        this.f5490i2 = positionUs;
    }

    private boolean A(int mediaChunkIndex) {
        for (int i11 = mediaChunkIndex; i11 < this.f5499r.size(); i11++) {
            if (this.f5499r.get(i11).f5440n) {
                return false;
            }
        }
        i iVar = this.f5499r.get(mediaChunkIndex);
        for (int i12 = 0; i12 < this.B.length; i12++) {
            if (this.B[i12].x() > iVar.l(i12)) {
                return false;
            }
        }
        return true;
    }

    private static k2.g C(int id2, int type) {
        StringBuilder sb2 = new StringBuilder(54);
        sb2.append("Unmapped track with id ");
        sb2.append(id2);
        sb2.append(" of type ");
        sb2.append(type);
        s.h("HlsSampleStreamWrapper", sb2.toString());
        return new k2.g();
    }

    private v D(int id2, int type) {
        int length = this.B.length;
        boolean z11 = true;
        if (type != 1 && type != 2) {
            z11 = false;
        }
        d dVar = new d(this.f5484d, this.f5506x.getLooper(), this.f5486f, this.f5487g, this.f5512z);
        dVar.V(this.f5482b2);
        if (z11) {
            dVar.c0(this.f5497p3);
        }
        dVar.U(this.V2);
        i iVar = this.f5504v3;
        if (iVar != null) {
            dVar.d0(iVar);
        }
        dVar.X(this);
        int i11 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.H, i11);
        this.H = iArrCopyOf;
        iArrCopyOf[length] = id2;
        this.B = (d[]) s0.w0(this.B, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.V1, i11);
        this.V1 = zArrCopyOf;
        zArrCopyOf[length] = z11;
        this.f5510y1 |= z11;
        this.I.add(Integer.valueOf(type));
        this.L.append(type, length);
        if (M(type) > M(this.P)) {
            this.Q = length;
            this.P = type;
        }
        this.M1 = Arrays.copyOf(this.M1, i11);
        return dVar;
    }

    private TrackGroupArray E(TrackGroup[] trackGroups) {
        for (int i11 = 0; i11 < trackGroups.length; i11++) {
            TrackGroup trackGroup = trackGroups[i11];
            Format[] formatArr = new Format[trackGroup.f5265a];
            for (int i12 = 0; i12 < trackGroup.f5265a; i12++) {
                Format formatA = trackGroup.a(i12);
                formatArr[i12] = formatA.b(this.f5486f.c(formatA));
            }
            trackGroups[i11] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroups);
    }

    private static Format F(@Nullable Format playlistFormat, Format sampleFormat, boolean propagateBitrates) {
        String strD;
        String strG;
        if (playlistFormat == null) {
            return sampleFormat;
        }
        int iK = com.google.android.exoplayer2.util.w.k(sampleFormat.f4038q);
        if (s0.G(playlistFormat.f4034k, iK) == 1) {
            strD = s0.H(playlistFormat.f4034k, iK);
            strG = com.google.android.exoplayer2.util.w.g(strD);
        } else {
            strD = com.google.android.exoplayer2.util.w.d(playlistFormat.f4034k, sampleFormat.f4038q);
            strG = sampleFormat.f4038q;
        }
        Format.b bVarI = sampleFormat.a().S(playlistFormat.f4026a).U(playlistFormat.f4027b).V(playlistFormat.f4028c).g0(playlistFormat.f4029d).c0(playlistFormat.f4030e).G(propagateBitrates ? playlistFormat.f4031f : -1).Z(propagateBitrates ? playlistFormat.f4032g : -1).I(strD);
        if (iK == 2) {
            bVarI.j0(playlistFormat.f4043x).Q(playlistFormat.f4044y).P(playlistFormat.f4045z);
        }
        if (strG != null) {
            bVarI.e0(strG);
        }
        int i11 = playlistFormat.M;
        if (i11 != -1 && iK == 1) {
            bVarI.H(i11);
        }
        Metadata metadataB = playlistFormat.f4035o;
        if (metadataB != null) {
            Metadata metadata = sampleFormat.f4035o;
            if (metadata != null) {
                metadataB = metadata.b(metadataB);
            }
            bVarI.X(metadataB);
        }
        return bVarI.E();
    }

    private void G(int preferredQueueSize) {
        com.google.android.exoplayer2.util.a.g(!this.f5491k.i());
        while (true) {
            if (preferredQueueSize >= this.f5499r.size()) {
                preferredQueueSize = -1;
                break;
            } else if (A(preferredQueueSize)) {
                break;
            } else {
                preferredQueueSize++;
            }
        }
        if (preferredQueueSize == -1) {
            return;
        }
        long j11 = K().f75639h;
        i iVarH = H(preferredQueueSize);
        if (this.f5499r.isEmpty()) {
            this.f5490i2 = this.f5482b2;
        } else {
            ((i) e0.f(this.f5499r)).n();
        }
        this.f5508x2 = false;
        this.f5492o.D(this.P, iVarH.f75638g, j11);
    }

    private i H(int chunkIndex) {
        i iVar = this.f5499r.get(chunkIndex);
        ArrayList<i> arrayList = this.f5499r;
        s0.D0(arrayList, chunkIndex, arrayList.size());
        for (int i11 = 0; i11 < this.B.length; i11++) {
            this.B[i11].r(iVar.l(i11));
        }
        return iVar;
    }

    private boolean I(i chunk) {
        int i11 = chunk.f5437k;
        int length = this.B.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (this.M1[i12] && this.B[i12].L() == i11) {
                return false;
            }
        }
        return true;
    }

    private static boolean J(Format manifestFormat, Format sampleFormat) {
        String str = manifestFormat.f4038q;
        String str2 = sampleFormat.f4038q;
        int iK = com.google.android.exoplayer2.util.w.k(str);
        if (iK != 3) {
            return iK == com.google.android.exoplayer2.util.w.k(str2);
        }
        if (s0.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || manifestFormat.Y == sampleFormat.Y;
        }
        return false;
    }

    private i K() {
        return this.f5499r.get(r0.size() - 1);
    }

    @Nullable
    private y L(int id2, int type) {
        com.google.android.exoplayer2.util.a.a(f5478m4.contains(Integer.valueOf(type)));
        int i11 = this.L.get(type, -1);
        if (i11 == -1) {
            return null;
        }
        if (this.I.add(Integer.valueOf(type))) {
            this.H[i11] = id2;
        }
        return this.H[i11] == id2 ? this.B[i11] : C(id2, type);
    }

    private static int M(int trackType) {
        if (trackType == 1) {
            return 2;
        }
        if (trackType != 2) {
            return trackType != 3 ? 0 : 1;
        }
        return 3;
    }

    private void N(i chunk) {
        this.f5504v3 = chunk;
        this.Z = chunk.f75635d;
        this.f5490i2 = -9223372036854775807L;
        this.f5499r.add(chunk);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (d dVar : this.B) {
            aVarBuilder.a(Integer.valueOf(dVar.B()));
        }
        chunk.m(this, aVarBuilder.k());
        for (d dVar2 : this.B) {
            dVar2.d0(chunk);
            if (chunk.f5440n) {
                dVar2.a0();
            }
        }
    }

    private static boolean O(f3.b chunk) {
        return chunk instanceof i;
    }

    private boolean P() {
        return this.f5490i2 != -9223372036854775807L;
    }

    private void R() {
        int i11 = this.f5489i1.f5269a;
        int[] iArr = new int[i11];
        this.f5502v1 = iArr;
        Arrays.fill(iArr, -1);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            while (true) {
                d[] dVarArr = this.B;
                if (i13 >= dVarArr.length) {
                    break;
                }
                if (J((Format) com.google.android.exoplayer2.util.a.i(dVarArr[i13].A()), this.f5489i1.a(i12).a(0))) {
                    this.f5502v1[i12] = i13;
                    break;
                }
                i13++;
            }
        }
        Iterator<l> it = this.f5509y.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (!this.f5481b1 && this.f5502v1 == null && this.W) {
            for (d dVar : this.B) {
                if (dVar.A() == null) {
                    return;
                }
            }
            if (this.f5489i1 != null) {
                R();
                return;
            }
            z();
            k0();
            this.f5480b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        this.W = true;
        S();
    }

    private void f0() {
        for (d dVar : this.B) {
            dVar.R(this.f5496p2);
        }
        this.f5496p2 = false;
    }

    private boolean g0(long positionUs) {
        int length = this.B.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!this.B[i11].T(positionUs, false) && (this.V1[i11] || !this.f5510y1)) {
                return false;
            }
        }
        return true;
    }

    private void k0() {
        this.X = true;
    }

    private void p0(d3.s[] streams) {
        this.f5509y.clear();
        for (d3.s sVar : streams) {
            if (sVar != null) {
                this.f5509y.add((l) sVar);
            }
        }
    }

    private void x() {
        com.google.android.exoplayer2.util.a.g(this.X);
        com.google.android.exoplayer2.util.a.e(this.f5489i1);
        com.google.android.exoplayer2.util.a.e(this.f5495p1);
    }

    private void z() {
        int length = this.B.length;
        int i11 = 7;
        int i12 = -1;
        int i13 = 0;
        while (true) {
            if (i13 >= length) {
                break;
            }
            String str = ((Format) com.google.android.exoplayer2.util.a.i(this.B[i13].A())).f4038q;
            int i14 = com.google.android.exoplayer2.util.w.q(str) ? 2 : com.google.android.exoplayer2.util.w.o(str) ? 1 : com.google.android.exoplayer2.util.w.p(str) ? 3 : 7;
            if (M(i14) > M(i11)) {
                i12 = i13;
                i11 = i14;
            } else if (i14 == i11 && i12 != -1) {
                i12 = -1;
            }
            i13++;
        }
        TrackGroup trackGroupI = this.f5483c.i();
        int i15 = trackGroupI.f5265a;
        this.f5507x1 = -1;
        this.f5502v1 = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            this.f5502v1[i16] = i16;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i17 = 0; i17 < length; i17++) {
            Format format = (Format) com.google.android.exoplayer2.util.a.i(this.B[i17].A());
            if (i17 == i12) {
                Format[] formatArr = new Format[i15];
                if (i15 == 1) {
                    formatArr[0] = format.f(trackGroupI.a(0));
                } else {
                    for (int i18 = 0; i18 < i15; i18++) {
                        formatArr[i18] = F(trackGroupI.a(i18), format, true);
                    }
                }
                trackGroupArr[i17] = new TrackGroup(formatArr);
                this.f5507x1 = i17;
            } else {
                trackGroupArr[i17] = new TrackGroup(F((i11 == 2 && com.google.android.exoplayer2.util.w.o(format.f4038q)) ? this.f5485e : null, format, false));
            }
        }
        this.f5489i1 = E(trackGroupArr);
        com.google.android.exoplayer2.util.a.g(this.f5495p1 == null);
        this.f5495p1 = Collections.emptySet();
    }

    public void B() {
        if (this.X) {
            return;
        }
        c(this.f5482b2);
    }

    public boolean Q(int sampleQueueIndex) {
        return !P() && this.B[sampleQueueIndex].F(this.f5508x2);
    }

    public void T() throws IOException {
        this.f5491k.j();
        this.f5483c.m();
    }

    public void U(int sampleQueueIndex) throws IOException {
        T();
        this.B[sampleQueueIndex].I();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void o(f3.b loadable, long elapsedRealtimeMs, long loadDurationMs, boolean released) {
        this.A = null;
        d3.h hVar = new d3.h(loadable.f75632a, loadable.f75633b, loadable.f(), loadable.e(), elapsedRealtimeMs, loadDurationMs, loadable.b());
        this.f5488i.c(loadable.f75632a);
        this.f5492o.r(hVar, loadable.f75634c, this.f5479a, loadable.f75635d, loadable.f75636e, loadable.f75637f, loadable.f75638g, loadable.f75639h);
        if (released) {
            return;
        }
        if (P() || this.Y == 0) {
            f0();
        }
        if (this.Y > 0) {
            this.f5480b.m(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void p(f3.b loadable, long elapsedRealtimeMs, long loadDurationMs) {
        this.A = null;
        this.f5483c.o(loadable);
        d3.h hVar = new d3.h(loadable.f75632a, loadable.f75633b, loadable.f(), loadable.e(), elapsedRealtimeMs, loadDurationMs, loadable.b());
        this.f5488i.c(loadable.f75632a);
        this.f5492o.u(hVar, loadable.f75634c, this.f5479a, loadable.f75635d, loadable.f75636e, loadable.f75637f, loadable.f75638g, loadable.f75639h);
        if (this.X) {
            this.f5480b.m(this);
        } else {
            c(this.f5482b2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Loader.c s(f3.b loadable, long elapsedRealtimeMs, long loadDurationMs, IOException error, int errorCount) {
        Loader.c cVarG;
        int i11;
        boolean zO = O(loadable);
        if (zO && !((i) loadable).q() && (error instanceof HttpDataSource.InvalidResponseCodeException) && ((i11 = ((HttpDataSource.InvalidResponseCodeException) error).responseCode) == 410 || i11 == 404)) {
            return Loader.f6375d;
        }
        long jB = loadable.b();
        d3.h hVar = new d3.h(loadable.f75632a, loadable.f75633b, loadable.f(), loadable.e(), elapsedRealtimeMs, loadDurationMs, jB);
        i.c cVar = new i.c(hVar, new d3.i(loadable.f75634c, this.f5479a, loadable.f75635d, loadable.f75636e, loadable.f75637f, com.google.android.exoplayer2.i.e(loadable.f75638g), com.google.android.exoplayer2.i.e(loadable.f75639h)), error, errorCount);
        i.b bVarB = this.f5488i.b(com.google.android.exoplayer2.trackselection.d.a(this.f5483c.j()), cVar);
        boolean zL = (bVarB == null || bVarB.f6557a != 2) ? false : this.f5483c.l(loadable, bVarB.f6558b);
        if (zL) {
            if (zO && jB == 0) {
                ArrayList<i> arrayList = this.f5499r;
                com.google.android.exoplayer2.util.a.g(arrayList.remove(arrayList.size() - 1) == loadable);
                if (this.f5499r.isEmpty()) {
                    this.f5490i2 = this.f5482b2;
                } else {
                    ((i) e0.f(this.f5499r)).n();
                }
            }
            cVarG = Loader.f6377f;
        } else {
            long jA = this.f5488i.a(cVar);
            cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f6378g;
        }
        Loader.c cVar2 = cVarG;
        boolean z11 = !cVar2.c();
        this.f5492o.w(hVar, loadable.f75634c, this.f5479a, loadable.f75635d, loadable.f75636e, loadable.f75637f, loadable.f75638g, loadable.f75639h, error, z11);
        if (z11) {
            this.A = null;
            this.f5488i.c(loadable.f75632a);
        }
        if (zL) {
            if (this.X) {
                this.f5480b.m(this);
            } else {
                c(this.f5482b2);
            }
        }
        return cVar2;
    }

    public void Y() {
        this.I.clear();
    }

    public boolean Z(Uri playlistUrl, i.c loadErrorInfo, boolean forceRetry) {
        i.b bVarB;
        if (this.f5483c.n(playlistUrl)) {
            return this.f5483c.p(playlistUrl, (forceRetry || (bVarB = this.f5488i.b(com.google.android.exoplayer2.trackselection.d.a(this.f5483c.j()), loadErrorInfo)) == null || bVarB.f6557a != 2) ? -9223372036854775807L : bVarB.f6558b);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f5491k.i();
    }

    public void a0() {
        if (this.f5499r.isEmpty()) {
            return;
        }
        i iVar = (i) e0.f(this.f5499r);
        int iB = this.f5483c.b(iVar);
        if (iB == 1) {
            iVar.v();
        } else if (iB == 2 && !this.f5508x2 && this.f5491k.i()) {
            this.f5491k.e();
        }
    }

    @Override // com.google.android.exoplayer2.source.v.d
    public void b(Format format) {
        this.f5506x.post(this.f5501v);
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean c(long positionUs) {
        List<i> listEmptyList;
        long jMax;
        if (this.f5508x2 || this.f5491k.i() || this.f5491k.h()) {
            return false;
        }
        if (P()) {
            listEmptyList = Collections.emptyList();
            jMax = this.f5490i2;
            for (d dVar : this.B) {
                dVar.V(this.f5490i2);
            }
        } else {
            listEmptyList = this.f5500s;
            i iVarK = K();
            jMax = iVarK.p() ? iVarK.f75639h : Math.max(this.f5482b2, iVarK.f75638g);
        }
        List<i> list = listEmptyList;
        long j11 = jMax;
        this.f5498q.a();
        this.f5483c.d(positionUs, j11, list, this.X || !list.isEmpty(), this.f5498q);
        e.b bVar = this.f5498q;
        boolean z11 = bVar.f5424b;
        f3.b bVar2 = bVar.f5423a;
        Uri uri = bVar.f5425c;
        if (z11) {
            this.f5490i2 = -9223372036854775807L;
            this.f5508x2 = true;
            return true;
        }
        if (bVar2 == null) {
            if (uri != null) {
                this.f5480b.g(uri);
            }
            return false;
        }
        if (O(bVar2)) {
            N((i) bVar2);
        }
        this.A = bVar2;
        this.f5492o.A(new d3.h(bVar2.f75632a, bVar2.f75633b, this.f5491k.n(bVar2, this, this.f5488i.d(bVar2.f75634c))), bVar2.f75634c, this.f5479a, bVar2.f75635d, bVar2.f75636e, bVar2.f75637f, bVar2.f75638g, bVar2.f75639h);
        return true;
    }

    public void c0(TrackGroup[] trackGroups, int primaryTrackGroupIndex, int... optionalTrackGroupsIndices) {
        this.f5489i1 = E(trackGroups);
        this.f5495p1 = new HashSet();
        for (int i11 : optionalTrackGroupsIndices) {
            this.f5495p1.add(this.f5489i1.a(i11));
        }
        this.f5507x1 = primaryTrackGroupIndex;
        Handler handler = this.f5506x;
        final b bVar = this.f5480b;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: com.google.android.exoplayer2.source.hls.o
            @Override // java.lang.Runnable
            public final void run() {
                bVar.b();
            }
        });
        k0();
    }

    /*  JADX ERROR: NullPointerException in pass: LoopRegionVisitor
        java.lang.NullPointerException: Cannot invoke "jadx.core.dex.instructions.args.SSAVar.use(jadx.core.dex.instructions.args.RegisterArg)" because "ssaVar" is null
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:506)
        	at jadx.core.dex.nodes.InsnNode.rebindArgs(InsnNode.java:509)
        */
    @Override // com.google.android.exoplayer2.source.w
    public long d() {
        /*
            r7 = this;
            boolean r0 = r7.f5508x2
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.P()
            if (r0 == 0) goto L10
            long r0 = r7.f5490i2
            return r0
        L10:
            long r0 = r7.f5482b2
            com.google.android.exoplayer2.source.hls.i r2 = r7.K()
            boolean r3 = r2.p()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.i> r2 = r7.f5499r
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList<com.google.android.exoplayer2.source.hls.i> r2 = r7.f5499r
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            com.google.android.exoplayer2.source.hls.i r2 = (com.google.android.exoplayer2.source.hls.i) r2
            goto L36
        L35:
            r2 = 0
        L36:
            if (r2 == 0) goto L3e
            long r2 = r2.f75639h
            long r0 = java.lang.Math.max(r0, r2)
        L3e:
            boolean r2 = r7.W
            if (r2 == 0) goto L55
            com.google.android.exoplayer2.source.hls.p$d[] r2 = r7.B
            int r3 = r2.length
            r4 = 0
        L46:
            if (r4 >= r3) goto L55
            r5 = r2[r4]
            long r5 = r5.u()
            long r0 = java.lang.Math.max(r0, r5)
            int r4 = r4 + 1
            goto L46
        L55:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.p.d():long");
    }

    public int d0(int sampleQueueIndex, u0 formatHolder, DecoderInputBuffer buffer, int readFlags) {
        if (P()) {
            return -3;
        }
        int i11 = 0;
        if (!this.f5499r.isEmpty()) {
            int i12 = 0;
            while (i12 < this.f5499r.size() - 1 && I(this.f5499r.get(i12))) {
                i12++;
            }
            s0.D0(this.f5499r, 0, i12);
            i iVar = this.f5499r.get(0);
            Format format = iVar.f75635d;
            if (!format.equals(this.f5494p0)) {
                this.f5492o.i(this.f5479a, format, iVar.f75636e, iVar.f75637f, iVar.f75638g);
            }
            this.f5494p0 = format;
        }
        if (!this.f5499r.isEmpty() && !this.f5499r.get(0).q()) {
            return -3;
        }
        int iN = this.B[sampleQueueIndex].N(formatHolder, buffer, readFlags, this.f5508x2);
        if (iN == -5) {
            Format formatF = (Format) com.google.android.exoplayer2.util.a.e(formatHolder.f5972b);
            if (sampleQueueIndex == this.Q) {
                int iL = this.B[sampleQueueIndex].L();
                while (i11 < this.f5499r.size() && this.f5499r.get(i11).f5437k != iL) {
                    i11++;
                }
                formatF = formatF.f(i11 < this.f5499r.size() ? this.f5499r.get(i11).f75635d : (Format) com.google.android.exoplayer2.util.a.e(this.Z));
            }
            formatHolder.f5972b = formatF;
        }
        return iN;
    }

    @Override // com.google.android.exoplayer2.source.w
    public void e(long positionUs) {
        if (this.f5491k.h() || P()) {
            return;
        }
        if (this.f5491k.i()) {
            com.google.android.exoplayer2.util.a.e(this.A);
            if (this.f5483c.u(positionUs, this.A, this.f5500s)) {
                this.f5491k.e();
                return;
            }
            return;
        }
        int size = this.f5500s.size();
        while (size > 0 && this.f5483c.b(this.f5500s.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f5500s.size()) {
            G(size);
        }
        int iG = this.f5483c.g(positionUs, this.f5500s);
        if (iG < this.f5499r.size()) {
            G(iG);
        }
    }

    public void e0() {
        if (this.X) {
            for (d dVar : this.B) {
                dVar.M();
            }
        }
        this.f5491k.m(this);
        this.f5506x.removeCallbacksAndMessages(null);
        this.f5481b1 = true;
        this.f5509y.clear();
    }

    @Override // com.google.android.exoplayer2.source.w
    public long f() {
        if (P()) {
            return this.f5490i2;
        }
        if (this.f5508x2) {
            return Long.MIN_VALUE;
        }
        return K().f75639h;
    }

    public boolean h0(long positionUs, boolean forceReset) {
        this.f5482b2 = positionUs;
        if (P()) {
            this.f5490i2 = positionUs;
            return true;
        }
        if (this.W && !forceReset && g0(positionUs)) {
            return false;
        }
        this.f5490i2 = positionUs;
        this.f5508x2 = false;
        this.f5499r.clear();
        if (this.f5491k.i()) {
            if (this.W) {
                for (d dVar : this.B) {
                    dVar.p();
                }
            }
            this.f5491k.e();
        } else {
            this.f5491k.f();
            f0();
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:70:0x0120  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x012d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean i0(com.google.android.exoplayer2.trackselection.b[] r20, boolean[] r21, d3.s[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instruction units count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.source.hls.p.i0(com.google.android.exoplayer2.trackselection.b[], boolean[], d3.s[], boolean[], long, boolean):boolean");
    }

    public void j0(@Nullable DrmInitData drmInitData) {
        if (s0.c(this.f5497p3, drmInitData)) {
            return;
        }
        this.f5497p3 = drmInitData;
        int i11 = 0;
        while (true) {
            d[] dVarArr = this.B;
            if (i11 >= dVarArr.length) {
                return;
            }
            if (this.V1[i11]) {
                dVarArr[i11].c0(drmInitData);
            }
            i11++;
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void k() {
        for (d dVar : this.B) {
            dVar.O();
        }
    }

    @Override // k2.j
    public void l() {
        this.f5511y2 = true;
        this.f5506x.post(this.f5505w);
    }

    public void l0(boolean isTimestampMaster) {
        this.f5483c.s(isTimestampMaster);
    }

    @Override // k2.j
    public y m(int id2, int type) {
        y yVarD;
        if (!f5478m4.contains(Integer.valueOf(type))) {
            int i11 = 0;
            while (true) {
                y[] yVarArr = this.B;
                if (i11 >= yVarArr.length) {
                    yVarD = null;
                    break;
                }
                if (this.H[i11] == id2) {
                    yVarD = yVarArr[i11];
                    break;
                }
                i11++;
            }
        } else {
            yVarD = L(id2, type);
        }
        if (yVarD == null) {
            if (this.f5511y2) {
                return C(id2, type);
            }
            yVarD = D(id2, type);
        }
        if (type != 5) {
            return yVarD;
        }
        if (this.M == null) {
            this.M = new c(yVarD, this.f5493p);
        }
        return this.M;
    }

    public void m0(long sampleOffsetUs) {
        if (this.V2 != sampleOffsetUs) {
            this.V2 = sampleOffsetUs;
            for (d dVar : this.B) {
                dVar.U(sampleOffsetUs);
            }
        }
    }

    public TrackGroupArray n() {
        x();
        return this.f5489i1;
    }

    public int n0(int sampleQueueIndex, long positionUs) {
        if (P()) {
            return 0;
        }
        d dVar = this.B[sampleQueueIndex];
        int iZ = dVar.z(positionUs, this.f5508x2);
        i iVar = (i) e0.g(this.f5499r, null);
        if (iVar != null && !iVar.q()) {
            iZ = Math.min(iZ, iVar.l(sampleQueueIndex) - dVar.x());
        }
        dVar.Y(iZ);
        return iZ;
    }

    public void o0(int trackGroupIndex) {
        x();
        com.google.android.exoplayer2.util.a.e(this.f5502v1);
        int i11 = this.f5502v1[trackGroupIndex];
        com.google.android.exoplayer2.util.a.g(this.M1[i11]);
        this.M1[i11] = false;
    }

    public void t() throws IOException {
        T();
        if (this.f5508x2 && !this.X) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    public void u(long positionUs, boolean toKeyframe) {
        if (!this.W || P()) {
            return;
        }
        int length = this.B.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.B[i11].o(positionUs, toKeyframe, this.M1[i11]);
        }
    }

    public int y(int trackGroupIndex) {
        x();
        com.google.android.exoplayer2.util.a.e(this.f5502v1);
        int i11 = this.f5502v1[trackGroupIndex];
        if (i11 == -1) {
            return this.f5495p1.contains(this.f5489i1.a(trackGroupIndex)) ? -3 : -2;
        }
        boolean[] zArr = this.M1;
        if (zArr[i11]) {
            return -2;
        }
        zArr[i11] = true;
        return i11;
    }

    @Override // k2.j
    public void g(k2.w seekMap) {
    }
}
