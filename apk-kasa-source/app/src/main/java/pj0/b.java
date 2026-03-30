package pj0;

import java.util.Random;

/* JADX INFO: loaded from: classes8.dex */
public abstract class b {
    private static int a(int i11) {
        int i12 = 0;
        while ((i11 & 1) == 0) {
            i11 >>>= 1;
            i12++;
        }
        return i12;
    }

    private static void b(int[] iArr, int i11, int[] iArr2, int[] iArr3) {
        if (i11 < 0) {
            m.a(iArr.length, iArr2, iArr, iArr3);
        } else {
            System.arraycopy(iArr2, 0, iArr3, 0, iArr.length);
        }
    }

    private static int c(int[] iArr, int[] iArr2, int i11, int[] iArr3, int i12) {
        int i13;
        int length = iArr.length;
        int i14 = 0;
        while (true) {
            i13 = iArr2[0];
            if (i13 != 0) {
                break;
            }
            m.E(i11, iArr2, 0);
            i14 += 32;
        }
        int iA = a(i13);
        if (iA > 0) {
            m.C(i11, iArr2, iA, 0);
            i14 += iA;
        }
        for (int i15 = 0; i15 < i14; i15++) {
            if ((iArr3[0] & 1) != 0) {
                i12 += i12 < 0 ? m.e(length, iArr, iArr3) : m.P(length, iArr, iArr3);
            }
            m.B(length, iArr3, i12);
        }
        return i12;
    }

    public static void d(int[] iArr, int[] iArr2, int[] iArr3) {
        int length = iArr.length;
        if (m.y(length, iArr2)) {
            throw new IllegalArgumentException("'x' cannot be 0");
        }
        int iC = 0;
        if (m.x(length, iArr2)) {
            System.arraycopy(iArr2, 0, iArr3, 0, length);
            return;
        }
        int[] iArrK = m.k(length, iArr2);
        int[] iArrL = m.l(length);
        iArrL[0] = 1;
        int iC2 = (1 & iArrK[0]) == 0 ? c(iArr, iArrK, length, iArrL, 0) : 0;
        if (m.x(length, iArrK)) {
            b(iArr, iC2, iArrL, iArr3);
            return;
        }
        int[] iArrK2 = m.k(length, iArr);
        int[] iArrL2 = m.l(length);
        int i11 = length;
        while (true) {
            int i12 = i11 - 1;
            if (iArrK[i12] == 0 && iArrK2[i12] == 0) {
                i11--;
            } else if (m.s(i11, iArrK, iArrK2)) {
                m.P(i11, iArrK2, iArrK);
                iC2 = c(iArr, iArrK, i11, iArrL, iC2 + (m.P(length, iArrL2, iArrL) - iC));
                if (m.x(i11, iArrK)) {
                    b(iArr, iC2, iArrL, iArr3);
                    return;
                }
            } else {
                m.P(i11, iArrK, iArrK2);
                iC = c(iArr, iArrK2, i11, iArrL2, iC + (m.P(length, iArrL, iArrL2) - iC2));
                if (m.x(i11, iArrK2)) {
                    b(iArr, iC, iArrL2, iArr3);
                    return;
                }
            }
        }
    }

    public static int[] e(int[] iArr) {
        int length = iArr.length;
        Random random = new Random();
        int[] iArrL = m.l(length);
        int i11 = length - 1;
        int i12 = iArr[i11];
        int i13 = i12 | (i12 >>> 1);
        int i14 = i13 | (i13 >>> 2);
        int i15 = i14 | (i14 >>> 4);
        int i16 = i15 | (i15 >>> 8);
        int i17 = i16 | (i16 >>> 16);
        do {
            for (int i18 = 0; i18 != length; i18++) {
                iArrL[i18] = random.nextInt();
            }
            iArrL[i11] = iArrL[i11] & i17;
        } while (m.s(length, iArrL, iArr));
        return iArrL;
    }
}
