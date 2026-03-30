package pi0;

/* JADX INFO: loaded from: classes8.dex */
public class d extends k {
    public static void n(int i11, int[] iArr, int[] iArr2) {
        int i12 = 16;
        if (iArr.length != 16) {
            throw new IllegalArgumentException();
        }
        if (iArr2.length != 16) {
            throw new IllegalArgumentException();
        }
        if (i11 % 2 != 0) {
            throw new IllegalArgumentException("Number of rounds must be even");
        }
        char c11 = 0;
        int i13 = iArr[0];
        int i14 = iArr[1];
        int i15 = iArr[2];
        int i16 = iArr[3];
        int i17 = iArr[4];
        int i18 = iArr[5];
        int i19 = iArr[6];
        int i21 = 7;
        int i22 = iArr[7];
        int i23 = 8;
        int i24 = iArr[8];
        int i25 = iArr[9];
        int i26 = iArr[10];
        int i27 = iArr[11];
        int i28 = 12;
        int i29 = iArr[12];
        int i31 = iArr[13];
        int i32 = iArr[14];
        int iL = iArr[15];
        int iL2 = i32;
        int iL3 = i31;
        int iL4 = i29;
        int i33 = i27;
        int i34 = i26;
        int i35 = i25;
        int i36 = i24;
        int iL5 = i22;
        int iL6 = i19;
        int iL7 = i18;
        int iL8 = i17;
        int i37 = i16;
        int i38 = i15;
        int i39 = i14;
        int i41 = i13;
        int i42 = i11;
        while (i42 > 0) {
            int i43 = i41 + iL8;
            int iL9 = k.l(iL4 ^ i43, i12);
            int i44 = i36 + iL9;
            int iL10 = k.l(iL8 ^ i44, i28);
            int i45 = i43 + iL10;
            int iL11 = k.l(iL9 ^ i45, i23);
            int i46 = i44 + iL11;
            int iL12 = k.l(iL10 ^ i46, i21);
            int i47 = i39 + iL7;
            int iL13 = k.l(iL3 ^ i47, i12);
            int i48 = i35 + iL13;
            int iL14 = k.l(iL7 ^ i48, i28);
            int i49 = i47 + iL14;
            int iL15 = k.l(iL13 ^ i49, i23);
            int i51 = i48 + iL15;
            int iL16 = k.l(iL14 ^ i51, i21);
            int i52 = i38 + iL6;
            int iL17 = k.l(iL2 ^ i52, i12);
            int i53 = i34 + iL17;
            int iL18 = k.l(iL6 ^ i53, i28);
            int i54 = i52 + iL18;
            int iL19 = k.l(iL17 ^ i54, i23);
            int i55 = i53 + iL19;
            int iL20 = k.l(iL18 ^ i55, i21);
            int i56 = i37 + iL5;
            int iL21 = k.l(iL ^ i56, 16);
            int i57 = i33 + iL21;
            int iL22 = k.l(iL5 ^ i57, i28);
            int i58 = i56 + iL22;
            int iL23 = k.l(iL21 ^ i58, 8);
            int i59 = i57 + iL23;
            int iL24 = k.l(iL22 ^ i59, 7);
            int i61 = i45 + iL16;
            int iL25 = k.l(iL23 ^ i61, 16);
            int i62 = i55 + iL25;
            int iL26 = k.l(iL16 ^ i62, 12);
            i41 = i61 + iL26;
            iL = k.l(iL25 ^ i41, 8);
            i34 = i62 + iL;
            iL7 = k.l(iL26 ^ i34, 7);
            int i63 = i49 + iL20;
            int iL27 = k.l(iL11 ^ i63, 16);
            int i64 = i59 + iL27;
            int iL28 = k.l(iL20 ^ i64, 12);
            i39 = i63 + iL28;
            iL4 = k.l(iL27 ^ i39, 8);
            i33 = i64 + iL4;
            iL6 = k.l(iL28 ^ i33, 7);
            int i65 = i54 + iL24;
            int iL29 = k.l(iL15 ^ i65, 16);
            int i66 = i46 + iL29;
            int iL30 = k.l(iL24 ^ i66, 12);
            i38 = i65 + iL30;
            iL3 = k.l(iL29 ^ i38, 8);
            i36 = i66 + iL3;
            iL5 = k.l(iL30 ^ i36, 7);
            int i67 = i58 + iL12;
            i12 = 16;
            int iL31 = k.l(iL19 ^ i67, 16);
            int i68 = i51 + iL31;
            int iL32 = k.l(iL12 ^ i68, 12);
            i37 = i67 + iL32;
            iL2 = k.l(iL31 ^ i37, 8);
            i35 = i68 + iL2;
            iL8 = k.l(iL32 ^ i35, 7);
            i42 -= 2;
            c11 = 0;
            i28 = 12;
            i23 = 8;
            i21 = 7;
        }
        iArr2[c11] = i41 + iArr[c11];
        iArr2[1] = i39 + iArr[1];
        iArr2[2] = i38 + iArr[2];
        iArr2[3] = i37 + iArr[3];
        iArr2[4] = iL8 + iArr[4];
        iArr2[5] = iL7 + iArr[5];
        iArr2[6] = iL6 + iArr[6];
        iArr2[7] = iL5 + iArr[7];
        iArr2[8] = i36 + iArr[8];
        iArr2[9] = i35 + iArr[9];
        iArr2[10] = i34 + iArr[10];
        iArr2[11] = i33 + iArr[11];
        iArr2[12] = iL4 + iArr[12];
        iArr2[13] = iL3 + iArr[13];
        iArr2[14] = iL2 + iArr[14];
        iArr2[15] = iL + iArr[15];
    }
}
