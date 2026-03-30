package mj0;

import androidx.databinding.library.baseAdapters.BR;
import com.tplinkra.tpcommon.discovery.tdp.TDPDefine;
import pj0.m;

/* JADX INFO: loaded from: classes8.dex */
public abstract class d {
    public static void a(int[] iArr, int[] iArr2, int[] iArr3) {
        for (int i11 = 0; i11 < 16; i11++) {
            iArr3[i11] = iArr[i11] + iArr2[i11];
        }
    }

    public static void b(int[] iArr) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = i13 + (i12 >>> 28);
        int i29 = i12 & TDPDefine.TDP_SN_MAX;
        int i31 = i17 + (i16 >>> 28);
        int i32 = i16 & TDPDefine.TDP_SN_MAX;
        int i33 = i22 + (i21 >>> 28);
        int i34 = i21 & TDPDefine.TDP_SN_MAX;
        int i35 = i26 + (i25 >>> 28);
        int i36 = i25 & TDPDefine.TDP_SN_MAX;
        int i37 = i14 + (i28 >>> 28);
        int i38 = i28 & TDPDefine.TDP_SN_MAX;
        int i39 = i18 + (i31 >>> 28);
        int i41 = i31 & TDPDefine.TDP_SN_MAX;
        int i42 = i23 + (i33 >>> 28);
        int i43 = i33 & TDPDefine.TDP_SN_MAX;
        int i44 = i27 + (i35 >>> 28);
        int i45 = i35 & TDPDefine.TDP_SN_MAX;
        int i46 = i44 >>> 28;
        int i47 = i44 & TDPDefine.TDP_SN_MAX;
        int i48 = i11 + i46;
        int i49 = i15 + (i37 >>> 28);
        int i51 = i37 & TDPDefine.TDP_SN_MAX;
        int i52 = i19 + i46 + (i39 >>> 28);
        int i53 = i39 & TDPDefine.TDP_SN_MAX;
        int i54 = i24 + (i42 >>> 28);
        int i55 = i42 & TDPDefine.TDP_SN_MAX;
        int i56 = i29 + (i48 >>> 28);
        int i57 = i48 & TDPDefine.TDP_SN_MAX;
        int i58 = i32 + (i49 >>> 28);
        int i59 = i49 & TDPDefine.TDP_SN_MAX;
        int i61 = i34 + (i52 >>> 28);
        int i62 = i52 & TDPDefine.TDP_SN_MAX;
        int i63 = i36 + (i54 >>> 28);
        int i64 = i54 & TDPDefine.TDP_SN_MAX;
        iArr[0] = i57;
        iArr[1] = i56;
        iArr[2] = i38;
        iArr[3] = i51;
        iArr[4] = i59;
        iArr[5] = i58;
        iArr[6] = i41;
        iArr[7] = i53;
        iArr[8] = i62;
        iArr[9] = i61;
        iArr[10] = i43;
        iArr[11] = i55;
        iArr[12] = i64;
        iArr[13] = i63;
        iArr[14] = i45;
        iArr[15] = i47;
    }

    public static void c(int i11, int[] iArr) {
        int[] iArrE = e();
        s(iArrE, iArr, iArrE);
        m.i(16, i11, iArrE, 0, iArr, 0);
    }

    public static void d(int[] iArr, int i11, int[] iArr2, int i12) {
        for (int i13 = 0; i13 < 16; i13++) {
            iArr2[i12 + i13] = iArr[i11 + i13];
        }
    }

    public static int[] e() {
        return new int[16];
    }

    public static void f(int[] iArr, byte[] bArr, int i11) {
        i(iArr, 0, bArr, i11);
        i(iArr, 2, bArr, i11 + 7);
        i(iArr, 4, bArr, i11 + 14);
        i(iArr, 6, bArr, i11 + 21);
        i(iArr, 8, bArr, i11 + 28);
        i(iArr, 10, bArr, i11 + 35);
        i(iArr, 12, bArr, i11 + 42);
        i(iArr, 14, bArr, i11 + 49);
    }

    private static void g(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) i11;
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i11 >>> 8);
        bArr[i13 + 1] = (byte) (i11 >>> 16);
    }

    private static void h(int i11, byte[] bArr, int i12) {
        bArr[i12] = (byte) i11;
        int i13 = i12 + 1;
        bArr[i13] = (byte) (i11 >>> 8);
        int i14 = i13 + 1;
        bArr[i14] = (byte) (i11 >>> 16);
        bArr[i14 + 1] = (byte) (i11 >>> 24);
    }

    private static void i(int[] iArr, int i11, byte[] bArr, int i12) {
        int i13 = iArr[i11];
        int i14 = iArr[i11 + 1];
        h((i14 << 28) | i13, bArr, i12);
        g(i14 >>> 4, bArr, i12 + 4);
    }

    public static void j(int[] iArr, int[] iArr2) {
        int[] iArrE = e();
        o(iArr, iArrE);
        q(iArrE, 2, iArrE);
        l(iArrE, iArr, iArr2);
    }

    public static void k(int[] iArr, int i11, int[] iArr2) {
        int i12 = iArr[0];
        int i13 = iArr[1];
        int i14 = iArr[2];
        int i15 = iArr[3];
        int i16 = iArr[4];
        int i17 = iArr[5];
        int i18 = iArr[6];
        int i19 = iArr[7];
        int i21 = iArr[8];
        int i22 = iArr[9];
        int i23 = iArr[10];
        int i24 = iArr[11];
        int i25 = iArr[12];
        int i26 = iArr[13];
        int i27 = iArr[14];
        int i28 = iArr[15];
        long j11 = i13;
        long j12 = i11;
        long j13 = j11 * j12;
        int i29 = ((int) j13) & TDPDefine.TDP_SN_MAX;
        long j14 = ((long) i17) * j12;
        int i31 = ((int) j14) & TDPDefine.TDP_SN_MAX;
        long j15 = ((long) i22) * j12;
        int i32 = ((int) j15) & TDPDefine.TDP_SN_MAX;
        long j16 = ((long) i26) * j12;
        int i33 = ((int) j16) & TDPDefine.TDP_SN_MAX;
        long j17 = (j13 >>> 28) + (((long) i14) * j12);
        iArr2[2] = ((int) j17) & TDPDefine.TDP_SN_MAX;
        long j18 = (j14 >>> 28) + (((long) i18) * j12);
        iArr2[6] = ((int) j18) & TDPDefine.TDP_SN_MAX;
        long j19 = (j15 >>> 28) + (((long) i23) * j12);
        iArr2[10] = ((int) j19) & TDPDefine.TDP_SN_MAX;
        long j21 = (j16 >>> 28) + (((long) i27) * j12);
        iArr2[14] = ((int) j21) & TDPDefine.TDP_SN_MAX;
        long j22 = (j17 >>> 28) + (((long) i15) * j12);
        iArr2[3] = ((int) j22) & TDPDefine.TDP_SN_MAX;
        long j23 = (j18 >>> 28) + (((long) i19) * j12);
        iArr2[7] = ((int) j23) & TDPDefine.TDP_SN_MAX;
        long j24 = (j19 >>> 28) + (((long) i24) * j12);
        iArr2[11] = ((int) j24) & TDPDefine.TDP_SN_MAX;
        long j25 = (j21 >>> 28) + (((long) i28) * j12);
        iArr2[15] = ((int) j25) & TDPDefine.TDP_SN_MAX;
        long j26 = j25 >>> 28;
        long j27 = (j22 >>> 28) + (((long) i16) * j12);
        iArr2[4] = ((int) j27) & TDPDefine.TDP_SN_MAX;
        long j28 = (j23 >>> 28) + j26 + (((long) i21) * j12);
        iArr2[8] = ((int) j28) & TDPDefine.TDP_SN_MAX;
        long j29 = (j24 >>> 28) + (((long) i25) * j12);
        iArr2[12] = ((int) j29) & TDPDefine.TDP_SN_MAX;
        long j31 = j26 + (((long) i12) * j12);
        iArr2[0] = ((int) j31) & TDPDefine.TDP_SN_MAX;
        iArr2[1] = i29 + ((int) (j31 >>> 28));
        iArr2[5] = i31 + ((int) (j27 >>> 28));
        iArr2[9] = i32 + ((int) (j28 >>> 28));
        iArr2[13] = i33 + ((int) (j29 >>> 28));
    }

    public static void l(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = iArr2[0];
        int i29 = iArr2[1];
        int i31 = iArr2[2];
        int i32 = iArr2[3];
        int i33 = iArr2[4];
        int i34 = iArr2[5];
        int i35 = iArr2[6];
        int i36 = iArr2[7];
        int i37 = iArr2[8];
        int i38 = iArr2[9];
        int i39 = iArr2[10];
        int i41 = iArr2[11];
        int i42 = iArr2[12];
        int i43 = iArr2[13];
        int i44 = iArr2[14];
        int i45 = iArr2[15];
        int i46 = i11 + i19;
        int i47 = i13 + i22;
        int i48 = i14 + i23;
        int i49 = i15 + i24;
        int i51 = i16 + i25;
        int i52 = i17 + i26;
        int i53 = i28 + i37;
        int i54 = i29 + i38;
        int i55 = i31 + i39;
        int i56 = i32 + i41;
        int i57 = i33 + i42;
        int i58 = i34 + i43;
        int i59 = i35 + i44;
        int i61 = i36 + i45;
        long j11 = i11;
        long j12 = i28;
        long j13 = j11 * j12;
        long j14 = i18;
        long j15 = i29;
        long j16 = j14 * j15;
        long j17 = i17;
        long j18 = i31;
        long j19 = j16 + (j17 * j18);
        long j21 = i16;
        long j22 = i32;
        long j23 = j19 + (j21 * j22);
        long j24 = i15;
        long j25 = i33;
        long j26 = j23 + (j24 * j25);
        long j27 = i14;
        long j28 = i34;
        long j29 = j26 + (j27 * j28);
        long j31 = i13;
        long j32 = i35;
        long j33 = j29 + (j31 * j32);
        long j34 = i12;
        long j35 = i36;
        long j36 = j33 + (j34 * j35);
        long j37 = i19;
        long j38 = i37;
        long j39 = j37 * j38;
        long j41 = i27;
        long j42 = i38;
        long j43 = j41 * j42;
        long j44 = i26;
        long j45 = i39;
        long j46 = j43 + (j44 * j45);
        long j47 = i25;
        long j48 = i41;
        long j49 = j46 + (j47 * j48);
        long j51 = i24;
        long j52 = i42;
        long j53 = j49 + (j51 * j52);
        long j54 = i23;
        long j55 = i43;
        long j56 = j53 + (j54 * j55);
        long j57 = i22;
        long j58 = i44;
        long j59 = j56 + (j57 * j58);
        long j61 = i21;
        long j62 = i45;
        long j63 = j59 + (j61 * j62);
        long j64 = i46;
        long j65 = i53;
        long j66 = j64 * j65;
        long j67 = i18 + i27;
        long j68 = i54;
        long j69 = j67 * j68;
        long j71 = i52;
        long j72 = i55;
        long j73 = j69 + (j71 * j72);
        long j74 = i51;
        long j75 = i56;
        long j76 = j73 + (j74 * j75);
        long j77 = i49;
        long j78 = i57;
        long j79 = j76 + (j77 * j78);
        long j81 = i48;
        long j82 = i58;
        long j83 = j79 + (j81 * j82);
        long j84 = i47;
        long j85 = i59;
        long j86 = j83 + (j84 * j85);
        long j87 = i12 + i21;
        long j88 = i61;
        long j89 = j86 + (j87 * j88);
        long j91 = ((j13 + j39) + j89) - j36;
        int i62 = ((int) j91) & TDPDefine.TDP_SN_MAX;
        long j92 = j91 >>> 28;
        long j93 = ((j63 + j66) - j13) + j89;
        int i63 = ((int) j93) & TDPDefine.TDP_SN_MAX;
        long j94 = (j34 * j12) + (j11 * j15);
        long j95 = (j41 * j45) + (j44 * j48) + (j47 * j52) + (j51 * j55) + (j54 * j58) + (j57 * j62);
        long j96 = (j87 * j65) + (j64 * j68);
        long j97 = (j67 * j72) + (j71 * j75) + (j74 * j78) + (j77 * j82) + (j81 * j85) + (j84 * j88);
        long j98 = j92 + (((j94 + ((j61 * j38) + (j37 * j42))) + j97) - ((((((j14 * j18) + (j17 * j22)) + (j21 * j25)) + (j24 * j28)) + (j27 * j32)) + (j31 * j35)));
        int i64 = ((int) j98) & TDPDefine.TDP_SN_MAX;
        long j99 = (j93 >>> 28) + ((j95 + j96) - j94) + j97;
        int i65 = ((int) j99) & TDPDefine.TDP_SN_MAX;
        long j100 = (j31 * j12) + (j34 * j15) + (j11 * j18);
        long j101 = (j41 * j48) + (j44 * j52) + (j47 * j55) + (j51 * j58) + (j54 * j62);
        long j102 = (j84 * j65) + (j87 * j68) + (j64 * j72);
        long j103 = (j67 * j75) + (j71 * j78) + (j74 * j82) + (j77 * j85) + (j81 * j88);
        long j104 = (j98 >>> 28) + (((j100 + (((j57 * j38) + (j61 * j42)) + (j37 * j45))) + j103) - (((((j14 * j22) + (j17 * j25)) + (j21 * j28)) + (j24 * j32)) + (j27 * j35)));
        int i66 = ((int) j104) & TDPDefine.TDP_SN_MAX;
        long j105 = (j99 >>> 28) + ((j101 + j102) - j100) + j103;
        int i67 = ((int) j105) & TDPDefine.TDP_SN_MAX;
        long j106 = (j27 * j12) + (j31 * j15) + (j34 * j18) + (j11 * j22);
        long j107 = (j41 * j52) + (j44 * j55) + (j47 * j58) + (j51 * j62);
        long j108 = (j81 * j65) + (j84 * j68) + (j87 * j72) + (j64 * j75);
        long j109 = (j67 * j78) + (j71 * j82) + (j74 * j85) + (j77 * j88);
        long j110 = (j104 >>> 28) + (((j106 + ((((j54 * j38) + (j57 * j42)) + (j61 * j45)) + (j37 * j48))) + j109) - ((((j14 * j25) + (j17 * j28)) + (j21 * j32)) + (j24 * j35)));
        int i68 = ((int) j110) & TDPDefine.TDP_SN_MAX;
        long j111 = (j105 >>> 28) + ((j107 + j108) - j106) + j109;
        int i69 = ((int) j111) & TDPDefine.TDP_SN_MAX;
        long j112 = (j24 * j12) + (j27 * j15) + (j31 * j18) + (j34 * j22) + (j11 * j25);
        long j113 = (j41 * j55) + (j44 * j58) + (j47 * j62);
        long j114 = (j77 * j65) + (j81 * j68) + (j84 * j72) + (j87 * j75) + (j64 * j78);
        long j115 = (j67 * j82) + (j71 * j85) + (j74 * j88);
        long j116 = (j110 >>> 28) + (((j112 + (((((j51 * j38) + (j54 * j42)) + (j57 * j45)) + (j61 * j48)) + (j37 * j52))) + j115) - (((j14 * j28) + (j17 * j32)) + (j21 * j35)));
        int i71 = ((int) j116) & TDPDefine.TDP_SN_MAX;
        long j117 = (j111 >>> 28) + ((j113 + j114) - j112) + j115;
        int i72 = ((int) j117) & TDPDefine.TDP_SN_MAX;
        long j118 = (j21 * j12) + (j24 * j15) + (j27 * j18) + (j31 * j22) + (j34 * j25) + (j11 * j28);
        long j119 = (j41 * j58) + (j44 * j62);
        long j120 = (j74 * j65) + (j77 * j68) + (j81 * j72) + (j84 * j75) + (j87 * j78) + (j64 * j82);
        long j121 = (j67 * j85) + (j71 * j88);
        long j122 = (j116 >>> 28) + (((j118 + ((((((j47 * j38) + (j51 * j42)) + (j54 * j45)) + (j57 * j48)) + (j61 * j52)) + (j37 * j55))) + j121) - ((j14 * j32) + (j17 * j35)));
        int i73 = ((int) j122) & TDPDefine.TDP_SN_MAX;
        long j123 = (j117 >>> 28) + ((j119 + j120) - j118) + j121;
        int i74 = ((int) j123) & TDPDefine.TDP_SN_MAX;
        long j124 = (j17 * j12) + (j21 * j15) + (j24 * j18) + (j27 * j22) + (j31 * j25) + (j34 * j28) + (j11 * j32);
        long j125 = j41 * j62;
        long j126 = (j71 * j65) + (j74 * j68) + (j77 * j72) + (j81 * j75) + (j84 * j78) + (j87 * j82) + (j64 * j85);
        long j127 = j67 * j88;
        long j128 = (j122 >>> 28) + (((j124 + (((((((j44 * j38) + (j47 * j42)) + (j51 * j45)) + (j54 * j48)) + (j57 * j52)) + (j61 * j55)) + (j37 * j58))) + j127) - (j14 * j35));
        int i75 = ((int) j128) & TDPDefine.TDP_SN_MAX;
        long j129 = (j123 >>> 28) + ((j125 + j126) - j124) + j127;
        int i76 = ((int) j129) & TDPDefine.TDP_SN_MAX;
        long j130 = (j12 * j14) + (j15 * j17) + (j21 * j18) + (j24 * j22) + (j27 * j25) + (j31 * j28) + (j34 * j32) + (j11 * j35);
        long j131 = (j41 * j38) + (j42 * j44) + (j47 * j45) + (j51 * j48) + (j54 * j52) + (j57 * j55) + (j61 * j58) + (j37 * j62);
        long j132 = (j67 * j65) + (j71 * j68) + (j74 * j72) + (j77 * j75) + (j81 * j78) + (j84 * j82) + (j87 * j85) + (j64 * j88);
        long j133 = (j128 >>> 28) + j130 + j131;
        int i77 = ((int) j133) & TDPDefine.TDP_SN_MAX;
        long j134 = (j129 >>> 28) + (j132 - j130);
        int i78 = ((int) j134) & TDPDefine.TDP_SN_MAX;
        long j135 = j134 >>> 28;
        long j136 = (j133 >>> 28) + j135 + ((long) i63);
        int i79 = ((int) j136) & TDPDefine.TDP_SN_MAX;
        long j137 = j135 + ((long) i62);
        iArr3[0] = ((int) j137) & TDPDefine.TDP_SN_MAX;
        iArr3[1] = i64 + ((int) (j137 >>> 28));
        iArr3[2] = i66;
        iArr3[3] = i68;
        iArr3[4] = i71;
        iArr3[5] = i73;
        iArr3[6] = i75;
        iArr3[7] = i77;
        iArr3[8] = i79;
        iArr3[9] = i65 + ((int) (j136 >>> 28));
        iArr3[10] = i67;
        iArr3[11] = i69;
        iArr3[12] = i72;
        iArr3[13] = i74;
        iArr3[14] = i76;
        iArr3[15] = i78;
    }

    public static void m(int[] iArr) {
        p(iArr, 1);
        p(iArr, -1);
    }

    public static void n(int[] iArr) {
        iArr[0] = 1;
        for (int i11 = 1; i11 < 16; i11++) {
            iArr[i11] = 0;
        }
    }

    private static void o(int[] iArr, int[] iArr2) {
        int[] iArrE = e();
        r(iArr, iArrE);
        l(iArr, iArrE, iArrE);
        int[] iArrE2 = e();
        r(iArrE, iArrE2);
        l(iArr, iArrE2, iArrE2);
        int[] iArrE3 = e();
        q(iArrE2, 3, iArrE3);
        l(iArrE2, iArrE3, iArrE3);
        int[] iArrE4 = e();
        q(iArrE3, 3, iArrE4);
        l(iArrE2, iArrE4, iArrE4);
        int[] iArrE5 = e();
        q(iArrE4, 9, iArrE5);
        l(iArrE4, iArrE5, iArrE5);
        int[] iArrE6 = e();
        r(iArrE5, iArrE6);
        l(iArr, iArrE6, iArrE6);
        int[] iArrE7 = e();
        q(iArrE6, 18, iArrE7);
        l(iArrE5, iArrE7, iArrE7);
        int[] iArrE8 = e();
        q(iArrE7, 37, iArrE8);
        l(iArrE7, iArrE8, iArrE8);
        int[] iArrE9 = e();
        q(iArrE8, 37, iArrE9);
        l(iArrE7, iArrE9, iArrE9);
        int[] iArrE10 = e();
        q(iArrE9, 111, iArrE10);
        l(iArrE9, iArrE10, iArrE10);
        int[] iArrE11 = e();
        r(iArrE10, iArrE11);
        l(iArr, iArrE11, iArrE11);
        int[] iArrE12 = e();
        q(iArrE11, BR.viewmodel, iArrE12);
        l(iArrE12, iArrE10, iArr2);
    }

    private static void p(int[] iArr, int i11) {
        int i12 = iArr[15];
        int i13 = i12 & TDPDefine.TDP_SN_MAX;
        int i14 = (i12 >> 28) + i11;
        iArr[8] = iArr[8] + i14;
        for (int i15 = 0; i15 < 15; i15++) {
            int i16 = i14 + iArr[i15];
            iArr[i15] = i16 & TDPDefine.TDP_SN_MAX;
            i14 = i16 >> 28;
        }
        iArr[15] = i13 + i14;
    }

    public static void q(int[] iArr, int i11, int[] iArr2) {
        r(iArr, iArr2);
        while (true) {
            i11--;
            if (i11 <= 0) {
                return;
            } else {
                r(iArr2, iArr2);
            }
        }
    }

    public static void r(int[] iArr, int[] iArr2) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = i11 * 2;
        int i29 = i12 * 2;
        int i31 = i13 * 2;
        int i32 = i14 * 2;
        int i33 = i15 * 2;
        int i34 = i16 * 2;
        int i35 = i17 * 2;
        int i36 = i19 * 2;
        int i37 = i21 * 2;
        int i38 = i22 * 2;
        int i39 = i23 * 2;
        int i41 = i24 * 2;
        int i42 = i25 * 2;
        int i43 = i26 * 2;
        int i44 = i11 + i19;
        int i45 = i12 + i21;
        int i46 = i13 + i22;
        int i47 = i14 + i23;
        int i48 = i15 + i24;
        int i49 = i16 + i25;
        int i51 = i17 + i26;
        int i52 = i18 + i27;
        int i53 = i44 * 2;
        int i54 = i45 * 2;
        int i55 = i46 * 2;
        int i56 = i47 * 2;
        int i57 = i49 * 2;
        long j11 = i11;
        long j12 = j11 * j11;
        long j13 = i18;
        long j14 = i29;
        long j15 = j13 * j14;
        long j16 = i17;
        long j17 = i31;
        long j18 = j15 + (j16 * j17);
        long j19 = i16;
        long j21 = i32;
        long j22 = i15;
        long j23 = j18 + (j19 * j21) + (j22 * j22);
        long j24 = i19;
        long j25 = i27;
        long j26 = i37;
        long j27 = j25 * j26;
        long j28 = i26;
        long j29 = i38;
        long j31 = j27 + (j28 * j29);
        long j32 = i25;
        long j33 = i39;
        long j34 = j31 + (j32 * j33);
        long j35 = i24;
        long j36 = i44;
        long j37 = i52;
        long j38 = i54;
        long j39 = j37 * j38;
        long j41 = i51;
        long j42 = i55;
        long j43 = j39 + (j41 * j42);
        long j44 = i49;
        long j45 = i56;
        long j46 = j43 + (j44 * j45);
        long j47 = i48;
        long j48 = j46 + (j47 * j47);
        long j49 = ((j12 + (j24 * j24)) + j48) - j23;
        int i58 = ((int) j49) & TDPDefine.TDP_SN_MAX;
        long j51 = (((j34 + (j35 * j35)) + (j36 * j36)) - j12) + j48;
        int i59 = ((int) j51) & TDPDefine.TDP_SN_MAX;
        long j52 = j51 >>> 28;
        long j53 = i12;
        long j54 = i28;
        long j55 = j53 * j54;
        long j56 = i33;
        long j57 = (j13 * j17) + (j16 * j21) + (j19 * j56);
        long j58 = i21;
        long j59 = i36;
        long j61 = j58 * j59;
        long j62 = (j25 * j29) + (j28 * j33);
        long j63 = i41;
        long j64 = j62 + (j32 * j63);
        long j65 = i45;
        long j66 = i53;
        long j67 = (j37 * j42) + (j41 * j45);
        long j68 = i48 * 2;
        long j69 = j67 + (j44 * j68);
        long j71 = (j49 >>> 28) + (((j55 + j61) + j69) - j57);
        int i61 = ((int) j71) & TDPDefine.TDP_SN_MAX;
        long j72 = j52 + ((j64 + (j65 * j66)) - j55) + j69;
        int i62 = ((int) j72) & TDPDefine.TDP_SN_MAX;
        long j73 = j72 >>> 28;
        long j74 = i13;
        long j75 = (j74 * j54) + (j53 * j53);
        long j76 = (j13 * j21) + (j16 * j56) + (j19 * j19);
        long j77 = i22;
        long j78 = (j77 * j59) + (j58 * j58);
        long j79 = (j25 * j33) + (j28 * j63) + (j32 * j32);
        long j81 = i46;
        long j82 = (j81 * j66) + (j65 * j65);
        long j83 = (j37 * j45) + (j41 * j68) + (j44 * j44);
        long j84 = (j71 >>> 28) + (((j75 + j78) + j83) - j76);
        int i63 = ((int) j84) & TDPDefine.TDP_SN_MAX;
        long j85 = j73 + ((j79 + j82) - j75) + j83;
        int i64 = ((int) j85) & TDPDefine.TDP_SN_MAX;
        long j86 = i14;
        long j87 = (j86 * j54) + (j74 * j14);
        long j88 = i34;
        long j89 = (j13 * j56) + (j16 * j88);
        long j91 = i23;
        long j92 = (j91 * j59) + (j77 * j26);
        long j93 = i42;
        long j94 = (j25 * j63) + (j28 * j93);
        long j95 = i47;
        long j96 = (j95 * j66) + (j81 * j38);
        long j97 = j68 * j37;
        long j98 = i57;
        long j99 = j97 + (j41 * j98);
        long j100 = (j84 >>> 28) + (((j87 + j92) + j99) - j89);
        int i65 = ((int) j100) & TDPDefine.TDP_SN_MAX;
        long j101 = (j85 >>> 28) + ((j94 + j96) - j87) + j99;
        int i66 = ((int) j101) & TDPDefine.TDP_SN_MAX;
        long j102 = (j22 * j54) + (j86 * j14) + (j74 * j74);
        long j103 = (j35 * j59) + (j91 * j26) + (j77 * j77);
        long j104 = (j47 * j66) + (j95 * j38) + (j81 * j81);
        long j105 = (j37 * j98) + (j41 * j41);
        long j106 = (j100 >>> 28) + (((j102 + j103) + j105) - ((j13 * j88) + (j16 * j16)));
        int i67 = ((int) j106) & TDPDefine.TDP_SN_MAX;
        long j107 = (j101 >>> 28) + ((((j25 * j93) + (j28 * j28)) + j104) - j102) + j105;
        int i68 = ((int) j107) & TDPDefine.TDP_SN_MAX;
        long j108 = (j19 * j54) + (j22 * j14) + (j86 * j17);
        long j109 = (j32 * j59) + (j35 * j26) + (j91 * j29);
        long j110 = (j44 * j66) + (j47 * j38) + (j95 * j42);
        long j111 = ((long) (i51 * 2)) * j37;
        long j112 = (j106 >>> 28) + (((j108 + j109) + j111) - (((long) i35) * j13));
        int i69 = ((int) j112) & TDPDefine.TDP_SN_MAX;
        long j113 = (j107 >>> 28) + (((((long) i43) * j25) + j110) - j108) + j111;
        int i71 = ((int) j113) & TDPDefine.TDP_SN_MAX;
        long j114 = (j16 * j54) + (j19 * j14) + (j22 * j17) + (j86 * j86);
        long j115 = j37 * j37;
        long j116 = (j112 >>> 28) + (((j114 + ((((j28 * j59) + (j32 * j26)) + (j35 * j29)) + (j91 * j91))) + j115) - (j13 * j13));
        int i72 = ((int) j116) & TDPDefine.TDP_SN_MAX;
        long j117 = (j113 >>> 28) + (((j25 * j25) + ((((j41 * j66) + (j44 * j38)) + (j47 * j42)) + (j95 * j95))) - j114) + j115;
        int i73 = ((int) j117) & TDPDefine.TDP_SN_MAX;
        long j118 = (j13 * j54) + (j16 * j14) + (j19 * j17) + (j22 * j21);
        long j119 = (j116 >>> 28) + (j59 * j25) + (j28 * j26) + (j32 * j29) + (j35 * j33) + j118;
        int i74 = ((int) j119) & TDPDefine.TDP_SN_MAX;
        long j120 = (j117 >>> 28) + (((((j66 * j37) + (j41 * j38)) + (j44 * j42)) + (j47 * j45)) - j118);
        int i75 = ((int) j120) & TDPDefine.TDP_SN_MAX;
        long j121 = j120 >>> 28;
        long j122 = (j119 >>> 28) + j121 + ((long) i59);
        int i76 = ((int) j122) & TDPDefine.TDP_SN_MAX;
        long j123 = j121 + ((long) i58);
        iArr2[0] = ((int) j123) & TDPDefine.TDP_SN_MAX;
        iArr2[1] = i61 + ((int) (j123 >>> 28));
        iArr2[2] = i63;
        iArr2[3] = i65;
        iArr2[4] = i67;
        iArr2[5] = i69;
        iArr2[6] = i72;
        iArr2[7] = i74;
        iArr2[8] = i76;
        iArr2[9] = i62 + ((int) (j122 >>> 28));
        iArr2[10] = i64;
        iArr2[11] = i66;
        iArr2[12] = i68;
        iArr2[13] = i71;
        iArr2[14] = i73;
        iArr2[15] = i75;
    }

    public static void s(int[] iArr, int[] iArr2, int[] iArr3) {
        int i11 = iArr[0];
        int i12 = iArr[1];
        int i13 = iArr[2];
        int i14 = iArr[3];
        int i15 = iArr[4];
        int i16 = iArr[5];
        int i17 = iArr[6];
        int i18 = iArr[7];
        int i19 = iArr[8];
        int i21 = iArr[9];
        int i22 = iArr[10];
        int i23 = iArr[11];
        int i24 = iArr[12];
        int i25 = iArr[13];
        int i26 = iArr[14];
        int i27 = iArr[15];
        int i28 = iArr2[0];
        int i29 = iArr2[1];
        int i31 = iArr2[2];
        int i32 = iArr2[3];
        int i33 = iArr2[4];
        int i34 = iArr2[5];
        int i35 = iArr2[6];
        int i36 = iArr2[7];
        int i37 = iArr2[8];
        int i38 = iArr2[9];
        int i39 = iArr2[10];
        int i41 = iArr2[11];
        int i42 = iArr2[12];
        int i43 = iArr2[13];
        int i44 = iArr2[14];
        int i45 = (i12 + 536870910) - i29;
        int i46 = (i16 + 536870910) - i34;
        int i47 = (i21 + 536870910) - i38;
        int i48 = (i25 + 536870910) - i43;
        int i49 = (i27 + 536870910) - iArr2[15];
        int i51 = ((i13 + 536870910) - i31) + (i45 >>> 28);
        int i52 = i45 & TDPDefine.TDP_SN_MAX;
        int i53 = ((i17 + 536870910) - i35) + (i46 >>> 28);
        int i54 = i46 & TDPDefine.TDP_SN_MAX;
        int i55 = ((i22 + 536870910) - i39) + (i47 >>> 28);
        int i56 = i47 & TDPDefine.TDP_SN_MAX;
        int i57 = ((i26 + 536870910) - i44) + (i48 >>> 28);
        int i58 = i48 & TDPDefine.TDP_SN_MAX;
        int i59 = ((i14 + 536870910) - i32) + (i51 >>> 28);
        int i61 = i51 & TDPDefine.TDP_SN_MAX;
        int i62 = ((i18 + 536870910) - i36) + (i53 >>> 28);
        int i63 = i53 & TDPDefine.TDP_SN_MAX;
        int i64 = ((i23 + 536870910) - i41) + (i55 >>> 28);
        int i65 = i55 & TDPDefine.TDP_SN_MAX;
        int i66 = i49 + (i57 >>> 28);
        int i67 = i57 & TDPDefine.TDP_SN_MAX;
        int i68 = i66 >>> 28;
        int i69 = i66 & TDPDefine.TDP_SN_MAX;
        int i71 = ((i11 + 536870910) - i28) + i68;
        int i72 = ((i15 + 536870910) - i33) + (i59 >>> 28);
        int i73 = i59 & TDPDefine.TDP_SN_MAX;
        int i74 = ((i19 + 536870908) - i37) + i68 + (i62 >>> 28);
        int i75 = i62 & TDPDefine.TDP_SN_MAX;
        int i76 = ((i24 + 536870910) - i42) + (i64 >>> 28);
        int i77 = i64 & TDPDefine.TDP_SN_MAX;
        int i78 = i52 + (i71 >>> 28);
        int i79 = i71 & TDPDefine.TDP_SN_MAX;
        int i81 = i54 + (i72 >>> 28);
        int i82 = i72 & TDPDefine.TDP_SN_MAX;
        int i83 = i56 + (i74 >>> 28);
        int i84 = i74 & TDPDefine.TDP_SN_MAX;
        int i85 = i58 + (i76 >>> 28);
        int i86 = i76 & TDPDefine.TDP_SN_MAX;
        iArr3[0] = i79;
        iArr3[1] = i78;
        iArr3[2] = i61;
        iArr3[3] = i73;
        iArr3[4] = i82;
        iArr3[5] = i81;
        iArr3[6] = i63;
        iArr3[7] = i75;
        iArr3[8] = i84;
        iArr3[9] = i83;
        iArr3[10] = i65;
        iArr3[11] = i77;
        iArr3[12] = i86;
        iArr3[13] = i85;
        iArr3[14] = i67;
        iArr3[15] = i69;
    }

    public static void t(int[] iArr) {
        for (int i11 = 0; i11 < 16; i11++) {
            iArr[i11] = 0;
        }
    }
}
