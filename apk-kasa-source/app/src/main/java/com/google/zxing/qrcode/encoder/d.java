package com.google.zxing.qrcode.encoder;

import androidx.databinding.library.baseAdapters.BR;
import com.google.zxing.WriterException;
import com.google.zxing.qrcode.decoder.ErrorCorrectionLevel;

/* JADX INFO: compiled from: MatrixUtil.java */
/* JADX INFO: loaded from: classes2.dex */
final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final int[][] f9225a = {new int[]{1, 1, 1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 1, 1, 1, 0, 1}, new int[]{1, 0, 0, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final int[][] f9226b = {new int[]{1, 1, 1, 1, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 0, 1, 0, 1}, new int[]{1, 0, 0, 0, 1}, new int[]{1, 1, 1, 1, 1}};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[][] f9227c = {new int[]{-1, -1, -1, -1, -1, -1, -1}, new int[]{6, 18, -1, -1, -1, -1, -1}, new int[]{6, 22, -1, -1, -1, -1, -1}, new int[]{6, 26, -1, -1, -1, -1, -1}, new int[]{6, 30, -1, -1, -1, -1, -1}, new int[]{6, 34, -1, -1, -1, -1, -1}, new int[]{6, 22, 38, -1, -1, -1, -1}, new int[]{6, 24, 42, -1, -1, -1, -1}, new int[]{6, 26, 46, -1, -1, -1, -1}, new int[]{6, 28, 50, -1, -1, -1, -1}, new int[]{6, 30, 54, -1, -1, -1, -1}, new int[]{6, 32, 58, -1, -1, -1, -1}, new int[]{6, 34, 62, -1, -1, -1, -1}, new int[]{6, 26, 46, 66, -1, -1, -1}, new int[]{6, 26, 48, 70, -1, -1, -1}, new int[]{6, 26, 50, 74, -1, -1, -1}, new int[]{6, 30, 54, 78, -1, -1, -1}, new int[]{6, 30, 56, 82, -1, -1, -1}, new int[]{6, 30, 58, 86, -1, -1, -1}, new int[]{6, 34, 62, 90, -1, -1, -1}, new int[]{6, 28, 50, 72, 94, -1, -1}, new int[]{6, 26, 50, 74, 98, -1, -1}, new int[]{6, 30, 54, 78, 102, -1, -1}, new int[]{6, 28, 54, 80, 106, -1, -1}, new int[]{6, 32, 58, 84, 110, -1, -1}, new int[]{6, 30, 58, 86, 114, -1, -1}, new int[]{6, 34, 62, 90, 118, -1, -1}, new int[]{6, 26, 50, 74, 98, 122, -1}, new int[]{6, 30, 54, 78, 102, BR.liveTagLiveData, -1}, new int[]{6, 26, 52, 78, 104, BR.longClickListener, -1}, new int[]{6, 30, 56, 82, 108, BR.maintenanceImgId, -1}, new int[]{6, 34, 60, 86, 112, BR.mapValid, -1}, new int[]{6, 30, 58, 86, 114, BR.memoriesViewModel, -1}, new int[]{6, 34, 62, 90, 118, BR.multiVM, -1}, new int[]{6, 30, 54, 78, 102, BR.liveTagLiveData, BR.onBoardingViewModel}, new int[]{6, 24, 50, 76, 102, 128, BR.onTimeChangedListener}, new int[]{6, 28, 54, 80, 106, BR.mainViewModel, BR.playProperly}, new int[]{6, 32, 58, 84, 110, BR.mapNameVisible, BR.positionName}, new int[]{6, 26, 54, 82, 110, BR.mapValid, BR.privacyOnHintText}, new int[]{6, 30, 58, 86, 114, BR.memoriesViewModel, BR.recordDuration}};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final int[][] f9228d = {new int[]{8, 0}, new int[]{8, 1}, new int[]{8, 2}, new int[]{8, 3}, new int[]{8, 4}, new int[]{8, 5}, new int[]{8, 7}, new int[]{8, 8}, new int[]{7, 8}, new int[]{5, 8}, new int[]{4, 8}, new int[]{3, 8}, new int[]{2, 8}, new int[]{1, 8}, new int[]{0, 8}};

    static void a(i4.a aVar, ErrorCorrectionLevel errorCorrectionLevel, l4.a aVar2, int i11, m4.a aVar3) throws WriterException {
        c(aVar3);
        d(aVar2, aVar3);
        l(errorCorrectionLevel, i11, aVar3);
        s(aVar2, aVar3);
        f(aVar, i11, aVar3);
    }

    static int b(int i11, int i12) {
        if (i12 == 0) {
            throw new IllegalArgumentException("0 polynomial");
        }
        int iN = n(i12);
        int iN2 = i11 << (iN - 1);
        while (n(iN2) >= iN) {
            iN2 ^= i12 << (n(iN2) - iN);
        }
        return iN2;
    }

    static void c(m4.a aVar) {
        aVar.a((byte) -1);
    }

    static void d(l4.a aVar, m4.a aVar2) throws WriterException {
        j(aVar2);
        e(aVar2);
        r(aVar, aVar2);
        k(aVar2);
    }

    private static void e(m4.a aVar) throws WriterException {
        if (aVar.b(8, aVar.d() - 8) == 0) {
            throw new WriterException();
        }
        aVar.f(8, aVar.d() - 8, 1);
    }

    static void f(i4.a aVar, int i11, m4.a aVar2) throws WriterException {
        boolean zJ;
        int iE = aVar2.e() - 1;
        int iD = aVar2.d() - 1;
        int i12 = 0;
        int i13 = -1;
        while (iE > 0) {
            if (iE == 6) {
                iE--;
            }
            while (iD >= 0 && iD < aVar2.d()) {
                for (int i14 = 0; i14 < 2; i14++) {
                    int i15 = iE - i14;
                    if (o(aVar2.b(i15, iD))) {
                        if (i12 < aVar.k()) {
                            zJ = aVar.j(i12);
                            i12++;
                        } else {
                            zJ = false;
                        }
                        if (i11 != -1 && c.f(i11, i15, iD)) {
                            zJ = !zJ;
                        }
                        aVar2.g(i15, iD, zJ);
                    }
                }
                iD += i13;
            }
            i13 = -i13;
            iD += i13;
            iE -= 2;
        }
        if (i12 == aVar.k()) {
            return;
        }
        throw new WriterException("Not all bits consumed: " + i12 + '/' + aVar.k());
    }

    private static void g(int i11, int i12, m4.a aVar) throws WriterException {
        for (int i13 = 0; i13 < 8; i13++) {
            int i14 = i11 + i13;
            if (!o(aVar.b(i14, i12))) {
                throw new WriterException();
            }
            aVar.f(i14, i12, 0);
        }
    }

    private static void h(int i11, int i12, m4.a aVar) {
        for (int i13 = 0; i13 < 5; i13++) {
            int[] iArr = f9226b[i13];
            for (int i14 = 0; i14 < 5; i14++) {
                aVar.f(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    private static void i(int i11, int i12, m4.a aVar) {
        for (int i13 = 0; i13 < 7; i13++) {
            int[] iArr = f9225a[i13];
            for (int i14 = 0; i14 < 7; i14++) {
                aVar.f(i11 + i14, i12 + i13, iArr[i14]);
            }
        }
    }

    private static void j(m4.a aVar) throws WriterException {
        int length = f9225a[0].length;
        i(0, 0, aVar);
        i(aVar.e() - length, 0, aVar);
        i(0, aVar.e() - length, aVar);
        g(0, 7, aVar);
        g(aVar.e() - 8, 7, aVar);
        g(0, aVar.e() - 8, aVar);
        m(7, 0, aVar);
        m((aVar.d() - 7) - 1, 0, aVar);
        m(7, aVar.d() - 7, aVar);
    }

    private static void k(m4.a aVar) {
        int i11 = 8;
        while (i11 < aVar.e() - 8) {
            int i12 = i11 + 1;
            int i13 = i12 % 2;
            if (o(aVar.b(i11, 6))) {
                aVar.f(i11, 6, i13);
            }
            if (o(aVar.b(6, i11))) {
                aVar.f(6, i11, i13);
            }
            i11 = i12;
        }
    }

    static void l(ErrorCorrectionLevel errorCorrectionLevel, int i11, m4.a aVar) throws WriterException {
        int iD;
        i4.a aVar2 = new i4.a();
        p(errorCorrectionLevel, i11, aVar2);
        for (int i12 = 0; i12 < aVar2.k(); i12++) {
            boolean zJ = aVar2.j((aVar2.k() - 1) - i12);
            int[] iArr = f9228d[i12];
            aVar.g(iArr[0], iArr[1], zJ);
            int iE = 8;
            if (i12 < 8) {
                iD = 8;
                iE = (aVar.e() - i12) - 1;
            } else {
                iD = (aVar.d() - 7) + (i12 - 8);
            }
            aVar.g(iE, iD, zJ);
        }
    }

    private static void m(int i11, int i12, m4.a aVar) throws WriterException {
        for (int i13 = 0; i13 < 7; i13++) {
            int i14 = i12 + i13;
            if (!o(aVar.b(i11, i14))) {
                throw new WriterException();
            }
            aVar.f(i11, i14, 0);
        }
    }

    static int n(int i11) {
        return 32 - Integer.numberOfLeadingZeros(i11);
    }

    private static boolean o(int i11) {
        return i11 == -1;
    }

    static void p(ErrorCorrectionLevel errorCorrectionLevel, int i11, i4.a aVar) throws WriterException {
        if (!m4.b.b(i11)) {
            throw new WriterException("Invalid mask pattern");
        }
        int bits = (errorCorrectionLevel.getBits() << 3) | i11;
        aVar.f(bits, 5);
        aVar.f(b(bits, 1335), 10);
        i4.a aVar2 = new i4.a();
        aVar2.f(21522, 15);
        aVar.r(aVar2);
        if (aVar.k() == 15) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar.k());
    }

    static void q(l4.a aVar, i4.a aVar2) throws WriterException {
        aVar2.f(aVar.f(), 6);
        aVar2.f(b(aVar.f(), 7973), 12);
        if (aVar2.k() == 18) {
            return;
        }
        throw new WriterException("should not happen but we got: " + aVar2.k());
    }

    private static void r(l4.a aVar, m4.a aVar2) {
        if (aVar.f() < 2) {
            return;
        }
        int[] iArr = f9227c[aVar.f() - 1];
        for (int i11 : iArr) {
            if (i11 >= 0) {
                for (int i12 : iArr) {
                    if (i12 >= 0 && o(aVar2.b(i12, i11))) {
                        h(i12 - 2, i11 - 2, aVar2);
                    }
                }
            }
        }
    }

    static void s(l4.a aVar, m4.a aVar2) throws WriterException {
        if (aVar.f() < 7) {
            return;
        }
        i4.a aVar3 = new i4.a();
        q(aVar, aVar3);
        int i11 = 17;
        for (int i12 = 0; i12 < 6; i12++) {
            for (int i13 = 0; i13 < 3; i13++) {
                boolean zJ = aVar3.j(i11);
                i11--;
                aVar2.g(i12, (aVar2.d() - 11) + i13, zJ);
                aVar2.g((aVar2.d() - 11) + i13, i12, zJ);
            }
        }
    }
}
