package io.netty.handler.codec.compression;

import io.netty.handler.codec.dns.DnsRecord;

/* JADX INFO: loaded from: classes7.dex */
final class Bzip2DivSufSort {
    private static final int BUCKET_A_SIZE = 256;
    private static final int BUCKET_B_SIZE = 65536;
    private static final int INSERTIONSORT_THRESHOLD = 8;
    private static final int[] LOG_2_TABLE = {-1, 0, 1, 1, 2, 2, 2, 2, 3, 3, 3, 3, 3, 3, 3, 3, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 4, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 5, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 6, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7, 7};
    private static final int SS_BLOCKSIZE = 1024;
    private static final int STACK_SIZE = 64;
    private final int[] SA;
    private final byte[] T;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final int f78727n;

    private static class PartitionResult {
        final int first;
        final int last;

        PartitionResult(int i11, int i12) {
            this.first = i11;
            this.last = i12;
        }
    }

    private static class StackEntry {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final int f78728a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final int f78729b;

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final int f78730c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final int f78731d;

        StackEntry(int i11, int i12, int i13, int i14) {
            this.f78728a = i11;
            this.f78729b = i12;
            this.f78730c = i13;
            this.f78731d = i14;
        }
    }

    private static class TRBudget {
        int budget;
        int chance;

        TRBudget(int i11, int i12) {
            this.budget = i11;
            this.chance = i12;
        }

        boolean update(int i11, int i12) {
            int i13 = this.budget - i12;
            this.budget = i13;
            if (i13 <= 0) {
                int i14 = this.chance - 1;
                this.chance = i14;
                if (i14 == 0) {
                    return false;
                }
                this.budget = i13 + i11;
            }
            return true;
        }
    }

    Bzip2DivSufSort(byte[] bArr, int[] iArr, int i11) {
        this.T = bArr;
        this.SA = iArr;
        this.f78727n = i11;
    }

    private static int BUCKET_B(int i11, int i12) {
        return i11 | (i12 << 8);
    }

    private static int BUCKET_BSTAR(int i11, int i12) {
        return (i11 << 8) | i12;
    }

    private int constructBWT(int[] iArr, int[] iArr2) {
        byte[] bArr = this.T;
        int[] iArr3 = this.SA;
        int i11 = this.f78727n;
        int i12 = DnsRecord.CLASS_NONE;
        int i13 = 0;
        int i14 = 0;
        while (i12 >= 0) {
            int i15 = i12 + 1;
            int i16 = iArr2[BUCKET_BSTAR(i12, i15)];
            int i17 = -1;
            int i18 = 0;
            for (int i19 = iArr[i15]; i16 <= i19; i19--) {
                int i21 = iArr3[i19];
                if (i21 >= 0) {
                    int i22 = i21 - 1;
                    if (i22 < 0) {
                        i22 = i11 - 1;
                    }
                    int i23 = bArr[i22] & 255;
                    if (i23 <= i12) {
                        iArr3[i19] = ~i21;
                        if (i22 > 0 && (bArr[i22 - 1] & 255) > i23) {
                            i22 = ~i22;
                        }
                        if (i17 == i23) {
                            i18--;
                            iArr3[i18] = i22;
                        } else {
                            if (i17 >= 0) {
                                iArr2[BUCKET_B(i17, i12)] = i18;
                            }
                            i18 = iArr2[BUCKET_B(i23, i12)] - 1;
                            iArr3[i18] = i22;
                            i17 = i23;
                        }
                    }
                } else {
                    iArr3[i19] = ~i21;
                }
            }
            i12--;
            i13 = i18;
            i14 = i17;
        }
        int i24 = -1;
        for (int i25 = 0; i25 < i11; i25++) {
            int i26 = iArr3[i25];
            if (i26 >= 0) {
                int i27 = i26 - 1;
                if (i27 < 0) {
                    i27 = i11 - 1;
                }
                int i28 = bArr[i27] & 255;
                if (i28 >= (bArr[i27 + 1] & 255)) {
                    if (i27 > 0 && (bArr[i27 - 1] & 255) < i28) {
                        i27 = ~i27;
                    }
                    if (i28 == i14) {
                        i13++;
                        iArr3[i13] = i27;
                    } else {
                        if (i14 != -1) {
                            iArr[i14] = i13;
                        }
                        i13 = iArr[i28] + 1;
                        iArr3[i13] = i27;
                        i14 = i28;
                    }
                }
            } else {
                i26 = ~i26;
            }
            if (i26 == 0) {
                iArr3[i25] = bArr[i11 - 1];
                i24 = i25;
            } else {
                iArr3[i25] = bArr[i26 - 1];
            }
        }
        return i24;
    }

    private static int getIDX(int i11) {
        return i11 >= 0 ? i11 : ~i11;
    }

    /* JADX WARN: Removed duplicated region for block: B:121:0x01be A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0134 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0104  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:71:0x0128 -> B:56:0x00fc). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void lsIntroSort(int r21, int r22, int r23, int r24, int r25) {
        /*
            Method dump skipped, instruction units count: 462
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.lsIntroSort(int, int, int, int, int):void");
    }

    private void lsSort(int i11, int i12, int i13) {
        int i14;
        int[] iArr = this.SA;
        int i15 = i13 + i11;
        while (true) {
            int i16 = 0;
            if ((-i12) >= iArr[0]) {
                return;
            }
            int i17 = 0;
            int i18 = 0;
            do {
                int i19 = iArr[i18];
                if (i19 < 0) {
                    i18 -= i19;
                    i17 += i19;
                } else {
                    if (i17 != 0) {
                        iArr[i18 + i17] = i17;
                        i14 = 0;
                    } else {
                        i14 = i17;
                    }
                    int i21 = iArr[i19 + i11] + 1;
                    lsIntroSort(i11, i15, i11 + i12, i18, i21);
                    i17 = i14;
                    i18 = i21;
                }
            } while (i18 < i12);
            if (i17 != 0) {
                iArr[i18 + i17] = i17;
            }
            int i22 = i15 - i11;
            if (i12 < i22) {
                do {
                    int i23 = iArr[i16];
                    if (i23 < 0) {
                        i16 -= i23;
                    } else {
                        int i24 = iArr[i23 + i11] + 1;
                        while (i16 < i24) {
                            iArr[iArr[i16] + i11] = i16;
                            i16++;
                        }
                        i16 = i24;
                    }
                } while (i16 < i12);
                return;
            }
            i15 += i22;
        }
    }

    private void lsUpdateGroup(int i11, int i12, int i13) {
        int[] iArr = this.SA;
        while (i12 < i13) {
            if (iArr[i12] >= 0) {
                int i14 = i12;
                do {
                    iArr[iArr[i14] + i11] = i14;
                    i14++;
                    if (i14 >= i13) {
                        break;
                    }
                } while (iArr[i14] >= 0);
                iArr[i12] = i12 - i14;
                if (i13 <= i14) {
                    return;
                } else {
                    i12 = i14;
                }
            }
            int i15 = i12;
            do {
                iArr[i15] = ~iArr[i15];
                i15++;
            } while (iArr[i15] < 0);
            do {
                iArr[iArr[i12] + i11] = i15;
                i12++;
            } while (i12 <= i15);
            i12 = i15 + 1;
        }
    }

    private int sortTypeBstar(int[] iArr, int[] iArr2) {
        boolean z11;
        int i11;
        boolean z12;
        int i12;
        int i13;
        int i14;
        int i15;
        int[] iArr3;
        int i16;
        int i17;
        byte b11;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        byte[] bArr = this.T;
        int[] iArr4 = this.SA;
        int i26 = this.f78727n;
        int[] iArr5 = new int[256];
        int i27 = 1;
        while (true) {
            z11 = false;
            i11 = 255;
            if (i27 >= i26) {
                break;
            }
            byte b12 = bArr[i27 - 1];
            byte b13 = bArr[i27];
            if (b12 == b13) {
                i27++;
            } else if ((b12 & 255) > (b13 & 255)) {
                z12 = false;
            }
        }
        z12 = true;
        int i28 = i26 - 1;
        byte b14 = bArr[i28];
        int i29 = b14 & 255;
        byte b15 = bArr[0];
        int i31 = b15 & 255;
        if (i29 < i31 || (b14 == b15 && z12)) {
            if (z12) {
                int iBUCKET_B = BUCKET_B(i29, i31);
                iArr2[iBUCKET_B] = iArr2[iBUCKET_B] + 1;
                i12 = i26;
            } else {
                int iBUCKET_BSTAR = BUCKET_BSTAR(i29, i31);
                iArr2[iBUCKET_BSTAR] = iArr2[iBUCKET_BSTAR] + 1;
                i12 = i26 - 1;
                iArr4[i12] = i28;
            }
            i13 = i28 - 1;
            while (i13 >= 0) {
                int i32 = bArr[i13] & 255;
                int i33 = bArr[i13 + 1] & 255;
                if (i32 <= i33) {
                    int iBUCKET_B2 = BUCKET_B(i32, i33);
                    iArr2[iBUCKET_B2] = iArr2[iBUCKET_B2] + 1;
                    i13--;
                }
            }
        } else {
            i12 = i26;
            i13 = i28;
        }
        while (i13 >= 0) {
            do {
                int i34 = bArr[i13] & 255;
                iArr[i34] = iArr[i34] + 1;
                i13--;
                if (i13 < 0) {
                    break;
                }
            } while ((bArr[i13] & 255) >= (bArr[i13 + 1] & 255));
            if (i13 >= 0) {
                int iBUCKET_BSTAR2 = BUCKET_BSTAR(bArr[i13] & 255, bArr[i13 + 1] & 255);
                iArr2[iBUCKET_BSTAR2] = iArr2[iBUCKET_BSTAR2] + 1;
                i12--;
                iArr4[i12] = i13;
                while (true) {
                    i13--;
                    if (i13 < 0 || (i24 = bArr[i13] & 255) > (i25 = bArr[i13 + 1] & 255)) {
                        break;
                    }
                    int iBUCKET_B3 = BUCKET_B(i24, i25);
                    iArr2[iBUCKET_B3] = iArr2[iBUCKET_B3] + 1;
                }
            }
        }
        int i35 = i26 - i12;
        if (i35 == 0) {
            for (int i36 = 0; i36 < i26; i36++) {
                iArr4[i36] = i36;
            }
            return 0;
        }
        int i37 = 0;
        int i38 = 0;
        int i39 = -1;
        while (i37 < 256) {
            int i41 = iArr[i37] + i39;
            iArr[i37] = i39 + i38;
            int i42 = i41 + iArr2[BUCKET_B(i37, i37)];
            int i43 = i37 + 1;
            for (int i44 = i43; i44 < 256; i44++) {
                i38 += iArr2[BUCKET_BSTAR(i37, i44)];
                iArr2[(i37 << 8) | i44] = i38;
                i42 += iArr2[BUCKET_B(i37, i44)];
            }
            i37 = i43;
            i39 = i42;
        }
        int i45 = i26 - i35;
        for (int i46 = i35 - 2; i46 >= 0; i46--) {
            int i47 = iArr4[i45 + i46];
            int iBUCKET_BSTAR3 = BUCKET_BSTAR(bArr[i47] & 255, bArr[i47 + 1] & 255);
            int i48 = iArr2[iBUCKET_BSTAR3] - 1;
            iArr2[iBUCKET_BSTAR3] = i48;
            iArr4[i48] = i46;
        }
        int i49 = iArr4[(i45 + i35) - 1];
        int iBUCKET_BSTAR4 = BUCKET_BSTAR(bArr[i49] & 255, bArr[i49 + 1] & 255);
        int i51 = iArr2[iBUCKET_BSTAR4] - 1;
        iArr2[iBUCKET_BSTAR4] = i51;
        int i52 = i35 - 1;
        iArr4[i51] = i52;
        int i53 = i26 - (i35 * 2);
        if (i53 <= 256) {
            i14 = 256;
            iArr3 = iArr5;
            i15 = 0;
        } else {
            i14 = i53;
            i15 = i35;
            iArr3 = iArr4;
        }
        int i54 = i35;
        int i55 = 255;
        while (i54 > 0) {
            int i56 = i54;
            int i57 = i11;
            while (i55 < i57) {
                int i58 = iArr2[BUCKET_BSTAR(i55, i57)];
                if (1 < i56 - i58) {
                    boolean z13 = iArr4[i58] == i52 ? true : z11;
                    i19 = i57;
                    i21 = i55;
                    i22 = i52;
                    i23 = i35;
                    subStringSort(i45, i58, i56, iArr3, i15, i14, 2, z13, i26);
                } else {
                    i19 = i57;
                    i21 = i55;
                    i22 = i52;
                    i23 = i35;
                }
                i57 = i19 - 1;
                i35 = i23;
                i56 = i58;
                i55 = i21;
                i52 = i22;
                z11 = false;
            }
            i55--;
            i54 = i56;
            i11 = 255;
            z11 = false;
        }
        int i59 = i52;
        int i61 = i35;
        while (i52 >= 0) {
            if (iArr4[i52] >= 0) {
                int i62 = i52;
                do {
                    iArr4[i61 + iArr4[i62]] = i62;
                    i62--;
                    if (i62 < 0) {
                        break;
                    }
                } while (iArr4[i62] >= 0);
                iArr4[i62 + 1] = i62 - i52;
                if (i62 <= 0) {
                    break;
                }
                i52 = i62;
            }
            int i63 = i52;
            do {
                int i64 = ~iArr4[i63];
                iArr4[i63] = i64;
                iArr4[i61 + i64] = i52;
                i63--;
                i18 = iArr4[i63];
            } while (i18 < 0);
            iArr4[i61 + i18] = i52;
            i52 = i63 - 1;
        }
        trSort(i61, i61, 1);
        byte b16 = bArr[i28];
        int i65 = b16 & 255;
        byte b17 = bArr[0];
        if (i65 < (b17 & 255) || (b16 == b17 && z12)) {
            if (z12) {
                i16 = i61;
            } else {
                i16 = i61 - 1;
                iArr4[iArr4[i61 + i16]] = i28;
            }
            i17 = i28 - 1;
            while (i17 >= 0) {
                b11 = 255;
                if ((bArr[i17] & 255) <= (bArr[i17 + 1] & 255)) {
                    i17--;
                }
                break;
            }
        } else {
            i16 = i61;
            i17 = i28;
        }
        b11 = 255;
        break;
        while (i17 >= 0) {
            do {
                i17--;
                if (i17 < 0) {
                    break;
                }
            } while ((bArr[i17] & b11) >= (bArr[i17 + 1] & b11));
            if (i17 >= 0) {
                i16--;
                iArr4[iArr4[i61 + i16]] = i17;
                do {
                    i17--;
                    if (i17 >= 0) {
                    }
                } while ((bArr[i17] & b11) <= (bArr[i17 + 1] & b11));
            }
        }
        int i66 = i59;
        for (int i67 = b11; i67 >= 0; i67--) {
            for (int i68 = b11; i67 < i68; i68--) {
                int i69 = i28 - iArr2[BUCKET_B(i67, i68)];
                iArr2[BUCKET_B(i67, i68)] = i28 + 1;
                int i71 = iArr2[BUCKET_BSTAR(i67, i68)];
                i28 = i69;
                while (i71 <= i66) {
                    iArr4[i28] = iArr4[i66];
                    i28--;
                    i66--;
                }
            }
            int i72 = i28 - iArr2[BUCKET_B(i67, i67)];
            iArr2[BUCKET_B(i67, i67)] = i28 + 1;
            if (i67 < b11) {
                iArr2[BUCKET_BSTAR(i67, i67 + 1)] = i72 + 1;
            }
            i28 = iArr[i67];
        }
        return i61;
    }

    private static void ssBlockSwap(int[] iArr, int i11, int[] iArr2, int i12, int i13) {
        while (i13 > 0) {
            swapElements(iArr, i11, iArr2, i12);
            i13--;
            i11++;
            i12++;
        }
    }

    private int ssCompare(int i11, int i12, int i13) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i14 = iArr[i11 + 1] + 2;
        int i15 = iArr[i12 + 1] + 2;
        int i16 = iArr[i11] + i13;
        int i17 = i13 + iArr[i12];
        while (i16 < i14 && i17 < i15 && bArr[i16] == bArr[i17]) {
            i16++;
            i17++;
        }
        if (i16 >= i14) {
            return i17 < i15 ? -1 : 0;
        }
        if (i17 < i15) {
            return (bArr[i16] & 255) - (bArr[i17] & 255);
        }
        return 1;
    }

    private int ssCompareLast(int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i16 = iArr[i12] + i14;
        int i17 = i14 + iArr[i13];
        int i18 = iArr[i13 + 1] + 2;
        while (i16 < i15 && i17 < i18 && bArr[i16] == bArr[i17]) {
            i16++;
            i17++;
        }
        if (i16 < i15) {
            if (i17 < i18) {
                return (bArr[i16] & 255) - (bArr[i17] & 255);
            }
            return 1;
        }
        if (i17 == i18) {
            return 1;
        }
        int i19 = i16 % i15;
        int i21 = iArr[i11] + 2;
        while (i19 < i21 && i17 < i18 && bArr[i19] == bArr[i17]) {
            i19++;
            i17++;
        }
        if (i19 >= i21) {
            return i17 < i18 ? -1 : 0;
        }
        if (i17 < i18) {
            return (bArr[i19] & 255) - (bArr[i17] & 255);
        }
        return 1;
    }

    private void ssFixdown(int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i16 = iArr[i13 + i14];
        int i17 = bArr[iArr[i12 + i16] + i11] & 255;
        while (true) {
            int i18 = (i14 * 2) + 1;
            if (i18 >= i15) {
                break;
            }
            int i19 = i18 + 1;
            int i21 = bArr[iArr[iArr[i13 + i18] + i12] + i11] & 255;
            int i22 = bArr[iArr[iArr[i13 + i19] + i12] + i11] & 255;
            if (i21 < i22) {
                i18 = i19;
                i21 = i22;
            }
            if (i21 <= i17) {
                break;
            }
            iArr[i14 + i13] = iArr[i13 + i18];
            i14 = i18;
        }
        iArr[i13 + i14] = i16;
    }

    private void ssHeapSort(int i11, int i12, int i13, int i14) {
        int i15;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i16 = i14 % 2;
        if (i16 == 0) {
            int i17 = i14 - 1;
            int i18 = (i17 / 2) + i13;
            int i19 = i13 + i17;
            if ((bArr[iArr[iArr[i18] + i12] + i11] & 255) < (bArr[iArr[iArr[i19] + i12] + i11] & 255)) {
                swapElements(iArr, i19, iArr, i18);
            }
            i15 = i17;
        } else {
            i15 = i14;
        }
        for (int i21 = (i15 / 2) - 1; i21 >= 0; i21--) {
            ssFixdown(i11, i12, i13, i21, i15);
        }
        if (i16 == 0) {
            swapElements(iArr, i13, iArr, i13 + i15);
            ssFixdown(i11, i12, i13, 0, i15);
        }
        for (int i22 = i15 - 1; i22 > 0; i22--) {
            int i23 = iArr[i13];
            int i24 = i13 + i22;
            iArr[i13] = iArr[i24];
            ssFixdown(i11, i12, i13, 0, i22);
            iArr[i24] = i23;
        }
    }

    private void ssInsertionSort(int i11, int i12, int i13, int i14) {
        int iSsCompare;
        int[] iArr = this.SA;
        for (int i15 = i13 - 2; i12 <= i15; i15--) {
            int i16 = iArr[i15];
            int i17 = i15 + 1;
            do {
                iSsCompare = ssCompare(i11 + i16, iArr[i17] + i11, i14);
                if (iSsCompare <= 0) {
                    break;
                }
                do {
                    iArr[i17 - 1] = iArr[i17];
                    i17++;
                    if (i17 >= i13) {
                        break;
                    }
                } while (iArr[i17] < 0);
            } while (i13 > i17);
            if (iSsCompare == 0) {
                iArr[i17] = ~iArr[i17];
            }
            iArr[i17 - 1] = i16;
        }
    }

    private static int ssLog(int i11) {
        return (65280 & i11) != 0 ? LOG_2_TABLE[(i11 >> 8) & 255] + 8 : LOG_2_TABLE[i11 & 255];
    }

    private int ssMedian3(int i11, int i12, int i13, int i14, int i15) {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i16 = bArr[iArr[iArr[i13] + i12] + i11] & 255;
        int i17 = bArr[iArr[iArr[i14] + i12] + i11] & 255;
        int i18 = bArr[i11 + iArr[i12 + iArr[i15]]] & 255;
        if (i16 <= i17) {
            i14 = i13;
            i13 = i14;
            i17 = i16;
            i16 = i17;
        }
        return i16 > i18 ? i17 > i18 ? i14 : i15 : i13;
    }

    private int ssMedian5(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i28 = bArr[iArr[iArr[i13] + i12] + i11] & 255;
        int i29 = bArr[iArr[iArr[i14] + i12] + i11] & 255;
        int i31 = bArr[iArr[iArr[i15] + i12] + i11] & 255;
        int i32 = bArr[iArr[iArr[i16] + i12] + i11] & 255;
        int i33 = bArr[iArr[iArr[i17] + i12] + i11] & 255;
        if (i29 > i31) {
            i18 = i15;
            i19 = i29;
            i21 = i14;
        } else {
            i18 = i14;
            i19 = i31;
            i31 = i29;
            i21 = i15;
        }
        if (i32 > i33) {
            i23 = i33;
            i22 = i32;
            i25 = i16;
            i24 = i17;
        } else {
            i22 = i33;
            i23 = i32;
            i24 = i16;
            i25 = i17;
        }
        if (i31 > i23) {
            int i34 = i21;
            i21 = i25;
            i25 = i34;
            int i35 = i22;
            i22 = i19;
            i19 = i35;
        } else {
            i18 = i24;
            i31 = i23;
        }
        if (i28 > i19) {
            i26 = i28;
            i27 = i13;
        } else {
            i26 = i19;
            i19 = i28;
            i27 = i21;
            i21 = i13;
        }
        if (i19 > i31) {
            i18 = i21;
            i31 = i19;
        } else {
            i25 = i27;
            i22 = i26;
        }
        return i22 > i31 ? i18 : i25;
    }

    private void ssMerge(int i11, int i12, int i13, int i14, int[] iArr, int i15, int i16, int i17) {
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int[] iArr2 = this.SA;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i24 = i12;
        int i25 = i13;
        int i26 = i14;
        int i27 = 0;
        int i28 = 0;
        while (true) {
            int i29 = i26 - i25;
            if (i29 <= i16) {
                if (i24 >= i25 || i25 >= i26) {
                    i18 = i26;
                } else {
                    i18 = i26;
                    ssMergeBackward(i11, iArr, i15, i24, i25, i26, i17);
                }
                if ((i27 & 1) != 0) {
                    ssMergeCheckEqual(i11, i17, i24);
                }
                if ((i27 & 2) != 0) {
                    ssMergeCheckEqual(i11, i17, i18);
                }
                if (i28 == 0) {
                    return;
                }
                i28--;
                StackEntry stackEntry = stackEntryArr[i28];
                i24 = stackEntry.f78728a;
                i25 = stackEntry.f78729b;
                i26 = stackEntry.f78730c;
                i19 = stackEntry.f78731d;
            } else {
                int i31 = i26;
                int i32 = i25 - i24;
                if (i32 <= i16) {
                    if (i24 < i25) {
                        ssMergeForward(i11, iArr, i15, i24, i25, i31, i17);
                    }
                    if ((i27 & 1) != 0) {
                        ssMergeCheckEqual(i11, i17, i24);
                    }
                    if ((i27 & 2) != 0) {
                        ssMergeCheckEqual(i11, i17, i31);
                    }
                    if (i28 == 0) {
                        return;
                    }
                    i28--;
                    StackEntry stackEntry2 = stackEntryArr[i28];
                    i24 = stackEntry2.f78728a;
                    i25 = stackEntry2.f78729b;
                    i26 = stackEntry2.f78730c;
                    i19 = stackEntry2.f78731d;
                } else {
                    int iMin = Math.min(i32, i29);
                    int i33 = iMin >> 1;
                    int i34 = 0;
                    while (iMin > 0) {
                        if (ssCompare(getIDX(iArr2[i25 + i34 + i33]) + i11, getIDX(iArr2[((i25 - i34) - i33) - 1]) + i11, i17) < 0) {
                            i34 += i33 + 1;
                            i33 -= (iMin & 1) ^ 1;
                        }
                        iMin = i33;
                        i33 = iMin >> 1;
                    }
                    if (i34 > 0) {
                        int i35 = i25 - i34;
                        ssBlockSwap(iArr2, i35, iArr2, i25, i34);
                        int i36 = i25 + i34;
                        if (i36 < i31) {
                            if (iArr2[i36] < 0) {
                                i23 = i25;
                                while (iArr2[i23 - 1] < 0) {
                                    i23--;
                                }
                                iArr2[i36] = ~iArr2[i36];
                            } else {
                                i23 = i25;
                            }
                            i21 = i25;
                            while (iArr2[i21] < 0) {
                                i21++;
                            }
                            i26 = i23;
                            i22 = 1;
                        } else {
                            i21 = i25;
                            i26 = i21;
                            i22 = 0;
                        }
                        if (i26 - i24 <= i31 - i21) {
                            stackEntryArr[i28] = new StackEntry(i21, i36, i31, (i22 & 1) | (i27 & 2));
                            i27 &= 1;
                            i25 = i35;
                            i28++;
                        } else {
                            if (i26 == i25 && i25 == i21) {
                                i22 <<= 1;
                            }
                            stackEntryArr[i28] = new StackEntry(i24, i35, i26, (i27 & 1) | (i22 & 2));
                            i27 = (i27 & 2) | (i22 & 1);
                            i25 = i36;
                            i28++;
                            i24 = i21;
                            i26 = i31;
                        }
                    } else {
                        if ((i27 & 1) != 0) {
                            ssMergeCheckEqual(i11, i17, i24);
                        }
                        ssMergeCheckEqual(i11, i17, i25);
                        if ((i27 & 2) != 0) {
                            ssMergeCheckEqual(i11, i17, i31);
                        }
                        if (i28 == 0) {
                            return;
                        }
                        i28--;
                        StackEntry stackEntry3 = stackEntryArr[i28];
                        i24 = stackEntry3.f78728a;
                        i25 = stackEntry3.f78729b;
                        i26 = stackEntry3.f78730c;
                        i19 = stackEntry3.f78731d;
                    }
                }
            }
            i27 = i19;
        }
    }

    private void ssMergeBackward(int i11, int[] iArr, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        int i18;
        int i19;
        int i21;
        int i22;
        int i23;
        int i24;
        int i25;
        int i26;
        int i27;
        int[] iArr2 = this.SA;
        int i28 = i15 - i14;
        ssBlockSwap(iArr, i12, iArr2, i14, i28);
        int i29 = (i12 + i28) - 1;
        int i31 = iArr[i29];
        if (i31 < 0) {
            i17 = i11 + (~i31);
            i18 = 1;
        } else {
            i17 = i11 + i31;
            i18 = 0;
        }
        int i32 = i14 - 1;
        int i33 = iArr2[i32];
        if (i33 < 0) {
            i18 |= 2;
            i33 = ~i33;
        }
        int i34 = i11 + i33;
        int i35 = i15 - 1;
        int i36 = iArr2[i35];
        while (true) {
            int iSsCompare = ssCompare(i17, i34, i16);
            if (iSsCompare > 0) {
                if ((i18 & 1) != 0) {
                    while (true) {
                        i19 = i35 - 1;
                        iArr2[i35] = iArr[i29];
                        i21 = i29 - 1;
                        iArr[i29] = iArr2[i19];
                        if (iArr[i21] >= 0) {
                            break;
                        }
                        i29 = i21;
                        i35 = i19;
                    }
                    i18 ^= 1;
                    i29 = i21;
                    i35 = i19;
                }
                int i37 = i35 - 1;
                iArr2[i35] = iArr[i29];
                if (i29 <= i12) {
                    iArr[i29] = i36;
                    return;
                }
                int i38 = i29 - 1;
                iArr[i29] = iArr2[i37];
                int i39 = iArr[i38];
                if (i39 < 0) {
                    i18 |= 1;
                    i39 = ~i39;
                }
                int i41 = i11 + i39;
                i29 = i38;
                i35 = i37;
                i17 = i41;
            } else if (iSsCompare < 0) {
                if ((i18 & 2) != 0) {
                    while (true) {
                        i22 = i35 - 1;
                        iArr2[i35] = iArr2[i32];
                        i23 = i32 - 1;
                        iArr2[i32] = iArr2[i22];
                        if (iArr2[i23] >= 0) {
                            break;
                        }
                        i32 = i23;
                        i35 = i22;
                    }
                    i18 ^= 2;
                    i32 = i23;
                    i35 = i22;
                }
                int i42 = i35 - 1;
                iArr2[i35] = iArr2[i32];
                int i43 = i32 - 1;
                iArr2[i32] = iArr2[i42];
                if (i43 < i13) {
                    while (i12 < i29) {
                        int i44 = i42 - 1;
                        iArr2[i42] = iArr[i29];
                        iArr[i29] = iArr2[i44];
                        i42 = i44;
                        i29--;
                    }
                    iArr2[i42] = iArr[i29];
                    iArr[i29] = i36;
                    return;
                }
                int i45 = iArr2[i43];
                if (i45 < 0) {
                    i18 |= 2;
                    i45 = ~i45;
                }
                i34 = i11 + i45;
                i32 = i43;
                i35 = i42;
            } else {
                if ((i18 & 1) != 0) {
                    while (true) {
                        i26 = i35 - 1;
                        iArr2[i35] = iArr[i29];
                        i27 = i29 - 1;
                        iArr[i29] = iArr2[i26];
                        if (iArr[i27] >= 0) {
                            break;
                        }
                        i29 = i27;
                        i35 = i26;
                    }
                    i18 ^= 1;
                    i29 = i27;
                    i35 = i26;
                }
                int i46 = i35 - 1;
                iArr2[i35] = ~iArr[i29];
                if (i29 <= i12) {
                    iArr[i29] = i36;
                    return;
                }
                int i47 = i29 - 1;
                iArr[i29] = iArr2[i46];
                if ((i18 & 2) != 0) {
                    while (true) {
                        i24 = i46 - 1;
                        iArr2[i46] = iArr2[i32];
                        i25 = i32 - 1;
                        iArr2[i32] = iArr2[i24];
                        if (iArr2[i25] >= 0) {
                            break;
                        }
                        i32 = i25;
                        i46 = i24;
                    }
                    i18 ^= 2;
                    i32 = i25;
                    i46 = i24;
                }
                int i48 = i46 - 1;
                iArr2[i46] = iArr2[i32];
                int i49 = i32 - 1;
                iArr2[i32] = iArr2[i48];
                if (i49 < i13) {
                    while (i12 < i47) {
                        int i51 = i48 - 1;
                        iArr2[i48] = iArr[i47];
                        iArr[i47] = iArr2[i51];
                        i48 = i51;
                        i47--;
                    }
                    iArr2[i48] = iArr[i47];
                    iArr[i47] = i36;
                    return;
                }
                int i52 = iArr[i47];
                if (i52 < 0) {
                    i18 |= 1;
                    i52 = ~i52;
                }
                int i53 = i11 + i52;
                int i54 = iArr2[i49];
                if (i54 < 0) {
                    i18 |= 2;
                    i54 = ~i54;
                }
                i34 = i11 + i54;
                i17 = i53;
                i32 = i49;
                i29 = i47;
                i35 = i48;
            }
        }
    }

    private void ssMergeCheckEqual(int i11, int i12, int i13) {
        int[] iArr = this.SA;
        if (iArr[i13] < 0 || ssCompare(getIDX(iArr[i13 - 1]) + i11, i11 + iArr[i13], i12) != 0) {
            return;
        }
        iArr[i13] = ~iArr[i13];
    }

    private void ssMergeForward(int i11, int[] iArr, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        int[] iArr2 = this.SA;
        int i18 = i14 - i13;
        int i19 = (i12 + i18) - 1;
        ssBlockSwap(iArr, i12, iArr2, i13, i18);
        int i21 = iArr2[i13];
        while (true) {
            int iSsCompare = ssCompare(iArr[i12] + i11, iArr2[i14] + i11, i16);
            if (iSsCompare < 0) {
                while (true) {
                    i17 = i13 + 1;
                    iArr2[i13] = iArr[i12];
                    if (i19 <= i12) {
                        iArr[i12] = i21;
                        return;
                    }
                    int i22 = i12 + 1;
                    iArr[i12] = iArr2[i17];
                    if (iArr[i22] >= 0) {
                        i12 = i22;
                        break;
                    } else {
                        i12 = i22;
                        i13 = i17;
                    }
                }
            } else if (iSsCompare > 0) {
                while (true) {
                    i17 = i13 + 1;
                    iArr2[i13] = iArr2[i14];
                    int i23 = i14 + 1;
                    iArr2[i14] = iArr2[i17];
                    if (i15 <= i23) {
                        while (i12 < i19) {
                            int i24 = i17 + 1;
                            iArr2[i17] = iArr[i12];
                            iArr[i12] = iArr2[i24];
                            i17 = i24;
                            i12++;
                        }
                        iArr2[i17] = iArr[i12];
                        iArr[i12] = i21;
                        return;
                    }
                    if (iArr2[i23] >= 0) {
                        i14 = i23;
                        break;
                    } else {
                        i14 = i23;
                        i13 = i17;
                    }
                }
            } else {
                iArr2[i14] = ~iArr2[i14];
                while (true) {
                    int i25 = i13 + 1;
                    iArr2[i13] = iArr[i12];
                    if (i19 <= i12) {
                        iArr[i12] = i21;
                        return;
                    }
                    int i26 = i12 + 1;
                    iArr[i12] = iArr2[i25];
                    if (iArr[i26] >= 0) {
                        while (true) {
                            int i27 = i25 + 1;
                            iArr2[i25] = iArr2[i14];
                            int i28 = i14 + 1;
                            iArr2[i14] = iArr2[i27];
                            if (i15 <= i28) {
                                while (i26 < i19) {
                                    int i29 = i27 + 1;
                                    iArr2[i27] = iArr[i26];
                                    iArr[i26] = iArr2[i29];
                                    i26++;
                                    i27 = i29;
                                }
                                iArr2[i27] = iArr[i26];
                                iArr[i26] = i21;
                                return;
                            }
                            if (iArr2[i28] >= 0) {
                                i14 = i28;
                                i13 = i27;
                                i12 = i26;
                                break;
                            }
                            i14 = i28;
                            i25 = i27;
                        }
                    } else {
                        i12 = i26;
                        i13 = i25;
                    }
                }
            }
            i13 = i17;
        }
    }

    private void ssMultiKeyIntroSort(int i11, int i12, int i13, int i14) {
        int i15;
        int i16;
        int i17;
        int i18;
        int i19;
        Bzip2DivSufSort bzip2DivSufSort = this;
        int[] iArr = bzip2DivSufSort.SA;
        byte[] bArr = bzip2DivSufSort.T;
        StackEntry[] stackEntryArr = new StackEntry[64];
        int i21 = i14;
        int iSsLog = ssLog(i13 - i12);
        int i22 = 0;
        int i23 = 0;
        int iSsSubstringPartition = i12;
        int i24 = i13;
        while (true) {
            int i25 = i24 - iSsSubstringPartition;
            if (i25 <= 8) {
                if (1 < i25) {
                    bzip2DivSufSort.ssInsertionSort(i11, iSsSubstringPartition, i24, i21);
                }
                if (i22 == 0) {
                    return;
                }
                i22--;
                StackEntry stackEntry = stackEntryArr[i22];
                int i26 = stackEntry.f78728a;
                int i27 = stackEntry.f78729b;
                int i28 = stackEntry.f78730c;
                iSsLog = stackEntry.f78731d;
                iSsSubstringPartition = i26;
                i24 = i27;
                i21 = i28;
            } else {
                int i29 = iSsLog - 1;
                if (iSsLog == 0) {
                    bzip2DivSufSort.ssHeapSort(i21, i11, iSsSubstringPartition, i25);
                }
                iSsLog = -1;
                if (i29 < 0) {
                    int i31 = bArr[iArr[iArr[iSsSubstringPartition] + i11] + i21] & 255;
                    int i32 = i23;
                    int iSsSubstringPartition2 = iSsSubstringPartition;
                    iSsSubstringPartition++;
                    int i33 = i32;
                    while (iSsSubstringPartition < i24) {
                        i33 = bArr[iArr[iArr[iSsSubstringPartition] + i11] + i21] & 255;
                        if (i33 != i31) {
                            if (1 < iSsSubstringPartition - iSsSubstringPartition2) {
                                break;
                            }
                            iSsSubstringPartition2 = iSsSubstringPartition;
                            i31 = i33;
                        }
                        iSsSubstringPartition++;
                    }
                    if ((bArr[(iArr[iArr[iSsSubstringPartition2] + i11] + i21) - 1] & 255) < i31) {
                        iSsSubstringPartition2 = bzip2DivSufSort.ssSubstringPartition(i11, iSsSubstringPartition2, iSsSubstringPartition, i21);
                    }
                    int i34 = iSsSubstringPartition - iSsSubstringPartition2;
                    int i35 = i24 - iSsSubstringPartition;
                    if (i34 <= i35) {
                        if (1 < i34) {
                            i15 = i22 + 1;
                            stackEntryArr[i22] = new StackEntry(iSsSubstringPartition, i24, i21, -1);
                            i21++;
                            iSsLog = ssLog(i34);
                            i24 = iSsSubstringPartition;
                            iSsSubstringPartition = iSsSubstringPartition2;
                            i23 = i33;
                            i22 = i15;
                        } else {
                            i23 = i33;
                        }
                    } else if (1 < i35) {
                        i15 = i22 + 1;
                        stackEntryArr[i22] = new StackEntry(iSsSubstringPartition2, iSsSubstringPartition, i21 + 1, ssLog(i34));
                        i23 = i33;
                        i22 = i15;
                    } else {
                        i21++;
                        iSsLog = ssLog(i34);
                        i24 = iSsSubstringPartition;
                        iSsSubstringPartition = iSsSubstringPartition2;
                        i23 = i33;
                    }
                } else {
                    int iSsPivot = bzip2DivSufSort.ssPivot(i21, i11, iSsSubstringPartition, i24);
                    int i36 = bArr[iArr[iArr[iSsPivot] + i11] + i21] & 255;
                    swapElements(iArr, iSsSubstringPartition, iArr, iSsPivot);
                    int i37 = iSsSubstringPartition + 1;
                    while (i37 < i24) {
                        i23 = bArr[iArr[iArr[i37] + i11] + i21] & 255;
                        if (i23 != i36) {
                            break;
                        } else {
                            i37++;
                        }
                    }
                    if (i37 >= i24 || i23 >= i36) {
                        i16 = i37;
                    } else {
                        i16 = i37;
                        while (true) {
                            i37++;
                            if (i37 >= i24 || (i23 = bArr[iArr[iArr[i37] + i11] + i21] & 255) > i36) {
                                break;
                            } else if (i23 == i36) {
                                swapElements(iArr, i37, iArr, i16);
                                i16++;
                            }
                        }
                    }
                    int i38 = i24 - 1;
                    while (i37 < i38) {
                        i23 = bArr[iArr[iArr[i38] + i11] + i21] & 255;
                        if (i23 != i36) {
                            break;
                        } else {
                            i38--;
                        }
                    }
                    if (i37 < i38 && i23 > i36) {
                        int i39 = i23;
                        int i41 = i38;
                        while (true) {
                            i38 += iSsLog;
                            if (i37 >= i38) {
                                i17 = i41;
                                i23 = i39;
                                break;
                            }
                            int i42 = bArr[i21 + iArr[i11 + iArr[i38]]] & 255;
                            if (i42 < i36) {
                                int i43 = i41;
                                i23 = i42;
                                i17 = i43;
                                break;
                            } else {
                                if (i42 == i36) {
                                    swapElements(iArr, i38, iArr, i41);
                                    i41--;
                                }
                                i39 = i42;
                                iSsLog = -1;
                            }
                        }
                    } else {
                        i17 = i38;
                    }
                    while (i37 < i38) {
                        swapElements(iArr, i37, iArr, i38);
                        while (true) {
                            i37++;
                            if (i37 >= i38 || (i23 = bArr[iArr[iArr[i37] + i11] + i21] & 255) > i36) {
                                break;
                            } else if (i23 == i36) {
                                swapElements(iArr, i37, iArr, i16);
                                i16++;
                            }
                        }
                        while (true) {
                            i38--;
                            if (i37 >= i38 || (i23 = bArr[iArr[iArr[i38] + i11] + i21] & 255) < i36) {
                                break;
                            } else if (i23 == i36) {
                                swapElements(iArr, i38, iArr, i17);
                                i17--;
                            }
                        }
                    }
                    if (i16 <= i17) {
                        int i44 = i37 - 1;
                        i18 = i23;
                        int i45 = i16 - iSsSubstringPartition;
                        int i46 = i37 - i16;
                        if (i45 > i46) {
                            i45 = i46;
                        }
                        int i47 = iSsSubstringPartition;
                        int i48 = i37;
                        int i49 = i37 - i45;
                        while (i45 > 0) {
                            swapElements(iArr, i47, iArr, i49);
                            i45--;
                            i47++;
                            i49++;
                        }
                        int i51 = i17 - i44;
                        int i52 = (i24 - i17) - 1;
                        if (i51 <= i52) {
                            i52 = i51;
                        }
                        int i53 = i24 - i52;
                        int i54 = i48;
                        while (i52 > 0) {
                            swapElements(iArr, i54, iArr, i53);
                            i52--;
                            i54++;
                            i53++;
                        }
                        int i55 = iSsSubstringPartition + i46;
                        int i56 = i24 - i51;
                        int iSsSubstringPartition3 = i36 <= (bArr[(iArr[iArr[i55] + i11] + i21) + (-1)] & 255) ? i55 : bzip2DivSufSort.ssSubstringPartition(i11, i55, i56, i21);
                        int i57 = i55 - iSsSubstringPartition;
                        int i58 = i24 - i56;
                        if (i57 <= i58) {
                            int i59 = i56 - iSsSubstringPartition3;
                            if (i58 <= i59) {
                                int i61 = i22 + 1;
                                stackEntryArr[i22] = new StackEntry(iSsSubstringPartition3, i56, i21 + 1, ssLog(i59));
                                i22 = i61 + 1;
                                i19 = i29;
                                stackEntryArr[i61] = new StackEntry(i56, i24, i21, i19);
                            } else {
                                i19 = i29;
                                if (i57 <= i59) {
                                    int i62 = i22 + 1;
                                    stackEntryArr[i22] = new StackEntry(i56, i24, i21, i19);
                                    i22 = i62 + 1;
                                    stackEntryArr[i62] = new StackEntry(iSsSubstringPartition3, i56, i21 + 1, ssLog(i59));
                                } else {
                                    int i63 = i22 + 1;
                                    stackEntryArr[i22] = new StackEntry(i56, i24, i21, i19);
                                    i22 = i63 + 1;
                                    stackEntryArr[i63] = new StackEntry(iSsSubstringPartition, i55, i21, i19);
                                    i21++;
                                    iSsLog = ssLog(i59);
                                }
                            }
                            i23 = i18;
                            i24 = i55;
                            iSsLog = i19;
                        } else {
                            int i64 = i56 - iSsSubstringPartition3;
                            if (i57 <= i64) {
                                int i65 = i22 + 1;
                                stackEntryArr[i22] = new StackEntry(iSsSubstringPartition3, i56, i21 + 1, ssLog(i64));
                                i22 = i65 + 1;
                                stackEntryArr[i65] = new StackEntry(iSsSubstringPartition, i55, i21, i29);
                            } else if (i58 <= i64) {
                                int i66 = i22 + 1;
                                stackEntryArr[i22] = new StackEntry(iSsSubstringPartition, i55, i21, i29);
                                i22 = i66 + 1;
                                stackEntryArr[i66] = new StackEntry(iSsSubstringPartition3, i56, i21 + 1, ssLog(i64));
                            } else {
                                int i67 = i22 + 1;
                                stackEntryArr[i22] = new StackEntry(iSsSubstringPartition, i55, i21, i29);
                                i22 = i67 + 1;
                                stackEntryArr[i67] = new StackEntry(i56, i24, i21, i29);
                                i21++;
                                iSsLog = ssLog(i64);
                                bzip2DivSufSort = this;
                            }
                            bzip2DivSufSort = this;
                            iSsSubstringPartition = i56;
                            iSsLog = i29;
                        }
                        i24 = i56;
                        iSsSubstringPartition = iSsSubstringPartition3;
                    } else {
                        i18 = i23;
                        int i68 = i29 + 1;
                        if ((bArr[(iArr[iArr[iSsSubstringPartition] + i11] + i21) - 1] & 255) < i36) {
                            bzip2DivSufSort = this;
                            iSsSubstringPartition = bzip2DivSufSort.ssSubstringPartition(i11, iSsSubstringPartition, i24, i21);
                            iSsLog = ssLog(i24 - iSsSubstringPartition);
                        } else {
                            bzip2DivSufSort = this;
                            iSsLog = i68;
                        }
                        i21++;
                    }
                    i23 = i18;
                }
            }
        }
    }

    private int ssPivot(int i11, int i12, int i13, int i14) {
        int i15 = i14 - i13;
        int i16 = i13 + (i15 / 2);
        if (i15 <= 512) {
            if (i15 <= 32) {
                return ssMedian3(i11, i12, i13, i16, i14 - 1);
            }
            int i17 = i15 >> 2;
            int i18 = i14 - 1;
            return ssMedian5(i11, i12, i13, i13 + i17, i16, i18 - i17, i18);
        }
        int i19 = i15 >> 3;
        int i21 = i19 << 1;
        int i22 = i14 - 1;
        return ssMedian3(i11, i12, ssMedian3(i11, i12, i13, i13 + i19, i13 + i21), ssMedian3(i11, i12, i16 - i19, i16, i16 + i19), ssMedian3(i11, i12, i22 - i21, i22 - i19, i22));
    }

    private int ssSubstringPartition(int i11, int i12, int i13, int i14) {
        int i15;
        int[] iArr = this.SA;
        int i16 = i12 - 1;
        while (true) {
            i16++;
            if (i16 < i13) {
                int i17 = iArr[i16];
                if (iArr[i11 + i17] + i14 >= iArr[i11 + i17 + 1] + 1) {
                    iArr[i16] = ~i17;
                }
            }
            do {
                i13--;
                if (i16 >= i13) {
                    break;
                }
                i15 = iArr[i13];
            } while (iArr[i11 + i15] + i14 < iArr[i15 + i11 + 1] + 1);
            if (i13 <= i16) {
                break;
            }
            int i18 = ~iArr[i13];
            iArr[i13] = iArr[i16];
            iArr[i16] = i18;
        }
        if (i12 < i16) {
            iArr[i12] = ~iArr[i12];
        }
        return i16;
    }

    private void subStringSort(int i11, int i12, int i13, int[] iArr, int i14, int i15, int i16, boolean z11, int i17) {
        int i18;
        int i19;
        int[] iArr2;
        int[] iArr3 = this.SA;
        int i21 = z11 ? i12 + 1 : i12;
        int i22 = 0;
        int i23 = i21;
        while (true) {
            int i24 = i23 + 1024;
            if (i24 >= i13) {
                break;
            }
            ssMultiKeyIntroSort(i11, i23, i24, i16);
            int i25 = i13 - i24;
            if (i25 <= i15) {
                iArr2 = iArr;
                i19 = i14;
                i18 = i15;
            } else {
                i18 = i25;
                i19 = i24;
                iArr2 = iArr3;
            }
            int i26 = i23;
            int i27 = 1024;
            int i28 = i22;
            while ((i28 & 1) != 0) {
                int i29 = i26 - i27;
                ssMerge(i11, i29, i26, i26 + i27, iArr2, i19, i18, i16);
                i27 <<= 1;
                i28 >>>= 1;
                i26 = i29;
                i24 = i24;
            }
            i22++;
            i23 = i24;
        }
        ssMultiKeyIntroSort(i11, i23, i13, i16);
        int i31 = i23;
        int i32 = 1024;
        for (int i33 = i22; i33 != 0; i33 >>= 1) {
            if ((i33 & 1) != 0) {
                int i34 = i31 - i32;
                ssMerge(i11, i34, i31, i13, iArr, i14, i15, i16);
                i31 = i34;
            }
            i32 <<= 1;
        }
        if (z11) {
            int i35 = iArr3[i21 - 1];
            int iSsCompareLast = 1;
            while (i21 < i13) {
                int i36 = iArr3[i21];
                if (i36 >= 0 && (iSsCompareLast = ssCompareLast(i11, i11 + i35, i11 + i36, i16, i17)) <= 0) {
                    break;
                }
                iArr3[i21 - 1] = iArr3[i21];
                i21++;
            }
            if (iSsCompareLast == 0) {
                iArr3[i21] = ~iArr3[i21];
            }
            iArr3[i21 - 1] = i35;
        }
    }

    private static void swapElements(int[] iArr, int i11, int[] iArr2, int i12) {
        int i13 = iArr[i11];
        iArr[i11] = iArr2[i12];
        iArr2[i12] = i13;
    }

    private void trCopy(int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
        int[] iArr = this.SA;
        int i18 = i15 - 1;
        int i19 = i14 - 1;
        while (i13 <= i19) {
            int i21 = iArr[i13] - i17;
            if (i21 < 0) {
                i21 += i12 - i11;
            }
            int i22 = i11 + i21;
            if (iArr[i22] == i18) {
                i19++;
                iArr[i19] = i21;
                iArr[i22] = i19;
            }
            i13++;
        }
        int i23 = i16 - 1;
        int i24 = i19 + 1;
        while (i24 < i15) {
            int i25 = iArr[i23] - i17;
            if (i25 < 0) {
                i25 += i12 - i11;
            }
            int i26 = i11 + i25;
            if (iArr[i26] == i18) {
                i15--;
                iArr[i15] = i25;
                iArr[i26] = i15;
            }
            i23--;
        }
    }

    private void trFixdown(int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = this.SA;
        int i17 = iArr[i14 + i15];
        int iTrGetC = trGetC(i11, i12, i13, i17);
        while (true) {
            int i18 = (i15 * 2) + 1;
            if (i18 >= i16) {
                break;
            }
            int i19 = i18 + 1;
            int iTrGetC2 = trGetC(i11, i12, i13, iArr[i14 + i18]);
            int iTrGetC3 = trGetC(i11, i12, i13, iArr[i14 + i19]);
            if (iTrGetC2 < iTrGetC3) {
                i18 = i19;
                iTrGetC2 = iTrGetC3;
            }
            if (iTrGetC2 <= iTrGetC) {
                break;
            }
            iArr[i15 + i14] = iArr[i14 + i18];
            i15 = i18;
        }
        iArr[i14 + i15] = i17;
    }

    private int trGetC(int i11, int i12, int i13, int i14) {
        int i15 = i12 + i14;
        return i15 < i13 ? this.SA[i15] : this.SA[i11 + (((i12 - i11) + i14) % (i13 - i11))];
    }

    private void trHeapSort(int i11, int i12, int i13, int i14, int i15) {
        int i16;
        int[] iArr = this.SA;
        int i17 = i15 % 2;
        if (i17 == 0) {
            int i18 = i15 - 1;
            int i19 = (i18 / 2) + i14;
            int i21 = i14 + i18;
            if (trGetC(i11, i12, i13, iArr[i19]) < trGetC(i11, i12, i13, iArr[i21])) {
                swapElements(iArr, i21, iArr, i19);
            }
            i16 = i18;
        } else {
            i16 = i15;
        }
        for (int i22 = (i16 / 2) - 1; i22 >= 0; i22--) {
            trFixdown(i11, i12, i13, i14, i22, i16);
        }
        if (i17 == 0) {
            swapElements(iArr, i14, iArr, i14 + i16);
            trFixdown(i11, i12, i13, i14, 0, i16);
        }
        for (int i23 = i16 - 1; i23 > 0; i23--) {
            int i24 = iArr[i14];
            int i25 = i14 + i23;
            iArr[i14] = iArr[i25];
            trFixdown(i11, i12, i13, i14, 0, i23);
            iArr[i25] = i24;
        }
    }

    private void trInsertionSort(int i11, int i12, int i13, int i14, int i15) {
        int iTrGetC;
        int[] iArr = this.SA;
        for (int i16 = i14 + 1; i16 < i15; i16++) {
            int i17 = iArr[i16];
            int i18 = i16 - 1;
            do {
                iTrGetC = trGetC(i11, i12, i13, i17) - trGetC(i11, i12, i13, iArr[i18]);
                if (iTrGetC >= 0) {
                    break;
                }
                do {
                    iArr[i18 + 1] = iArr[i18];
                    i18--;
                    if (i14 > i18) {
                        break;
                    }
                } while (iArr[i18] < 0);
            } while (i18 >= i14);
            if (iTrGetC == 0) {
                iArr[i18] = ~iArr[i18];
            }
            iArr[i18 + 1] = i17;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:86:0x01e6, code lost:
    
        r10 = r24;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void trIntroSort(int r25, int r26, int r27, int r28, int r29, io.netty.handler.codec.compression.Bzip2DivSufSort.TRBudget r30, int r31) {
        /*
            Method dump skipped, instruction units count: 1333
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: io.netty.handler.codec.compression.Bzip2DivSufSort.trIntroSort(int, int, int, int, int, io.netty.handler.codec.compression.Bzip2DivSufSort$TRBudget, int):void");
    }

    private static int trLog(int i11) {
        return ((-65536) & i11) != 0 ? ((-16777216) & i11) != 0 ? LOG_2_TABLE[(i11 >> 24) & 255] + 24 : LOG_2_TABLE[(i11 >> 16) & 271] : (65280 & i11) != 0 ? LOG_2_TABLE[(i11 >> 8) & 255] + 8 : LOG_2_TABLE[i11 & 255];
    }

    private int trMedian3(int i11, int i12, int i13, int i14, int i15, int i16) {
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i11, i12, i13, iArr[i14]);
        int iTrGetC2 = trGetC(i11, i12, i13, iArr[i15]);
        int iTrGetC3 = trGetC(i11, i12, i13, iArr[i16]);
        if (iTrGetC <= iTrGetC2) {
            i15 = i14;
            i14 = i15;
            iTrGetC2 = iTrGetC;
            iTrGetC = iTrGetC2;
        }
        return iTrGetC > iTrGetC3 ? iTrGetC2 > iTrGetC3 ? i15 : i16 : i14;
    }

    private int trMedian5(int i11, int i12, int i13, int i14, int i15, int i16, int i17, int i18) {
        int[] iArr = this.SA;
        int iTrGetC = trGetC(i11, i12, i13, iArr[i14]);
        int iTrGetC2 = trGetC(i11, i12, i13, iArr[i15]);
        int iTrGetC3 = trGetC(i11, i12, i13, iArr[i16]);
        int iTrGetC4 = trGetC(i11, i12, i13, iArr[i17]);
        int iTrGetC5 = trGetC(i11, i12, i13, iArr[i18]);
        if (iTrGetC2 > iTrGetC3) {
            i16 = i15;
            i15 = i16;
            iTrGetC3 = iTrGetC2;
            iTrGetC2 = iTrGetC3;
        }
        if (iTrGetC4 > iTrGetC5) {
            iTrGetC4 = iTrGetC5;
            iTrGetC5 = iTrGetC4;
        } else {
            i18 = i17;
            i17 = i18;
        }
        if (iTrGetC2 > iTrGetC4) {
            int i19 = iTrGetC3;
            iTrGetC3 = iTrGetC5;
            iTrGetC5 = i19;
            int i21 = i17;
            i17 = i16;
            i16 = i21;
        } else {
            i15 = i18;
            iTrGetC2 = iTrGetC4;
        }
        if (iTrGetC > iTrGetC3) {
            int i22 = i16;
            i16 = i14;
            i14 = i22;
            int i23 = iTrGetC3;
            iTrGetC3 = iTrGetC;
            iTrGetC = i23;
        }
        if (iTrGetC > iTrGetC2) {
            i15 = i14;
            iTrGetC2 = iTrGetC;
        } else {
            i17 = i16;
            iTrGetC5 = iTrGetC3;
        }
        return iTrGetC5 > iTrGetC2 ? i15 : i17;
    }

    private PartitionResult trPartition(int i11, int i12, int i13, int i14, int i15, int i16) {
        int i17;
        int i18;
        int iTrGetC;
        int iTrGetC2;
        int iTrGetC3;
        int[] iArr = this.SA;
        int iTrGetC4 = 0;
        int i19 = i14;
        while (i19 < i15) {
            iTrGetC4 = trGetC(i11, i12, i13, iArr[i19]);
            if (iTrGetC4 != i16) {
                break;
            }
            i19++;
        }
        if (i19 >= i15 || iTrGetC4 >= i16) {
            i17 = i19;
        } else {
            i17 = i19;
            while (true) {
                i19++;
                if (i19 >= i15 || (iTrGetC4 = trGetC(i11, i12, i13, iArr[i19])) > i16) {
                    break;
                }
                if (iTrGetC4 == i16) {
                    swapElements(iArr, i19, iArr, i17);
                    i17++;
                }
            }
        }
        int i21 = i15 - 1;
        while (i19 < i21) {
            iTrGetC4 = trGetC(i11, i12, i13, iArr[i21]);
            if (iTrGetC4 != i16) {
                break;
            }
            i21--;
        }
        if (i19 >= i21 || iTrGetC4 <= i16) {
            i18 = i21;
        } else {
            i18 = i21;
            while (true) {
                i21--;
                if (i19 >= i21 || (iTrGetC3 = trGetC(i11, i12, i13, iArr[i21])) < i16) {
                    break;
                }
                if (iTrGetC3 == i16) {
                    swapElements(iArr, i21, iArr, i18);
                    i18--;
                }
            }
        }
        while (i19 < i21) {
            swapElements(iArr, i19, iArr, i21);
            while (true) {
                i19++;
                if (i19 >= i21 || (iTrGetC2 = trGetC(i11, i12, i13, iArr[i19])) > i16) {
                    break;
                }
                if (iTrGetC2 == i16) {
                    swapElements(iArr, i19, iArr, i17);
                    i17++;
                }
            }
            while (true) {
                i21--;
                if (i19 >= i21 || (iTrGetC = trGetC(i11, i12, i13, iArr[i21])) < i16) {
                    break;
                }
                if (iTrGetC == i16) {
                    swapElements(iArr, i21, iArr, i18);
                    i18--;
                }
            }
        }
        if (i17 <= i18) {
            int i22 = i19 - 1;
            int i23 = i17 - i14;
            int i24 = i19 - i17;
            if (i23 > i24) {
                i23 = i24;
            }
            int i25 = i19 - i23;
            int i26 = i14;
            while (i23 > 0) {
                swapElements(iArr, i26, iArr, i25);
                i23--;
                i26++;
                i25++;
            }
            int i27 = i18 - i22;
            int i28 = (i15 - i18) - 1;
            if (i27 <= i28) {
                i28 = i27;
            }
            int i29 = i15 - i28;
            while (i28 > 0) {
                swapElements(iArr, i19, iArr, i29);
                i28--;
                i19++;
                i29++;
            }
            i14 += i24;
            i15 -= i27;
        }
        return new PartitionResult(i14, i15);
    }

    private int trPivot(int i11, int i12, int i13, int i14, int i15) {
        int i16 = i15 - i14;
        int i17 = i14 + (i16 / 2);
        if (i16 <= 512) {
            if (i16 <= 32) {
                return trMedian3(i11, i12, i13, i14, i17, i15 - 1);
            }
            int i18 = i16 >> 2;
            int i19 = i15 - 1;
            return trMedian5(i11, i12, i13, i14, i14 + i18, i17, i19 - i18, i19);
        }
        int i21 = i16 >> 3;
        int i22 = i21 << 1;
        int i23 = i15 - 1;
        return trMedian3(i11, i12, i13, trMedian3(i11, i12, i13, i14, i14 + i21, i14 + i22), trMedian3(i11, i12, i13, i17 - i21, i17, i17 + i21), trMedian3(i11, i12, i13, i23 - i22, i23 - i21, i23));
    }

    private void trSort(int i11, int i12, int i13) {
        int[] iArr = this.SA;
        if ((-i12) < iArr[0]) {
            TRBudget tRBudget = new TRBudget(i12, ((trLog(i12) * 2) / 3) + 1);
            int i14 = 0;
            do {
                int i15 = iArr[i14];
                if (i15 < 0) {
                    i14 -= i15;
                } else {
                    int i16 = iArr[i11 + i15] + 1;
                    if (1 < i16 - i14) {
                        trIntroSort(i11, i11 + i13, i11 + i12, i14, i16, tRBudget, i12);
                        if (tRBudget.chance == 0) {
                            if (i14 > 0) {
                                iArr[0] = -i14;
                            }
                            lsSort(i11, i12, i13);
                            return;
                        }
                    }
                    i14 = i16;
                }
            } while (i14 < i12);
        }
    }

    public int bwt() {
        int[] iArr = this.SA;
        byte[] bArr = this.T;
        int i11 = this.f78727n;
        int[] iArr2 = new int[256];
        int[] iArr3 = new int[65536];
        if (i11 == 0) {
            return 0;
        }
        if (i11 == 1) {
            iArr[0] = bArr[0];
            return 0;
        }
        if (sortTypeBstar(iArr2, iArr3) > 0) {
            return constructBWT(iArr2, iArr3);
        }
        return 0;
    }
}
