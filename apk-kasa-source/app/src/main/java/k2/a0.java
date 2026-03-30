package k2;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.d0;
import java.util.Arrays;

/* JADX INFO: compiled from: VorbisUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class a0 {

    /* JADX INFO: compiled from: VorbisUtil.java */
    private static final class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f80469a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f80470b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final long[] f80471c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f80472d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final boolean f80473e;

        public a(int dimensions, int entries, long[] lengthMap, int lookupType, boolean isOrdered) {
            this.f80469a = dimensions;
            this.f80470b = entries;
            this.f80471c = lengthMap;
            this.f80472d = lookupType;
            this.f80473e = isOrdered;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final String f80474a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final String[] f80475b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f80476c;

        public b(String vendor, String[] comments, int length) {
            this.f80474a = vendor;
            this.f80475b = comments;
            this.f80476c = length;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final boolean f80477a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f80478b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f80479c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f80480d;

        public c(boolean blockFlag, int windowType, int transformType, int mapping) {
            this.f80477a = blockFlag;
            this.f80478b = windowType;
            this.f80479c = transformType;
            this.f80480d = mapping;
        }
    }

    /* JADX INFO: compiled from: VorbisUtil.java */
    public static final class d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public final int f80481a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        public final int f80482b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        public final int f80483c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        public final int f80484d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        public final int f80485e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        public final int f80486f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        public final int f80487g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        public final int f80488h;

        /* JADX INFO: renamed from: i, reason: collision with root package name */
        public final boolean f80489i;

        /* JADX INFO: renamed from: j, reason: collision with root package name */
        public final byte[] f80490j;

        public d(int version, int channels, int sampleRate, int bitrateMaximum, int bitrateNominal, int bitrateMinimum, int blockSize0, int blockSize1, boolean framingFlag, byte[] data) {
            this.f80481a = version;
            this.f80482b = channels;
            this.f80483c = sampleRate;
            this.f80484d = bitrateMaximum;
            this.f80485e = bitrateNominal;
            this.f80486f = bitrateMinimum;
            this.f80487g = blockSize0;
            this.f80488h = blockSize1;
            this.f80489i = framingFlag;
            this.f80490j = data;
        }
    }

    public static int a(int x11) {
        int i11 = 0;
        while (x11 > 0) {
            i11++;
            x11 >>>= 1;
        }
        return i11;
    }

    private static long b(long entries, long dimension) {
        return (long) Math.floor(Math.pow(entries, 1.0d / dimension));
    }

    private static a c(z bitArray) throws ParserException {
        if (bitArray.d(24) != 5653314) {
            int iB = bitArray.b();
            StringBuilder sb2 = new StringBuilder(66);
            sb2.append("expected code book to start with [0x56, 0x43, 0x42] at ");
            sb2.append(iB);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        int iD = bitArray.d(16);
        int iD2 = bitArray.d(24);
        long[] jArr = new long[iD2];
        boolean zC = bitArray.c();
        long jB = 0;
        if (zC) {
            int iD3 = bitArray.d(5) + 1;
            int i11 = 0;
            while (i11 < iD2) {
                int iD4 = bitArray.d(a(iD2 - i11));
                for (int i12 = 0; i12 < iD4 && i11 < iD2; i12++) {
                    jArr[i11] = iD3;
                    i11++;
                }
                iD3++;
            }
        } else {
            boolean zC2 = bitArray.c();
            for (int i13 = 0; i13 < iD2; i13++) {
                if (!zC2) {
                    jArr[i13] = bitArray.d(5) + 1;
                } else if (bitArray.c()) {
                    jArr[i13] = bitArray.d(5) + 1;
                } else {
                    jArr[i13] = 0;
                }
            }
        }
        int iD5 = bitArray.d(4);
        if (iD5 > 2) {
            StringBuilder sb3 = new StringBuilder(53);
            sb3.append("lookup type greater than 2 not decodable: ");
            sb3.append(iD5);
            throw ParserException.createForMalformedContainer(sb3.toString(), null);
        }
        if (iD5 == 1 || iD5 == 2) {
            bitArray.e(32);
            bitArray.e(32);
            int iD6 = bitArray.d(4) + 1;
            bitArray.e(1);
            if (iD5 != 1) {
                jB = ((long) iD2) * ((long) iD);
            } else if (iD != 0) {
                jB = b(iD2, iD);
            }
            bitArray.e((int) (jB * ((long) iD6)));
        }
        return new a(iD, iD2, jArr, iD5, zC);
    }

    private static void d(z bitArray) throws ParserException {
        int iD = bitArray.d(6) + 1;
        for (int i11 = 0; i11 < iD; i11++) {
            int iD2 = bitArray.d(16);
            if (iD2 == 0) {
                bitArray.e(8);
                bitArray.e(16);
                bitArray.e(16);
                bitArray.e(6);
                bitArray.e(8);
                int iD3 = bitArray.d(4) + 1;
                for (int i12 = 0; i12 < iD3; i12++) {
                    bitArray.e(8);
                }
            } else {
                if (iD2 != 1) {
                    StringBuilder sb2 = new StringBuilder(52);
                    sb2.append("floor type greater than 1 not decodable: ");
                    sb2.append(iD2);
                    throw ParserException.createForMalformedContainer(sb2.toString(), null);
                }
                int iD4 = bitArray.d(5);
                int[] iArr = new int[iD4];
                int i13 = -1;
                for (int i14 = 0; i14 < iD4; i14++) {
                    int iD5 = bitArray.d(4);
                    iArr[i14] = iD5;
                    if (iD5 > i13) {
                        i13 = iD5;
                    }
                }
                int i15 = i13 + 1;
                int[] iArr2 = new int[i15];
                for (int i16 = 0; i16 < i15; i16++) {
                    iArr2[i16] = bitArray.d(3) + 1;
                    int iD6 = bitArray.d(2);
                    if (iD6 > 0) {
                        bitArray.e(8);
                    }
                    for (int i17 = 0; i17 < (1 << iD6); i17++) {
                        bitArray.e(8);
                    }
                }
                bitArray.e(2);
                int iD7 = bitArray.d(4);
                int i18 = 0;
                int i19 = 0;
                for (int i21 = 0; i21 < iD4; i21++) {
                    i18 += iArr2[iArr[i21]];
                    while (i19 < i18) {
                        bitArray.e(iD7);
                        i19++;
                    }
                }
            }
        }
    }

    private static void e(int channels, z bitArray) throws ParserException {
        int iD = bitArray.d(6) + 1;
        for (int i11 = 0; i11 < iD; i11++) {
            int iD2 = bitArray.d(16);
            if (iD2 != 0) {
                StringBuilder sb2 = new StringBuilder(52);
                sb2.append("mapping type other than 0 not supported: ");
                sb2.append(iD2);
                com.google.android.exoplayer2.util.s.c("VorbisUtil", sb2.toString());
            } else {
                int iD3 = bitArray.c() ? bitArray.d(4) + 1 : 1;
                if (bitArray.c()) {
                    int iD4 = bitArray.d(8) + 1;
                    for (int i12 = 0; i12 < iD4; i12++) {
                        int i13 = channels - 1;
                        bitArray.e(a(i13));
                        bitArray.e(a(i13));
                    }
                }
                if (bitArray.d(2) != 0) {
                    throw ParserException.createForMalformedContainer("to reserved bits must be zero after mapping coupling steps", null);
                }
                if (iD3 > 1) {
                    for (int i14 = 0; i14 < channels; i14++) {
                        bitArray.e(4);
                    }
                }
                for (int i15 = 0; i15 < iD3; i15++) {
                    bitArray.e(8);
                    bitArray.e(8);
                    bitArray.e(8);
                }
            }
        }
    }

    private static c[] f(z bitArray) {
        int iD = bitArray.d(6) + 1;
        c[] cVarArr = new c[iD];
        for (int i11 = 0; i11 < iD; i11++) {
            cVarArr[i11] = new c(bitArray.c(), bitArray.d(16), bitArray.d(16), bitArray.d(8));
        }
        return cVarArr;
    }

    private static void g(z bitArray) throws ParserException {
        int iD = bitArray.d(6) + 1;
        for (int i11 = 0; i11 < iD; i11++) {
            if (bitArray.d(16) > 2) {
                throw ParserException.createForMalformedContainer("residueType greater than 2 is not decodable", null);
            }
            bitArray.e(24);
            bitArray.e(24);
            bitArray.e(24);
            int iD2 = bitArray.d(6) + 1;
            bitArray.e(8);
            int[] iArr = new int[iD2];
            for (int i12 = 0; i12 < iD2; i12++) {
                iArr[i12] = ((bitArray.c() ? bitArray.d(5) : 0) * 8) + bitArray.d(3);
            }
            for (int i13 = 0; i13 < iD2; i13++) {
                for (int i14 = 0; i14 < 8; i14++) {
                    if ((iArr[i13] & (1 << i14)) != 0) {
                        bitArray.e(8);
                    }
                }
            }
        }
    }

    public static b h(d0 headerData) throws ParserException {
        return i(headerData, true, true);
    }

    public static b i(d0 headerData, boolean hasMetadataHeader, boolean hasFramingBit) throws ParserException {
        if (hasMetadataHeader) {
            l(3, headerData, false);
        }
        String strA = headerData.A((int) headerData.t());
        int length = 11 + strA.length();
        long jT = headerData.t();
        String[] strArr = new String[(int) jT];
        int length2 = length + 4;
        for (int i11 = 0; i11 < jT; i11++) {
            String strA2 = headerData.A((int) headerData.t());
            strArr[i11] = strA2;
            length2 = length2 + 4 + strA2.length();
        }
        if (hasFramingBit && (headerData.D() & 1) == 0) {
            throw ParserException.createForMalformedContainer("framing bit expected to be set", null);
        }
        return new b(strA, strArr, length2 + 1);
    }

    public static d j(d0 headerData) throws ParserException {
        l(1, headerData, false);
        int iU = headerData.u();
        int iD = headerData.D();
        int iU2 = headerData.u();
        int iQ = headerData.q();
        if (iQ <= 0) {
            iQ = -1;
        }
        int iQ2 = headerData.q();
        if (iQ2 <= 0) {
            iQ2 = -1;
        }
        int iQ3 = headerData.q();
        if (iQ3 <= 0) {
            iQ3 = -1;
        }
        int iD2 = headerData.D();
        return new d(iU, iD, iU2, iQ, iQ2, iQ3, (int) Math.pow(2.0d, iD2 & 15), (int) Math.pow(2.0d, (iD2 & 240) >> 4), (headerData.D() & 1) > 0, Arrays.copyOf(headerData.d(), headerData.f()));
    }

    public static c[] k(d0 headerData, int channels) throws ParserException {
        l(5, headerData, false);
        int iD = headerData.D() + 1;
        z zVar = new z(headerData.d());
        zVar.e(headerData.e() * 8);
        for (int i11 = 0; i11 < iD; i11++) {
            c(zVar);
        }
        int iD2 = zVar.d(6) + 1;
        for (int i12 = 0; i12 < iD2; i12++) {
            if (zVar.d(16) != 0) {
                throw ParserException.createForMalformedContainer("placeholder of time domain transforms not zeroed out", null);
            }
        }
        d(zVar);
        g(zVar);
        e(channels, zVar);
        c[] cVarArrF = f(zVar);
        if (zVar.c()) {
            return cVarArrF;
        }
        throw ParserException.createForMalformedContainer("framing bit after modes not set as expected", null);
    }

    public static boolean l(int headerType, d0 header, boolean quiet) throws ParserException {
        if (header.a() < 7) {
            if (quiet) {
                return false;
            }
            int iA = header.a();
            StringBuilder sb2 = new StringBuilder(29);
            sb2.append("too short header: ");
            sb2.append(iA);
            throw ParserException.createForMalformedContainer(sb2.toString(), null);
        }
        if (header.D() != headerType) {
            if (quiet) {
                return false;
            }
            String strValueOf = String.valueOf(Integer.toHexString(headerType));
            throw ParserException.createForMalformedContainer(strValueOf.length() != 0 ? "expected header type ".concat(strValueOf) : new String("expected header type "), null);
        }
        if (header.D() == 118 && header.D() == 111 && header.D() == 114 && header.D() == 98 && header.D() == 105 && header.D() == 115) {
            return true;
        }
        if (quiet) {
            return false;
        }
        throw ParserException.createForMalformedContainer("expected characters 'vorbis'", null);
    }
}
