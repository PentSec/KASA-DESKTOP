package z2;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.ApicFrame;
import com.google.android.exoplayer2.metadata.id3.BinaryFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterFrame;
import com.google.android.exoplayer2.metadata.id3.ChapterTocFrame;
import com.google.android.exoplayer2.metadata.id3.CommentFrame;
import com.google.android.exoplayer2.metadata.id3.GeobFrame;
import com.google.android.exoplayer2.metadata.id3.Id3Frame;
import com.google.android.exoplayer2.metadata.id3.MlltFrame;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.metadata.id3.TextInformationFrame;
import com.google.android.exoplayer2.metadata.id3.UrlLinkFrame;
import com.google.android.exoplayer2.util.c0;
import com.google.android.exoplayer2.util.d0;
import com.google.android.exoplayer2.util.s;
import com.google.android.exoplayer2.util.s0;
import java.io.UnsupportedEncodingException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import v2.c;
import v2.e;

/* JADX INFO: compiled from: Id3Decoder.java */
/* JADX INFO: loaded from: classes.dex */
public final class b extends e {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final a f93528b = new a() { // from class: z2.a
        @Override // z2.b.a
        public final boolean a(int i11, int i12, int i13, int i14, int i15) {
            return b.z(i11, i12, i13, i14, i15);
        }
    };

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    @Nullable
    private final a f93529a;

    /* JADX INFO: compiled from: Id3Decoder.java */
    public interface a {
        boolean a(int majorVersion, int id02, int id1, int id2, int id3);
    }

    /* JADX INFO: renamed from: z2.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: Id3Decoder.java */
    private static final class C0819b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final int f93530a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final boolean f93531b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f93532c;

        public C0819b(int majorVersion, boolean isUnsynchronized, int framesSize) {
            this.f93530a = majorVersion;
            this.f93531b = isUnsynchronized;
            this.f93532c = framesSize;
        }
    }

    public b() {
        this(null);
    }

    private static int A(d0 data, int length) {
        byte[] bArrD = data.d();
        int iE = data.e();
        int i11 = iE;
        while (true) {
            int i12 = i11 + 1;
            if (i12 >= iE + length) {
                return length;
            }
            if ((bArrD[i11] & 255) == 255 && bArrD[i12] == 0) {
                System.arraycopy(bArrD, i11 + 2, bArrD, i12, (length - (i11 - iE)) - 2);
                length--;
            }
            i11 = i12;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x0079 A[PHI: r3
  0x0079: PHI (r3v16 int) = (r3v5 int), (r3v19 int) binds: [B:40:0x0086, B:31:0x0076] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static boolean B(com.google.android.exoplayer2.util.d0 r18, int r19, int r20, boolean r21) {
        /*
            r1 = r18
            r0 = r19
            int r2 = r18.e()
        L8:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> Laf
            r4 = 1
            r5 = r20
            if (r3 < r5) goto Lab
            r3 = 3
            r6 = 0
            if (r0 < r3) goto L22
            int r7 = r18.n()     // Catch: java.lang.Throwable -> Laf
            long r8 = r18.F()     // Catch: java.lang.Throwable -> Laf
            int r10 = r18.J()     // Catch: java.lang.Throwable -> Laf
            goto L2c
        L22:
            int r7 = r18.G()     // Catch: java.lang.Throwable -> Laf
            int r8 = r18.G()     // Catch: java.lang.Throwable -> Laf
            long r8 = (long) r8
            r10 = r6
        L2c:
            r11 = 0
            if (r7 != 0) goto L3a
            int r7 = (r8 > r11 ? 1 : (r8 == r11 ? 0 : -1))
            if (r7 != 0) goto L3a
            if (r10 != 0) goto L3a
            r1.P(r2)
            return r4
        L3a:
            r7 = 4
            if (r0 != r7) goto L6b
            if (r21 != 0) goto L6b
            r13 = 8421504(0x808080, double:4.160776E-317)
            long r13 = r13 & r8
            int r11 = (r13 > r11 ? 1 : (r13 == r11 ? 0 : -1))
            if (r11 == 0) goto L4b
            r1.P(r2)
            return r6
        L4b:
            r11 = 255(0xff, double:1.26E-321)
            long r13 = r8 & r11
            r15 = 8
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 7
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 16
            long r15 = r8 >> r15
            long r15 = r15 & r11
            r17 = 14
            long r15 = r15 << r17
            long r13 = r13 | r15
            r15 = 24
            long r8 = r8 >> r15
            long r8 = r8 & r11
            r11 = 21
            long r8 = r8 << r11
            long r8 = r8 | r13
        L6b:
            if (r0 != r7) goto L7b
            r3 = r10 & 64
            if (r3 == 0) goto L73
            r3 = r4
            goto L74
        L73:
            r3 = r6
        L74:
            r7 = r10 & 1
            if (r7 == 0) goto L79
            goto L8b
        L79:
            r4 = r6
            goto L8b
        L7b:
            if (r0 != r3) goto L89
            r3 = r10 & 32
            if (r3 == 0) goto L83
            r3 = r4
            goto L84
        L83:
            r3 = r6
        L84:
            r7 = r10 & 128(0x80, float:1.8E-43)
            if (r7 == 0) goto L79
            goto L8b
        L89:
            r3 = r6
            r4 = r3
        L8b:
            if (r4 == 0) goto L8f
            int r3 = r3 + 4
        L8f:
            long r3 = (long) r3
            int r3 = (r8 > r3 ? 1 : (r8 == r3 ? 0 : -1))
            if (r3 >= 0) goto L98
            r1.P(r2)
            return r6
        L98:
            int r3 = r18.a()     // Catch: java.lang.Throwable -> Laf
            long r3 = (long) r3
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 >= 0) goto La5
            r1.P(r2)
            return r6
        La5:
            int r3 = (int) r8
            r1.Q(r3)     // Catch: java.lang.Throwable -> Laf
            goto L8
        Lab:
            r1.P(r2)
            return r4
        Laf:
            r0 = move-exception
            r1.P(r2)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.b.B(com.google.android.exoplayer2.util.d0, int, int, boolean):boolean");
    }

    private static byte[] d(byte[] data, int from, int to2) {
        return to2 <= from ? s0.f6674f : Arrays.copyOfRange(data, from, to2);
    }

    private static ApicFrame f(d0 id3Data, int frameSize, int majorVersion) throws UnsupportedEncodingException {
        int iY;
        String strConcat;
        int iD = id3Data.D();
        String strV = v(iD);
        int i11 = frameSize - 1;
        byte[] bArr = new byte[i11];
        id3Data.j(bArr, 0, i11);
        if (majorVersion == 2) {
            String strValueOf = String.valueOf(com.google.common.base.a.e(new String(bArr, 0, 3, "ISO-8859-1")));
            strConcat = strValueOf.length() != 0 ? "image/".concat(strValueOf) : new String("image/");
            if ("image/jpg".equals(strConcat)) {
                strConcat = "image/jpeg";
            }
            iY = 2;
        } else {
            iY = y(bArr, 0);
            String strE = com.google.common.base.a.e(new String(bArr, 0, iY, "ISO-8859-1"));
            if (strE.indexOf(47) != -1) {
                strConcat = strE;
            } else if (strE.length() != 0) {
                strConcat = "image/".concat(strE);
            } else {
                strE = new String("image/");
                strConcat = strE;
            }
        }
        int i12 = bArr[iY + 1] & 255;
        int i13 = iY + 2;
        int iX = x(bArr, i13, iD);
        return new ApicFrame(strConcat, new String(bArr, i13, iX - i13, strV), i12, d(bArr, iX + u(iD), i11));
    }

    private static BinaryFrame g(d0 id3Data, int frameSize, String id2) {
        byte[] bArr = new byte[frameSize];
        id3Data.j(bArr, 0, frameSize);
        return new BinaryFrame(id2, bArr);
    }

    private static ChapterFrame h(d0 id3Data, int frameSize, int majorVersion, boolean unsignedIntFrameSizeHack, int frameHeaderSize, @Nullable a framePredicate) throws UnsupportedEncodingException {
        int iE = id3Data.e();
        int iY = y(id3Data.d(), iE);
        String str = new String(id3Data.d(), iE, iY - iE, "ISO-8859-1");
        id3Data.P(iY + 1);
        int iN = id3Data.n();
        int iN2 = id3Data.n();
        long jF = id3Data.F();
        long j11 = jF == 4294967295L ? -1L : jF;
        long jF2 = id3Data.F();
        long j12 = jF2 == 4294967295L ? -1L : jF2;
        ArrayList arrayList = new ArrayList();
        int i11 = iE + frameSize;
        while (id3Data.e() < i11) {
            Id3Frame id3FrameK = k(majorVersion, id3Data, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterFrame(str, iN, iN2, j11, j12, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    private static ChapterTocFrame i(d0 id3Data, int frameSize, int majorVersion, boolean unsignedIntFrameSizeHack, int frameHeaderSize, @Nullable a framePredicate) throws UnsupportedEncodingException {
        int iE = id3Data.e();
        int iY = y(id3Data.d(), iE);
        String str = new String(id3Data.d(), iE, iY - iE, "ISO-8859-1");
        id3Data.P(iY + 1);
        int iD = id3Data.D();
        boolean z11 = (iD & 2) != 0;
        boolean z12 = (iD & 1) != 0;
        int iD2 = id3Data.D();
        String[] strArr = new String[iD2];
        for (int i11 = 0; i11 < iD2; i11++) {
            int iE2 = id3Data.e();
            int iY2 = y(id3Data.d(), iE2);
            strArr[i11] = new String(id3Data.d(), iE2, iY2 - iE2, "ISO-8859-1");
            id3Data.P(iY2 + 1);
        }
        ArrayList arrayList = new ArrayList();
        int i12 = iE + frameSize;
        while (id3Data.e() < i12) {
            Id3Frame id3FrameK = k(majorVersion, id3Data, unsignedIntFrameSizeHack, frameHeaderSize, framePredicate);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new ChapterTocFrame(str, z11, z12, strArr, (Id3Frame[]) arrayList.toArray(new Id3Frame[0]));
    }

    @Nullable
    private static CommentFrame j(d0 id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 4) {
            return null;
        }
        int iD = id3Data.D();
        String strV = v(iD);
        byte[] bArr = new byte[3];
        id3Data.j(bArr, 0, 3);
        String str = new String(bArr, 0, 3);
        int i11 = frameSize - 4;
        byte[] bArr2 = new byte[i11];
        id3Data.j(bArr2, 0, i11);
        int iX = x(bArr2, 0, iD);
        String str2 = new String(bArr2, 0, iX, strV);
        int iU = iX + u(iD);
        return new CommentFrame(str, str2, p(bArr2, iU, x(bArr2, iU, iD), strV));
    }

    /* JADX WARN: Removed duplicated region for block: B:140:0x01a9  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x01c3  */
    /* JADX WARN: Removed duplicated region for block: B:151:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:157:0x01ea A[Catch: all -> 0x012e, UnsupportedEncodingException -> 0x0222, TryCatch #0 {UnsupportedEncodingException -> 0x0222, blocks: (B:91:0x011c, B:159:0x01f4, B:93:0x0124, B:102:0x013d, B:104:0x0145, B:112:0x015f, B:121:0x0177, B:132:0x0192, B:139:0x01a4, B:145:0x01b3, B:150:0x01cb, B:156:0x01e5, B:157:0x01ea), top: B:169:0x0112, outer: #1 }] */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private static com.google.android.exoplayer2.metadata.id3.Id3Frame k(int r19, com.google.android.exoplayer2.util.d0 r20, boolean r21, int r22, @androidx.annotation.Nullable z2.b.a r23) {
        /*
            Method dump skipped, instruction units count: 568
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: z2.b.k(int, com.google.android.exoplayer2.util.d0, boolean, int, z2.b$a):com.google.android.exoplayer2.metadata.id3.Id3Frame");
    }

    private static GeobFrame l(d0 id3Data, int frameSize) throws UnsupportedEncodingException {
        int iD = id3Data.D();
        String strV = v(iD);
        int i11 = frameSize - 1;
        byte[] bArr = new byte[i11];
        id3Data.j(bArr, 0, i11);
        int iY = y(bArr, 0);
        String str = new String(bArr, 0, iY, "ISO-8859-1");
        int i12 = iY + 1;
        int iX = x(bArr, i12, iD);
        String strP = p(bArr, i12, iX, strV);
        int iU = iX + u(iD);
        int iX2 = x(bArr, iU, iD);
        return new GeobFrame(str, strP, p(bArr, iU, iX2, strV), d(bArr, iX2 + u(iD), i11));
    }

    @Nullable
    private static C0819b m(d0 data) {
        if (data.a() < 10) {
            s.h("Id3Decoder", "Data too short to be an ID3 tag");
            return null;
        }
        int iG = data.G();
        boolean z11 = false;
        if (iG != 4801587) {
            String strValueOf = String.valueOf(String.format("%06X", Integer.valueOf(iG)));
            s.h("Id3Decoder", strValueOf.length() != 0 ? "Unexpected first three bytes of ID3 tag header: 0x".concat(strValueOf) : new String("Unexpected first three bytes of ID3 tag header: 0x"));
            return null;
        }
        int iD = data.D();
        data.Q(1);
        int iD2 = data.D();
        int iC = data.C();
        if (iD == 2) {
            if ((iD2 & 64) != 0) {
                s.h("Id3Decoder", "Skipped ID3 tag with majorVersion=2 and undefined compression scheme");
                return null;
            }
        } else if (iD == 3) {
            if ((iD2 & 64) != 0) {
                int iN = data.n();
                data.Q(iN);
                iC -= iN + 4;
            }
        } else {
            if (iD != 4) {
                StringBuilder sb2 = new StringBuilder(57);
                sb2.append("Skipped ID3 tag with unsupported majorVersion=");
                sb2.append(iD);
                s.h("Id3Decoder", sb2.toString());
                return null;
            }
            if ((iD2 & 64) != 0) {
                int iC2 = data.C();
                data.Q(iC2 - 4);
                iC -= iC2;
            }
            if ((iD2 & 16) != 0) {
                iC -= 10;
            }
        }
        if (iD < 4 && (iD2 & 128) != 0) {
            z11 = true;
        }
        return new C0819b(iD, z11, iC);
    }

    private static MlltFrame n(d0 id3Data, int frameSize) {
        int iJ = id3Data.J();
        int iG = id3Data.G();
        int iG2 = id3Data.G();
        int iD = id3Data.D();
        int iD2 = id3Data.D();
        c0 c0Var = new c0();
        c0Var.m(id3Data);
        int i11 = ((frameSize - 10) * 8) / (iD + iD2);
        int[] iArr = new int[i11];
        int[] iArr2 = new int[i11];
        for (int i12 = 0; i12 < i11; i12++) {
            int iH = c0Var.h(iD);
            int iH2 = c0Var.h(iD2);
            iArr[i12] = iH;
            iArr2[i12] = iH2;
        }
        return new MlltFrame(iJ, iG, iG2, iArr, iArr2);
    }

    private static PrivFrame o(d0 id3Data, int frameSize) throws UnsupportedEncodingException {
        byte[] bArr = new byte[frameSize];
        id3Data.j(bArr, 0, frameSize);
        int iY = y(bArr, 0);
        return new PrivFrame(new String(bArr, 0, iY, "ISO-8859-1"), d(bArr, iY + 1, frameSize));
    }

    private static String p(byte[] data, int from, int to2, String charsetName) throws UnsupportedEncodingException {
        return (to2 <= from || to2 > data.length) ? "" : new String(data, from, to2 - from, charsetName);
    }

    @Nullable
    private static TextInformationFrame q(d0 id3Data, int frameSize, String id2) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int iD = id3Data.D();
        String strV = v(iD);
        int i11 = frameSize - 1;
        byte[] bArr = new byte[i11];
        id3Data.j(bArr, 0, i11);
        return new TextInformationFrame(id2, null, new String(bArr, 0, x(bArr, 0, iD), strV));
    }

    @Nullable
    private static TextInformationFrame r(d0 id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int iD = id3Data.D();
        String strV = v(iD);
        int i11 = frameSize - 1;
        byte[] bArr = new byte[i11];
        id3Data.j(bArr, 0, i11);
        int iX = x(bArr, 0, iD);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iD);
        return new TextInformationFrame("TXXX", str, p(bArr, iU, x(bArr, iU, iD), strV));
    }

    private static UrlLinkFrame s(d0 id3Data, int frameSize, String id2) throws UnsupportedEncodingException {
        byte[] bArr = new byte[frameSize];
        id3Data.j(bArr, 0, frameSize);
        return new UrlLinkFrame(id2, null, new String(bArr, 0, y(bArr, 0), "ISO-8859-1"));
    }

    @Nullable
    private static UrlLinkFrame t(d0 id3Data, int frameSize) throws UnsupportedEncodingException {
        if (frameSize < 1) {
            return null;
        }
        int iD = id3Data.D();
        String strV = v(iD);
        int i11 = frameSize - 1;
        byte[] bArr = new byte[i11];
        id3Data.j(bArr, 0, i11);
        int iX = x(bArr, 0, iD);
        String str = new String(bArr, 0, iX, strV);
        int iU = iX + u(iD);
        return new UrlLinkFrame("WXXX", str, p(bArr, iU, y(bArr, iU), "ISO-8859-1"));
    }

    private static int u(int encodingByte) {
        return (encodingByte == 0 || encodingByte == 3) ? 1 : 2;
    }

    private static String v(int encodingByte) {
        return encodingByte != 1 ? encodingByte != 2 ? encodingByte != 3 ? "ISO-8859-1" : "UTF-8" : "UTF-16BE" : "UTF-16";
    }

    private static String w(int majorVersion, int frameId0, int frameId1, int frameId2, int frameId3) {
        return majorVersion == 2 ? String.format(Locale.US, "%c%c%c", Integer.valueOf(frameId0), Integer.valueOf(frameId1), Integer.valueOf(frameId2)) : String.format(Locale.US, "%c%c%c%c", Integer.valueOf(frameId0), Integer.valueOf(frameId1), Integer.valueOf(frameId2), Integer.valueOf(frameId3));
    }

    private static int x(byte[] data, int fromIndex, int encoding) {
        int iY = y(data, fromIndex);
        if (encoding == 0 || encoding == 3) {
            return iY;
        }
        while (iY < data.length - 1) {
            if (iY % 2 == 0 && data[iY + 1] == 0) {
                return iY;
            }
            iY = y(data, iY + 1);
        }
        return data.length;
    }

    private static int y(byte[] data, int fromIndex) {
        while (fromIndex < data.length) {
            if (data[fromIndex] == 0) {
                return fromIndex;
            }
            fromIndex++;
        }
        return data.length;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean z(int i11, int i12, int i13, int i14, int i15) {
        return false;
    }

    @Override // v2.e
    @Nullable
    protected Metadata b(c inputBuffer, ByteBuffer buffer) {
        return e(buffer.array(), buffer.limit());
    }

    @Nullable
    public Metadata e(byte[] data, int size) {
        ArrayList arrayList = new ArrayList();
        d0 d0Var = new d0(data, size);
        C0819b c0819bM = m(d0Var);
        if (c0819bM == null) {
            return null;
        }
        int iE = d0Var.e();
        int i11 = c0819bM.f93530a == 2 ? 6 : 10;
        int iA = c0819bM.f93532c;
        if (c0819bM.f93531b) {
            iA = A(d0Var, c0819bM.f93532c);
        }
        d0Var.O(iE + iA);
        boolean z11 = false;
        if (!B(d0Var, c0819bM.f93530a, i11, false)) {
            if (c0819bM.f93530a != 4 || !B(d0Var, 4, i11, true)) {
                int i12 = c0819bM.f93530a;
                StringBuilder sb2 = new StringBuilder(56);
                sb2.append("Failed to validate ID3 tag with majorVersion=");
                sb2.append(i12);
                s.h("Id3Decoder", sb2.toString());
                return null;
            }
            z11 = true;
        }
        while (d0Var.a() >= i11) {
            Id3Frame id3FrameK = k(c0819bM.f93530a, d0Var, z11, i11, this.f93529a);
            if (id3FrameK != null) {
                arrayList.add(id3FrameK);
            }
        }
        return new Metadata(arrayList);
    }

    public b(@Nullable a framePredicate) {
        this.f93529a = framePredicate;
    }
}
