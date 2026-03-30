package r2;

import android.util.Pair;
import android.util.SparseArray;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.o0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.x;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.IOException;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.UUID;
import k2.v;
import k2.w;
import k2.y;
import r2.a;

/* JADX INFO: compiled from: FragmentedMp4Extractor.java */
/* JADX INFO: loaded from: classes.dex */
public class g implements k2.h {
    public static final k2.m I = new k2.m() { // from class: r2.f
        @Override // k2.m
        public final k2.h[] c() {
            return g.l();
        }
    };
    private static final byte[] J = {-94, 57, 79, 82, 90, -101, 79, BinaryMemcacheOpcodes.DELETEQ, -94, 68, 108, 66, 124, 100, -115, -12};
    private static final Format K = new Format.b().e0("application/x-emsg").E();
    private int A;
    private int B;
    private int C;
    private boolean D;
    private k2.j E;
    private y[] F;
    private y[] G;
    private boolean H;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f87482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    @Nullable
    private final o f87483b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<Format> f87484c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final SparseArray<b> f87485d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final d0 f87486e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final d0 f87487f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final d0 f87488g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private final byte[] f87489h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final d0 f87490i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    @Nullable
    private final o0 f87491j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private final x2.b f87492k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private final d0 f87493l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private final ArrayDeque<a.C0696a> f87494m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final ArrayDeque<a> f87495n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    @Nullable
    private final y f87496o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private int f87497p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private int f87498q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private long f87499r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private int f87500s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    @Nullable
    private d0 f87501t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private long f87502u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private int f87503v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private long f87504w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private long f87505x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private long f87506y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    @Nullable
    private b f87507z;

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final long f87508a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f87509b;

        public a(long presentationTimeDeltaUs, int size) {
            this.f87508a = presentationTimeDeltaUs;
            this.f87509b = size;
        }
    }

    /* JADX INFO: compiled from: FragmentedMp4Extractor.java */
    private static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final y f87510a;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public r f87513d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public c f87514e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public int f87515f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public int f87516g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public int f87517h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public int f87518i;

        /* JADX INFO: renamed from: l, reason: collision with root package name */
        private boolean f87521l;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final q f87511b = new q();

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final d0 f87512c = new d0();

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        private final d0 f87519j = new d0(1);

        /* JADX INFO: renamed from: k, reason: collision with root package name */
        private final d0 f87520k = new d0();

        public b(y output, r moovSampleTable, c defaultSampleValues) {
            this.f87510a = output;
            this.f87513d = moovSampleTable;
            this.f87514e = defaultSampleValues;
            j(moovSampleTable, defaultSampleValues);
        }

        public int c() {
            int i11 = !this.f87521l ? this.f87513d.f87605g[this.f87515f] : this.f87511b.f87591l[this.f87515f] ? 1 : 0;
            return g() != null ? i11 | 1073741824 : i11;
        }

        public long d() {
            return !this.f87521l ? this.f87513d.f87601c[this.f87515f] : this.f87511b.f87586g[this.f87517h];
        }

        public long e() {
            return !this.f87521l ? this.f87513d.f87604f[this.f87515f] : this.f87511b.c(this.f87515f);
        }

        public int f() {
            return !this.f87521l ? this.f87513d.f87602d[this.f87515f] : this.f87511b.f87588i[this.f87515f];
        }

        @Nullable
        public p g() {
            if (!this.f87521l) {
                return null;
            }
            int i11 = ((c) s0.j(this.f87511b.f87580a)).f87471a;
            p pVarA = this.f87511b.f87594o;
            if (pVarA == null) {
                pVarA = this.f87513d.f87599a.a(i11);
            }
            if (pVarA == null || !pVarA.f87575a) {
                return null;
            }
            return pVarA;
        }

        public boolean h() {
            this.f87515f++;
            if (!this.f87521l) {
                return false;
            }
            int i11 = this.f87516g + 1;
            this.f87516g = i11;
            int[] iArr = this.f87511b.f87587h;
            int i12 = this.f87517h;
            if (i11 != iArr[i12]) {
                return true;
            }
            this.f87517h = i12 + 1;
            this.f87516g = 0;
            return false;
        }

        public int i(int sampleSize, int clearHeaderSize) {
            d0 d0Var;
            p pVarG = g();
            if (pVarG == null) {
                return 0;
            }
            int length = pVarG.f87578d;
            if (length != 0) {
                d0Var = this.f87511b.f87595p;
            } else {
                byte[] bArr = (byte[]) s0.j(pVarG.f87579e);
                this.f87520k.N(bArr, bArr.length);
                d0 d0Var2 = this.f87520k;
                length = bArr.length;
                d0Var = d0Var2;
            }
            boolean zG = this.f87511b.g(this.f87515f);
            boolean z11 = zG || clearHeaderSize != 0;
            this.f87519j.d()[0] = (byte) ((z11 ? 128 : 0) | length);
            this.f87519j.P(0);
            this.f87510a.f(this.f87519j, 1, 1);
            this.f87510a.f(d0Var, length, 1);
            if (!z11) {
                return length + 1;
            }
            if (!zG) {
                this.f87512c.L(8);
                byte[] bArrD = this.f87512c.d();
                bArrD[0] = 0;
                bArrD[1] = 1;
                bArrD[2] = (byte) ((clearHeaderSize >> 8) & 255);
                bArrD[3] = (byte) (clearHeaderSize & 255);
                bArrD[4] = (byte) ((sampleSize >> 24) & 255);
                bArrD[5] = (byte) ((sampleSize >> 16) & 255);
                bArrD[6] = (byte) ((sampleSize >> 8) & 255);
                bArrD[7] = (byte) (sampleSize & 255);
                this.f87510a.f(this.f87512c, 8, 1);
                return length + 1 + 8;
            }
            d0 d0Var3 = this.f87511b.f87595p;
            int iJ = d0Var3.J();
            d0Var3.Q(-2);
            int i11 = (iJ * 6) + 2;
            if (clearHeaderSize != 0) {
                this.f87512c.L(i11);
                byte[] bArrD2 = this.f87512c.d();
                d0Var3.j(bArrD2, 0, i11);
                int i12 = (((bArrD2[2] & 255) << 8) | (bArrD2[3] & 255)) + clearHeaderSize;
                bArrD2[2] = (byte) ((i12 >> 8) & 255);
                bArrD2[3] = (byte) (i12 & 255);
                d0Var3 = this.f87512c;
            }
            this.f87510a.f(d0Var3, i11, 1);
            return length + 1 + i11;
        }

        public void j(r moovSampleTable, c defaultSampleValues) {
            this.f87513d = moovSampleTable;
            this.f87514e = defaultSampleValues;
            this.f87510a.d(moovSampleTable.f87599a.f87569f);
            k();
        }

        public void k() {
            this.f87511b.f();
            this.f87515f = 0;
            this.f87517h = 0;
            this.f87516g = 0;
            this.f87518i = 0;
            this.f87521l = false;
        }

        public void l(long timeUs) {
            int i11 = this.f87515f;
            while (true) {
                q qVar = this.f87511b;
                if (i11 >= qVar.f87585f || qVar.c(i11) >= timeUs) {
                    return;
                }
                if (this.f87511b.f87591l[i11]) {
                    this.f87518i = i11;
                }
                i11++;
            }
        }

        public void m() {
            p pVarG = g();
            if (pVarG == null) {
                return;
            }
            d0 d0Var = this.f87511b.f87595p;
            int i11 = pVarG.f87578d;
            if (i11 != 0) {
                d0Var.Q(i11);
            }
            if (this.f87511b.g(this.f87515f)) {
                d0Var.Q(d0Var.J() * 6);
            }
        }

        public void n(DrmInitData drmInitData) {
            p pVarA = this.f87513d.f87599a.a(((c) s0.j(this.f87511b.f87580a)).f87471a);
            this.f87510a.d(this.f87513d.f87599a.f87569f.a().L(drmInitData.c(pVarA != null ? pVarA.f87576b : null)).E());
        }
    }

    public g() {
        this(0);
    }

    private static Pair<Long, k2.c> A(d0 atom, long inputPosition) throws ParserException {
        long jI;
        long jI2;
        atom.P(8);
        int iC = r2.a.c(atom.n());
        atom.Q(4);
        long jF = atom.F();
        if (iC == 0) {
            jI = atom.F();
            jI2 = atom.F();
        } else {
            jI = atom.I();
            jI2 = atom.I();
        }
        long j11 = jI;
        long j12 = inputPosition + jI2;
        long jE0 = s0.E0(j11, 1000000L, jF);
        atom.Q(2);
        int iJ = atom.J();
        int[] iArr = new int[iJ];
        long[] jArr = new long[iJ];
        long[] jArr2 = new long[iJ];
        long[] jArr3 = new long[iJ];
        long j13 = jE0;
        int i11 = 0;
        long j14 = j11;
        while (i11 < iJ) {
            int iN = atom.n();
            if ((iN & Integer.MIN_VALUE) != 0) {
                throw ParserException.createForMalformedContainer("Unhandled indirect reference", null);
            }
            long jF2 = atom.F();
            iArr[i11] = iN & Integer.MAX_VALUE;
            jArr[i11] = j12;
            jArr3[i11] = j13;
            long j15 = j14 + jF2;
            long[] jArr4 = jArr2;
            long[] jArr5 = jArr3;
            int i12 = iJ;
            int[] iArr2 = iArr;
            long jE02 = s0.E0(j15, 1000000L, jF);
            jArr4[i11] = jE02 - jArr5[i11];
            atom.Q(4);
            j12 += (long) iArr2[i11];
            i11++;
            iArr = iArr2;
            jArr3 = jArr5;
            jArr2 = jArr4;
            jArr = jArr;
            iJ = i12;
            j14 = j15;
            j13 = jE02;
        }
        return Pair.create(Long.valueOf(jE0), new k2.c(iArr, jArr, jArr2, jArr3));
    }

    private static long B(d0 tfdt) {
        tfdt.P(8);
        return r2.a.c(tfdt.n()) == 1 ? tfdt.I() : tfdt.F();
    }

    @Nullable
    private static b C(d0 tfhd, SparseArray<b> trackBundles, boolean haveSideloadedTrack) {
        tfhd.P(8);
        int iB = r2.a.b(tfhd.n());
        b bVarValueAt = haveSideloadedTrack ? trackBundles.valueAt(0) : trackBundles.get(tfhd.n());
        if (bVarValueAt == null) {
            return null;
        }
        if ((iB & 1) != 0) {
            long jI = tfhd.I();
            q qVar = bVarValueAt.f87511b;
            qVar.f87582c = jI;
            qVar.f87583d = jI;
        }
        c cVar = bVarValueAt.f87514e;
        bVarValueAt.f87511b.f87580a = new c((iB & 2) != 0 ? tfhd.n() - 1 : cVar.f87471a, (iB & 8) != 0 ? tfhd.n() : cVar.f87472b, (iB & 16) != 0 ? tfhd.n() : cVar.f87473c, (iB & 32) != 0 ? tfhd.n() : cVar.f87474d);
        return bVarValueAt;
    }

    private static void D(a.C0696a traf, SparseArray<b> trackBundles, boolean haveSideloadedTrack, int flags, byte[] extendedTypeScratch) throws ParserException {
        b bVarC = C(((a.b) com.google.android.exoplayer2.util.a.e(traf.g(1952868452))).f87445b, trackBundles, haveSideloadedTrack);
        if (bVarC == null) {
            return;
        }
        q qVar = bVarC.f87511b;
        long j11 = qVar.f87597r;
        boolean z11 = qVar.f87598s;
        bVarC.k();
        bVarC.f87521l = true;
        a.b bVarG = traf.g(1952867444);
        if (bVarG == null || (flags & 2) != 0) {
            qVar.f87597r = j11;
            qVar.f87598s = z11;
        } else {
            qVar.f87597r = B(bVarG.f87445b);
            qVar.f87598s = true;
        }
        G(traf, bVarC, flags);
        p pVarA = bVarC.f87513d.f87599a.a(((c) com.google.android.exoplayer2.util.a.e(qVar.f87580a)).f87471a);
        a.b bVarG2 = traf.g(1935763834);
        if (bVarG2 != null) {
            w((p) com.google.android.exoplayer2.util.a.e(pVarA), bVarG2.f87445b, qVar);
        }
        a.b bVarG3 = traf.g(1935763823);
        if (bVarG3 != null) {
            v(bVarG3.f87445b, qVar);
        }
        a.b bVarG4 = traf.g(1936027235);
        if (bVarG4 != null) {
            z(bVarG4.f87445b, qVar);
        }
        x(traf, pVarA != null ? pVarA.f87576b : null, qVar);
        int size = traf.f87443c.size();
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar = traf.f87443c.get(i11);
            if (bVar.f87441a == 1970628964) {
                H(bVar.f87445b, qVar, extendedTypeScratch);
            }
        }
    }

    private static Pair<Integer, c> E(d0 trex) {
        trex.P(12);
        return Pair.create(Integer.valueOf(trex.n()), new c(trex.n() - 1, trex.n(), trex.n(), trex.n()));
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00bd  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static int F(r2.g.b r36, int r37, int r38, com.google.android.exoplayer2.util.d0 r39, int r40) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 356
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.g.F(r2.g$b, int, int, com.google.android.exoplayer2.util.d0, int):int");
    }

    private static void G(a.C0696a traf, b trackBundle, int flags) throws ParserException {
        List<a.b> list = traf.f87443c;
        int size = list.size();
        int i11 = 0;
        int i12 = 0;
        for (int i13 = 0; i13 < size; i13++) {
            a.b bVar = list.get(i13);
            if (bVar.f87441a == 1953658222) {
                d0 d0Var = bVar.f87445b;
                d0Var.P(12);
                int iH = d0Var.H();
                if (iH > 0) {
                    i12 += iH;
                    i11++;
                }
            }
        }
        trackBundle.f87517h = 0;
        trackBundle.f87516g = 0;
        trackBundle.f87515f = 0;
        trackBundle.f87511b.e(i11, i12);
        int i14 = 0;
        int iF = 0;
        for (int i15 = 0; i15 < size; i15++) {
            a.b bVar2 = list.get(i15);
            if (bVar2.f87441a == 1953658222) {
                iF = F(trackBundle, i14, flags, bVar2.f87445b, iF);
                i14++;
            }
        }
    }

    private static void H(d0 uuid, q out, byte[] extendedTypeScratch) throws ParserException {
        uuid.P(8);
        uuid.j(extendedTypeScratch, 0, 16);
        if (Arrays.equals(extendedTypeScratch, J)) {
            y(uuid, 16, out);
        }
    }

    private void I(long atomEndPosition) throws ParserException {
        while (!this.f87494m.isEmpty() && this.f87494m.peek().f87442b == atomEndPosition) {
            n(this.f87494m.pop());
        }
        g();
    }

    private boolean J(k2.i input) throws IOException {
        if (this.f87500s == 0) {
            if (!input.c(this.f87493l.d(), 0, 8, true)) {
                return false;
            }
            this.f87500s = 8;
            this.f87493l.P(0);
            this.f87499r = this.f87493l.F();
            this.f87498q = this.f87493l.n();
        }
        long j11 = this.f87499r;
        if (j11 == 1) {
            input.readFully(this.f87493l.d(), 8, 8);
            this.f87500s += 8;
            this.f87499r = this.f87493l.I();
        } else if (j11 == 0) {
            long length = input.getLength();
            if (length == -1 && !this.f87494m.isEmpty()) {
                length = this.f87494m.peek().f87442b;
            }
            if (length != -1) {
                this.f87499r = (length - input.getPosition()) + ((long) this.f87500s);
            }
        }
        if (this.f87499r < this.f87500s) {
            throw ParserException.createForUnsupportedContainerFeature("Atom size less than header length (unsupported).");
        }
        long position = input.getPosition() - ((long) this.f87500s);
        int i11 = this.f87498q;
        if ((i11 == 1836019558 || i11 == 1835295092) && !this.H) {
            this.E.g(new w.b(this.f87505x, position));
            this.H = true;
        }
        if (this.f87498q == 1836019558) {
            int size = this.f87485d.size();
            for (int i12 = 0; i12 < size; i12++) {
                q qVar = this.f87485d.valueAt(i12).f87511b;
                qVar.f87581b = position;
                qVar.f87583d = position;
                qVar.f87582c = position;
            }
        }
        int i13 = this.f87498q;
        if (i13 == 1835295092) {
            this.f87507z = null;
            this.f87502u = position + this.f87499r;
            this.f87497p = 2;
            return true;
        }
        if (N(i13)) {
            long position2 = (input.getPosition() + this.f87499r) - 8;
            this.f87494m.push(new a.C0696a(this.f87498q, position2));
            if (this.f87499r == this.f87500s) {
                I(position2);
            } else {
                g();
            }
        } else if (O(this.f87498q)) {
            if (this.f87500s != 8) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom defines extended atom size (unsupported).");
            }
            long j12 = this.f87499r;
            if (j12 > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Leaf atom with length > 2147483647 (unsupported).");
            }
            d0 d0Var = new d0((int) j12);
            System.arraycopy(this.f87493l.d(), 0, d0Var.d(), 0, 8);
            this.f87501t = d0Var;
            this.f87497p = 1;
        } else {
            if (this.f87499r > 2147483647L) {
                throw ParserException.createForUnsupportedContainerFeature("Skipping atom with length > 2147483647 (unsupported).");
            }
            this.f87501t = null;
            this.f87497p = 1;
        }
        return true;
    }

    private void K(k2.i input) throws IOException {
        int i11 = ((int) this.f87499r) - this.f87500s;
        d0 d0Var = this.f87501t;
        if (d0Var != null) {
            input.readFully(d0Var.d(), 8, i11);
            p(new a.b(this.f87498q, d0Var), input.getPosition());
        } else {
            input.l(i11);
        }
        I(input.getPosition());
    }

    private void L(k2.i input) throws IOException {
        int size = this.f87485d.size();
        long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        b bVarValueAt = null;
        for (int i11 = 0; i11 < size; i11++) {
            q qVar = this.f87485d.valueAt(i11).f87511b;
            if (qVar.f87596q) {
                long j12 = qVar.f87583d;
                if (j12 < j11) {
                    bVarValueAt = this.f87485d.valueAt(i11);
                    j11 = j12;
                }
            }
        }
        if (bVarValueAt == null) {
            this.f87497p = 3;
            return;
        }
        int position = (int) (j11 - input.getPosition());
        if (position < 0) {
            throw ParserException.createForMalformedContainer("Offset to encryption data was negative.", null);
        }
        input.l(position);
        bVarValueAt.f87511b.b(input);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:593)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    private boolean M(k2.i iVar) throws IOException {
        int iE;
        b bVarJ = this.f87507z;
        Throwable th2 = null;
        if (bVarJ == null) {
            bVarJ = j(this.f87485d);
            if (bVarJ == null) {
                int position = (int) (this.f87502u - iVar.getPosition());
                if (position < 0) {
                    throw ParserException.createForMalformedContainer("Offset to end of mdat was negative.", null);
                }
                iVar.l(position);
                g();
                return false;
            }
            int iD = (int) (bVarJ.d() - iVar.getPosition());
            if (iD < 0) {
                s.h("FragmentedMp4Extractor", "Ignoring negative offset to sample data.");
                iD = 0;
            }
            iVar.l(iD);
            this.f87507z = bVarJ;
        }
        int i11 = 4;
        int i12 = 1;
        if (this.f87497p == 3) {
            int iF = bVarJ.f();
            this.A = iF;
            if (bVarJ.f87515f < bVarJ.f87518i) {
                iVar.l(iF);
                bVarJ.m();
                if (!bVarJ.h()) {
                    this.f87507z = null;
                }
                this.f87497p = 3;
                return true;
            }
            if (bVarJ.f87513d.f87599a.f87570g == 1) {
                this.A = iF - 8;
                iVar.l(8);
            }
            if ("audio/ac4".equals(bVarJ.f87513d.f87599a.f87569f.f4038q)) {
                this.B = bVarJ.i(this.A, 7);
                com.google.android.exoplayer2.audio.c.a(this.A, this.f87490i);
                bVarJ.f87510a.b(this.f87490i, 7);
                this.B += 7;
            } else {
                this.B = bVarJ.i(this.A, 0);
            }
            this.A += this.B;
            this.f87497p = 4;
            this.C = 0;
        }
        o oVar = bVarJ.f87513d.f87599a;
        y yVar = bVarJ.f87510a;
        long jE = bVarJ.e();
        o0 o0Var = this.f87491j;
        if (o0Var != null) {
            jE = o0Var.a(jE);
        }
        long j11 = jE;
        if (oVar.f87573j == 0) {
            while (true) {
                int i13 = this.B;
                int i14 = this.A;
                if (i13 >= i14) {
                    break;
                }
                this.B += yVar.e(iVar, i14 - i13, false);
            }
        } else {
            byte[] bArrD = this.f87487f.d();
            bArrD[0] = 0;
            bArrD[1] = 0;
            bArrD[2] = 0;
            int i15 = oVar.f87573j;
            int i16 = i15 + 1;
            int i17 = 4 - i15;
            while (this.B < this.A) {
                int i18 = this.C;
                if (i18 == 0) {
                    iVar.readFully(bArrD, i17, i16);
                    this.f87487f.P(0);
                    int iN = this.f87487f.n();
                    if (iN < i12) {
                        throw ParserException.createForMalformedContainer("Invalid NAL length", th2);
                    }
                    this.C = iN - 1;
                    this.f87486e.P(0);
                    yVar.b(this.f87486e, i11);
                    yVar.b(this.f87487f, i12);
                    this.D = (this.G.length <= 0 || !x.g(oVar.f87569f.f4038q, bArrD[i11])) ? 0 : i12;
                    this.B += 5;
                    this.A += i17;
                } else {
                    if (this.D) {
                        this.f87488g.L(i18);
                        iVar.readFully(this.f87488g.d(), 0, this.C);
                        yVar.b(this.f87488g, this.C);
                        iE = this.C;
                        int iK = x.k(this.f87488g.d(), this.f87488g.f());
                        this.f87488g.P(MediaMimeType.VIDEO_HEVC.equals(oVar.f87569f.f4038q) ? 1 : 0);
                        this.f87488g.O(iK);
                        k2.b.a(j11, this.f87488g, this.G);
                    } else {
                        iE = yVar.e(iVar, i18, false);
                    }
                    this.B += iE;
                    this.C -= iE;
                    th2 = null;
                    i11 = 4;
                    i12 = 1;
                }
            }
        }
        int iC = bVarJ.c();
        p pVarG = bVarJ.g();
        yVar.a(j11, iC, this.A, 0, pVarG != null ? pVarG.f87577c : null);
        s(j11);
        if (!bVarJ.h()) {
            this.f87507z = null;
        }
        this.f87497p = 3;
        return true;
    }

    private static boolean N(int atom) {
        return atom == 1836019574 || atom == 1953653099 || atom == 1835297121 || atom == 1835626086 || atom == 1937007212 || atom == 1836019558 || atom == 1953653094 || atom == 1836475768 || atom == 1701082227;
    }

    private static boolean O(int atom) {
        return atom == 1751411826 || atom == 1835296868 || atom == 1836476516 || atom == 1936286840 || atom == 1937011556 || atom == 1937011827 || atom == 1668576371 || atom == 1937011555 || atom == 1937011578 || atom == 1937013298 || atom == 1937007471 || atom == 1668232756 || atom == 1937011571 || atom == 1952867444 || atom == 1952868452 || atom == 1953196132 || atom == 1953654136 || atom == 1953658222 || atom == 1886614376 || atom == 1935763834 || atom == 1935763823 || atom == 1936027235 || atom == 1970628964 || atom == 1935828848 || atom == 1936158820 || atom == 1701606260 || atom == 1835362404 || atom == 1701671783;
    }

    private static int e(int value) throws ParserException {
        if (value >= 0) {
            return value;
        }
        StringBuilder sb2 = new StringBuilder(38);
        sb2.append("Unexpected negative value: ");
        sb2.append(value);
        throw ParserException.createForMalformedContainer(sb2.toString(), null);
    }

    private void g() {
        this.f87497p = 0;
        this.f87500s = 0;
    }

    private c h(SparseArray<c> defaultSampleValuesArray, int trackId) {
        return defaultSampleValuesArray.size() == 1 ? defaultSampleValuesArray.valueAt(0) : (c) com.google.android.exoplayer2.util.a.e(defaultSampleValuesArray.get(trackId));
    }

    @Nullable
    private static DrmInitData i(List<a.b> leafChildren) {
        int size = leafChildren.size();
        ArrayList arrayList = null;
        for (int i11 = 0; i11 < size; i11++) {
            a.b bVar = leafChildren.get(i11);
            if (bVar.f87441a == 1886614376) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                byte[] bArrD = bVar.f87445b.d();
                UUID uuidF = l.f(bArrD);
                if (uuidF == null) {
                    s.h("FragmentedMp4Extractor", "Skipped pssh atom (failed to extract uuid)");
                } else {
                    arrayList.add(new DrmInitData.SchemeData(uuidF, "video/mp4", bArrD));
                }
            }
        }
        if (arrayList == null) {
            return null;
        }
        return new DrmInitData(arrayList);
    }

    @Nullable
    private static b j(SparseArray<b> trackBundles) {
        int size = trackBundles.size();
        b bVar = null;
        long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        for (int i11 = 0; i11 < size; i11++) {
            b bVarValueAt = trackBundles.valueAt(i11);
            if ((bVarValueAt.f87521l || bVarValueAt.f87515f != bVarValueAt.f87513d.f87600b) && (!bVarValueAt.f87521l || bVarValueAt.f87517h != bVarValueAt.f87511b.f87584e)) {
                long jD = bVarValueAt.d();
                if (jD < j11) {
                    bVar = bVarValueAt;
                    j11 = jD;
                }
            }
        }
        return bVar;
    }

    private void k() {
        int i11;
        y[] yVarArr = new y[2];
        this.F = yVarArr;
        y yVar = this.f87496o;
        int i12 = 0;
        if (yVar != null) {
            yVarArr[0] = yVar;
            i11 = 1;
        } else {
            i11 = 0;
        }
        int i13 = 100;
        if ((this.f87482a & 4) != 0) {
            yVarArr[i11] = this.E.m(100, 5);
            i13 = 101;
            i11++;
        }
        y[] yVarArr2 = (y[]) s0.y0(this.F, i11);
        this.F = yVarArr2;
        for (y yVar2 : yVarArr2) {
            yVar2.d(K);
        }
        this.G = new y[this.f87484c.size()];
        while (i12 < this.G.length) {
            y yVarM = this.E.m(i13, 3);
            yVarM.d(this.f87484c.get(i12));
            this.G[i12] = yVarM;
            i12++;
            i13++;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ k2.h[] l() {
        return new k2.h[]{new g()};
    }

    private void n(a.C0696a container) throws ParserException {
        int i11 = container.f87441a;
        if (i11 == 1836019574) {
            r(container);
        } else if (i11 == 1836019558) {
            q(container);
        } else {
            if (this.f87494m.isEmpty()) {
                return;
            }
            this.f87494m.peek().d(container);
        }
    }

    private void o(d0 atom) {
        long jE0;
        String str;
        long jE02;
        String str2;
        long jF;
        long jA;
        if (this.F.length == 0) {
            return;
        }
        atom.P(8);
        int iC = r2.a.c(atom.n());
        if (iC == 0) {
            String str3 = (String) com.google.android.exoplayer2.util.a.e(atom.x());
            String str4 = (String) com.google.android.exoplayer2.util.a.e(atom.x());
            long jF2 = atom.F();
            jE0 = s0.E0(atom.F(), 1000000L, jF2);
            long j11 = this.f87506y;
            long j12 = j11 != -9223372036854775807L ? j11 + jE0 : -9223372036854775807L;
            str = str3;
            jE02 = s0.E0(atom.F(), 1000L, jF2);
            str2 = str4;
            jF = atom.F();
            jA = j12;
        } else {
            if (iC != 1) {
                StringBuilder sb2 = new StringBuilder(46);
                sb2.append("Skipping unsupported emsg version: ");
                sb2.append(iC);
                s.h("FragmentedMp4Extractor", sb2.toString());
                return;
            }
            long jF3 = atom.F();
            jA = s0.E0(atom.I(), 1000000L, jF3);
            long jE03 = s0.E0(atom.F(), 1000L, jF3);
            long jF4 = atom.F();
            str = (String) com.google.android.exoplayer2.util.a.e(atom.x());
            jE02 = jE03;
            jF = jF4;
            str2 = (String) com.google.android.exoplayer2.util.a.e(atom.x());
            jE0 = -9223372036854775807L;
        }
        byte[] bArr = new byte[atom.a()];
        atom.j(bArr, 0, atom.a());
        d0 d0Var = new d0(this.f87492k.a(new EventMessage(str, str2, jE02, jF, bArr)));
        int iA = d0Var.a();
        for (y yVar : this.F) {
            d0Var.P(0);
            yVar.b(d0Var, iA);
        }
        if (jA == -9223372036854775807L) {
            this.f87495n.addLast(new a(jE0, iA));
            this.f87503v += iA;
            return;
        }
        o0 o0Var = this.f87491j;
        if (o0Var != null) {
            jA = o0Var.a(jA);
        }
        for (y yVar2 : this.F) {
            yVar2.a(jA, 1, iA, 0, null);
        }
    }

    private void p(a.b leaf, long inputPosition) throws ParserException {
        if (!this.f87494m.isEmpty()) {
            this.f87494m.peek().e(leaf);
            return;
        }
        int i11 = leaf.f87441a;
        if (i11 != 1936286840) {
            if (i11 == 1701671783) {
                o(leaf.f87445b);
            }
        } else {
            Pair<Long, k2.c> pairA = A(leaf.f87445b, inputPosition);
            this.f87506y = ((Long) pairA.first).longValue();
            this.E.g((w) pairA.second);
            this.H = true;
        }
    }

    private void q(a.C0696a moof) throws ParserException {
        u(moof, this.f87485d, this.f87483b != null, this.f87482a, this.f87489h);
        DrmInitData drmInitDataI = i(moof.f87443c);
        if (drmInitDataI != null) {
            int size = this.f87485d.size();
            for (int i11 = 0; i11 < size; i11++) {
                this.f87485d.valueAt(i11).n(drmInitDataI);
            }
        }
        if (this.f87504w != -9223372036854775807L) {
            int size2 = this.f87485d.size();
            for (int i12 = 0; i12 < size2; i12++) {
                this.f87485d.valueAt(i12).l(this.f87504w);
            }
            this.f87504w = -9223372036854775807L;
        }
    }

    private void r(a.C0696a moov) throws ParserException {
        int i11 = 0;
        com.google.android.exoplayer2.util.a.h(this.f87483b == null, "Unexpected moov box.");
        DrmInitData drmInitDataI = i(moov.f87443c);
        a.C0696a c0696a = (a.C0696a) com.google.android.exoplayer2.util.a.e(moov.f(1836475768));
        SparseArray<c> sparseArray = new SparseArray<>();
        int size = c0696a.f87443c.size();
        long jT = -9223372036854775807L;
        for (int i12 = 0; i12 < size; i12++) {
            a.b bVar = c0696a.f87443c.get(i12);
            int i13 = bVar.f87441a;
            if (i13 == 1953654136) {
                Pair<Integer, c> pairE = E(bVar.f87445b);
                sparseArray.put(((Integer) pairE.first).intValue(), (c) pairE.second);
            } else if (i13 == 1835362404) {
                jT = t(bVar.f87445b);
            }
        }
        List<r> listZ = r2.b.z(moov, new k2.s(), jT, drmInitDataI, (this.f87482a & 16) != 0, false, new com.google.common.base.e() { // from class: r2.e
            @Override // com.google.common.base.e
            public final Object apply(Object obj) {
                return this.f87481a.m((o) obj);
            }
        });
        int size2 = listZ.size();
        if (this.f87485d.size() != 0) {
            com.google.android.exoplayer2.util.a.g(this.f87485d.size() == size2);
            while (i11 < size2) {
                r rVar = listZ.get(i11);
                o oVar = rVar.f87599a;
                this.f87485d.get(oVar.f87564a).j(rVar, h(sparseArray, oVar.f87564a));
                i11++;
            }
            return;
        }
        while (i11 < size2) {
            r rVar2 = listZ.get(i11);
            o oVar2 = rVar2.f87599a;
            this.f87485d.put(oVar2.f87564a, new b(this.E.m(i11, oVar2.f87565b), rVar2, h(sparseArray, oVar2.f87564a)));
            this.f87505x = Math.max(this.f87505x, oVar2.f87568e);
            i11++;
        }
        this.E.l();
    }

    private void s(long sampleTimeUs) {
        while (!this.f87495n.isEmpty()) {
            a aVarRemoveFirst = this.f87495n.removeFirst();
            this.f87503v -= aVarRemoveFirst.f87509b;
            long jA = aVarRemoveFirst.f87508a + sampleTimeUs;
            o0 o0Var = this.f87491j;
            if (o0Var != null) {
                jA = o0Var.a(jA);
            }
            for (y yVar : this.F) {
                yVar.a(jA, 1, aVarRemoveFirst.f87509b, this.f87503v, null);
            }
        }
    }

    private static long t(d0 mehd) {
        mehd.P(8);
        return r2.a.c(mehd.n()) == 0 ? mehd.F() : mehd.I();
    }

    private static void u(a.C0696a moof, SparseArray<b> trackBundles, boolean haveSideloadedTrack, int flags, byte[] extendedTypeScratch) throws ParserException {
        int size = moof.f87444d.size();
        for (int i11 = 0; i11 < size; i11++) {
            a.C0696a c0696a = moof.f87444d.get(i11);
            if (c0696a.f87441a == 1953653094) {
                D(c0696a, trackBundles, haveSideloadedTrack, flags, extendedTypeScratch);
            }
        }
    }

    private static void v(d0 saio, q out) throws ParserException {
        saio.P(8);
        int iN = saio.n();
        if ((r2.a.b(iN) & 1) == 1) {
            saio.Q(8);
        }
        int iH = saio.H();
        if (iH == 1) {
            out.f87583d += r2.a.c(iN) == 0 ? saio.F() : saio.I();
        } else {
            StringBuilder sb2 = new StringBuilder(40);
            sb2.append("Unexpected saio entry count: ");
            sb2.append(iH);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
    }

    private static void w(p encryptionBox, d0 saiz, q out) throws ParserException {
        int i11;
        int i12 = encryptionBox.f87578d;
        saiz.P(8);
        if ((r2.a.b(saiz.n()) & 1) == 1) {
            saiz.Q(8);
        }
        int iD = saiz.D();
        int iH = saiz.H();
        int i13 = out.f87585f;
        if (iH > i13) {
            StringBuilder sb2 = new StringBuilder(78);
            sb2.append("Saiz sample count ");
            sb2.append(iH);
            sb2.append(" is greater than fragment sample count");
            sb2.append(i13);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (iD == 0) {
            boolean[] zArr = out.f87593n;
            i11 = 0;
            for (int i14 = 0; i14 < iH; i14++) {
                int iD2 = saiz.D();
                i11 += iD2;
                zArr[i14] = iD2 > i12;
            }
        } else {
            i11 = (iD * iH) + 0;
            Arrays.fill(out.f87593n, 0, iH, iD > i12);
        }
        Arrays.fill(out.f87593n, iH, out.f87585f, false);
        if (i11 > 0) {
            out.d(i11);
        }
    }

    private static void x(a.C0696a traf, @Nullable String schemeType, q out) throws ParserException {
        byte[] bArr = null;
        d0 d0Var = null;
        d0 d0Var2 = null;
        for (int i11 = 0; i11 < traf.f87443c.size(); i11++) {
            a.b bVar = traf.f87443c.get(i11);
            d0 d0Var3 = bVar.f87445b;
            int i12 = bVar.f87441a;
            if (i12 == 1935828848) {
                d0Var3.P(12);
                if (d0Var3.n() == 1936025959) {
                    d0Var = d0Var3;
                }
            } else if (i12 == 1936158820) {
                d0Var3.P(12);
                if (d0Var3.n() == 1936025959) {
                    d0Var2 = d0Var3;
                }
            }
        }
        if (d0Var == null || d0Var2 == null) {
            return;
        }
        d0Var.P(8);
        int iC = r2.a.c(d0Var.n());
        d0Var.Q(4);
        if (iC == 1) {
            d0Var.Q(4);
        }
        if (d0Var.n() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sbgp != 1 (unsupported).");
        }
        d0Var2.P(8);
        int iC2 = r2.a.c(d0Var2.n());
        d0Var2.Q(4);
        if (iC2 == 1) {
            if (d0Var2.F() == 0) {
                throw ParserException.createForUnsupportedContainerFeature("Variable length description in sgpd found (unsupported)");
            }
        } else if (iC2 >= 2) {
            d0Var2.Q(4);
        }
        if (d0Var2.F() != 1) {
            throw ParserException.createForUnsupportedContainerFeature("Entry count in sgpd != 1 (unsupported).");
        }
        d0Var2.Q(1);
        int iD = d0Var2.D();
        int i13 = (iD & 240) >> 4;
        int i14 = iD & 15;
        boolean z11 = d0Var2.D() == 1;
        if (z11) {
            int iD2 = d0Var2.D();
            byte[] bArr2 = new byte[16];
            d0Var2.j(bArr2, 0, 16);
            if (iD2 == 0) {
                int iD3 = d0Var2.D();
                bArr = new byte[iD3];
                d0Var2.j(bArr, 0, iD3);
            }
            out.f87592m = true;
            out.f87594o = new p(z11, schemeType, iD2, bArr2, i13, i14, bArr);
        }
    }

    private static void y(d0 senc, int offset, q out) throws ParserException {
        senc.P(offset + 8);
        int iB = r2.a.b(senc.n());
        if ((iB & 1) != 0) {
            throw ParserException.createForUnsupportedContainerFeature("Overriding TrackEncryptionBox parameters is unsupported.");
        }
        boolean z11 = (iB & 2) != 0;
        int iH = senc.H();
        if (iH == 0) {
            Arrays.fill(out.f87593n, 0, out.f87585f, false);
            return;
        }
        int i11 = out.f87585f;
        if (iH == i11) {
            Arrays.fill(out.f87593n, 0, iH, z11);
            out.d(senc.a());
            out.a(senc);
        } else {
            StringBuilder sb2 = new StringBuilder(80);
            sb2.append("Senc sample count ");
            sb2.append(iH);
            sb2.append(" is different from fragment sample count");
            sb2.append(i11);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
    }

    private static void z(d0 senc, q out) throws ParserException {
        y(senc, 0, out);
    }

    @Override // k2.h
    public void a(long position, long timeUs) {
        int size = this.f87485d.size();
        for (int i11 = 0; i11 < size; i11++) {
            this.f87485d.valueAt(i11).k();
        }
        this.f87495n.clear();
        this.f87503v = 0;
        this.f87504w = timeUs;
        this.f87494m.clear();
        g();
    }

    @Override // k2.h
    public void b(k2.j output) {
        this.E = output;
        g();
        k();
        o oVar = this.f87483b;
        if (oVar != null) {
            this.f87485d.put(0, new b(output.m(0, oVar.f87565b), new r(this.f87483b, new long[0], new int[0], 0, new long[0], new int[0], 0L), new c(0, 0, 0, 0)));
            this.E.l();
        }
    }

    @Override // k2.h
    public boolean c(k2.i input) throws IOException {
        return n.b(input);
    }

    @Override // k2.h
    public int f(k2.i input, v seekPosition) throws IOException {
        while (true) {
            int i11 = this.f87497p;
            if (i11 != 0) {
                if (i11 == 1) {
                    K(input);
                } else if (i11 == 2) {
                    L(input);
                } else if (M(input)) {
                    return 0;
                }
            } else if (!J(input)) {
                return -1;
            }
        }
    }

    public g(int flags) {
        this(flags, null);
    }

    public g(int flags, @Nullable o0 timestampAdjuster) {
        this(flags, timestampAdjuster, null, Collections.emptyList());
    }

    public g(int flags, @Nullable o0 timestampAdjuster, @Nullable o sideloadedTrack, List<Format> closedCaptionFormats) {
        this(flags, timestampAdjuster, sideloadedTrack, closedCaptionFormats, null);
    }

    public g(int flags, @Nullable o0 timestampAdjuster, @Nullable o sideloadedTrack, List<Format> closedCaptionFormats, @Nullable y additionalEmsgTrackOutput) {
        this.f87482a = flags;
        this.f87491j = timestampAdjuster;
        this.f87483b = sideloadedTrack;
        this.f87484c = Collections.unmodifiableList(closedCaptionFormats);
        this.f87496o = additionalEmsgTrackOutput;
        this.f87492k = new x2.b();
        this.f87493l = new d0(16);
        this.f87486e = new d0(x.f6693a);
        this.f87487f = new d0(5);
        this.f87488g = new d0();
        byte[] bArr = new byte[16];
        this.f87489h = bArr;
        this.f87490i = new d0(bArr);
        this.f87494m = new ArrayDeque<>();
        this.f87495n = new ArrayDeque<>();
        this.f87485d = new SparseArray<>();
        this.f87505x = -9223372036854775807L;
        this.f87504w = -9223372036854775807L;
        this.f87506y = -9223372036854775807L;
        this.E = k2.j.f80524e4;
        this.F = new y[0];
        this.G = new y[0];
    }

    @Override // k2.h
    public void release() {
    }

    @Nullable
    protected o m(@Nullable o track) {
        return track;
    }
}
