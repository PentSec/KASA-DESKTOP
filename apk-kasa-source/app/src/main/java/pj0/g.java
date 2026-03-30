package pj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g {
    public static int A(int i11, long j11, int[] iArr, int i12) {
        long j12 = ((long) i11) & 4294967295L;
        long j13 = j11 & 4294967295L;
        int i13 = i12 + 0;
        long j14 = (j12 * j13) + (((long) iArr[i13]) & 4294967295L) + 0;
        iArr[i13] = (int) j14;
        long j15 = j11 >>> 32;
        long j16 = (j12 * j15) + j13;
        int i14 = i12 + 1;
        long j17 = (j14 >>> 32) + j16 + (((long) iArr[i14]) & 4294967295L);
        iArr[i14] = (int) j17;
        int i15 = i12 + 2;
        long j18 = (j17 >>> 32) + j15 + (((long) iArr[i15]) & 4294967295L);
        iArr[i15] = (int) j18;
        int i16 = i12 + 3;
        long j19 = (j18 >>> 32) + (4294967295L & ((long) iArr[i16]));
        iArr[i16] = (int) j19;
        if ((j19 >>> 32) == 0) {
            return 0;
        }
        return m.w(8, iArr, i12, 4);
    }

    public static int B(int i11, int i12, int[] iArr, int i13) {
        long j11 = ((long) i11) & 4294967295L;
        long j12 = ((long) i12) & 4294967295L;
        int i14 = i13 + 0;
        long j13 = (j11 * j12) + (((long) iArr[i14]) & 4294967295L) + 0;
        iArr[i14] = (int) j13;
        int i15 = i13 + 1;
        long j14 = (j13 >>> 32) + j12 + (((long) iArr[i15]) & 4294967295L);
        iArr[i15] = (int) j14;
        long j15 = j14 >>> 32;
        int i16 = i13 + 2;
        long j16 = j15 + (((long) iArr[i16]) & 4294967295L);
        iArr[i16] = (int) j16;
        if ((j16 >>> 32) == 0) {
            return 0;
        }
        return m.w(8, iArr, i13, 3);
    }

    public static int C(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = 4294967295L;
        long j12 = ((long) iArr2[0]) & 4294967295L;
        long j13 = ((long) iArr2[1]) & 4294967295L;
        long j14 = ((long) iArr2[2]) & 4294967295L;
        long j15 = ((long) iArr2[3]) & 4294967295L;
        long j16 = ((long) iArr2[4]) & 4294967295L;
        long j17 = ((long) iArr2[5]) & 4294967295L;
        long j18 = ((long) iArr2[6]) & 4294967295L;
        long j19 = ((long) iArr2[7]) & 4294967295L;
        long j21 = 0;
        int i11 = 0;
        while (i11 < 8) {
            long j22 = j19;
            long j23 = ((long) iArr[i11]) & j11;
            int i12 = i11 + 0;
            long j24 = j17;
            long j25 = (j23 * j12) + (((long) iArr3[i12]) & j11) + 0;
            iArr3[i12] = (int) j25;
            int i13 = i11 + 1;
            long j26 = j13;
            long j27 = (j25 >>> 32) + (j23 * j13) + (((long) iArr3[i13]) & j11);
            iArr3[i13] = (int) j27;
            int i14 = i11 + 2;
            long j28 = (j27 >>> 32) + (j23 * j14) + (((long) iArr3[i14]) & j11);
            iArr3[i14] = (int) j28;
            int i15 = i11 + 3;
            long j29 = (j28 >>> 32) + (j23 * j15) + (((long) iArr3[i15]) & j11);
            iArr3[i15] = (int) j29;
            int i16 = i11 + 4;
            long j31 = (j29 >>> 32) + (j23 * j16) + (((long) iArr3[i16]) & j11);
            iArr3[i16] = (int) j31;
            int i17 = i11 + 5;
            long j32 = (j31 >>> 32) + (j23 * j24) + (((long) iArr3[i17]) & j11);
            iArr3[i17] = (int) j32;
            int i18 = i11 + 6;
            long j33 = (j32 >>> 32) + (j23 * j18) + (((long) iArr3[i18]) & j11);
            iArr3[i18] = (int) j33;
            int i19 = i11 + 7;
            long j34 = (j33 >>> 32) + (j23 * j22) + (((long) iArr3[i19]) & j11);
            iArr3[i19] = (int) j34;
            int i21 = i11 + 8;
            long j35 = (j34 >>> 32) + j21 + (((long) iArr3[i21]) & j11);
            iArr3[i21] = (int) j35;
            j21 = j35 >>> 32;
            i11 = i13;
            j19 = j22;
            j17 = j24;
            j13 = j26;
            j11 = 4294967295L;
        }
        return (int) j21;
    }

    public static int D(int i11, int[] iArr, int[] iArr2) {
        long j11 = ((long) i11) & 4294967295L;
        long j12 = ((((long) iArr2[0]) & 4294967295L) * j11) + (((long) iArr[0]) & 4294967295L) + 0;
        iArr2[0] = (int) j12;
        long j13 = (j12 >>> 32) + ((((long) iArr2[1]) & 4294967295L) * j11) + (((long) iArr[1]) & 4294967295L);
        iArr2[1] = (int) j13;
        long j14 = (j13 >>> 32) + ((((long) iArr2[2]) & 4294967295L) * j11) + (((long) iArr[2]) & 4294967295L);
        iArr2[2] = (int) j14;
        long j15 = (j14 >>> 32) + ((((long) iArr2[3]) & 4294967295L) * j11) + (((long) iArr[3]) & 4294967295L);
        iArr2[3] = (int) j15;
        long j16 = (j15 >>> 32) + ((((long) iArr2[4]) & 4294967295L) * j11) + (((long) iArr[4]) & 4294967295L);
        iArr2[4] = (int) j16;
        long j17 = (j16 >>> 32) + ((((long) iArr2[5]) & 4294967295L) * j11) + (((long) iArr[5]) & 4294967295L);
        iArr2[5] = (int) j17;
        long j18 = (j17 >>> 32) + ((((long) iArr2[6]) & 4294967295L) * j11) + (((long) iArr[6]) & 4294967295L);
        iArr2[6] = (int) j18;
        long j19 = (j18 >>> 32) + (j11 * (((long) iArr2[7]) & 4294967295L)) + (4294967295L & ((long) iArr[7]));
        iArr2[7] = (int) j19;
        return (int) (j19 >>> 32);
    }

    public static void E(int[] iArr, int i11, int[] iArr2, int i12) {
        long j11 = ((long) iArr[i11 + 0]) & 4294967295L;
        int i13 = 0;
        int i14 = 16;
        int i15 = 7;
        while (true) {
            int i16 = i15 - 1;
            long j12 = ((long) iArr[i11 + i15]) & 4294967295L;
            long j13 = j12 * j12;
            int i17 = i14 - 1;
            iArr2[i12 + i17] = (i13 << 31) | ((int) (j13 >>> 33));
            i14 = i17 - 1;
            iArr2[i12 + i14] = (int) (j13 >>> 1);
            i13 = (int) j13;
            if (i16 <= 0) {
                long j14 = j11 * j11;
                long j15 = (j14 >>> 33) | (((long) (i13 << 31)) & 4294967295L);
                iArr2[i12 + 0] = (int) j14;
                int i18 = ((int) (j14 >>> 32)) & 1;
                long j16 = ((long) iArr[i11 + 1]) & 4294967295L;
                int i19 = i12 + 2;
                long j17 = ((long) iArr2[i19]) & 4294967295L;
                long j18 = j15 + (j16 * j11);
                int i21 = (int) j18;
                iArr2[i12 + 1] = (i21 << 1) | i18;
                int i22 = i21 >>> 31;
                long j19 = j17 + (j18 >>> 32);
                long j21 = ((long) iArr[i11 + 2]) & 4294967295L;
                int i23 = i12 + 3;
                long j22 = ((long) iArr2[i23]) & 4294967295L;
                int i24 = i12 + 4;
                long j23 = ((long) iArr2[i24]) & 4294967295L;
                long j24 = j19 + (j21 * j11);
                int i25 = (int) j24;
                iArr2[i19] = (i25 << 1) | i22;
                long j25 = j22 + (j24 >>> 32) + (j21 * j16);
                long j26 = j23 + (j25 >>> 32);
                long j27 = ((long) iArr[i11 + 3]) & 4294967295L;
                int i26 = i12 + 5;
                long j28 = (((long) iArr2[i26]) & 4294967295L) + (j26 >>> 32);
                long j29 = j26 & 4294967295L;
                int i27 = i12 + 6;
                long j31 = (((long) iArr2[i27]) & 4294967295L) + (j28 >>> 32);
                long j32 = (j25 & 4294967295L) + (j27 * j11);
                int i28 = (int) j32;
                iArr2[i23] = (i28 << 1) | (i25 >>> 31);
                long j33 = j29 + (j32 >>> 32) + (j27 * j16);
                long j34 = (j28 & 4294967295L) + (j33 >>> 32) + (j27 * j21);
                long j35 = j31 + (j34 >>> 32);
                long j36 = j34 & 4294967295L;
                long j37 = ((long) iArr[i11 + 4]) & 4294967295L;
                int i29 = i12 + 7;
                long j38 = (((long) iArr2[i29]) & 4294967295L) + (j35 >>> 32);
                int i31 = i12 + 8;
                long j39 = (((long) iArr2[i31]) & 4294967295L) + (j38 >>> 32);
                long j41 = (j33 & 4294967295L) + (j37 * j11);
                int i32 = (int) j41;
                iArr2[i24] = (i32 << 1) | (i28 >>> 31);
                int i33 = i32 >>> 31;
                long j42 = j36 + (j41 >>> 32) + (j37 * j16);
                long j43 = (j35 & 4294967295L) + (j42 >>> 32) + (j37 * j21);
                long j44 = (j38 & 4294967295L) + (j43 >>> 32) + (j37 * j27);
                long j45 = j39 + (j44 >>> 32);
                long j46 = j44 & 4294967295L;
                long j47 = ((long) iArr[i11 + 5]) & 4294967295L;
                int i34 = i12 + 9;
                long j48 = (((long) iArr2[i34]) & 4294967295L) + (j45 >>> 32);
                long j49 = j45 & 4294967295L;
                int i35 = i12 + 10;
                long j51 = (((long) iArr2[i35]) & 4294967295L) + (j48 >>> 32);
                long j52 = (j42 & 4294967295L) + (j47 * j11);
                int i36 = (int) j52;
                iArr2[i26] = (i36 << 1) | i33;
                int i37 = i36 >>> 31;
                long j53 = (j43 & 4294967295L) + (j52 >>> 32) + (j47 * j16);
                long j54 = j46 + (j53 >>> 32) + (j47 * j21);
                long j55 = j49 + (j54 >>> 32) + (j47 * j27);
                long j56 = (j48 & 4294967295L) + (j55 >>> 32) + (j47 * j37);
                long j57 = j51 + (j56 >>> 32);
                long j58 = j56 & 4294967295L;
                long j59 = ((long) iArr[i11 + 6]) & 4294967295L;
                int i38 = i12 + 11;
                long j61 = (((long) iArr2[i38]) & 4294967295L) + (j57 >>> 32);
                long j62 = j57 & 4294967295L;
                int i39 = i12 + 12;
                long j63 = (((long) iArr2[i39]) & 4294967295L) + (j61 >>> 32);
                long j64 = (j53 & 4294967295L) + (j59 * j11);
                int i41 = (int) j64;
                iArr2[i27] = (i41 << 1) | i37;
                int i42 = i41 >>> 31;
                long j65 = (j54 & 4294967295L) + (j64 >>> 32) + (j59 * j16);
                long j66 = (j55 & 4294967295L) + (j65 >>> 32) + (j59 * j21);
                long j67 = j58 + (j66 >>> 32) + (j59 * j27);
                long j68 = j66 & 4294967295L;
                long j69 = j62 + (j67 >>> 32) + (j59 * j37);
                long j71 = (j61 & 4294967295L) + (j69 >>> 32) + (j59 * j47);
                long j72 = j63 + (j71 >>> 32);
                long j73 = j71 & 4294967295L;
                long j74 = ((long) iArr[i11 + 7]) & 4294967295L;
                int i43 = i12 + 13;
                long j75 = (((long) iArr2[i43]) & 4294967295L) + (j72 >>> 32);
                long j76 = j72 & 4294967295L;
                int i44 = i12 + 14;
                long j77 = (((long) iArr2[i44]) & 4294967295L) + (j75 >>> 32);
                long j78 = 4294967295L & j75;
                long j79 = (j65 & 4294967295L) + (j11 * j74);
                int i45 = (int) j79;
                iArr2[i29] = (i45 << 1) | i42;
                long j81 = j68 + (j79 >>> 32) + (j16 * j74);
                long j82 = (j67 & 4294967295L) + (j81 >>> 32) + (j74 * j21);
                long j83 = (j69 & 4294967295L) + (j82 >>> 32) + (j74 * j27);
                long j84 = j73 + (j83 >>> 32) + (j74 * j37);
                long j85 = j76 + (j84 >>> 32) + (j74 * j47);
                long j86 = j78 + (j85 >>> 32) + (j74 * j59);
                long j87 = j77 + (j86 >>> 32);
                int i46 = (int) j81;
                iArr2[i31] = (i45 >>> 31) | (i46 << 1);
                int i47 = i46 >>> 31;
                int i48 = (int) j82;
                iArr2[i34] = i47 | (i48 << 1);
                int i49 = i48 >>> 31;
                int i51 = (int) j83;
                iArr2[i35] = i49 | (i51 << 1);
                int i52 = i51 >>> 31;
                int i53 = (int) j84;
                iArr2[i38] = i52 | (i53 << 1);
                int i54 = i53 >>> 31;
                int i55 = (int) j85;
                iArr2[i39] = i54 | (i55 << 1);
                int i56 = i55 >>> 31;
                int i57 = (int) j86;
                iArr2[i43] = i56 | (i57 << 1);
                int i58 = i57 >>> 31;
                int i59 = (int) j87;
                iArr2[i44] = i58 | (i59 << 1);
                int i61 = i59 >>> 31;
                int i62 = i12 + 15;
                iArr2[i62] = i61 | ((iArr2[i62] + ((int) (j87 >>> 32))) << 1);
                return;
            }
            i15 = i16;
        }
    }

    public static void F(int[] iArr, int[] iArr2) {
        long j11 = ((long) iArr[0]) & 4294967295L;
        int i11 = 16;
        int i12 = 0;
        int i13 = 7;
        while (true) {
            int i14 = i13 - 1;
            long j12 = ((long) iArr[i13]) & 4294967295L;
            long j13 = j12 * j12;
            int i15 = i11 - 1;
            iArr2[i15] = (i12 << 31) | ((int) (j13 >>> 33));
            i11 = i15 - 1;
            iArr2[i11] = (int) (j13 >>> 1);
            int i16 = (int) j13;
            if (i14 <= 0) {
                long j14 = j11 * j11;
                long j15 = (((long) (i16 << 31)) & 4294967295L) | (j14 >>> 33);
                iArr2[0] = (int) j14;
                long j16 = ((long) iArr[1]) & 4294967295L;
                long j17 = ((long) iArr2[2]) & 4294967295L;
                long j18 = j15 + (j16 * j11);
                int i17 = (int) j18;
                iArr2[1] = (i17 << 1) | (((int) (j14 >>> 32)) & 1);
                long j19 = j17 + (j18 >>> 32);
                long j21 = ((long) iArr[2]) & 4294967295L;
                long j22 = ((long) iArr2[3]) & 4294967295L;
                long j23 = ((long) iArr2[4]) & 4294967295L;
                long j24 = j19 + (j21 * j11);
                int i18 = (int) j24;
                iArr2[2] = (i18 << 1) | (i17 >>> 31);
                long j25 = j22 + (j24 >>> 32) + (j21 * j16);
                long j26 = j23 + (j25 >>> 32);
                long j27 = ((long) iArr[3]) & 4294967295L;
                long j28 = (((long) iArr2[5]) & 4294967295L) + (j26 >>> 32);
                long j29 = j26 & 4294967295L;
                long j31 = (((long) iArr2[6]) & 4294967295L) + (j28 >>> 32);
                long j32 = (j25 & 4294967295L) + (j27 * j11);
                int i19 = (int) j32;
                iArr2[3] = (i19 << 1) | (i18 >>> 31);
                long j33 = j29 + (j32 >>> 32) + (j27 * j16);
                long j34 = (j28 & 4294967295L) + (j33 >>> 32) + (j27 * j21);
                long j35 = j31 + (j34 >>> 32);
                long j36 = j34 & 4294967295L;
                long j37 = ((long) iArr[4]) & 4294967295L;
                long j38 = (((long) iArr2[7]) & 4294967295L) + (j35 >>> 32);
                long j39 = j35 & 4294967295L;
                long j41 = (((long) iArr2[8]) & 4294967295L) + (j38 >>> 32);
                long j42 = (j33 & 4294967295L) + (j37 * j11);
                int i21 = (int) j42;
                iArr2[4] = (i19 >>> 31) | (i21 << 1);
                int i22 = i21 >>> 31;
                long j43 = j36 + (j42 >>> 32) + (j37 * j16);
                long j44 = j39 + (j43 >>> 32) + (j37 * j21);
                long j45 = (j38 & 4294967295L) + (j44 >>> 32) + (j37 * j27);
                long j46 = j41 + (j45 >>> 32);
                long j47 = j45 & 4294967295L;
                long j48 = ((long) iArr[5]) & 4294967295L;
                long j49 = (((long) iArr2[9]) & 4294967295L) + (j46 >>> 32);
                long j51 = j46 & 4294967295L;
                long j52 = (((long) iArr2[10]) & 4294967295L) + (j49 >>> 32);
                long j53 = (j43 & 4294967295L) + (j48 * j11);
                int i23 = (int) j53;
                iArr2[5] = (i23 << 1) | i22;
                long j54 = (j44 & 4294967295L) + (j53 >>> 32) + (j48 * j16);
                long j55 = j47 + (j54 >>> 32) + (j48 * j21);
                long j56 = j51 + (j55 >>> 32) + (j48 * j27);
                long j57 = (j49 & 4294967295L) + (j56 >>> 32) + (j48 * j37);
                long j58 = j52 + (j57 >>> 32);
                long j59 = ((long) iArr[6]) & 4294967295L;
                long j61 = (((long) iArr2[11]) & 4294967295L) + (j58 >>> 32);
                long j62 = j58 & 4294967295L;
                long j63 = (((long) iArr2[12]) & 4294967295L) + (j61 >>> 32);
                long j64 = (j54 & 4294967295L) + (j59 * j11);
                int i24 = (int) j64;
                iArr2[6] = (i24 << 1) | (i23 >>> 31);
                long j65 = (j55 & 4294967295L) + (j64 >>> 32) + (j59 * j16);
                long j66 = (j56 & 4294967295L) + (j65 >>> 32) + (j59 * j21);
                long j67 = (j57 & 4294967295L) + (j66 >>> 32) + (j59 * j27);
                long j68 = j62 + (j67 >>> 32) + (j59 * j37);
                long j69 = (j61 & 4294967295L) + (j68 >>> 32) + (j59 * j48);
                long j71 = j63 + (j69 >>> 32);
                long j72 = j69 & 4294967295L;
                long j73 = ((long) iArr[7]) & 4294967295L;
                long j74 = (((long) iArr2[13]) & 4294967295L) + (j71 >>> 32);
                long j75 = j71 & 4294967295L;
                long j76 = (((long) iArr2[14]) & 4294967295L) + (j74 >>> 32);
                long j77 = (j65 & 4294967295L) + (j11 * j73);
                int i25 = (int) j77;
                iArr2[7] = (i24 >>> 31) | (i25 << 1);
                int i26 = i25 >>> 31;
                long j78 = (j66 & 4294967295L) + (j77 >>> 32) + (j16 * j73);
                long j79 = (j67 & 4294967295L) + (j78 >>> 32) + (j73 * j21);
                long j81 = (j68 & 4294967295L) + (j79 >>> 32) + (j73 * j27);
                long j82 = j72 + (j81 >>> 32) + (j73 * j37);
                long j83 = j75 + (j82 >>> 32) + (j73 * j48);
                long j84 = (j74 & 4294967295L) + (j83 >>> 32) + (j73 * j59);
                long j85 = j76 + (j84 >>> 32);
                int i27 = (int) j78;
                iArr2[8] = i26 | (i27 << 1);
                int i28 = i27 >>> 31;
                int i29 = (int) j79;
                iArr2[9] = i28 | (i29 << 1);
                int i31 = i29 >>> 31;
                int i32 = (int) j81;
                iArr2[10] = i31 | (i32 << 1);
                int i33 = i32 >>> 31;
                int i34 = (int) j82;
                iArr2[11] = i33 | (i34 << 1);
                int i35 = i34 >>> 31;
                int i36 = (int) j83;
                iArr2[12] = i35 | (i36 << 1);
                int i37 = i36 >>> 31;
                int i38 = (int) j84;
                iArr2[13] = i37 | (i38 << 1);
                int i39 = i38 >>> 31;
                int i41 = (int) j85;
                iArr2[14] = i39 | (i41 << 1);
                iArr2[15] = (i41 >>> 31) | ((iArr2[15] + ((int) (j85 >>> 32))) << 1);
                return;
            }
            i13 = i14;
            i12 = i16;
        }
    }

    public static int G(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j11 = ((((long) iArr[i11 + 0]) & 4294967295L) - (((long) iArr2[i12 + 0]) & 4294967295L)) + 0;
        iArr3[i13 + 0] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[i11 + 1]) & 4294967295L) - (((long) iArr2[i12 + 1]) & 4294967295L));
        iArr3[i13 + 1] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[i11 + 2]) & 4294967295L) - (((long) iArr2[i12 + 2]) & 4294967295L));
        iArr3[i13 + 2] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[i11 + 3]) & 4294967295L) - (((long) iArr2[i12 + 3]) & 4294967295L));
        iArr3[i13 + 3] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[i11 + 4]) & 4294967295L) - (((long) iArr2[i12 + 4]) & 4294967295L));
        iArr3[i13 + 4] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[i11 + 5]) & 4294967295L) - (((long) iArr2[i12 + 5]) & 4294967295L));
        iArr3[i13 + 5] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[i11 + 6]) & 4294967295L) - (((long) iArr2[i12 + 6]) & 4294967295L));
        iArr3[i13 + 6] = (int) j17;
        long j18 = (j17 >> 32) + ((((long) iArr[i11 + 7]) & 4294967295L) - (((long) iArr2[i12 + 7]) & 4294967295L));
        iArr3[i13 + 7] = (int) j18;
        return (int) (j18 >> 32);
    }

    public static int H(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((((long) iArr[0]) & 4294967295L) - (((long) iArr2[0]) & 4294967295L)) + 0;
        iArr3[0] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr[1]) & 4294967295L) - (((long) iArr2[1]) & 4294967295L));
        iArr3[1] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr[2]) & 4294967295L) - (((long) iArr2[2]) & 4294967295L));
        iArr3[2] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr[3]) & 4294967295L) - (((long) iArr2[3]) & 4294967295L));
        iArr3[3] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr[4]) & 4294967295L) - (((long) iArr2[4]) & 4294967295L));
        iArr3[4] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr[5]) & 4294967295L) - (((long) iArr2[5]) & 4294967295L));
        iArr3[5] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr[6]) & 4294967295L) - (((long) iArr2[6]) & 4294967295L));
        iArr3[6] = (int) j17;
        long j18 = (j17 >> 32) + ((((long) iArr[7]) & 4294967295L) - (((long) iArr2[7]) & 4294967295L));
        iArr3[7] = (int) j18;
        return (int) (j18 >> 32);
    }

    public static int I(int[] iArr, int[] iArr2) {
        long j11 = ((((long) iArr2[0]) & 4294967295L) - (((long) iArr[0]) & 4294967295L)) + 0;
        iArr2[0] = (int) j11;
        long j12 = (j11 >> 32) + ((((long) iArr2[1]) & 4294967295L) - (((long) iArr[1]) & 4294967295L));
        iArr2[1] = (int) j12;
        long j13 = (j12 >> 32) + ((((long) iArr2[2]) & 4294967295L) - (((long) iArr[2]) & 4294967295L));
        iArr2[2] = (int) j13;
        long j14 = (j13 >> 32) + ((((long) iArr2[3]) & 4294967295L) - (((long) iArr[3]) & 4294967295L));
        iArr2[3] = (int) j14;
        long j15 = (j14 >> 32) + ((((long) iArr2[4]) & 4294967295L) - (((long) iArr[4]) & 4294967295L));
        iArr2[4] = (int) j15;
        long j16 = (j15 >> 32) + ((((long) iArr2[5]) & 4294967295L) - (((long) iArr[5]) & 4294967295L));
        iArr2[5] = (int) j16;
        long j17 = (j16 >> 32) + ((((long) iArr2[6]) & 4294967295L) - (((long) iArr[6]) & 4294967295L));
        iArr2[6] = (int) j17;
        long j18 = (j17 >> 32) + ((((long) iArr2[7]) & 4294967295L) - (4294967295L & ((long) iArr[7])));
        iArr2[7] = (int) j18;
        return (int) (j18 >> 32);
    }

    public static BigInteger J(int[] iArr) {
        byte[] bArr = new byte[32];
        for (int i11 = 0; i11 < 8; i11++) {
            int i12 = iArr[i11];
            if (i12 != 0) {
                org.bouncycastle.util.f.d(i12, bArr, (7 - i11) << 2);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static BigInteger K(long[] jArr) {
        byte[] bArr = new byte[32];
        for (int i11 = 0; i11 < 4; i11++) {
            long j11 = jArr[i11];
            if (j11 != 0) {
                org.bouncycastle.util.f.l(j11, bArr, (3 - i11) << 3);
            }
        }
        return new BigInteger(1, bArr);
    }

    public static void L(int[] iArr) {
        iArr[0] = 0;
        iArr[1] = 0;
        iArr[2] = 0;
        iArr[3] = 0;
        iArr[4] = 0;
        iArr[5] = 0;
        iArr[6] = 0;
        iArr[7] = 0;
    }

    public static int a(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + 0;
        iArr3[0] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr3[1] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr3[2] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr3[3] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr3[4] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L);
        iArr3[5] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L);
        iArr3[6] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L);
        iArr3[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int b(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + (((long) iArr3[0]) & 4294967295L) + 0;
        iArr3[0] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L) + (((long) iArr3[1]) & 4294967295L);
        iArr3[1] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L) + (((long) iArr3[2]) & 4294967295L);
        iArr3[2] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L) + (((long) iArr3[3]) & 4294967295L);
        iArr3[3] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L) + (((long) iArr3[4]) & 4294967295L);
        iArr3[4] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L) + (((long) iArr3[5]) & 4294967295L);
        iArr3[5] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L) + (((long) iArr3[6]) & 4294967295L);
        iArr3[6] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[7]) & 4294967295L) + (((long) iArr2[7]) & 4294967295L) + (((long) iArr3[7]) & 4294967295L);
        iArr3[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int c(int[] iArr, int i11, int[] iArr2, int i12, int i13) {
        int i14 = i12 + 0;
        long j11 = (((long) i13) & 4294967295L) + (((long) iArr[i11 + 0]) & 4294967295L) + (((long) iArr2[i14]) & 4294967295L);
        iArr2[i14] = (int) j11;
        int i15 = i12 + 1;
        long j12 = (j11 >>> 32) + (((long) iArr[i11 + 1]) & 4294967295L) + (((long) iArr2[i15]) & 4294967295L);
        iArr2[i15] = (int) j12;
        int i16 = i12 + 2;
        long j13 = (j12 >>> 32) + (((long) iArr[i11 + 2]) & 4294967295L) + (((long) iArr2[i16]) & 4294967295L);
        iArr2[i16] = (int) j13;
        int i17 = i12 + 3;
        long j14 = (j13 >>> 32) + (((long) iArr[i11 + 3]) & 4294967295L) + (((long) iArr2[i17]) & 4294967295L);
        iArr2[i17] = (int) j14;
        int i18 = i12 + 4;
        long j15 = (j14 >>> 32) + (((long) iArr[i11 + 4]) & 4294967295L) + (((long) iArr2[i18]) & 4294967295L);
        iArr2[i18] = (int) j15;
        int i19 = i12 + 5;
        long j16 = (j15 >>> 32) + (((long) iArr[i11 + 5]) & 4294967295L) + (((long) iArr2[i19]) & 4294967295L);
        iArr2[i19] = (int) j16;
        int i21 = i12 + 6;
        long j17 = (j16 >>> 32) + (((long) iArr[i11 + 6]) & 4294967295L) + (((long) iArr2[i21]) & 4294967295L);
        iArr2[i21] = (int) j17;
        int i22 = i12 + 7;
        long j18 = (j17 >>> 32) + (((long) iArr[i11 + 7]) & 4294967295L) + (4294967295L & ((long) iArr2[i22]));
        iArr2[i22] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int d(int[] iArr, int[] iArr2) {
        long j11 = (((long) iArr[0]) & 4294967295L) + (((long) iArr2[0]) & 4294967295L) + 0;
        iArr2[0] = (int) j11;
        long j12 = (j11 >>> 32) + (((long) iArr[1]) & 4294967295L) + (((long) iArr2[1]) & 4294967295L);
        iArr2[1] = (int) j12;
        long j13 = (j12 >>> 32) + (((long) iArr[2]) & 4294967295L) + (((long) iArr2[2]) & 4294967295L);
        iArr2[2] = (int) j13;
        long j14 = (j13 >>> 32) + (((long) iArr[3]) & 4294967295L) + (((long) iArr2[3]) & 4294967295L);
        iArr2[3] = (int) j14;
        long j15 = (j14 >>> 32) + (((long) iArr[4]) & 4294967295L) + (((long) iArr2[4]) & 4294967295L);
        iArr2[4] = (int) j15;
        long j16 = (j15 >>> 32) + (((long) iArr[5]) & 4294967295L) + (((long) iArr2[5]) & 4294967295L);
        iArr2[5] = (int) j16;
        long j17 = (j16 >>> 32) + (((long) iArr[6]) & 4294967295L) + (((long) iArr2[6]) & 4294967295L);
        iArr2[6] = (int) j17;
        long j18 = (j17 >>> 32) + (((long) iArr[7]) & 4294967295L) + (4294967295L & ((long) iArr2[7]));
        iArr2[7] = (int) j18;
        return (int) (j18 >>> 32);
    }

    public static int e(int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = i11 + 0;
        int i14 = i12 + 0;
        long j11 = (((long) iArr[i13]) & 4294967295L) + (((long) iArr2[i14]) & 4294967295L) + 0;
        int i15 = (int) j11;
        iArr[i13] = i15;
        iArr2[i14] = i15;
        int i16 = i11 + 1;
        int i17 = i12 + 1;
        long j12 = (j11 >>> 32) + (((long) iArr[i16]) & 4294967295L) + (((long) iArr2[i17]) & 4294967295L);
        int i18 = (int) j12;
        iArr[i16] = i18;
        iArr2[i17] = i18;
        int i19 = i11 + 2;
        int i21 = i12 + 2;
        long j13 = (j12 >>> 32) + (((long) iArr[i19]) & 4294967295L) + (((long) iArr2[i21]) & 4294967295L);
        int i22 = (int) j13;
        iArr[i19] = i22;
        iArr2[i21] = i22;
        int i23 = i11 + 3;
        int i24 = i12 + 3;
        long j14 = (j13 >>> 32) + (((long) iArr[i23]) & 4294967295L) + (((long) iArr2[i24]) & 4294967295L);
        int i25 = (int) j14;
        iArr[i23] = i25;
        iArr2[i24] = i25;
        int i26 = i11 + 4;
        int i27 = i12 + 4;
        long j15 = (j14 >>> 32) + (((long) iArr[i26]) & 4294967295L) + (((long) iArr2[i27]) & 4294967295L);
        int i28 = (int) j15;
        iArr[i26] = i28;
        iArr2[i27] = i28;
        int i29 = i11 + 5;
        int i31 = i12 + 5;
        long j16 = (j15 >>> 32) + (((long) iArr[i29]) & 4294967295L) + (((long) iArr2[i31]) & 4294967295L);
        int i32 = (int) j16;
        iArr[i29] = i32;
        iArr2[i31] = i32;
        int i33 = i11 + 6;
        int i34 = i12 + 6;
        long j17 = (j16 >>> 32) + (((long) iArr[i33]) & 4294967295L) + (((long) iArr2[i34]) & 4294967295L);
        int i35 = (int) j17;
        iArr[i33] = i35;
        iArr2[i34] = i35;
        int i36 = i11 + 7;
        int i37 = i12 + 7;
        long j18 = (j17 >>> 32) + (((long) iArr[i36]) & 4294967295L) + (4294967295L & ((long) iArr2[i37]));
        int i38 = (int) j18;
        iArr[i36] = i38;
        iArr2[i37] = i38;
        return (int) (j18 >>> 32);
    }

    public static void f(int[] iArr, int i11, int[] iArr2, int i12) {
        iArr2[i12 + 0] = iArr[i11 + 0];
        iArr2[i12 + 1] = iArr[i11 + 1];
        iArr2[i12 + 2] = iArr[i11 + 2];
        iArr2[i12 + 3] = iArr[i11 + 3];
        iArr2[i12 + 4] = iArr[i11 + 4];
        iArr2[i12 + 5] = iArr[i11 + 5];
        iArr2[i12 + 6] = iArr[i11 + 6];
        iArr2[i12 + 7] = iArr[i11 + 7];
    }

    public static void g(long[] jArr, int i11, long[] jArr2, int i12) {
        jArr2[i12 + 0] = jArr[i11 + 0];
        jArr2[i12 + 1] = jArr[i11 + 1];
        jArr2[i12 + 2] = jArr[i11 + 2];
        jArr2[i12 + 3] = jArr[i11 + 3];
    }

    public static int[] h() {
        return new int[8];
    }

    public static long[] i() {
        return new long[4];
    }

    public static int[] j() {
        return new int[16];
    }

    public static long[] k() {
        return new long[8];
    }

    public static boolean l(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        boolean zR = r(iArr, i11, iArr2, i12);
        if (zR) {
            G(iArr, i11, iArr2, i12, iArr3, i13);
        } else {
            G(iArr2, i12, iArr, i11, iArr3, i13);
        }
        return zR;
    }

    public static boolean m(int[] iArr, int[] iArr2) {
        for (int i11 = 7; i11 >= 0; i11--) {
            if (iArr[i11] != iArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static boolean n(long[] jArr, long[] jArr2) {
        for (int i11 = 3; i11 >= 0; i11--) {
            if (jArr[i11] != jArr2[i11]) {
                return false;
            }
        }
        return true;
    }

    public static int[] o(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        int[] iArrH = h();
        int i11 = 0;
        while (bigInteger.signum() != 0) {
            iArrH[i11] = bigInteger.intValue();
            bigInteger = bigInteger.shiftRight(32);
            i11++;
        }
        return iArrH;
    }

    public static long[] p(BigInteger bigInteger) {
        if (bigInteger.signum() < 0 || bigInteger.bitLength() > 256) {
            throw new IllegalArgumentException();
        }
        long[] jArrI = i();
        int i11 = 0;
        while (bigInteger.signum() != 0) {
            jArrI[i11] = bigInteger.longValue();
            bigInteger = bigInteger.shiftRight(64);
            i11++;
        }
        return jArrI;
    }

    public static int q(int[] iArr, int i11) {
        int i12;
        if (i11 == 0) {
            i12 = iArr[0];
        } else {
            if ((i11 & 255) != i11) {
                return 0;
            }
            i12 = iArr[i11 >>> 5] >>> (i11 & 31);
        }
        return i12 & 1;
    }

    public static boolean r(int[] iArr, int i11, int[] iArr2, int i12) {
        for (int i13 = 7; i13 >= 0; i13--) {
            int i14 = iArr[i11 + i13] ^ Integer.MIN_VALUE;
            int i15 = Integer.MIN_VALUE ^ iArr2[i12 + i13];
            if (i14 < i15) {
                return false;
            }
            if (i14 > i15) {
                return true;
            }
        }
        return true;
    }

    public static boolean s(int[] iArr, int[] iArr2) {
        for (int i11 = 7; i11 >= 0; i11--) {
            int i12 = iArr[i11] ^ Integer.MIN_VALUE;
            int i13 = Integer.MIN_VALUE ^ iArr2[i11];
            if (i12 < i13) {
                return false;
            }
            if (i12 > i13) {
                return true;
            }
        }
        return true;
    }

    public static boolean t(int[] iArr) {
        if (iArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 8; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean u(long[] jArr) {
        if (jArr[0] != 1) {
            return false;
        }
        for (int i11 = 1; i11 < 4; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean v(int[] iArr) {
        for (int i11 = 0; i11 < 8; i11++) {
            if (iArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static boolean w(long[] jArr) {
        for (int i11 = 0; i11 < 4; i11++) {
            if (jArr[i11] != 0) {
                return false;
            }
        }
        return true;
    }

    public static void x(int[] iArr, int i11, int[] iArr2, int i12, int[] iArr3, int i13) {
        long j11 = ((long) iArr2[i12 + 0]) & 4294967295L;
        long j12 = ((long) iArr2[i12 + 1]) & 4294967295L;
        long j13 = ((long) iArr2[i12 + 2]) & 4294967295L;
        long j14 = ((long) iArr2[i12 + 3]) & 4294967295L;
        long j15 = ((long) iArr2[i12 + 4]) & 4294967295L;
        long j16 = ((long) iArr2[i12 + 5]) & 4294967295L;
        long j17 = ((long) iArr2[i12 + 6]) & 4294967295L;
        long j18 = ((long) iArr2[i12 + 7]) & 4294967295L;
        long j19 = ((long) iArr[i11 + 0]) & 4294967295L;
        long j21 = (j19 * j11) + 0;
        iArr3[i13 + 0] = (int) j21;
        long j22 = (j21 >>> 32) + (j19 * j12);
        iArr3[i13 + 1] = (int) j22;
        long j23 = (j22 >>> 32) + (j19 * j13);
        iArr3[i13 + 2] = (int) j23;
        long j24 = (j23 >>> 32) + (j19 * j14);
        iArr3[i13 + 3] = (int) j24;
        long j25 = (j24 >>> 32) + (j19 * j15);
        iArr3[i13 + 4] = (int) j25;
        long j26 = (j25 >>> 32) + (j19 * j16);
        iArr3[i13 + 5] = (int) j26;
        long j27 = (j26 >>> 32) + (j19 * j17);
        iArr3[i13 + 6] = (int) j27;
        long j28 = j18;
        long j29 = (j27 >>> 32) + (j19 * j28);
        iArr3[i13 + 7] = (int) j29;
        iArr3[i13 + 8] = (int) (j29 >>> 32);
        int i14 = 1;
        int i15 = i13;
        int i16 = 1;
        while (i16 < 8) {
            i15 += i14;
            long j31 = ((long) iArr[i11 + i16]) & 4294967295L;
            int i17 = i15 + 0;
            long j32 = (j31 * j11) + (((long) iArr3[i17]) & 4294967295L) + 0;
            iArr3[i17] = (int) j32;
            int i18 = i15 + 1;
            long j33 = j28;
            long j34 = (j32 >>> 32) + (j31 * j12) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j34;
            int i19 = i15 + 2;
            long j35 = j13;
            long j36 = (j34 >>> 32) + (j31 * j13) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j36;
            int i21 = i15 + 3;
            long j37 = (j36 >>> 32) + (j31 * j14) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j37;
            int i22 = i15 + 4;
            long j38 = (j37 >>> 32) + (j31 * j15) + (((long) iArr3[i22]) & 4294967295L);
            iArr3[i22] = (int) j38;
            int i23 = i15 + 5;
            long j39 = (j38 >>> 32) + (j31 * j16) + (((long) iArr3[i23]) & 4294967295L);
            iArr3[i23] = (int) j39;
            int i24 = i15 + 6;
            long j41 = (j39 >>> 32) + (j31 * j17) + (((long) iArr3[i24]) & 4294967295L);
            iArr3[i24] = (int) j41;
            int i25 = i15 + 7;
            long j42 = (j41 >>> 32) + (j31 * j33) + (((long) iArr3[i25]) & 4294967295L);
            iArr3[i25] = (int) j42;
            iArr3[i15 + 8] = (int) (j42 >>> 32);
            i16++;
            j13 = j35;
            j28 = j33;
            j14 = j14;
            i14 = 1;
        }
    }

    public static void y(int[] iArr, int[] iArr2, int[] iArr3) {
        long j11 = ((long) iArr2[0]) & 4294967295L;
        long j12 = ((long) iArr2[1]) & 4294967295L;
        long j13 = ((long) iArr2[2]) & 4294967295L;
        long j14 = ((long) iArr2[3]) & 4294967295L;
        long j15 = ((long) iArr2[4]) & 4294967295L;
        long j16 = ((long) iArr2[5]) & 4294967295L;
        long j17 = ((long) iArr2[6]) & 4294967295L;
        long j18 = ((long) iArr2[7]) & 4294967295L;
        long j19 = ((long) iArr[0]) & 4294967295L;
        long j21 = (j19 * j11) + 0;
        iArr3[0] = (int) j21;
        long j22 = (j21 >>> 32) + (j19 * j12);
        iArr3[1] = (int) j22;
        long j23 = (j22 >>> 32) + (j19 * j13);
        iArr3[2] = (int) j23;
        long j24 = (j23 >>> 32) + (j19 * j14);
        iArr3[3] = (int) j24;
        long j25 = (j24 >>> 32) + (j19 * j15);
        iArr3[4] = (int) j25;
        long j26 = (j25 >>> 32) + (j19 * j16);
        iArr3[5] = (int) j26;
        long j27 = (j26 >>> 32) + (j19 * j17);
        iArr3[6] = (int) j27;
        long j28 = (j27 >>> 32) + (j19 * j18);
        iArr3[7] = (int) j28;
        iArr3[8] = (int) (j28 >>> 32);
        int i11 = 1;
        for (int i12 = 8; i11 < i12; i12 = 8) {
            long j29 = ((long) iArr[i11]) & 4294967295L;
            int i13 = i11 + 0;
            long j31 = (j29 * j11) + (((long) iArr3[i13]) & 4294967295L) + 0;
            iArr3[i13] = (int) j31;
            int i14 = i11 + 1;
            long j32 = j12;
            long j33 = (j31 >>> 32) + (j29 * j12) + (((long) iArr3[i14]) & 4294967295L);
            iArr3[i14] = (int) j33;
            int i15 = i11 + 2;
            long j34 = j16;
            long j35 = (j33 >>> 32) + (j29 * j13) + (((long) iArr3[i15]) & 4294967295L);
            iArr3[i15] = (int) j35;
            int i16 = i11 + 3;
            long j36 = (j35 >>> 32) + (j29 * j14) + (((long) iArr3[i16]) & 4294967295L);
            iArr3[i16] = (int) j36;
            int i17 = i11 + 4;
            long j37 = (j36 >>> 32) + (j29 * j15) + (((long) iArr3[i17]) & 4294967295L);
            iArr3[i17] = (int) j37;
            int i18 = i11 + 5;
            long j38 = (j37 >>> 32) + (j29 * j34) + (((long) iArr3[i18]) & 4294967295L);
            iArr3[i18] = (int) j38;
            int i19 = i11 + 6;
            long j39 = (j38 >>> 32) + (j29 * j17) + (((long) iArr3[i19]) & 4294967295L);
            iArr3[i19] = (int) j39;
            int i21 = i11 + 7;
            long j41 = (j39 >>> 32) + (j29 * j18) + (((long) iArr3[i21]) & 4294967295L);
            iArr3[i21] = (int) j41;
            iArr3[i11 + 8] = (int) (j41 >>> 32);
            i11 = i14;
            j11 = j11;
            j12 = j32;
            j16 = j34;
        }
    }

    public static long z(int i11, int[] iArr, int i12, int[] iArr2, int i13, int[] iArr3, int i14) {
        long j11 = ((long) i11) & 4294967295L;
        long j12 = ((long) iArr[i12 + 0]) & 4294967295L;
        long j13 = (j11 * j12) + (((long) iArr2[i13 + 0]) & 4294967295L) + 0;
        iArr3[i14 + 0] = (int) j13;
        long j14 = ((long) iArr[i12 + 1]) & 4294967295L;
        long j15 = (j13 >>> 32) + (j11 * j14) + j12 + (((long) iArr2[i13 + 1]) & 4294967295L);
        iArr3[i14 + 1] = (int) j15;
        long j16 = j15 >>> 32;
        long j17 = ((long) iArr[i12 + 2]) & 4294967295L;
        long j18 = j16 + (j11 * j17) + j14 + (((long) iArr2[i13 + 2]) & 4294967295L);
        iArr3[i14 + 2] = (int) j18;
        long j19 = ((long) iArr[i12 + 3]) & 4294967295L;
        long j21 = (j18 >>> 32) + (j11 * j19) + j17 + (((long) iArr2[i13 + 3]) & 4294967295L);
        iArr3[i14 + 3] = (int) j21;
        long j22 = ((long) iArr[i12 + 4]) & 4294967295L;
        long j23 = (j21 >>> 32) + (j11 * j22) + j19 + (((long) iArr2[i13 + 4]) & 4294967295L);
        iArr3[i14 + 4] = (int) j23;
        long j24 = ((long) iArr[i12 + 5]) & 4294967295L;
        long j25 = (j23 >>> 32) + (j11 * j24) + j22 + (((long) iArr2[i13 + 5]) & 4294967295L);
        iArr3[i14 + 5] = (int) j25;
        long j26 = ((long) iArr[i12 + 6]) & 4294967295L;
        long j27 = (j25 >>> 32) + (j11 * j26) + j24 + (((long) iArr2[i13 + 6]) & 4294967295L);
        iArr3[i14 + 6] = (int) j27;
        long j28 = ((long) iArr[i12 + 7]) & 4294967295L;
        long j29 = (j27 >>> 32) + (j11 * j28) + j26 + (4294967295L & ((long) iArr2[i13 + 7]));
        iArr3[i14 + 7] = (int) j29;
        return (j29 >>> 32) + j28;
    }
}
