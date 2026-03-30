package r2;

import android.support.v4.media.session.PlaybackStateCompat;
import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MotionPhotoMetadata;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s0;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import k2.s;
import k2.v;
import k2.w;
import k2.x;
import k2.y;
import r2.a;

/* JADX INFO: compiled from: Mp4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public final class k implements k2.h, w {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final k2.m f87523y = new k2.m() { // from class: r2.i
        @Override // k2.m
        public final k2.h[] c() {
            return k.r();
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87524a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final d0 f87525b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d0 f87526c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final d0 f87527d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f87528e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final ArrayDeque<a.C0696a> f87529f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final m f87530g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final List<Metadata.Entry> f87531h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f87532i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private int f87533j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private long f87534k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private int f87535l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    @Nullable
    private d0 f87536m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f87537n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f87538o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f87539p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f87540q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private k2.j f87541r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private a[] f87542s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private long[][] f87543t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private int f87544u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private long f87545v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private int f87546w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    @Nullable
    private MotionPhotoMetadata f87547x;

    /* JADX INFO: compiled from: Mp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final o f87548a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final r f87549b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final y f87550c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f87551d;

        public a(o track, r sampleTable, y trackOutput) {
            this.f87548a = track;
            this.f87549b = sampleTable;
            this.f87550c = trackOutput;
        }
    }

    public k() {
        this(0);
    }

    private boolean A(k2.i input, v positionHolder) throws IOException {
        boolean z11;
        long j11 = this.f87534k - ((long) this.f87535l);
        long position = input.getPosition() + j11;
        d0 d0Var = this.f87536m;
        if (d0Var != null) {
            input.readFully(d0Var.d(), this.f87535l, (int) j11);
            if (this.f87533j == 1718909296) {
                this.f87546w = w(d0Var);
            } else if (!this.f87529f.isEmpty()) {
                this.f87529f.peek().e(new a.b(this.f87533j, d0Var));
            }
        } else {
            if (j11 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
                positionHolder.f80553a = input.getPosition() + j11;
                z11 = true;
                u(position);
                return (z11 || this.f87532i == 2) ? false : true;
            }
            input.l((int) j11);
        }
        z11 = false;
        u(position);
        if (z11) {
        }
    }

    private int B(k2.i input, v positionHolder) throws IOException {
        long position = input.getPosition();
        if (this.f87537n == -1) {
            int iP = p(position);
            this.f87537n = iP;
            if (iP == -1) {
                return -1;
            }
        }
        a aVar = ((a[]) s0.j(this.f87542s))[this.f87537n];
        y yVar = aVar.f87550c;
        int i11 = aVar.f87551d;
        r rVar = aVar.f87549b;
        long j11 = rVar.f87601c[i11];
        int i12 = rVar.f87602d[i11];
        long j12 = (j11 - position) + ((long) this.f87538o);
        if (j12 < 0 || j12 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE) {
            positionHolder.f80553a = j11;
            return 1;
        }
        if (aVar.f87548a.f87570g == 1) {
            j12 += 8;
            i12 -= 8;
        }
        input.l((int) j12);
        o oVar = aVar.f87548a;
        if (oVar.f87573j == 0) {
            if ("audio/ac4".equals(oVar.f87569f.f4038q)) {
                if (this.f87539p == 0) {
                    com.google.android.exoplayer2.audio.c.a(i12, this.f87527d);
                    yVar.b(this.f87527d, 7);
                    this.f87539p += 7;
                }
                i12 += 7;
            }
            while (true) {
                int i13 = this.f87539p;
                if (i13 >= i12) {
                    break;
                }
                int iE = yVar.e(input, i12 - i13, false);
                this.f87538o += iE;
                this.f87539p += iE;
                this.f87540q -= iE;
            }
        } else {
            byte[] bArrD = this.f87526c.d();
            bArrD[0] = 0;
            bArrD[1] = 0;
            bArrD[2] = 0;
            int i14 = aVar.f87548a.f87573j;
            int i15 = 4 - i14;
            while (this.f87539p < i12) {
                int i16 = this.f87540q;
                if (i16 == 0) {
                    input.readFully(bArrD, i15, i14);
                    this.f87538o += i14;
                    this.f87526c.P(0);
                    int iN = this.f87526c.n();
                    if (iN < 0) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", null);
                    }
                    this.f87540q = iN;
                    this.f87525b.P(0);
                    yVar.b(this.f87525b, 4);
                    this.f87539p += 4;
                    i12 += i15;
                } else {
                    int iE2 = yVar.e(input, i16, false);
                    this.f87538o += iE2;
                    this.f87539p += iE2;
                    this.f87540q -= iE2;
                }
            }
        }
        r rVar2 = aVar.f87549b;
        yVar.a(rVar2.f87604f[i11], rVar2.f87605g[i11], i12, 0, null);
        aVar.f87551d++;
        this.f87537n = -1;
        this.f87538o = 0;
        this.f87539p = 0;
        this.f87540q = 0;
        return 0;
    }

    private int C(k2.i input, v seekPosition) throws IOException {
        int iC = this.f87530g.c(input, seekPosition, this.f87531h);
        if (iC == 1 && seekPosition.f80553a == 0) {
            n();
        }
        return iC;
    }

    private static boolean D(int atom) {
        return atom == 1836019574 || atom == 1953653099 || atom == 1835297121 || atom == 1835626086 || atom == 1937007212 || atom == 1701082227 || atom == 1835365473;
    }

    private static boolean E(int atom) {
        return atom == 1835296868 || atom == 1836476516 || atom == 1751411826 || atom == 1937011556 || atom == 1937011827 || atom == 1937011571 || atom == 1668576371 || atom == 1701606260 || atom == 1937011555 || atom == 1937011578 || atom == 1937013298 || atom == 1937007471 || atom == 1668232756 || atom == 1953196132 || atom == 1718909296 || atom == 1969517665 || atom == 1801812339 || atom == 1768715124;
    }

    private void F(long timeUs) {
        for (a aVar : this.f87542s) {
            r rVar = aVar.f87549b;
            int iA = rVar.a(timeUs);
            if (iA == -1) {
                iA = rVar.b(timeUs);
            }
            aVar.f87551d = iA;
        }
    }

    private static int l(int brand) {
        if (brand != 1751476579) {
            return brand != 1903435808 ? 0 : 1;
        }
        return 2;
    }

    private static long[][] m(a[] tracks) {
        long[][] jArr = new long[tracks.length][];
        int[] iArr = new int[tracks.length];
        long[] jArr2 = new long[tracks.length];
        boolean[] zArr = new boolean[tracks.length];
        for (int i11 = 0; i11 < tracks.length; i11++) {
            jArr[i11] = new long[tracks[i11].f87549b.f87600b];
            jArr2[i11] = tracks[i11].f87549b.f87604f[0];
        }
        long j11 = 0;
        int i12 = 0;
        while (i12 < tracks.length) {
            long j12 = LocationRequestCompat.PASSIVE_INTERVAL;
            int i13 = -1;
            for (int i14 = 0; i14 < tracks.length; i14++) {
                if (!zArr[i14]) {
                    long j13 = jArr2[i14];
                    if (j13 <= j12) {
                        i13 = i14;
                        j12 = j13;
                    }
                }
            }
            int i15 = iArr[i13];
            long[] jArr3 = jArr[i13];
            jArr3[i15] = j11;
            r rVar = tracks[i13].f87549b;
            j11 += (long) rVar.f87602d[i15];
            int i16 = i15 + 1;
            iArr[i13] = i16;
            if (i16 < jArr3.length) {
                jArr2[i13] = rVar.f87604f[i16];
            } else {
                zArr[i13] = true;
                i12++;
            }
        }
        return jArr;
    }

    private void n() {
        this.f87532i = 0;
        this.f87535l = 0;
    }

    private static int o(r sampleTable, long timeUs) {
        int iA = sampleTable.a(timeUs);
        return iA == -1 ? sampleTable.b(timeUs) : iA;
    }

    private int p(long inputPosition) {
        int i11 = -1;
        int i12 = -1;
        long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        boolean z11 = true;
        long j12 = LocationRequestCompat.PASSIVE_INTERVAL;
        boolean z12 = true;
        long j13 = LocationRequestCompat.PASSIVE_INTERVAL;
        for (int i13 = 0; i13 < ((a[]) s0.j(this.f87542s)).length; i13++) {
            a aVar = this.f87542s[i13];
            int i14 = aVar.f87551d;
            r rVar = aVar.f87549b;
            if (i14 != rVar.f87600b) {
                long j14 = rVar.f87601c[i14];
                long j15 = ((long[][]) s0.j(this.f87543t))[i13][i14];
                long j16 = j14 - inputPosition;
                boolean z13 = j16 < 0 || j16 >= PlaybackStateCompat.ACTION_SET_REPEAT_MODE;
                if ((!z13 && z12) || (z13 == z12 && j16 < j13)) {
                    z12 = z13;
                    j13 = j16;
                    i12 = i13;
                    j12 = j15;
                }
                if (j15 < j11) {
                    z11 = z13;
                    i11 = i13;
                    j11 = j15;
                }
            }
        }
        return (j11 == LocationRequestCompat.PASSIVE_INTERVAL || !z11 || j12 < j11 + 10485760) ? i12 : i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] r() {
        return new k2.h[]{new k()};
    }

    private static long s(r sampleTable, long seekTimeUs, long offset) {
        int iO = o(sampleTable, seekTimeUs);
        return iO == -1 ? offset : Math.min(sampleTable.f87601c[iO], offset);
    }

    private void t(k2.i input) throws IOException {
        this.f87527d.L(8);
        input.g(this.f87527d.d(), 0, 8);
        b.d(this.f87527d);
        input.l(this.f87527d.e());
        input.i();
    }

    private void u(long atomEndPosition) throws ParserException {
        while (!this.f87529f.isEmpty() && this.f87529f.peek().f87442b == atomEndPosition) {
            a.C0696a c0696aPop = this.f87529f.pop();
            if (c0696aPop.f87441a == 1836019574) {
                x(c0696aPop);
                this.f87529f.clear();
                this.f87532i = 2;
            } else if (!this.f87529f.isEmpty()) {
                this.f87529f.peek().d(c0696aPop);
            }
        }
        if (this.f87532i != 2) {
            n();
        }
    }

    private void v() {
        if (this.f87546w != 2 || (this.f87524a & 2) == 0) {
            return;
        }
        k2.j jVar = (k2.j) com.google.android.exoplayer2.util.a.e(this.f87541r);
        jVar.m(0, 4).d(new Format.b().X(this.f87547x == null ? null : new Metadata(this.f87547x)).E());
        jVar.l();
        jVar.g(new w.b(-9223372036854775807L));
    }

    private static int w(d0 atomData) {
        atomData.P(8);
        int iL = l(atomData.n());
        if (iL != 0) {
            return iL;
        }
        atomData.Q(4);
        while (atomData.a() > 0) {
            int iL2 = l(atomData.n());
            if (iL2 != 0) {
                return iL2;
            }
        }
        return 0;
    }

    private void x(a.C0696a moov) throws ParserException {
        Metadata metadata;
        Metadata metadata2;
        ArrayList arrayList;
        List<r> list;
        int i11;
        int i12;
        ArrayList arrayList2 = new ArrayList();
        boolean z11 = this.f87546w == 1;
        s sVar = new s();
        a.b bVarG = moov.g(1969517665);
        if (bVarG != null) {
            Pair<Metadata, Metadata> pairA = b.A(bVarG);
            Metadata metadata3 = (Metadata) pairA.first;
            Metadata metadata4 = (Metadata) pairA.second;
            if (metadata3 != null) {
                sVar.c(metadata3);
            }
            metadata = metadata4;
            metadata2 = metadata3;
        } else {
            metadata = null;
            metadata2 = null;
        }
        a.C0696a c0696aF = moov.f(1835365473);
        Metadata metadataM = c0696aF != null ? b.m(c0696aF) : null;
        List<r> listZ = b.z(moov, sVar, -9223372036854775807L, null, (this.f87524a & 1) != 0, z11, new com.google.common.base.e() { // from class: r2.j
            @Override // com.google.common.base.e
            public final Object apply(Object obj) {
                return k.q((o) obj);
            }
        });
        k2.j jVar = (k2.j) com.google.android.exoplayer2.util.a.e(this.f87541r);
        int size = listZ.size();
        int i13 = 0;
        int i14 = -1;
        long j11 = -9223372036854775807L;
        while (i13 < size) {
            r rVar = listZ.get(i13);
            if (rVar.f87600b == 0) {
                list = listZ;
                i11 = size;
                arrayList = arrayList2;
            } else {
                o oVar = rVar.f87599a;
                int i15 = i14;
                arrayList = arrayList2;
                long j12 = oVar.f87568e;
                if (j12 == -9223372036854775807L) {
                    j12 = rVar.f87606h;
                }
                long jMax = Math.max(j11, j12);
                list = listZ;
                i11 = size;
                a aVar = new a(oVar, rVar, jVar.m(i13, oVar.f87565b));
                int i16 = rVar.f87603e + 30;
                Format.b bVarA = oVar.f87569f.a();
                bVarA.W(i16);
                if (oVar.f87565b == 2 && j12 > 0 && (i12 = rVar.f87600b) > 1) {
                    bVarA.P(i12 / (j12 / 1000000.0f));
                }
                h.k(oVar.f87565b, sVar, bVarA);
                int i17 = oVar.f87565b;
                Metadata[] metadataArr = new Metadata[2];
                metadataArr[0] = metadata;
                metadataArr[1] = this.f87531h.isEmpty() ? null : new Metadata(this.f87531h);
                h.l(i17, metadata2, metadataM, bVarA, metadataArr);
                aVar.f87550c.d(bVarA.E());
                int size2 = i15;
                if (oVar.f87565b == 2 && size2 == -1) {
                    size2 = arrayList.size();
                }
                i14 = size2;
                arrayList.add(aVar);
                j11 = jMax;
            }
            i13++;
            arrayList2 = arrayList;
            listZ = list;
            size = i11;
        }
        this.f87544u = i14;
        this.f87545v = j11;
        a[] aVarArr = (a[]) arrayList2.toArray(new a[0]);
        this.f87542s = aVarArr;
        this.f87543t = m(aVarArr);
        jVar.l();
        jVar.g(this);
    }

    private void y(long atomStartPosition) {
        if (this.f87533j == 1836086884) {
            int i11 = this.f87535l;
            this.f87547x = new MotionPhotoMetadata(0L, atomStartPosition, -9223372036854775807L, atomStartPosition + ((long) i11), this.f87534k - ((long) i11));
        }
    }

    private boolean z(k2.i input) throws IOException {
        a.C0696a c0696aPeek;
        if (this.f87535l == 0) {
            if (!input.c(this.f87528e.d(), 0, 8, true)) {
                v();
                return false;
            }
            this.f87535l = 8;
            this.f87528e.P(0);
            this.f87534k = this.f87528e.F();
            this.f87533j = this.f87528e.n();
        }
        long j11 = this.f87534k;
        if (j11 == 1) {
            input.readFully(this.f87528e.d(), 8, 8);
            this.f87535l += 8;
            this.f87534k = this.f87528e.I();
        } else if (j11 == 0) {
            long length = input.getLength();
            if (length == -1 && (c0696aPeek = this.f87529f.peek()) != null) {
                length = c0696aPeek.f87442b;
            }
            if (length != -1) {
                this.f87534k = (length - input.getPosition()) + ((long) this.f87535l);
            }
        }
        if (this.f87534k < this.f87535l) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        if (D(this.f87533j)) {
            long position = input.getPosition();
            long j12 = this.f87534k;
            int i11 = this.f87535l;
            long j13 = (position + j12) - ((long) i11);
            if (j12 != i11 && this.f87533j == 1835365473) {
                t(input);
            }
            this.f87529f.push(new a.C0696a(this.f87533j, j13));
            if (this.f87534k == this.f87535l) {
                u(j13);
            } else {
                n();
            }
        } else if (E(this.f87533j)) {
            com.google.android.exoplayer2.util.a.g(this.f87535l == 8);
            com.google.android.exoplayer2.util.a.g(this.f87534k <= 2147483647L);
            d0 d0Var = new d0((int) this.f87534k);
            System.arraycopy(this.f87528e.d(), 0, d0Var.d(), 0, 8);
            this.f87536m = d0Var;
            this.f87532i = 1;
        } else {
            y(input.getPosition() - ((long) this.f87535l));
            this.f87536m = null;
            this.f87532i = 1;
        }
        return true;
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        this.f87529f.clear();
        this.f87535l = 0;
        this.f87537n = -1;
        this.f87538o = 0;
        this.f87539p = 0;
        this.f87540q = 0;
        if (position != 0) {
            if (this.f87542s != null) {
                F(timeUs);
            }
        } else if (this.f87532i != 3) {
            n();
        } else {
            this.f87530g.g();
            this.f87531h.clear();
        }
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.f87541r = output;
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        return n.d(input, (this.f87524a & 2) != 0);
    }

    @Override // k2.w
    public w.a d(long timeUs) {
        long j11;
        long jS;
        long j12;
        long j13;
        int iB;
        if (((a[]) com.google.android.exoplayer2.util.a.e(this.f87542s)).length == 0) {
            return new w.a(x.f80558c);
        }
        int i11 = this.f87544u;
        if (i11 != -1) {
            r rVar = this.f87542s[i11].f87549b;
            int iO = o(rVar, timeUs);
            if (iO == -1) {
                return new w.a(x.f80558c);
            }
            long j14 = rVar.f87604f[iO];
            j11 = rVar.f87601c[iO];
            if (j14 >= timeUs || iO >= rVar.f87600b - 1 || (iB = rVar.b(timeUs)) == -1 || iB == iO) {
                j13 = -1;
                j12 = -9223372036854775807L;
            } else {
                j12 = rVar.f87604f[iB];
                j13 = rVar.f87601c[iB];
            }
            jS = j13;
            timeUs = j14;
        } else {
            j11 = LocationRequestCompat.PASSIVE_INTERVAL;
            jS = -1;
            j12 = -9223372036854775807L;
        }
        int i12 = 0;
        while (true) {
            a[] aVarArr = this.f87542s;
            if (i12 >= aVarArr.length) {
                break;
            }
            if (i12 != this.f87544u) {
                r rVar2 = aVarArr[i12].f87549b;
                long jS2 = s(rVar2, timeUs, j11);
                if (j12 != -9223372036854775807L) {
                    jS = s(rVar2, j12, jS);
                }
                j11 = jS2;
            }
            i12++;
        }
        x xVar = new x(timeUs, j11);
        return j12 == -9223372036854775807L ? new w.a(xVar) : new w.a(xVar, new x(j12, jS));
    }

    @Override // k2.w
    public boolean e() {
        return true;
    }

    @Override // k2.h
    public int f(k2.i input, v seekPosition) throws IOException {
        while (true) {
            int i11 = this.f87532i;
            if (i11 != 0) {
                if (i11 != 1) {
                    if (i11 == 2) {
                        return B(input, seekPosition);
                    }
                    if (i11 == 3) {
                        return C(input, seekPosition);
                    }
                    throw new IllegalStateException();
                }
                if (A(input, seekPosition)) {
                    return 1;
                }
            } else if (!z(input)) {
                return -1;
            }
        }
    }

    @Override // k2.w
    public long i() {
        return this.f87545v;
    }

    public k(int flags) {
        this.f87524a = flags;
        this.f87532i = (flags & 4) != 0 ? 3 : 0;
        this.f87530g = new m();
        this.f87531h = new ArrayList();
        this.f87528e = new d0(16);
        this.f87529f = new ArrayDeque<>();
        this.f87525b = new d0(com.google.android.exoplayer2.util.x.f6693a);
        this.f87526c = new d0(4);
        this.f87527d = new d0();
        this.f87537n = -1;
    }

    @Override // k2.h
    public void release() {
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ o q(o oVar) {
        return oVar;
    }
}
