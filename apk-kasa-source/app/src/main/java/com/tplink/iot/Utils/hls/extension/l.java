package com.tplink.iot.Utils.hls.extension;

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
import com.google.android.exoplayer2.drm.r;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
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
import com.tplink.iot.Utils.hls.extension.c;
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

/* JADX INFO: compiled from: ExoHlsSampleStreamWrapper.java */
/* JADX INFO: loaded from: classes3.dex */
final class l implements Loader.b<f3.b>, Loader.f, w, k2.j, v.d {

    /* JADX INFO: renamed from: m4, reason: collision with root package name */
    private static final Set<Integer> f23376m4 = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 5)));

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
    private final int f23377a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final b f23378b;

    /* JADX INFO: renamed from: b1, reason: collision with root package name */
    private boolean f23379b1;

    /* JADX INFO: renamed from: b2, reason: collision with root package name */
    private long f23380b2;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final com.tplink.iot.Utils.hls.extension.c f23381c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final s3.b f23382d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    @Nullable
    private final Format f23383e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final r f23384f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final q.a f23385g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.google.android.exoplayer2.upstream.i f23386i;

    /* JADX INFO: renamed from: i1, reason: collision with root package name */
    private TrackGroupArray f23387i1;

    /* JADX INFO: renamed from: i2, reason: collision with root package name */
    private long f23388i2;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final l.a f23390o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final int f23391p;

    /* JADX INFO: renamed from: p0, reason: collision with root package name */
    @Nullable
    private Format f23392p0;

    /* JADX INFO: renamed from: p1, reason: collision with root package name */
    private Set<TrackGroup> f23393p1;

    /* JADX INFO: renamed from: p2, reason: collision with root package name */
    private boolean f23394p2;

    /* JADX INFO: renamed from: p3, reason: collision with root package name */
    @Nullable
    private DrmInitData f23395p3;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private final ArrayList<e> f23397r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private final List<e> f23398s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private final Runnable f23399v;

    /* JADX INFO: renamed from: v1, reason: collision with root package name */
    private int[] f23400v1;

    /* JADX INFO: renamed from: v2, reason: collision with root package name */
    private boolean f23401v2;

    /* JADX INFO: renamed from: v3, reason: collision with root package name */
    @Nullable
    private e f23402v3;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private final Runnable f23403w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private final Handler f23404x;

    /* JADX INFO: renamed from: x1, reason: collision with root package name */
    private int f23405x1;

    /* JADX INFO: renamed from: x2, reason: collision with root package name */
    private boolean f23406x2;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private final ArrayList<h> f23407y;

    /* JADX INFO: renamed from: y1, reason: collision with root package name */
    private boolean f23408y1;

    /* JADX INFO: renamed from: y2, reason: collision with root package name */
    private boolean f23409y2;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    private final Map<String, DrmInitData> f23410z;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final Loader f23389k = new Loader("Loader:HlsSampleStreamWrapper");

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private final c.b f23396q = new c.b();
    private int[] H = new int[0];

    /* JADX INFO: compiled from: ExoHlsSampleStreamWrapper.java */
    public interface b extends w.a<l> {
        void b();

        void g(Uri uri);
    }

    /* JADX INFO: compiled from: ExoHlsSampleStreamWrapper.java */
    private static class c implements y {

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private static final Format f23411g = new Format.b().e0("application/id3").E();

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private static final Format f23412h = new Format.b().e0("application/x-emsg").E();

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final x2.a f23413a = new x2.a();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final y f23414b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final Format f23415c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private Format f23416d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private byte[] f23417e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private int f23418f;

        public c(y yVar, int i11) {
            this.f23414b = yVar;
            if (i11 == 1) {
                this.f23415c = f23411g;
            } else {
                if (i11 != 3) {
                    throw new IllegalArgumentException("Unknown metadataType: " + i11);
                }
                this.f23415c = f23412h;
            }
            this.f23417e = new byte[0];
            this.f23418f = 0;
        }

        private boolean g(EventMessage eventMessage) {
            Format formatE = eventMessage.E();
            return formatE != null && s0.c(this.f23415c.f4038q, formatE.f4038q);
        }

        private void h(int i11) {
            byte[] bArr = this.f23417e;
            if (bArr.length < i11) {
                this.f23417e = Arrays.copyOf(bArr, i11 + (i11 / 2));
            }
        }

        private d0 i(int i11, int i12) {
            int i13 = this.f23418f - i12;
            d0 d0Var = new d0(Arrays.copyOfRange(this.f23417e, i13 - i11, i13));
            byte[] bArr = this.f23417e;
            System.arraycopy(bArr, i13, bArr, 0, i12);
            this.f23418f = i12;
            return d0Var;
        }

        @Override // k2.y
        public void a(long j11, int i11, int i12, int i13, @Nullable y.a aVar) {
            com.google.android.exoplayer2.util.a.e(this.f23416d);
            d0 d0VarI = i(i12, i13);
            if (!s0.c(this.f23416d.f4038q, this.f23415c.f4038q)) {
                if (!"application/x-emsg".equals(this.f23416d.f4038q)) {
                    s.h("EmsgUnwrappingTrackOutput", "Ignoring sample for unsupported format: " + this.f23416d.f4038q);
                    return;
                }
                EventMessage eventMessageC = this.f23413a.c(d0VarI);
                if (!g(eventMessageC)) {
                    s.h("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.f23415c.f4038q, eventMessageC.E()));
                    return;
                }
                d0VarI = new d0((byte[]) com.google.android.exoplayer2.util.a.e(eventMessageC.z()));
            }
            int iA = d0VarI.a();
            this.f23414b.b(d0VarI, iA);
            this.f23414b.a(j11, i11, iA, i13, aVar);
        }

        @Override // k2.y
        public int c(s3.f fVar, int i11, boolean z11, int i12) throws IOException {
            h(this.f23418f + i11);
            int i13 = fVar.read(this.f23417e, this.f23418f, i11);
            if (i13 != -1) {
                this.f23418f += i13;
                return i13;
            }
            if (z11) {
                return -1;
            }
            throw new EOFException();
        }

        @Override // k2.y
        public void d(Format format) {
            this.f23416d = format;
            this.f23414b.d(this.f23415c);
        }

        @Override // k2.y
        public void f(d0 d0Var, int i11, int i12) {
            h(this.f23418f + i11);
            d0Var.j(this.f23417e, this.f23418f, i11);
            this.f23418f += i11;
        }
    }

    /* JADX INFO: compiled from: ExoHlsSampleStreamWrapper.java */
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
        public void a(long j11, int i11, int i12, int i13, @Nullable y.a aVar) {
            super.a(j11, i11, i12, i13, aVar);
        }

        public void c0(@Nullable DrmInitData drmInitData) {
            this.J = drmInitData;
            D();
        }

        public void d0(e eVar) {
            Z(eVar.f23308k);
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

        private d(s3.b bVar, Looper looper, r rVar, q.a aVar, Map<String, DrmInitData> map) {
            super(bVar, looper, rVar, aVar);
            this.I = map;
        }
    }

    public l(int i11, b bVar, com.tplink.iot.Utils.hls.extension.c cVar, Map<String, DrmInitData> map, s3.b bVar2, long j11, @Nullable Format format, r rVar, q.a aVar, com.google.android.exoplayer2.upstream.i iVar, l.a aVar2, int i12) {
        this.f23377a = i11;
        this.f23378b = bVar;
        this.f23381c = cVar;
        this.f23410z = map;
        this.f23382d = bVar2;
        this.f23383e = format;
        this.f23384f = rVar;
        this.f23385g = aVar;
        this.f23386i = iVar;
        this.f23390o = aVar2;
        this.f23391p = i12;
        Set<Integer> set = f23376m4;
        this.I = new HashSet(set.size());
        this.L = new SparseIntArray(set.size());
        this.B = new d[0];
        this.V1 = new boolean[0];
        this.M1 = new boolean[0];
        ArrayList<e> arrayList = new ArrayList<>();
        this.f23397r = arrayList;
        this.f23398s = Collections.unmodifiableList(arrayList);
        this.f23407y = new ArrayList<>();
        this.f23399v = new Runnable() { // from class: com.tplink.iot.Utils.hls.extension.j
            @Override // java.lang.Runnable
            public final void run() {
                this.f23374a.S();
            }
        };
        this.f23403w = new Runnable() { // from class: com.tplink.iot.Utils.hls.extension.k
            @Override // java.lang.Runnable
            public final void run() {
                this.f23375a.b0();
            }
        };
        this.f23404x = s0.w();
        this.f23380b2 = j11;
        this.f23388i2 = j11;
    }

    private boolean A(int i11) {
        for (int i12 = i11; i12 < this.f23397r.size(); i12++) {
            if (this.f23397r.get(i12).f23311n) {
                return false;
            }
        }
        e eVar = this.f23397r.get(i11);
        for (int i13 = 0; i13 < this.B.length; i13++) {
            if (this.B[i13].x() > eVar.l(i13)) {
                return false;
            }
        }
        return true;
    }

    private static k2.g C(int i11, int i12) {
        s.h("HlsSampleStreamWrapper", "Unmapped track with id " + i11 + " of type " + i12);
        return new k2.g();
    }

    private v D(int i11, int i12) {
        int length = this.B.length;
        boolean z11 = true;
        if (i12 != 1 && i12 != 2) {
            z11 = false;
        }
        d dVar = new d(this.f23382d, this.f23404x.getLooper(), this.f23384f, this.f23385g, this.f23410z);
        dVar.V(this.f23380b2);
        if (z11) {
            dVar.c0(this.f23395p3);
        }
        dVar.U(this.V2);
        e eVar = this.f23402v3;
        if (eVar != null) {
            dVar.d0(eVar);
        }
        dVar.X(this);
        int i13 = length + 1;
        int[] iArrCopyOf = Arrays.copyOf(this.H, i13);
        this.H = iArrCopyOf;
        iArrCopyOf[length] = i11;
        this.B = (d[]) s0.w0(this.B, dVar);
        boolean[] zArrCopyOf = Arrays.copyOf(this.V1, i13);
        this.V1 = zArrCopyOf;
        zArrCopyOf[length] = z11;
        this.f23408y1 |= z11;
        this.I.add(Integer.valueOf(i12));
        this.L.append(i12, length);
        if (M(i12) > M(this.P)) {
            this.Q = length;
            this.P = i12;
        }
        this.M1 = Arrays.copyOf(this.M1, i13);
        return dVar;
    }

    private TrackGroupArray E(TrackGroup[] trackGroupArr) {
        for (int i11 = 0; i11 < trackGroupArr.length; i11++) {
            TrackGroup trackGroup = trackGroupArr[i11];
            Format[] formatArr = new Format[trackGroup.f5265a];
            for (int i12 = 0; i12 < trackGroup.f5265a; i12++) {
                Format formatA = trackGroup.a(i12);
                formatArr[i12] = formatA.b(this.f23384f.c(formatA));
            }
            trackGroupArr[i11] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    private static Format F(@Nullable Format format, Format format2, boolean z11) {
        String strD;
        String strG;
        if (format == null) {
            return format2;
        }
        int iK = com.google.android.exoplayer2.util.w.k(format2.f4038q);
        if (s0.G(format.f4034k, iK) == 1) {
            strD = s0.H(format.f4034k, iK);
            strG = com.google.android.exoplayer2.util.w.g(strD);
        } else {
            strD = com.google.android.exoplayer2.util.w.d(format.f4034k, format2.f4038q);
            strG = format2.f4038q;
        }
        Format.b bVarI = format2.a().S(format.f4026a).U(format.f4027b).V(format.f4028c).g0(format.f4029d).c0(format.f4030e).G(z11 ? format.f4031f : -1).Z(z11 ? format.f4032g : -1).I(strD);
        if (iK == 2) {
            bVarI.j0(format.f4043x).Q(format.f4044y).P(format.f4045z);
        }
        if (strG != null) {
            bVarI.e0(strG);
        }
        int i11 = format.M;
        if (i11 != -1 && iK == 1) {
            bVarI.H(i11);
        }
        Metadata metadataB = format.f4035o;
        if (metadataB != null) {
            Metadata metadata = format2.f4035o;
            if (metadata != null) {
                metadataB = metadata.b(metadataB);
            }
            bVarI.X(metadataB);
        }
        return bVarI.E();
    }

    private void G(int i11) {
        com.google.android.exoplayer2.util.a.g(!this.f23389k.i());
        while (true) {
            if (i11 >= this.f23397r.size()) {
                i11 = -1;
                break;
            } else if (A(i11)) {
                break;
            } else {
                i11++;
            }
        }
        if (i11 == -1) {
            return;
        }
        long j11 = K().f75639h;
        e eVarH = H(i11);
        if (this.f23397r.isEmpty()) {
            this.f23388i2 = this.f23380b2;
        } else {
            ((e) e0.f(this.f23397r)).n();
        }
        this.f23406x2 = false;
        this.f23390o.D(this.P, eVarH.f75638g, j11);
    }

    private e H(int i11) {
        e eVar = this.f23397r.get(i11);
        ArrayList<e> arrayList = this.f23397r;
        s0.D0(arrayList, i11, arrayList.size());
        for (int i12 = 0; i12 < this.B.length; i12++) {
            this.B[i12].r(eVar.l(i12));
        }
        return eVar;
    }

    private boolean I(e eVar) {
        int i11 = eVar.f23308k;
        int length = this.B.length;
        for (int i12 = 0; i12 < length; i12++) {
            if (this.M1[i12] && this.B[i12].L() == i11) {
                return false;
            }
        }
        return true;
    }

    private static boolean J(Format format, Format format2) {
        String str = format.f4038q;
        String str2 = format2.f4038q;
        int iK = com.google.android.exoplayer2.util.w.k(str);
        if (iK != 3) {
            return iK == com.google.android.exoplayer2.util.w.k(str2);
        }
        if (s0.c(str, str2)) {
            return !("application/cea-608".equals(str) || "application/cea-708".equals(str)) || format.Y == format2.Y;
        }
        return false;
    }

    private e K() {
        return this.f23397r.get(r0.size() - 1);
    }

    @Nullable
    private y L(int i11, int i12) {
        com.google.android.exoplayer2.util.a.a(f23376m4.contains(Integer.valueOf(i12)));
        int i13 = this.L.get(i12, -1);
        if (i13 == -1) {
            return null;
        }
        if (this.I.add(Integer.valueOf(i12))) {
            this.H[i13] = i11;
        }
        return this.H[i13] == i11 ? this.B[i13] : C(i11, i12);
    }

    private static int M(int i11) {
        if (i11 == 1) {
            return 2;
        }
        if (i11 != 2) {
            return i11 != 3 ? 0 : 1;
        }
        return 3;
    }

    private void N(e eVar) {
        this.f23402v3 = eVar;
        this.Z = eVar.f75635d;
        this.f23388i2 = -9223372036854775807L;
        this.f23397r.add(eVar);
        ImmutableList.a aVarBuilder = ImmutableList.builder();
        for (d dVar : this.B) {
            aVarBuilder.a(Integer.valueOf(dVar.B()));
        }
        eVar.m(this, aVarBuilder.k());
        for (d dVar2 : this.B) {
            dVar2.d0(eVar);
            if (eVar.f23311n) {
                dVar2.a0();
            }
        }
    }

    private static boolean O(f3.b bVar) {
        return bVar instanceof e;
    }

    private boolean P() {
        return this.f23388i2 != -9223372036854775807L;
    }

    private void R() {
        int i11 = this.f23387i1.f5269a;
        int[] iArr = new int[i11];
        this.f23400v1 = iArr;
        Arrays.fill(iArr, -1);
        for (int i12 = 0; i12 < i11; i12++) {
            int i13 = 0;
            while (true) {
                d[] dVarArr = this.B;
                if (i13 >= dVarArr.length) {
                    break;
                }
                if (J((Format) com.google.android.exoplayer2.util.a.i(dVarArr[i13].A()), this.f23387i1.a(i12).a(0))) {
                    this.f23400v1[i12] = i13;
                    break;
                }
                i13++;
            }
        }
        Iterator<h> it = this.f23407y.iterator();
        while (it.hasNext()) {
            it.next().d();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S() {
        if (!this.f23379b1 && this.f23400v1 == null && this.W) {
            for (d dVar : this.B) {
                if (dVar.A() == null) {
                    return;
                }
            }
            if (this.f23387i1 != null) {
                R();
                return;
            }
            z();
            k0();
            this.f23378b.b();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void b0() {
        this.W = true;
        S();
    }

    private void f0() {
        for (d dVar : this.B) {
            dVar.R(this.f23394p2);
        }
        this.f23394p2 = false;
    }

    private boolean g0(long j11) {
        int length = this.B.length;
        for (int i11 = 0; i11 < length; i11++) {
            if (!this.B[i11].T(j11, false) && (this.V1[i11] || !this.f23408y1)) {
                return false;
            }
        }
        return true;
    }

    private void k0() {
        this.X = true;
    }

    private void p0(d3.s[] sVarArr) {
        this.f23407y.clear();
        for (d3.s sVar : sVarArr) {
            if (sVar != null) {
                this.f23407y.add((h) sVar);
            }
        }
    }

    private void x() {
        com.google.android.exoplayer2.util.a.g(this.X);
        com.google.android.exoplayer2.util.a.e(this.f23387i1);
        com.google.android.exoplayer2.util.a.e(this.f23393p1);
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
        TrackGroup trackGroupI = this.f23381c.i();
        int i15 = trackGroupI.f5265a;
        this.f23405x1 = -1;
        this.f23400v1 = new int[length];
        for (int i16 = 0; i16 < length; i16++) {
            this.f23400v1[i16] = i16;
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
                this.f23405x1 = i17;
            } else {
                trackGroupArr[i17] = new TrackGroup(F((i11 == 2 && com.google.android.exoplayer2.util.w.o(format.f4038q)) ? this.f23383e : null, format, false));
            }
        }
        this.f23387i1 = E(trackGroupArr);
        com.google.android.exoplayer2.util.a.g(this.f23393p1 == null);
        this.f23393p1 = Collections.emptySet();
    }

    public void B() {
        if (this.X) {
            return;
        }
        c(this.f23380b2);
    }

    public boolean Q(int i11) {
        return !P() && this.B[i11].F(this.f23406x2);
    }

    public void T() throws IOException {
        this.f23389k.j();
        this.f23381c.m();
    }

    public void U(int i11) throws IOException {
        T();
        this.B[i11].I();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: V, reason: merged with bridge method [inline-methods] */
    public void o(f3.b bVar, long j11, long j12, boolean z11) {
        this.A = null;
        d3.h hVar = new d3.h(bVar.f75632a, bVar.f75633b, bVar.f(), bVar.e(), j11, j12, bVar.b());
        this.f23386i.c(bVar.f75632a);
        this.f23390o.r(hVar, bVar.f75634c, this.f23377a, bVar.f75635d, bVar.f75636e, bVar.f75637f, bVar.f75638g, bVar.f75639h);
        if (z11) {
            return;
        }
        if (P() || this.Y == 0) {
            f0();
        }
        if (this.Y > 0) {
            this.f23378b.m(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: W, reason: merged with bridge method [inline-methods] */
    public void p(f3.b bVar, long j11, long j12) {
        this.A = null;
        this.f23381c.o(bVar);
        d3.h hVar = new d3.h(bVar.f75632a, bVar.f75633b, bVar.f(), bVar.e(), j11, j12, bVar.b());
        this.f23386i.c(bVar.f75632a);
        this.f23390o.u(hVar, bVar.f75634c, this.f23377a, bVar.f75635d, bVar.f75636e, bVar.f75637f, bVar.f75638g, bVar.f75639h);
        if (this.X) {
            this.f23378b.m(this);
        } else {
            c(this.f23380b2);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* JADX INFO: renamed from: X, reason: merged with bridge method [inline-methods] */
    public Loader.c s(f3.b bVar, long j11, long j12, IOException iOException, int i11) {
        Loader.c cVarG;
        int i12;
        boolean zO = O(bVar);
        if (zO && !((e) bVar).q() && (iOException instanceof HttpDataSource.InvalidResponseCodeException) && ((i12 = ((HttpDataSource.InvalidResponseCodeException) iOException).responseCode) == 410 || i12 == 404)) {
            return Loader.f6375d;
        }
        long jB = bVar.b();
        d3.h hVar = new d3.h(bVar.f75632a, bVar.f75633b, bVar.f(), bVar.e(), j11, j12, jB);
        i.c cVar = new i.c(hVar, new d3.i(bVar.f75634c, this.f23377a, bVar.f75635d, bVar.f75636e, bVar.f75637f, com.google.android.exoplayer2.i.e(bVar.f75638g), com.google.android.exoplayer2.i.e(bVar.f75639h)), iOException, i11);
        i.b bVarB = this.f23386i.b(com.google.android.exoplayer2.trackselection.d.a(this.f23381c.j()), cVar);
        boolean zL = (bVarB == null || bVarB.f6557a != 2) ? false : this.f23381c.l(bVar, bVarB.f6558b);
        if (zL) {
            if (zO && jB == 0) {
                ArrayList<e> arrayList = this.f23397r;
                com.google.android.exoplayer2.util.a.g(arrayList.remove(arrayList.size() - 1) == bVar);
                if (this.f23397r.isEmpty()) {
                    this.f23388i2 = this.f23380b2;
                } else {
                    ((e) e0.f(this.f23397r)).n();
                }
            }
            cVarG = Loader.f6377f;
        } else {
            long jA = this.f23386i.a(cVar);
            cVarG = jA != -9223372036854775807L ? Loader.g(false, jA) : Loader.f6378g;
        }
        Loader.c cVar2 = cVarG;
        boolean z11 = !cVar2.c();
        this.f23390o.w(hVar, bVar.f75634c, this.f23377a, bVar.f75635d, bVar.f75636e, bVar.f75637f, bVar.f75638g, bVar.f75639h, iOException, z11);
        if (z11) {
            this.A = null;
            this.f23386i.c(bVar.f75632a);
        }
        if (zL) {
            if (this.X) {
                this.f23378b.m(this);
            } else {
                c(this.f23380b2);
            }
        }
        return cVar2;
    }

    public void Y() {
        this.I.clear();
    }

    public boolean Z(Uri uri, i.c cVar, boolean z11) {
        i.b bVarB;
        if (this.f23381c.n(uri)) {
            return this.f23381c.p(uri, (z11 || (bVarB = this.f23386i.b(com.google.android.exoplayer2.trackselection.d.a(this.f23381c.j()), cVar)) == null || bVarB.f6557a != 2) ? -9223372036854775807L : bVarB.f6558b);
        }
        return true;
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean a() {
        return this.f23389k.i();
    }

    public void a0() {
        if (this.f23397r.isEmpty()) {
            return;
        }
        e eVar = (e) e0.f(this.f23397r);
        int iB = this.f23381c.b(eVar);
        if (iB == 1) {
            eVar.v();
        } else if (iB == 2 && !this.f23406x2 && this.f23389k.i()) {
            this.f23389k.e();
        }
    }

    @Override // com.google.android.exoplayer2.source.v.d
    public void b(Format format) {
        this.f23404x.post(this.f23399v);
    }

    @Override // com.google.android.exoplayer2.source.w
    public boolean c(long j11) {
        List<e> listEmptyList;
        long jMax;
        if (this.f23406x2 || this.f23389k.i() || this.f23389k.h()) {
            return false;
        }
        if (P()) {
            listEmptyList = Collections.emptyList();
            jMax = this.f23388i2;
            for (d dVar : this.B) {
                dVar.V(this.f23388i2);
            }
        } else {
            listEmptyList = this.f23398s;
            e eVarK = K();
            jMax = eVarK.p() ? eVarK.f75639h : Math.max(this.f23380b2, eVarK.f75638g);
        }
        List<e> list = listEmptyList;
        long j12 = jMax;
        this.f23396q.a();
        this.f23381c.d(j11, j12, list, this.X || !list.isEmpty(), this.f23396q);
        c.b bVar = this.f23396q;
        boolean z11 = bVar.f23296b;
        f3.b bVar2 = bVar.f23295a;
        Uri uri = bVar.f23297c;
        if (z11) {
            this.f23388i2 = -9223372036854775807L;
            this.f23406x2 = true;
            return true;
        }
        if (bVar2 == null) {
            if (uri != null) {
                this.f23378b.g(uri);
            }
            return false;
        }
        if (O(bVar2)) {
            N((e) bVar2);
        }
        this.A = bVar2;
        this.f23390o.A(new d3.h(bVar2.f75632a, bVar2.f75633b, this.f23389k.n(bVar2, this, this.f23386i.d(bVar2.f75634c))), bVar2.f75634c, this.f23377a, bVar2.f75635d, bVar2.f75636e, bVar2.f75637f, bVar2.f75638g, bVar2.f75639h);
        return true;
    }

    public void c0(TrackGroup[] trackGroupArr, int i11, int... iArr) {
        this.f23387i1 = E(trackGroupArr);
        this.f23393p1 = new HashSet();
        for (int i12 : iArr) {
            this.f23393p1.add(this.f23387i1.a(i12));
        }
        this.f23405x1 = i11;
        Handler handler = this.f23404x;
        final b bVar = this.f23378b;
        Objects.requireNonNull(bVar);
        handler.post(new Runnable() { // from class: com.tplink.iot.Utils.hls.extension.i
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
            boolean r0 = r7.f23406x2
            if (r0 == 0) goto L7
            r0 = -9223372036854775808
            return r0
        L7:
            boolean r0 = r7.P()
            if (r0 == 0) goto L10
            long r0 = r7.f23388i2
            return r0
        L10:
            long r0 = r7.f23380b2
            com.tplink.iot.Utils.hls.extension.e r2 = r7.K()
            boolean r3 = r2.p()
            if (r3 == 0) goto L1d
            goto L36
        L1d:
            java.util.ArrayList<com.tplink.iot.Utils.hls.extension.e> r2 = r7.f23397r
            int r2 = r2.size()
            r3 = 1
            if (r2 <= r3) goto L35
            java.util.ArrayList<com.tplink.iot.Utils.hls.extension.e> r2 = r7.f23397r
            int r3 = r2.size()
            int r3 = r3 + (-2)
            java.lang.Object r2 = r2.get(r3)
            com.tplink.iot.Utils.hls.extension.e r2 = (com.tplink.iot.Utils.hls.extension.e) r2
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
            com.tplink.iot.Utils.hls.extension.l$d[] r2 = r7.B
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.hls.extension.l.d():long");
    }

    public int d0(int i11, u0 u0Var, DecoderInputBuffer decoderInputBuffer, int i12) {
        if (P()) {
            return -3;
        }
        int i13 = 0;
        if (!this.f23397r.isEmpty()) {
            int i14 = 0;
            while (i14 < this.f23397r.size() - 1 && I(this.f23397r.get(i14))) {
                i14++;
            }
            s0.D0(this.f23397r, 0, i14);
            e eVar = this.f23397r.get(0);
            Format format = eVar.f75635d;
            if (!format.equals(this.f23392p0)) {
                this.f23390o.i(this.f23377a, format, eVar.f75636e, eVar.f75637f, eVar.f75638g);
            }
            this.f23392p0 = format;
        }
        if (!this.f23397r.isEmpty() && !this.f23397r.get(0).q()) {
            return -3;
        }
        int iN = this.B[i11].N(u0Var, decoderInputBuffer, i12, this.f23406x2);
        if (iN == -5) {
            Format formatF = (Format) com.google.android.exoplayer2.util.a.e(u0Var.f5972b);
            if (i11 == this.Q) {
                int iL = this.B[i11].L();
                while (i13 < this.f23397r.size() && this.f23397r.get(i13).f23308k != iL) {
                    i13++;
                }
                formatF = formatF.f(i13 < this.f23397r.size() ? this.f23397r.get(i13).f75635d : (Format) com.google.android.exoplayer2.util.a.e(this.Z));
            }
            u0Var.f5972b = formatF;
        }
        return iN;
    }

    @Override // com.google.android.exoplayer2.source.w
    public void e(long j11) {
        if (this.f23389k.h() || P()) {
            return;
        }
        if (this.f23389k.i()) {
            com.google.android.exoplayer2.util.a.e(this.A);
            if (this.f23381c.u(j11, this.A, this.f23398s)) {
                this.f23389k.e();
                return;
            }
            return;
        }
        int size = this.f23398s.size();
        while (size > 0 && this.f23381c.b(this.f23398s.get(size - 1)) == 2) {
            size--;
        }
        if (size < this.f23398s.size()) {
            G(size);
        }
        int iG = this.f23381c.g(j11, this.f23398s);
        if (iG < this.f23397r.size()) {
            G(iG);
        }
    }

    public void e0() {
        if (this.X) {
            for (d dVar : this.B) {
                dVar.M();
            }
        }
        this.f23389k.m(this);
        this.f23404x.removeCallbacksAndMessages(null);
        this.f23379b1 = true;
        this.f23407y.clear();
    }

    @Override // com.google.android.exoplayer2.source.w
    public long f() {
        if (P()) {
            return this.f23388i2;
        }
        if (this.f23406x2) {
            return Long.MIN_VALUE;
        }
        return K().f75639h;
    }

    public boolean h0(long j11, boolean z11) {
        this.f23380b2 = j11;
        if (P()) {
            this.f23388i2 = j11;
            return true;
        }
        if (this.W && !z11 && g0(j11)) {
            return false;
        }
        this.f23388i2 = j11;
        this.f23406x2 = false;
        this.f23397r.clear();
        if (this.f23389k.i()) {
            if (this.W) {
                for (d dVar : this.B) {
                    dVar.p();
                }
            }
            this.f23389k.e();
        } else {
            this.f23389k.f();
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
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.iot.Utils.hls.extension.l.i0(com.google.android.exoplayer2.trackselection.b[], boolean[], d3.s[], boolean[], long, boolean):boolean");
    }

    public void j0(@Nullable DrmInitData drmInitData) {
        if (s0.c(this.f23395p3, drmInitData)) {
            return;
        }
        this.f23395p3 = drmInitData;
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
        this.f23409y2 = true;
        this.f23404x.post(this.f23403w);
    }

    public void l0(boolean z11) {
        this.f23381c.s(z11);
    }

    @Override // k2.j
    public y m(int i11, int i12) {
        y yVarD;
        if (!f23376m4.contains(Integer.valueOf(i12))) {
            int i13 = 0;
            while (true) {
                y[] yVarArr = this.B;
                if (i13 >= yVarArr.length) {
                    yVarD = null;
                    break;
                }
                if (this.H[i13] == i11) {
                    yVarD = yVarArr[i13];
                    break;
                }
                i13++;
            }
        } else {
            yVarD = L(i11, i12);
        }
        if (yVarD == null) {
            if (this.f23409y2) {
                return C(i11, i12);
            }
            yVarD = D(i11, i12);
        }
        if (i12 != 5) {
            return yVarD;
        }
        if (this.M == null) {
            this.M = new c(yVarD, this.f23391p);
        }
        return this.M;
    }

    public void m0(long j11) {
        if (this.V2 != j11) {
            this.V2 = j11;
            for (d dVar : this.B) {
                dVar.U(j11);
            }
        }
    }

    public TrackGroupArray n() {
        x();
        return this.f23387i1;
    }

    public int n0(int i11, long j11) {
        if (P()) {
            return 0;
        }
        d dVar = this.B[i11];
        int iZ = dVar.z(j11, this.f23406x2);
        e eVar = (e) e0.g(this.f23397r, null);
        if (eVar != null && !eVar.q()) {
            iZ = Math.min(iZ, eVar.l(i11) - dVar.x());
        }
        dVar.Y(iZ);
        return iZ;
    }

    public void o0(int i11) {
        x();
        com.google.android.exoplayer2.util.a.e(this.f23400v1);
        int i12 = this.f23400v1[i11];
        com.google.android.exoplayer2.util.a.g(this.M1[i12]);
        this.M1[i12] = false;
    }

    public void t() throws IOException {
        T();
        if (this.f23406x2 && !this.X) {
            throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
        }
    }

    public void u(long j11, boolean z11) {
        if (!this.W || P()) {
            return;
        }
        int length = this.B.length;
        for (int i11 = 0; i11 < length; i11++) {
            this.B[i11].o(j11, z11, this.M1[i11]);
        }
    }

    public int y(int i11) {
        x();
        com.google.android.exoplayer2.util.a.e(this.f23400v1);
        int i12 = this.f23400v1[i11];
        if (i12 == -1) {
            return this.f23393p1.contains(this.f23387i1.a(i11)) ? -3 : -2;
        }
        boolean[] zArr = this.M1;
        if (zArr[i12]) {
            return -2;
        }
        zArr[i12] = true;
        return i12;
    }

    @Override // k2.j
    public void g(k2.w wVar) {
    }
}
