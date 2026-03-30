package com.google.zxing.qrcode.encoder;

import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import com.tplink.libtpmediastatistics.SSLClient;
import java.lang.reflect.Array;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes2.dex */
final class MinimalEncoder {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f9198a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final boolean f9199b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final i4.c f9200c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ErrorCorrectionLevel f9201d;

    private enum VersionSize {
        SMALL("version 1-9"),
        MEDIUM("version 10-26"),
        LARGE("version 27-40");

        private final String description;

        VersionSize(String str) {
            this.description = str;
        }

        @Override // java.lang.Enum
        public String toString() {
            return this.description;
        }
    }

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9203a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f9204b;

        static {
            int[] iArr = new int[Mode.values().length];
            f9204b = iArr;
            try {
                iArr[Mode.KANJI.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9204b[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9204b[Mode.NUMERIC.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9204b[Mode.BYTE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f9204b[Mode.ECI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[VersionSize.values().length];
            f9203a = iArr2;
            try {
                iArr2[VersionSize.SMALL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f9203a[VersionSize.MEDIUM.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                f9203a[VersionSize.LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    private final class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final Mode f9205a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final int f9206b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        private final int f9207c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final int f9208d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        private final b f9209e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        private final int f9210f;

        /* synthetic */ b(MinimalEncoder minimalEncoder, Mode mode, int i11, int i12, int i13, b bVar, l4.a aVar, a aVar2) {
            this(mode, i11, i12, i13, bVar, aVar);
        }

        private b(Mode mode, int i11, int i12, int i13, b bVar, l4.a aVar) {
            this.f9205a = mode;
            this.f9206b = i11;
            Mode mode2 = Mode.BYTE;
            int i14 = (mode == mode2 || bVar == null) ? i12 : bVar.f9207c;
            this.f9207c = i14;
            this.f9208d = i13;
            this.f9209e = bVar;
            boolean z11 = false;
            int characterCountBits = bVar != null ? bVar.f9210f : 0;
            if ((mode == mode2 && bVar == null && i14 != 0) || (bVar != null && i14 != bVar.f9207c)) {
                z11 = true;
            }
            characterCountBits = (bVar == null || mode != bVar.f9205a || z11) ? characterCountBits + mode.getCharacterCountBits(aVar) + 4 : characterCountBits;
            int i15 = a.f9204b[mode.ordinal()];
            if (i15 == 1) {
                characterCountBits += 13;
            } else if (i15 == 2) {
                characterCountBits += i13 == 1 ? 6 : 11;
            } else if (i15 == 3) {
                characterCountBits += i13 != 1 ? i13 == 2 ? 7 : 10 : 4;
            } else if (i15 == 4) {
                characterCountBits += MinimalEncoder.this.f9200c.b(MinimalEncoder.this.f9198a.substring(i11, i13 + i11), i12).length * 8;
                if (z11) {
                    characterCountBits += 12;
                }
            }
            this.f9210f = characterCountBits;
        }
    }

    final class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private final List<a> f9212a = new ArrayList();

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private final l4.a f9213b;

        final class a {

            /* JADX INFO: renamed from: a, reason: collision with root package name */
            private final Mode f9215a;

            /* JADX INFO: renamed from: b, reason: collision with root package name */
            private final int f9216b;

            /* JADX INFO: renamed from: c, reason: collision with root package name */
            private final int f9217c;

            /* JADX INFO: renamed from: d, reason: collision with root package name */
            private final int f9218d;

            a(Mode mode, int i11, int i12, int i13) {
                this.f9215a = mode;
                this.f9216b = i11;
                this.f9217c = i12;
                this.f9218d = i13;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public void d(i4.a aVar) throws WriterException {
                aVar.f(this.f9215a.getBits(), 4);
                if (this.f9218d > 0) {
                    aVar.f(e(), this.f9215a.getCharacterCountBits(c.this.f9213b));
                }
                if (this.f9215a == Mode.ECI) {
                    aVar.f(MinimalEncoder.this.f9200c.d(this.f9217c), 8);
                } else if (this.f9218d > 0) {
                    String str = MinimalEncoder.this.f9198a;
                    int i11 = this.f9216b;
                    com.google.zxing.qrcode.encoder.b.c(str.substring(i11, this.f9218d + i11), this.f9215a, aVar, MinimalEncoder.this.f9200c.c(this.f9217c));
                }
            }

            private int e() {
                if (this.f9215a != Mode.BYTE) {
                    return this.f9218d;
                }
                i4.c cVar = MinimalEncoder.this.f9200c;
                String str = MinimalEncoder.this.f9198a;
                int i11 = this.f9216b;
                return cVar.b(str.substring(i11, this.f9218d + i11), this.f9217c).length;
            }

            /* JADX INFO: Access modifiers changed from: private */
            public int f(l4.a aVar) {
                int iE = 4;
                int characterCountBits = this.f9215a.getCharacterCountBits(aVar) + 4;
                int i11 = a.f9204b[this.f9215a.ordinal()];
                if (i11 != 1) {
                    if (i11 == 2) {
                        int i12 = this.f9218d;
                        return characterCountBits + ((i12 / 2) * 11) + (i12 % 2 == 1 ? 6 : 0);
                    }
                    if (i11 == 3) {
                        int i13 = this.f9218d;
                        characterCountBits += (i13 / 3) * 10;
                        int i14 = i13 % 3;
                        if (i14 != 1) {
                            iE = i14 == 2 ? 7 : 0;
                        }
                    } else {
                        if (i11 != 4) {
                            return i11 != 5 ? characterCountBits : characterCountBits + 8;
                        }
                        iE = e() * 8;
                    }
                } else {
                    iE = this.f9218d * 13;
                }
                return characterCountBits + iE;
            }

            private String g(String str) {
                StringBuilder sb2 = new StringBuilder();
                for (int i11 = 0; i11 < str.length(); i11++) {
                    if (str.charAt(i11) < ' ' || str.charAt(i11) > '~') {
                        sb2.append('.');
                    } else {
                        sb2.append(str.charAt(i11));
                    }
                }
                return sb2.toString();
            }

            public String toString() {
                StringBuilder sb2 = new StringBuilder();
                sb2.append(this.f9215a);
                sb2.append('(');
                if (this.f9215a == Mode.ECI) {
                    sb2.append(MinimalEncoder.this.f9200c.c(this.f9217c).displayName());
                } else {
                    String str = MinimalEncoder.this.f9198a;
                    int i11 = this.f9216b;
                    sb2.append(g(str.substring(i11, this.f9218d + i11)));
                }
                sb2.append(')');
                return sb2.toString();
            }
        }

        c(l4.a aVar, b bVar) {
            int i11;
            int i12;
            int i13 = 0;
            boolean z11 = false;
            while (true) {
                i11 = 1;
                if (bVar == null) {
                    break;
                }
                int i14 = i13 + bVar.f9208d;
                b bVar2 = bVar.f9209e;
                boolean z12 = (bVar.f9205a == Mode.BYTE && bVar2 == null && bVar.f9207c != 0) || !(bVar2 == null || bVar.f9207c == bVar2.f9207c);
                z11 = z12 ? true : z11;
                if (bVar2 == null || bVar2.f9205a != bVar.f9205a || z12) {
                    this.f9212a.add(0, new a(bVar.f9205a, bVar.f9206b, bVar.f9207c, i14));
                    i14 = 0;
                }
                if (z12) {
                    this.f9212a.add(0, new a(Mode.ECI, bVar.f9206b, bVar.f9207c, 0));
                }
                bVar = bVar2;
                i13 = i14;
            }
            if (MinimalEncoder.this.f9199b) {
                a aVar2 = this.f9212a.get(0);
                if (aVar2 != null) {
                    Mode mode = aVar2.f9215a;
                    Mode mode2 = Mode.ECI;
                    if (mode != mode2 && z11) {
                        this.f9212a.add(0, new a(mode2, 0, 0, 0));
                    }
                }
                this.f9212a.add(this.f9212a.get(0).f9215a == Mode.ECI ? 1 : 0, new a(Mode.FNC1_FIRST_POSITION, 0, 0, 0));
            }
            int iF = aVar.f();
            int i15 = a.f9203a[MinimalEncoder.m(aVar).ordinal()];
            if (i15 == 1) {
                i12 = 9;
            } else if (i15 != 2) {
                i11 = 27;
                i12 = 40;
            } else {
                i11 = 10;
                i12 = 26;
            }
            int iD = d(aVar);
            while (iF < i12 && !com.google.zxing.qrcode.encoder.b.v(iD, l4.a.e(iF), MinimalEncoder.this.f9201d)) {
                iF++;
            }
            while (iF > i11 && com.google.zxing.qrcode.encoder.b.v(iD, l4.a.e(iF - 1), MinimalEncoder.this.f9201d)) {
                iF--;
            }
            this.f9213b = l4.a.e(iF);
        }

        private int d(l4.a aVar) {
            Iterator<a> it = this.f9212a.iterator();
            int iF = 0;
            while (it.hasNext()) {
                iF += it.next().f(aVar);
            }
            return iF;
        }

        void b(i4.a aVar) throws WriterException {
            Iterator<a> it = this.f9212a.iterator();
            while (it.hasNext()) {
                it.next().d(aVar);
            }
        }

        int c() {
            return d(this.f9213b);
        }

        l4.a e() {
            return this.f9213b;
        }

        public String toString() {
            StringBuilder sb2 = new StringBuilder();
            a aVar = null;
            for (a aVar2 : this.f9212a) {
                if (aVar != null) {
                    sb2.append(SSLClient.COMMA);
                }
                sb2.append(aVar2.toString());
                aVar = aVar2;
            }
            return sb2.toString();
        }
    }

    MinimalEncoder(String str, Charset charset, boolean z11, ErrorCorrectionLevel errorCorrectionLevel) {
        this.f9198a = str;
        this.f9199b = z11;
        this.f9200c = new i4.c(str, charset, -1);
        this.f9201d = errorCorrectionLevel;
    }

    static c h(String str, l4.a aVar, Charset charset, boolean z11, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        return new MinimalEncoder(str, charset, z11, errorCorrectionLevel).i(aVar);
    }

    static int k(Mode mode) {
        int i11;
        if (mode == null || (i11 = a.f9204b[mode.ordinal()]) == 1) {
            return 0;
        }
        if (i11 == 2) {
            return 1;
        }
        if (i11 == 3) {
            return 2;
        }
        if (i11 == 4) {
            return 3;
        }
        throw new IllegalStateException("Illegal mode " + mode);
    }

    static l4.a l(VersionSize versionSize) {
        int i11 = a.f9203a[versionSize.ordinal()];
        return i11 != 1 ? i11 != 2 ? l4.a.e(40) : l4.a.e(26) : l4.a.e(9);
    }

    static VersionSize m(l4.a aVar) {
        return aVar.f() <= 9 ? VersionSize.SMALL : aVar.f() <= 26 ? VersionSize.MEDIUM : VersionSize.LARGE;
    }

    static boolean n(char c11) {
        return com.google.zxing.qrcode.encoder.b.p(c11) != -1;
    }

    static boolean o(char c11) {
        return com.google.zxing.qrcode.encoder.b.s(String.valueOf(c11));
    }

    static boolean p(char c11) {
        return c11 >= '0' && c11 <= '9';
    }

    void e(b[][][] bVarArr, int i11, b bVar) {
        b[] bVarArr2 = bVarArr[i11 + bVar.f9208d][bVar.f9207c];
        int iK = k(bVar.f9205a);
        b bVar2 = bVarArr2[iK];
        if (bVar2 == null || bVar2.f9210f > bVar.f9210f) {
            bVarArr2[iK] = bVar;
        }
    }

    void f(l4.a aVar, b[][][] bVarArr, int i11, b bVar) {
        int i12;
        int iF = this.f9200c.f();
        int iE = this.f9200c.e();
        if (iE < 0 || !this.f9200c.a(this.f9198a.charAt(i11), iE)) {
            iE = 0;
        } else {
            iF = iE + 1;
        }
        int i13 = iF;
        for (int i14 = iE; i14 < i13; i14++) {
            if (this.f9200c.a(this.f9198a.charAt(i11), i14)) {
                e(bVarArr, i11, new b(this, Mode.BYTE, i11, i14, 1, bVar, aVar, null));
            }
        }
        Mode mode = Mode.KANJI;
        if (g(mode, this.f9198a.charAt(i11))) {
            e(bVarArr, i11, new b(this, mode, i11, 0, 1, bVar, aVar, null));
        }
        int length = this.f9198a.length();
        Mode mode2 = Mode.ALPHANUMERIC;
        if (g(mode2, this.f9198a.charAt(i11))) {
            int i15 = i11 + 1;
            e(bVarArr, i11, new b(this, mode2, i11, 0, (i15 >= length || !g(mode2, this.f9198a.charAt(i15))) ? 1 : 2, bVar, aVar, null));
        }
        Mode mode3 = Mode.NUMERIC;
        if (g(mode3, this.f9198a.charAt(i11))) {
            int i16 = 0;
            int i17 = i11 + 1;
            if (i17 >= length || !g(mode3, this.f9198a.charAt(i17))) {
                i12 = 1;
            } else {
                int i18 = i11 + 2;
                i12 = (i18 >= length || !g(mode3, this.f9198a.charAt(i18))) ? 2 : 3;
            }
            e(bVarArr, i11, new b(this, mode3, i11, i16, i12, bVar, aVar, null));
        }
    }

    boolean g(Mode mode, char c11) {
        int i11 = a.f9204b[mode.ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? i11 == 4 : p(c11) : n(c11) : o(c11);
    }

    c i(l4.a aVar) throws WriterException {
        if (aVar != null) {
            c cVarJ = j(aVar);
            if (com.google.zxing.qrcode.encoder.b.v(cVarJ.c(), l(m(cVarJ.e())), this.f9201d)) {
                return cVarJ;
            }
            throw new WriterException("Data too big for version" + aVar);
        }
        l4.a[] aVarArr = {l(VersionSize.SMALL), l(VersionSize.MEDIUM), l(VersionSize.LARGE)};
        c[] cVarArr = {j(aVarArr[0]), j(aVarArr[1]), j(aVarArr[2])};
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 3; i13++) {
            int iC = cVarArr[i13].c();
            if (com.google.zxing.qrcode.encoder.b.v(iC, aVarArr[i13], this.f9201d) && iC < i11) {
                i12 = i13;
                i11 = iC;
            }
        }
        if (i12 >= 0) {
            return cVarArr[i12];
        }
        throw new WriterException("Data too big for any version");
    }

    c j(l4.a aVar) throws WriterException {
        int length = this.f9198a.length();
        b[][][] bVarArr = (b[][][]) Array.newInstance((Class<?>) b.class, length + 1, this.f9200c.f(), 4);
        f(aVar, bVarArr, 0, null);
        for (int i11 = 1; i11 <= length; i11++) {
            for (int i12 = 0; i12 < this.f9200c.f(); i12++) {
                for (int i13 = 0; i13 < 4; i13++) {
                    b bVar = bVarArr[i11][i12][i13];
                    if (bVar != null && i11 < length) {
                        f(aVar, bVarArr, i11, bVar);
                    }
                }
            }
        }
        int i14 = -1;
        int i15 = Integer.MAX_VALUE;
        int i16 = -1;
        for (int i17 = 0; i17 < this.f9200c.f(); i17++) {
            for (int i18 = 0; i18 < 4; i18++) {
                b bVar2 = bVarArr[length][i17][i18];
                if (bVar2 != null && bVar2.f9210f < i15) {
                    i15 = bVar2.f9210f;
                    i14 = i17;
                    i16 = i18;
                }
            }
        }
        if (i14 >= 0) {
            return new c(aVar, bVarArr[length][i14][i16]);
        }
        throw new WriterException("Internal error: failed to encode \"" + this.f9198a + SSLClient.DOUBLE_QUOTATION);
    }
}
