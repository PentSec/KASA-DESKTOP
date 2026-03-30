package com.google.zxing.qrcode.encoder;

import androidx.databinding.library.baseAdapters.BR;
import com.google.zxing.WriterException;
import com.google.zxing.common.CharacterSetECI;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;
import com.google.zxing.qrcode.decoder.Mode;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Iterator;

/* JADX INFO: compiled from: Encoder.java */
/* JADX INFO: loaded from: classes2.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[] f9222a = {-1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, -1, 36, -1, -1, -1, 37, 38, -1, -1, -1, -1, 39, 40, -1, 41, 42, 43, 0, 1, 2, 3, 4, 5, 6, 7, 8, 9, 44, -1, -1, -1, -1, -1, -1, 10, 11, 12, 13, 14, 15, 16, 17, 18, 19, 20, 21, 22, 23, 24, 25, 26, 27, 28, 29, 30, 31, 32, 33, 34, 35, -1, -1, -1, -1, -1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    static final Charset f9223b = StandardCharsets.ISO_8859_1;

    /* JADX INFO: compiled from: Encoder.java */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f9224a;

        static {
            int[] iArr = new int[Mode.values().length];
            f9224a = iArr;
            try {
                iArr[Mode.NUMERIC.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f9224a[Mode.ALPHANUMERIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f9224a[Mode.BYTE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f9224a[Mode.KANJI.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    static void a(String str, i4.a aVar, Charset charset) {
        for (byte b11 : str.getBytes(charset)) {
            aVar.f(b11, 8);
        }
    }

    static void b(CharSequence charSequence, i4.a aVar) throws WriterException {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iP = p(charSequence.charAt(i11));
            if (iP == -1) {
                throw new WriterException();
            }
            int i12 = i11 + 1;
            if (i12 < length) {
                int iP2 = p(charSequence.charAt(i12));
                if (iP2 == -1) {
                    throw new WriterException();
                }
                aVar.f((iP * 45) + iP2, 11);
                i11 += 2;
            } else {
                aVar.f(iP, 6);
                i11 = i12;
            }
        }
    }

    static void c(String str, Mode mode, i4.a aVar, Charset charset) throws WriterException {
        int i11 = a.f9224a[mode.ordinal()];
        if (i11 == 1) {
            h(str, aVar);
            return;
        }
        if (i11 == 2) {
            b(str, aVar);
            return;
        }
        if (i11 == 3) {
            a(str, aVar, charset);
        } else {
            if (i11 == 4) {
                e(str, aVar);
                return;
            }
            throw new WriterException("Invalid mode: " + mode);
        }
    }

    private static void d(CharacterSetECI characterSetECI, i4.a aVar) {
        aVar.f(Mode.ECI.getBits(), 4);
        aVar.f(characterSetECI.getValue(), 8);
    }

    static void e(String str, i4.a aVar) throws WriterException {
        int i11;
        byte[] bytes = str.getBytes(i4.d.f77792b);
        if (bytes.length % 2 != 0) {
            throw new WriterException("Kanji byte size not even");
        }
        int length = bytes.length - 1;
        for (int i12 = 0; i12 < length; i12 += 2) {
            int i13 = ((bytes[i12] & 255) << 8) | (bytes[i12 + 1] & 255);
            int i14 = 33088;
            if (i13 >= 33088 && i13 <= 40956) {
                i11 = i13 - i14;
            } else if (i13 < 57408 || i13 > 60351) {
                i11 = -1;
            } else {
                i14 = 49472;
                i11 = i13 - i14;
            }
            if (i11 == -1) {
                throw new WriterException("Invalid byte sequence");
            }
            aVar.f(((i11 >> 8) * BR.speedTagValue) + (i11 & 255), 13);
        }
    }

    static void f(int i11, l4.a aVar, Mode mode, i4.a aVar2) throws WriterException {
        int characterCountBits = mode.getCharacterCountBits(aVar);
        int i12 = 1 << characterCountBits;
        if (i11 < i12) {
            aVar2.f(i11, characterCountBits);
            return;
        }
        throw new WriterException(i11 + " is bigger than " + (i12 - 1));
    }

    static void g(Mode mode, i4.a aVar) {
        aVar.f(mode.getBits(), 4);
    }

    static void h(CharSequence charSequence, i4.a aVar) {
        int length = charSequence.length();
        int i11 = 0;
        while (i11 < length) {
            int iCharAt = charSequence.charAt(i11) - '0';
            int i12 = i11 + 2;
            if (i12 < length) {
                aVar.f((iCharAt * 100) + ((charSequence.charAt(i11 + 1) - '0') * 10) + (charSequence.charAt(i12) - '0'), 10);
                i11 += 3;
            } else {
                i11++;
                if (i11 < length) {
                    aVar.f((iCharAt * 10) + (charSequence.charAt(i11) - '0'), 7);
                    i11 = i12;
                } else {
                    aVar.f(iCharAt, 4);
                }
            }
        }
    }

    private static int i(Mode mode, i4.a aVar, i4.a aVar2, l4.a aVar3) {
        return aVar.k() + mode.getCharacterCountBits(aVar3) + aVar2.k();
    }

    private static int j(m4.a aVar) {
        return c.a(aVar) + c.c(aVar) + c.d(aVar) + c.e(aVar);
    }

    private static int k(i4.a aVar, ErrorCorrectionLevel errorCorrectionLevel, l4.a aVar2, m4.a aVar3) throws WriterException {
        int i11 = Integer.MAX_VALUE;
        int i12 = -1;
        for (int i13 = 0; i13 < 8; i13++) {
            d.a(aVar, errorCorrectionLevel, aVar2, i13, aVar3);
            int iJ = j(aVar3);
            if (iJ < i11) {
                i12 = i13;
                i11 = iJ;
            }
        }
        return i12;
    }

    private static Mode l(String str, Charset charset) {
        if (i4.d.f77792b.equals(charset) && s(str)) {
            return Mode.KANJI;
        }
        boolean z11 = false;
        boolean z12 = false;
        for (int i11 = 0; i11 < str.length(); i11++) {
            char cCharAt = str.charAt(i11);
            if (cCharAt >= '0' && cCharAt <= '9') {
                z12 = true;
            } else {
                if (p(cCharAt) == -1) {
                    return Mode.BYTE;
                }
                z11 = true;
            }
        }
        return z11 ? Mode.ALPHANUMERIC : z12 ? Mode.NUMERIC : Mode.BYTE;
    }

    private static l4.a m(int i11, ErrorCorrectionLevel errorCorrectionLevel) throws WriterException {
        for (int i12 = 1; i12 <= 40; i12++) {
            l4.a aVarE = l4.a.e(i12);
            if (v(i11, aVarE, errorCorrectionLevel)) {
                return aVarE;
            }
        }
        throw new WriterException("Data too big");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static m4.b n(java.lang.String r6, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel r7, java.util.Map<com.google.zxing.EncodeHintType, ?> r8) throws com.google.zxing.WriterException {
        /*
            Method dump skipped, instruction units count: 335
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.zxing.qrcode.encoder.b.n(java.lang.String, com.google.zxing.qrcode.decoder.ErrorCorrectionLevel, java.util.Map):m4.b");
    }

    static byte[] o(byte[] bArr, int i11) {
        int length = bArr.length;
        int[] iArr = new int[length + i11];
        for (int i12 = 0; i12 < length; i12++) {
            iArr[i12] = bArr[i12] & 255;
        }
        new j4.c(j4.a.f79847l).b(iArr, i11);
        byte[] bArr2 = new byte[i11];
        for (int i13 = 0; i13 < i11; i13++) {
            bArr2[i13] = (byte) iArr[length + i13];
        }
        return bArr2;
    }

    static int p(int i11) {
        int[] iArr = f9222a;
        if (i11 < iArr.length) {
            return iArr[i11];
        }
        return -1;
    }

    static void q(int i11, int i12, int i13, int i14, int[] iArr, int[] iArr2) throws WriterException {
        if (i14 >= i13) {
            throw new WriterException("Block ID too large");
        }
        int i15 = i11 % i13;
        int i16 = i13 - i15;
        int i17 = i11 / i13;
        int i18 = i17 + 1;
        int i19 = i12 / i13;
        int i21 = i19 + 1;
        int i22 = i17 - i19;
        int i23 = i18 - i21;
        if (i22 != i23) {
            throw new WriterException("EC bytes mismatch");
        }
        if (i13 != i16 + i15) {
            throw new WriterException("RS blocks mismatch");
        }
        if (i11 != ((i19 + i22) * i16) + ((i21 + i23) * i15)) {
            throw new WriterException("Total bytes mismatch");
        }
        if (i14 < i16) {
            iArr[0] = i19;
            iArr2[0] = i22;
        } else {
            iArr[0] = i21;
            iArr2[0] = i23;
        }
    }

    static i4.a r(i4.a aVar, int i11, int i12, int i13) throws WriterException {
        if (aVar.m() != i12) {
            throw new WriterException("Number of bits and data bytes does not match");
        }
        ArrayList arrayList = new ArrayList(i13);
        int i14 = 0;
        int iMax = 0;
        int iMax2 = 0;
        for (int i15 = 0; i15 < i13; i15++) {
            int[] iArr = new int[1];
            int[] iArr2 = new int[1];
            q(i11, i12, i13, i15, iArr, iArr2);
            int i16 = iArr[0];
            byte[] bArr = new byte[i16];
            aVar.o(i14 * 8, bArr, 0, i16);
            byte[] bArrO = o(bArr, iArr2[0]);
            arrayList.add(new com.google.zxing.qrcode.encoder.a(bArr, bArrO));
            iMax = Math.max(iMax, i16);
            iMax2 = Math.max(iMax2, bArrO.length);
            i14 += iArr[0];
        }
        if (i12 != i14) {
            throw new WriterException("Data bytes does not match offset");
        }
        i4.a aVar2 = new i4.a();
        for (int i17 = 0; i17 < iMax; i17++) {
            Iterator it = arrayList.iterator();
            while (it.hasNext()) {
                byte[] bArrA = ((com.google.zxing.qrcode.encoder.a) it.next()).a();
                if (i17 < bArrA.length) {
                    aVar2.f(bArrA[i17], 8);
                }
            }
        }
        for (int i18 = 0; i18 < iMax2; i18++) {
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                byte[] bArrB = ((com.google.zxing.qrcode.encoder.a) it2.next()).b();
                if (i18 < bArrB.length) {
                    aVar2.f(bArrB[i18], 8);
                }
            }
        }
        if (i11 == aVar2.m()) {
            return aVar2;
        }
        throw new WriterException("Interleaving error: " + i11 + " and " + aVar2.m() + " differ.");
    }

    static boolean s(String str) {
        byte[] bytes = str.getBytes(i4.d.f77792b);
        int length = bytes.length;
        if (length % 2 != 0) {
            return false;
        }
        for (int i11 = 0; i11 < length; i11 += 2) {
            int i12 = bytes[i11] & 255;
            if ((i12 < 129 || i12 > 159) && (i12 < 224 || i12 > 235)) {
                return false;
            }
        }
        return true;
    }

    private static l4.a t(ErrorCorrectionLevel errorCorrectionLevel, Mode mode, i4.a aVar, i4.a aVar2) throws WriterException {
        return m(i(mode, aVar, aVar2, m(i(mode, aVar, aVar2, l4.a.e(1)), errorCorrectionLevel)), errorCorrectionLevel);
    }

    static void u(int i11, i4.a aVar) throws WriterException {
        int i12 = i11 * 8;
        if (aVar.k() > i12) {
            throw new WriterException("data bits cannot fit in the QR Code" + aVar.k() + " > " + i12);
        }
        for (int i13 = 0; i13 < 4 && aVar.k() < i12; i13++) {
            aVar.d(false);
        }
        int iK = aVar.k() & 7;
        if (iK > 0) {
            while (iK < 8) {
                aVar.d(false);
                iK++;
            }
        }
        int iM = i11 - aVar.m();
        for (int i14 = 0; i14 < iM; i14++) {
            aVar.f((i14 & 1) == 0 ? 236 : 17, 8);
        }
        if (aVar.k() != i12) {
            throw new WriterException("Bits size does not equal capacity");
        }
    }

    static boolean v(int i11, l4.a aVar, ErrorCorrectionLevel errorCorrectionLevel) {
        return aVar.d() - aVar.c(errorCorrectionLevel).d() >= (i11 + 7) / 8;
    }
}
