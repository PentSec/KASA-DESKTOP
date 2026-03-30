package r2;

import android.util.Pair;
import androidx.annotation.Nullable;
import androidx.core.location.LocationRequestCompat;
import androidx.databinding.library.baseAdapters.BR;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.mp4.MdtaMetadataEntry;
import com.google.android.exoplayer2.metadata.mp4.SmtaMetadataEntry;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import com.google.android.exoplayer2.util.w;
import com.google.common.collect.ImmutableList;
import com.tplink.libtpappcommonmedia.bean.stream.MediaMimeType;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import r2.a;

/* JADX INFO: compiled from: AtomParsers.java */
/* JADX INFO: loaded from: classes.dex */
final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f87446a = s0.g0("OpusHead");

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f87447a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public int f87448b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f87449c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public long f87450d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final boolean f87451e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final d0 f87452f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        private final d0 f87453g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        private int f87454h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        private int f87455i;

        public a(d0 stsc, d0 chunkOffsets, boolean chunkOffsetsAreLongs) throws ParserException {
            this.f87453g = stsc;
            this.f87452f = chunkOffsets;
            this.f87451e = chunkOffsetsAreLongs;
            chunkOffsets.P(12);
            this.f87447a = chunkOffsets.H();
            stsc.P(12);
            this.f87455i = stsc.H();
            k2.k.a(stsc.n() == 1, "first_chunk must be 1");
            this.f87448b = -1;
        }

        public boolean a() {
            int i11 = this.f87448b + 1;
            this.f87448b = i11;
            if (i11 == this.f87447a) {
                return false;
            }
            this.f87450d = this.f87451e ? this.f87452f.I() : this.f87452f.F();
            if (this.f87448b == this.f87454h) {
                this.f87449c = this.f87453g.H();
                this.f87453g.Q(4);
                int i12 = this.f87455i - 1;
                this.f87455i = i12;
                this.f87454h = i12 > 0 ? this.f87453g.H() - 1 : -1;
            }
            return true;
        }
    }

    /* JADX INFO: renamed from: r2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AtomParsers.java */
    private interface InterfaceC0697b {
        int a();

        int b();

        int c();
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final p[] f87456a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        @Nullable
        public Format f87457b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public int f87458c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public int f87459d = 0;

        public c(int numberOfEntries) {
            this.f87456a = new p[numberOfEntries];
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class d implements InterfaceC0697b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f87460a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87461b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final d0 f87462c;

        public d(a.b stszAtom, Format trackFormat) {
            d0 d0Var = stszAtom.f87445b;
            this.f87462c = d0Var;
            d0Var.P(12);
            int iH = d0Var.H();
            if (MediaMimeType.AUDIO_RAW.equals(trackFormat.f4038q)) {
                int iX = s0.X(trackFormat.Q, trackFormat.M);
                if (iH == 0 || iH % iX != 0) {
                    StringBuilder sb2 = new StringBuilder(88);
                    sb2.append("Audio sample size mismatch. stsd sample size: ");
                    sb2.append(iX);
                    sb2.append(", stsz sample size: ");
                    sb2.append(iH);
                    s.h("AtomParsers", sb2.toString());
                    iH = iX;
                }
            }
            this.f87460a = iH == 0 ? -1 : iH;
            this.f87461b = d0Var.H();
        }

        @Override // r2.b.InterfaceC0697b
        public int a() {
            int i11 = this.f87460a;
            return i11 == -1 ? this.f87462c.H() : i11;
        }

        @Override // r2.b.InterfaceC0697b
        public int b() {
            return this.f87461b;
        }

        @Override // r2.b.InterfaceC0697b
        public int c() {
            return this.f87460a;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    static final class e implements InterfaceC0697b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final d0 f87463a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f87464b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f87465c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private int f87466d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private int f87467e;

        public e(a.b stz2Atom) {
            d0 d0Var = stz2Atom.f87445b;
            this.f87463a = d0Var;
            d0Var.P(12);
            this.f87465c = d0Var.H() & 255;
            this.f87464b = d0Var.H();
        }

        @Override // r2.b.InterfaceC0697b
        public int a() {
            int i11 = this.f87465c;
            if (i11 == 8) {
                return this.f87463a.D();
            }
            if (i11 == 16) {
                return this.f87463a.J();
            }
            int i12 = this.f87466d;
            this.f87466d = i12 + 1;
            if (i12 % 2 != 0) {
                return this.f87467e & 15;
            }
            int iD = this.f87463a.D();
            this.f87467e = iD;
            return (iD & 240) >> 4;
        }

        @Override // r2.b.InterfaceC0697b
        public int b() {
            return this.f87464b;
        }

        @Override // r2.b.InterfaceC0697b
        public int c() {
            return -1;
        }
    }

    /* JADX INFO: compiled from: AtomParsers.java */
    private static final class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f87468a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final long f87469b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f87470c;

        public f(int id2, long duration, int rotationDegrees) {
            this.f87468a = id2;
            this.f87469b = duration;
            this.f87470c = rotationDegrees;
        }
    }

    public static Pair<Metadata, Metadata> A(a.b udtaAtom) {
        d0 d0Var = udtaAtom.f87445b;
        d0Var.P(8);
        Metadata metadataB = null;
        Metadata metadataT = null;
        while (d0Var.a() >= 8) {
            int iE = d0Var.e();
            int iN = d0Var.n();
            int iN2 = d0Var.n();
            if (iN2 == 1835365473) {
                d0Var.P(iE);
                metadataB = B(d0Var, iE + iN);
            } else if (iN2 == 1936553057) {
                d0Var.P(iE);
                metadataT = t(d0Var, iE + iN);
            }
            d0Var.P(iE + iN);
        }
        return Pair.create(metadataB, metadataT);
    }

    @Nullable
    private static Metadata B(d0 meta, int limit) {
        meta.Q(8);
        d(meta);
        while (meta.e() < limit) {
            int iE = meta.e();
            int iN = meta.n();
            if (meta.n() == 1768715124) {
                meta.P(iE);
                return k(meta, iE + iN);
            }
            meta.P(iE + iN);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:108:0x0197 A[PHI: r3
  0x0197: PHI (r3v34 int) = (r3v33 int), (r3v35 int) binds: [B:102:0x018b, B:105:0x0190] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void C(com.google.android.exoplayer2.util.d0 r20, int r21, int r22, int r23, int r24, int r25, @androidx.annotation.Nullable com.google.android.exoplayer2.drm.DrmInitData r26, r2.b.c r27, int r28) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 617
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.b.C(com.google.android.exoplayer2.util.d0, int, int, int, int, int, com.google.android.exoplayer2.drm.DrmInitData, r2.b$c, int):void");
    }

    private static boolean a(long[] timestamps, long duration, long editStartTime, long editEndTime) {
        int length = timestamps.length - 1;
        return timestamps[0] <= editStartTime && editStartTime < timestamps[s0.q(4, 0, length)] && timestamps[s0.q(timestamps.length - 4, 0, length)] < editEndTime && editEndTime <= duration;
    }

    private static int b(d0 parent, int position, int size) throws ParserException {
        int iE = parent.e();
        while (iE - position < size) {
            parent.P(iE);
            int iN = parent.n();
            k2.k.a(iN > 0, "childAtomSize must be positive");
            if (parent.n() == 1702061171) {
                return iE;
            }
            iE += iN;
        }
        return -1;
    }

    private static int c(int hdlr) {
        if (hdlr == 1936684398) {
            return 1;
        }
        if (hdlr == 1986618469) {
            return 2;
        }
        if (hdlr == 1952807028 || hdlr == 1935832172 || hdlr == 1937072756 || hdlr == 1668047728) {
            return 3;
        }
        return hdlr == 1835365473 ? 5 : -1;
    }

    public static void d(d0 meta) {
        int iE = meta.e();
        meta.Q(4);
        if (meta.n() != 1751411826) {
            iE += 4;
        }
        meta.P(iE);
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x0152  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static void e(com.google.android.exoplayer2.util.d0 r20, int r21, int r22, int r23, int r24, java.lang.String r25, boolean r26, @androidx.annotation.Nullable com.google.android.exoplayer2.drm.DrmInitData r27, r2.b.c r28, int r29) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 772
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.b.e(com.google.android.exoplayer2.util.d0, int, int, int, int, java.lang.String, boolean, com.google.android.exoplayer2.drm.DrmInitData, r2.b$c, int):void");
    }

    @Nullable
    static Pair<Integer, p> f(d0 parent, int position, int size) throws ParserException {
        int i11 = position + 8;
        int i12 = -1;
        int i13 = 0;
        String strA = null;
        Integer numValueOf = null;
        while (i11 - position < size) {
            parent.P(i11);
            int iN = parent.n();
            int iN2 = parent.n();
            if (iN2 == 1718775137) {
                numValueOf = Integer.valueOf(parent.n());
            } else if (iN2 == 1935894637) {
                parent.Q(4);
                strA = parent.A(4);
            } else if (iN2 == 1935894633) {
                i12 = i11;
                i13 = iN;
            }
            i11 += iN;
        }
        if (!"cenc".equals(strA) && !"cbc1".equals(strA) && !"cens".equals(strA) && !"cbcs".equals(strA)) {
            return null;
        }
        k2.k.a(numValueOf != null, "frma atom is mandatory");
        k2.k.a(i12 != -1, "schi atom is mandatory");
        p pVarS = s(parent, i12, i13, strA);
        k2.k.a(pVarS != null, "tenc atom is mandatory");
        return Pair.create(numValueOf, (p) s0.j(pVarS));
    }

    @Nullable
    private static Pair<long[], long[]> g(a.C0696a edtsAtom) {
        a.b bVarG = edtsAtom.g(1701606260);
        if (bVarG == null) {
            return null;
        }
        d0 d0Var = bVarG.f87445b;
        d0Var.P(8);
        int iC = r2.a.c(d0Var.n());
        int iH = d0Var.H();
        long[] jArr = new long[iH];
        long[] jArr2 = new long[iH];
        for (int i11 = 0; i11 < iH; i11++) {
            jArr[i11] = iC == 1 ? d0Var.I() : d0Var.F();
            jArr2[i11] = iC == 1 ? d0Var.w() : d0Var.n();
            if (d0Var.z() != 1) {
                throw new IllegalArgumentException("Unsupported media rate.");
            }
            d0Var.Q(2);
        }
        return Pair.create(jArr, jArr2);
    }

    private static Pair<String, byte[]> h(d0 parent, int position) {
        parent.P(position + 8 + 4);
        parent.Q(1);
        i(parent);
        parent.Q(2);
        int iD = parent.D();
        if ((iD & 128) != 0) {
            parent.Q(2);
        }
        if ((iD & 64) != 0) {
            parent.Q(parent.J());
        }
        if ((iD & 32) != 0) {
            parent.Q(2);
        }
        parent.Q(1);
        i(parent);
        String strH = w.h(parent.D());
        if (MediaMimeType.AUDIO_MPEG.equals(strH) || "audio/vnd.dts".equals(strH) || "audio/vnd.dts.hd".equals(strH)) {
            return Pair.create(strH, null);
        }
        parent.Q(12);
        parent.Q(1);
        int i11 = i(parent);
        byte[] bArr = new byte[i11];
        parent.j(bArr, 0, i11);
        return Pair.create(strH, bArr);
    }

    private static int i(d0 data) {
        int iD = data.D();
        int i11 = iD & BR.liveTagVisible;
        while ((iD & 128) == 128) {
            iD = data.D();
            i11 = (i11 << 7) | (iD & BR.liveTagVisible);
        }
        return i11;
    }

    private static int j(d0 hdlr) {
        hdlr.P(16);
        return hdlr.n();
    }

    @Nullable
    private static Metadata k(d0 ilst, int limit) {
        ilst.Q(8);
        ArrayList arrayList = new ArrayList();
        while (ilst.e() < limit) {
            Metadata.Entry entryC = h.c(ilst);
            if (entryC != null) {
                arrayList.add(entryC);
            }
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static Pair<Long, String> l(d0 mdhd) {
        mdhd.P(8);
        int iC = r2.a.c(mdhd.n());
        mdhd.Q(iC == 0 ? 8 : 16);
        long jF = mdhd.F();
        mdhd.Q(iC == 0 ? 4 : 8);
        int iJ = mdhd.J();
        StringBuilder sb2 = new StringBuilder(3);
        sb2.append((char) (((iJ >> 10) & 31) + 96));
        sb2.append((char) (((iJ >> 5) & 31) + 96));
        sb2.append((char) ((iJ & 31) + 96));
        return Pair.create(Long.valueOf(jF), sb2.toString());
    }

    @Nullable
    public static Metadata m(a.C0696a meta) {
        a.b bVarG = meta.g(1751411826);
        a.b bVarG2 = meta.g(1801812339);
        a.b bVarG3 = meta.g(1768715124);
        if (bVarG == null || bVarG2 == null || bVarG3 == null || j(bVarG.f87445b) != 1835299937) {
            return null;
        }
        d0 d0Var = bVarG2.f87445b;
        d0Var.P(12);
        int iN = d0Var.n();
        String[] strArr = new String[iN];
        for (int i11 = 0; i11 < iN; i11++) {
            int iN2 = d0Var.n();
            d0Var.Q(4);
            strArr[i11] = d0Var.A(iN2 - 8);
        }
        d0 d0Var2 = bVarG3.f87445b;
        d0Var2.P(8);
        ArrayList arrayList = new ArrayList();
        while (d0Var2.a() > 8) {
            int iE = d0Var2.e();
            int iN3 = d0Var2.n();
            int iN4 = d0Var2.n() - 1;
            if (iN4 < 0 || iN4 >= iN) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("Skipped metadata with unknown key index: ");
                sb2.append(iN4);
                s.h("AtomParsers", sb2.toString());
            } else {
                MdtaMetadataEntry mdtaMetadataEntryF = h.f(d0Var2, iE + iN3, strArr[iN4]);
                if (mdtaMetadataEntryF != null) {
                    arrayList.add(mdtaMetadataEntryF);
                }
            }
            d0Var2.P(iE + iN3);
        }
        if (arrayList.isEmpty()) {
            return null;
        }
        return new Metadata(arrayList);
    }

    private static void n(d0 parent, int atomType, int position, int trackId, c out) {
        parent.P(position + 8 + 8);
        if (atomType == 1835365492) {
            parent.x();
            String strX = parent.x();
            if (strX != null) {
                out.f87457b = new Format.b().R(trackId).e0(strX).E();
            }
        }
    }

    private static long o(d0 mvhd) {
        mvhd.P(8);
        mvhd.Q(r2.a.c(mvhd.n()) != 0 ? 16 : 8);
        return mvhd.F();
    }

    private static float p(d0 parent, int position) {
        parent.P(position + 8);
        return parent.H() / parent.H();
    }

    @Nullable
    private static byte[] q(d0 parent, int position, int size) {
        int i11 = position + 8;
        while (i11 - position < size) {
            parent.P(i11);
            int iN = parent.n();
            if (parent.n() == 1886547818) {
                return Arrays.copyOfRange(parent.d(), i11, iN + i11);
            }
            i11 += iN;
        }
        return null;
    }

    @Nullable
    private static Pair<Integer, p> r(d0 parent, int position, int size) throws ParserException {
        Pair<Integer, p> pairF;
        int iE = parent.e();
        while (iE - position < size) {
            parent.P(iE);
            int iN = parent.n();
            k2.k.a(iN > 0, "childAtomSize must be positive");
            if (parent.n() == 1936289382 && (pairF = f(parent, iE, iN)) != null) {
                return pairF;
            }
            iE += iN;
        }
        return null;
    }

    @Nullable
    private static p s(d0 parent, int position, int size, String schemeType) {
        int i11;
        int i12;
        int i13 = position + 8;
        while (true) {
            byte[] bArr = null;
            if (i13 - position >= size) {
                return null;
            }
            parent.P(i13);
            int iN = parent.n();
            if (parent.n() == 1952804451) {
                int iC = r2.a.c(parent.n());
                parent.Q(1);
                if (iC == 0) {
                    parent.Q(1);
                    i12 = 0;
                    i11 = 0;
                } else {
                    int iD = parent.D();
                    i11 = iD & 15;
                    i12 = (iD & 240) >> 4;
                }
                boolean z11 = parent.D() == 1;
                int iD2 = parent.D();
                byte[] bArr2 = new byte[16];
                parent.j(bArr2, 0, 16);
                if (z11 && iD2 == 0) {
                    int iD3 = parent.D();
                    bArr = new byte[iD3];
                    parent.j(bArr, 0, iD3);
                }
                return new p(z11, schemeType, iD2, bArr2, i12, i11, bArr);
            }
            i13 += iN;
        }
    }

    @Nullable
    private static Metadata t(d0 smta, int limit) {
        smta.Q(12);
        while (smta.e() < limit) {
            int iE = smta.e();
            int iN = smta.n();
            if (smta.n() == 1935766900) {
                if (iN < 14) {
                    return null;
                }
                smta.Q(5);
                int iD = smta.D();
                if (iD != 12 && iD != 13) {
                    return null;
                }
                float f11 = iD == 12 ? 240.0f : 120.0f;
                smta.Q(1);
                return new Metadata(new SmtaMetadataEntry(f11, smta.D()));
            }
            smta.P(iE + iN);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:106:0x0249  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0251  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x0254  */
    /* JADX WARN: Removed duplicated region for block: B:149:0x03bd  */
    /* JADX WARN: Removed duplicated region for block: B:150:0x03bf  */
    /* JADX WARN: Removed duplicated region for block: B:154:0x03d7  */
    /* JADX WARN: Removed duplicated region for block: B:172:0x043b  */
    /* JADX WARN: Removed duplicated region for block: B:175:0x0440  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x0443  */
    /* JADX WARN: Removed duplicated region for block: B:178:0x0446  */
    /* JADX WARN: Removed duplicated region for block: B:179:0x0449  */
    /* JADX WARN: Removed duplicated region for block: B:181:0x044d  */
    /* JADX WARN: Removed duplicated region for block: B:183:0x0451  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0454  */
    /* JADX WARN: Removed duplicated region for block: B:188:0x0460  */
    /* JADX WARN: Removed duplicated region for block: B:207:0x0430 A[EDGE_INSN: B:207:0x0430->B:169:0x0430 BREAK  A[LOOP:2: B:152:0x03d2->B:168:0x0428], SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static r2.r u(r2.o r37, r2.a.C0696a r38, k2.s r39) throws com.google.android.exoplayer2.ParserException {
        /*
            Method dump skipped, instruction units count: 1306
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: r2.b.u(r2.o, r2.a$a, k2.s):r2.r");
    }

    private static c v(d0 stsd, int trackId, int rotationDegrees, String language, @Nullable DrmInitData drmInitData, boolean isQuickTime) throws ParserException {
        int i11;
        stsd.P(12);
        int iN = stsd.n();
        c cVar = new c(iN);
        for (int i12 = 0; i12 < iN; i12++) {
            int iE = stsd.e();
            int iN2 = stsd.n();
            k2.k.a(iN2 > 0, "childAtomSize must be positive");
            int iN3 = stsd.n();
            if (iN3 == 1635148593 || iN3 == 1635148595 || iN3 == 1701733238 || iN3 == 1831958048 || iN3 == 1836070006 || iN3 == 1752589105 || iN3 == 1751479857 || iN3 == 1932670515 || iN3 == 1211250227 || iN3 == 1987063864 || iN3 == 1987063865 || iN3 == 1635135537 || iN3 == 1685479798 || iN3 == 1685479729 || iN3 == 1685481573 || iN3 == 1685481521) {
                i11 = iE;
                C(stsd, iN3, i11, iN2, trackId, rotationDegrees, drmInitData, cVar, i12);
            } else if (iN3 == 1836069985 || iN3 == 1701733217 || iN3 == 1633889587 || iN3 == 1700998451 || iN3 == 1633889588 || iN3 == 1685353315 || iN3 == 1685353317 || iN3 == 1685353320 || iN3 == 1685353324 || iN3 == 1685353336 || iN3 == 1935764850 || iN3 == 1935767394 || iN3 == 1819304813 || iN3 == 1936684916 || iN3 == 1953984371 || iN3 == 778924082 || iN3 == 778924083 || iN3 == 1835557169 || iN3 == 1835560241 || iN3 == 1634492771 || iN3 == 1634492791 || iN3 == 1970037111 || iN3 == 1332770163 || iN3 == 1716281667) {
                i11 = iE;
                e(stsd, iN3, iE, iN2, trackId, language, isQuickTime, drmInitData, cVar, i12);
            } else {
                if (iN3 == 1414810956 || iN3 == 1954034535 || iN3 == 2004251764 || iN3 == 1937010800 || iN3 == 1664495672) {
                    w(stsd, iN3, iE, iN2, trackId, language, cVar);
                } else if (iN3 == 1835365492) {
                    n(stsd, iN3, iE, trackId, cVar);
                } else if (iN3 == 1667329389) {
                    cVar.f87457b = new Format.b().R(trackId).e0("application/x-camera-motion").E();
                }
                i11 = iE;
            }
            stsd.P(i11 + iN2);
        }
        return cVar;
    }

    private static void w(d0 parent, int atomType, int position, int atomSize, int trackId, String language, c out) {
        parent.P(position + 8 + 8);
        String str = "application/ttml+xml";
        ImmutableList immutableListOf = null;
        long j11 = LocationRequestCompat.PASSIVE_INTERVAL;
        if (atomType != 1414810956) {
            if (atomType == 1954034535) {
                int i11 = (atomSize - 8) - 8;
                byte[] bArr = new byte[i11];
                parent.j(bArr, 0, i11);
                immutableListOf = ImmutableList.of(bArr);
                str = "application/x-quicktime-tx3g";
            } else if (atomType == 2004251764) {
                str = "application/x-mp4-vtt";
            } else if (atomType == 1937010800) {
                j11 = 0;
            } else {
                if (atomType != 1664495672) {
                    throw new IllegalStateException();
                }
                out.f87459d = 1;
                str = "application/x-mp4-cea-608";
            }
        }
        out.f87457b = new Format.b().R(trackId).e0(str).V(language).i0(j11).T(immutableListOf).E();
    }

    private static f x(d0 tkhd) {
        boolean z11;
        tkhd.P(8);
        int iC = r2.a.c(tkhd.n());
        tkhd.Q(iC == 0 ? 8 : 16);
        int iN = tkhd.n();
        tkhd.Q(4);
        int iE = tkhd.e();
        int i11 = iC == 0 ? 4 : 8;
        int i12 = 0;
        int i13 = 0;
        while (true) {
            if (i13 >= i11) {
                z11 = true;
                break;
            }
            if (tkhd.d()[iE + i13] != -1) {
                z11 = false;
                break;
            }
            i13++;
        }
        long j11 = -9223372036854775807L;
        if (z11) {
            tkhd.Q(i11);
        } else {
            long jF = iC == 0 ? tkhd.F() : tkhd.I();
            if (jF != 0) {
                j11 = jF;
            }
        }
        tkhd.Q(16);
        int iN2 = tkhd.n();
        int iN3 = tkhd.n();
        tkhd.Q(4);
        int iN4 = tkhd.n();
        int iN5 = tkhd.n();
        if (iN2 == 0 && iN3 == 65536 && iN4 == -65536 && iN5 == 0) {
            i12 = 90;
        } else if (iN2 == 0 && iN3 == -65536 && iN4 == 65536 && iN5 == 0) {
            i12 = SubsamplingScaleImageView.ORIENTATION_270;
        } else if (iN2 == -65536 && iN3 == 0 && iN4 == 0 && iN5 == -65536) {
            i12 = 180;
        }
        return new f(iN, j11, i12);
    }

    @Nullable
    private static o y(a.C0696a trak, a.b mvhd, long duration, @Nullable DrmInitData drmInitData, boolean ignoreEditLists, boolean isQuickTime) throws ParserException {
        a.b bVar;
        long j11;
        long[] jArr;
        long[] jArr2;
        a.C0696a c0696aF;
        Pair<long[], long[]> pairG;
        a.C0696a c0696a = (a.C0696a) com.google.android.exoplayer2.util.a.e(trak.f(1835297121));
        int iC = c(j(((a.b) com.google.android.exoplayer2.util.a.e(c0696a.g(1751411826))).f87445b));
        if (iC == -1) {
            return null;
        }
        f fVarX = x(((a.b) com.google.android.exoplayer2.util.a.e(trak.g(1953196132))).f87445b);
        if (duration == -9223372036854775807L) {
            bVar = mvhd;
            j11 = fVarX.f87469b;
        } else {
            bVar = mvhd;
            j11 = duration;
        }
        long jO = o(bVar.f87445b);
        long jE0 = j11 != -9223372036854775807L ? s0.E0(j11, 1000000L, jO) : -9223372036854775807L;
        a.C0696a c0696a2 = (a.C0696a) com.google.android.exoplayer2.util.a.e(((a.C0696a) com.google.android.exoplayer2.util.a.e(c0696a.f(1835626086))).f(1937007212));
        Pair<Long, String> pairL = l(((a.b) com.google.android.exoplayer2.util.a.e(c0696a.g(1835296868))).f87445b);
        c cVarV = v(((a.b) com.google.android.exoplayer2.util.a.e(c0696a2.g(1937011556))).f87445b, fVarX.f87468a, fVarX.f87470c, (String) pairL.second, drmInitData, isQuickTime);
        if (ignoreEditLists || (c0696aF = trak.f(1701082227)) == null || (pairG = g(c0696aF)) == null) {
            jArr = null;
            jArr2 = null;
        } else {
            long[] jArr3 = (long[]) pairG.first;
            jArr2 = (long[]) pairG.second;
            jArr = jArr3;
        }
        if (cVarV.f87457b == null) {
            return null;
        }
        return new o(fVarX.f87468a, iC, ((Long) pairL.first).longValue(), jO, jE0, cVarV.f87457b, cVarV.f87459d, cVarV.f87456a, cVarV.f87458c, jArr, jArr2);
    }

    public static List<r> z(a.C0696a moov, k2.s gaplessInfoHolder, long duration, @Nullable DrmInitData drmInitData, boolean ignoreEditLists, boolean isQuickTime, com.google.common.base.e<o, o> modifyTrackFunction) throws ParserException {
        o oVarApply;
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < moov.f87444d.size(); i11++) {
            a.C0696a c0696a = moov.f87444d.get(i11);
            if (c0696a.f87441a == 1953653099 && (oVarApply = modifyTrackFunction.apply(y(c0696a, (a.b) com.google.android.exoplayer2.util.a.e(moov.g(1836476516)), duration, drmInitData, ignoreEditLists, isQuickTime))) != null) {
                arrayList.add(u(oVarApply, (a.C0696a) com.google.android.exoplayer2.util.a.e(((a.C0696a) com.google.android.exoplayer2.util.a.e(((a.C0696a) com.google.android.exoplayer2.util.a.e(c0696a.f(1835297121))).f(1835626086))).f(1937007212)), gaplessInfoHolder));
            }
        }
        return arrayList;
    }
}
