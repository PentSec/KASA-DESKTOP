package pi0;

import android.R;
import androidx.core.view.InputDeviceCompat;
import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import org.eclipse.paho.client.mqttv3.MqttException;

/* JADX INFO: loaded from: classes8.dex */
public class e implements org.bouncycastle.crypto.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final short[] f86618b = {MqttException.REASON_CODE_SUBSCRIBE_FAILED, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final int[] f86619c = {8388608, 4194304, 2097152, 1048576, 524288, 262144, 131072, 65536, 32768, 16384, 8192, 4096, 2048, 1024, 512, 256, 128, 64, 32, 16, 8, 4, 2, 1};

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final byte[] f86620d = {56, 48, 40, 32, BinaryMemcacheOpcodes.FLUSHQ, 16, 8, 0, 57, 49, 41, BinaryMemcacheOpcodes.SASL_AUTH, BinaryMemcacheOpcodes.APPENDQ, 17, 9, 1, HttpConstants.COLON, 50, 42, 34, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.ADDQ, 10, 2, HttpConstants.SEMICOLON, 51, 43, BinaryMemcacheOpcodes.GATK, 62, 54, 46, 38, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.DECREMENTQ, 14, 6, HttpConstants.EQUALS, 53, 45, 37, BinaryMemcacheOpcodes.GAT, BinaryMemcacheOpcodes.INCREMENTQ, 13, 5, 60, 52, HttpConstants.COMMA, BinaryMemcacheOpcodes.GATKQ, BinaryMemcacheOpcodes.TOUCH, BinaryMemcacheOpcodes.DELETEQ, 12, 4, 27, BinaryMemcacheOpcodes.REPLACEQ, 11, 3};

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final byte[] f86621e = {1, 2, 4, 6, 8, 10, 12, 14, BinaryMemcacheOpcodes.PREPEND, 17, BinaryMemcacheOpcodes.REPLACEQ, BinaryMemcacheOpcodes.INCREMENTQ, BinaryMemcacheOpcodes.QUITQ, BinaryMemcacheOpcodes.APPENDQ, 27, BinaryMemcacheOpcodes.TOUCH};

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final byte[] f86622f = {13, 16, 10, BinaryMemcacheOpcodes.QUITQ, 0, 4, 2, 27, 14, 5, BinaryMemcacheOpcodes.DELETEQ, 9, BinaryMemcacheOpcodes.DECREMENTQ, BinaryMemcacheOpcodes.ADDQ, 11, 3, BinaryMemcacheOpcodes.APPENDQ, 7, BinaryMemcacheOpcodes.PREPEND, 6, BinaryMemcacheOpcodes.PREPENDQ, BinaryMemcacheOpcodes.REPLACEQ, 12, 1, 40, 51, BinaryMemcacheOpcodes.GATQ, BinaryMemcacheOpcodes.GATKQ, 46, 54, BinaryMemcacheOpcodes.GAT, 39, 50, HttpConstants.COMMA, 32, 47, 43, 48, 38, 55, BinaryMemcacheOpcodes.SASL_AUTH, 52, 45, 41, 49, BinaryMemcacheOpcodes.GATK, BinaryMemcacheOpcodes.TOUCH, 31};

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final int[] f86623g = {R.attr.transitionName, 0, 65536, R.attr.fillColor, R.attr.manageSpaceActivity, 66564, 4, 65536, 1024, R.attr.transitionName, R.attr.fillColor, 1024, 16778244, R.attr.manageSpaceActivity, 16777216, 4, 1028, 16778240, 16778240, 66560, 66560, R.attr.theme, R.attr.theme, 16778244, InputDeviceCompat.SOURCE_TRACKBALL, 16777220, 16777220, InputDeviceCompat.SOURCE_TRACKBALL, 0, 1028, 66564, 16777216, 65536, R.attr.fillColor, 4, R.attr.theme, R.attr.transitionName, 16777216, 16777216, 1024, R.attr.manageSpaceActivity, 65536, 66560, 16777220, 1024, 4, 16778244, 66564, R.attr.fillColor, InputDeviceCompat.SOURCE_TRACKBALL, R.attr.theme, 16778244, 16777220, 1028, 66564, R.attr.transitionName, 1028, 16778240, 16778240, 0, InputDeviceCompat.SOURCE_TRACKBALL, 66560, 0, R.attr.manageSpaceActivity};

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static final int[] f86624h = {-2146402272, -2147450880, 32768, 1081376, 1048576, 32, -2146435040, -2147450848, -2147483616, -2146402272, -2146402304, Integer.MIN_VALUE, -2147450880, 1048576, 32, -2146435040, 1081344, 1048608, -2147450848, 0, Integer.MIN_VALUE, 32768, 1081376, -2146435072, 1048608, -2147483616, 0, 1081344, 32800, -2146402304, -2146435072, 32800, 0, 1081376, -2146435040, 1048576, -2147450848, -2146435072, -2146402304, 32768, -2146435072, -2147450880, 32, -2146402272, 1081376, 32, 32768, Integer.MIN_VALUE, 32800, -2146402304, 1048576, -2147483616, 1048608, -2147450848, -2147483616, 1048608, 1081344, 0, -2147450880, 32800, Integer.MIN_VALUE, -2146435040, -2146402272, 1081344};

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final int[] f86625i = {520, 134349312, 0, 134348808, 134218240, 0, 131592, 134218240, 131080, 134217736, 134217736, 131072, 134349320, 131080, 134348800, 520, 134217728, 8, 134349312, 512, 131584, 134348800, 134348808, 131592, 134218248, 131584, 131072, 134218248, 8, 134349320, 512, 134217728, 134349312, 134217728, 131080, 520, 131072, 134349312, 134218240, 0, 512, 131080, 134349320, 134218240, 134217736, 512, 0, 134348808, 134218248, 131072, 134217728, 134349320, 8, 131592, 131584, 134217736, 134348800, 134218248, 520, 134348800, 131592, 8, 134348808, 131584};

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f86626j = {8396801, 8321, 8321, 128, 8396928, 8388737, 8388609, 8193, 0, 8396800, 8396800, 8396929, BR.location, 0, 8388736, 8388609, 1, 8192, 8388608, 8396801, 128, 8388608, 8193, 8320, 8388737, 1, 8320, 8388736, 8192, 8396928, 8396929, BR.location, 8388736, 8388609, 8396800, 8396929, BR.location, 0, 0, 8396800, 8320, 8388736, 8388737, 1, 8396801, 8321, 8321, 128, 8396929, BR.location, 1, 8192, 8388609, 8193, 8396928, 8388737, 8193, 8320, 8388608, 8396801, 128, 8388608, 8192, 8396928};

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final int[] f86627k = {256, 34078976, 34078720, 1107296512, 524288, 256, 1073741824, 34078720, 1074266368, 524288, 33554688, 1074266368, 1107296512, 1107820544, 524544, 1073741824, 33554432, 1074266112, 1074266112, 0, 1073742080, 1107820800, 1107820800, 33554688, 1107820544, 1073742080, 0, 1107296256, 34078976, 33554432, 1107296256, 524544, 524288, 1107296512, 256, 33554432, 1073741824, 34078720, 1107296512, 1074266368, 33554688, 1073741824, 1107820544, 34078976, 1074266368, 256, 33554432, 1107820544, 1107820800, 524544, 1107296256, 1107820800, 34078720, 0, 1074266112, 1107296256, 524544, 33554688, 1073742080, 524288, 0, 1074266112, 34078976, 1073742080};

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private static final int[] f86628l = {536870928, 541065216, 16384, 541081616, 541065216, 16, 541081616, 4194304, 536887296, 4210704, 4194304, 536870928, 4194320, 536887296, 536870912, 16400, 0, 4194320, 536887312, 16384, 4210688, 536887312, 16, 541065232, 541065232, 0, 4210704, 541081600, 16400, 4210688, 541081600, 536870912, 536887296, 16, 541065232, 4210688, 541081616, 4194304, 16400, 536870928, 4194304, 536887296, 536870912, 16400, 536870928, 541081616, 4210688, 541065216, 4210704, 541081600, 0, 541065232, 16, 16384, 541065216, 4210704, 16384, 4194320, 536887312, 0, 541081600, 536870912, 4194320, 536887312};

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private static final int[] f86629m = {2097152, 69206018, 67110914, 0, 2048, 67110914, 2099202, 69208064, 69208066, 2097152, 0, 67108866, 2, 67108864, 69206018, 2050, 67110912, 2099202, 2097154, 67110912, 67108866, 69206016, 69208064, 2097154, 69206016, 2048, 2050, 69208066, 2099200, 2, 67108864, 2099200, 67108864, 2099200, 2097152, 67110914, 67110914, 69206018, 69206018, 2, 2097154, 67108864, 67110912, 2097152, 69208064, 2050, 2099202, 69208064, 2050, 67108866, 69208066, 69206016, 2099200, 0, 2, 69208066, 0, 2099202, 69206016, 2048, 67108866, 67110912, 2048, 2097154};

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private static final int[] f86630n = {268439616, 4096, 262144, 268701760, 268435456, 268439616, 64, 268435456, 262208, 268697600, 268701760, 266240, 268701696, 266304, 4096, 64, 268697600, 268435520, 268439552, 4160, 266240, 262208, 268697664, 268701696, 4160, 0, 0, 268697664, 268435520, 268439552, 266304, 262144, 266304, 262144, 268701696, 4096, 64, 268697664, 4096, 266304, 268439552, 64, 268435520, 268697600, 268697664, 268435456, 262144, 268439616, 0, 268701760, 262208, 268435520, 268697600, 268439552, 268439616, 0, 268701760, 266240, 266240, 4160, 4160, 262208, 268435456, 268701696};

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private int[] f86631a = null;

    protected void c(int[] iArr, byte[] bArr, int i11, byte[] bArr2, int i12) {
        int iA = org.bouncycastle.util.f.a(bArr, i11);
        int iA2 = org.bouncycastle.util.f.a(bArr, i11 + 4);
        int i13 = ((iA >>> 4) ^ iA2) & 252645135;
        int i14 = iA2 ^ i13;
        int i15 = iA ^ (i13 << 4);
        int i16 = ((i15 >>> 16) ^ i14) & 65535;
        int i17 = i14 ^ i16;
        int i18 = i15 ^ (i16 << 16);
        int i19 = ((i17 >>> 2) ^ i18) & 858993459;
        int i21 = i18 ^ i19;
        int i22 = i17 ^ (i19 << 2);
        int i23 = ((i22 >>> 8) ^ i21) & 16711935;
        int i24 = i21 ^ i23;
        int i25 = i22 ^ (i23 << 8);
        int i26 = (i25 >>> 31) | (i25 << 1);
        int i27 = (i24 ^ i26) & (-1431655766);
        int i28 = i24 ^ i27;
        int i29 = i26 ^ i27;
        int i31 = (i28 >>> 31) | (i28 << 1);
        for (int i32 = 0; i32 < 8; i32++) {
            int i33 = i32 * 4;
            int i34 = ((i29 << 28) | (i29 >>> 4)) ^ iArr[i33 + 0];
            int[] iArr2 = f86629m;
            int i35 = iArr2[i34 & 63];
            int[] iArr3 = f86627k;
            int i36 = i35 | iArr3[(i34 >>> 8) & 63];
            int[] iArr4 = f86625i;
            int i37 = i36 | iArr4[(i34 >>> 16) & 63];
            int[] iArr5 = f86623g;
            int i38 = iArr5[(i34 >>> 24) & 63] | i37;
            int i39 = iArr[i33 + 1] ^ i29;
            int[] iArr6 = f86630n;
            int i41 = i38 | iArr6[i39 & 63];
            int[] iArr7 = f86628l;
            int i42 = i41 | iArr7[(i39 >>> 8) & 63];
            int[] iArr8 = f86626j;
            int i43 = i42 | iArr8[(i39 >>> 16) & 63];
            int[] iArr9 = f86624h;
            i31 ^= i43 | iArr9[(i39 >>> 24) & 63];
            int i44 = ((i31 << 28) | (i31 >>> 4)) ^ iArr[i33 + 2];
            int i45 = iArr5[(i44 >>> 24) & 63] | iArr2[i44 & 63] | iArr3[(i44 >>> 8) & 63] | iArr4[(i44 >>> 16) & 63];
            int i46 = iArr[i33 + 3] ^ i31;
            i29 ^= (((i45 | iArr6[i46 & 63]) | iArr7[(i46 >>> 8) & 63]) | iArr8[(i46 >>> 16) & 63]) | iArr9[(i46 >>> 24) & 63];
        }
        int i47 = (i29 >>> 1) | (i29 << 31);
        int i48 = (i31 ^ i47) & (-1431655766);
        int i49 = i31 ^ i48;
        int i51 = i47 ^ i48;
        int i52 = (i49 >>> 1) | (i49 << 31);
        int i53 = ((i52 >>> 8) ^ i51) & 16711935;
        int i54 = i51 ^ i53;
        int i55 = i52 ^ (i53 << 8);
        int i56 = ((i55 >>> 2) ^ i54) & 858993459;
        int i57 = i54 ^ i56;
        int i58 = i55 ^ (i56 << 2);
        int i59 = ((i57 >>> 16) ^ i58) & 65535;
        int i61 = i58 ^ i59;
        int i62 = i57 ^ (i59 << 16);
        int i63 = ((i62 >>> 4) ^ i61) & 252645135;
        org.bouncycastle.util.f.d(i62 ^ (i63 << 4), bArr2, i12);
        org.bouncycastle.util.f.d(i61 ^ i63, bArr2, i12 + 4);
    }

    protected int[] e(boolean z11, byte[] bArr) {
        int i11;
        int[] iArr = new int[32];
        boolean[] zArr = new boolean[56];
        boolean[] zArr2 = new boolean[56];
        int i12 = 0;
        while (true) {
            boolean z12 = true;
            if (i12 >= 56) {
                break;
            }
            byte b11 = f86620d[i12];
            if ((f86618b[b11 & 7] & bArr[b11 >>> 3]) == 0) {
                z12 = false;
            }
            zArr[i12] = z12;
            i12++;
        }
        for (int i13 = 0; i13 < 16; i13++) {
            int i14 = z11 ? i13 << 1 : (15 - i13) << 1;
            int i15 = i14 + 1;
            iArr[i15] = 0;
            iArr[i14] = 0;
            int i16 = 0;
            while (true) {
                if (i16 >= 28) {
                    break;
                }
                int i17 = f86621e[i13] + i16;
                if (i17 < 28) {
                    zArr2[i16] = zArr[i17];
                } else {
                    zArr2[i16] = zArr[i17 - 28];
                }
                i16++;
            }
            for (i11 = 28; i11 < 56; i11++) {
                int i18 = f86621e[i13] + i11;
                if (i18 < 56) {
                    zArr2[i11] = zArr[i18];
                } else {
                    zArr2[i11] = zArr[i18 - 28];
                }
            }
            for (int i19 = 0; i19 < 24; i19++) {
                byte[] bArr2 = f86622f;
                if (zArr2[bArr2[i19]]) {
                    iArr[i14] = iArr[i14] | f86619c[i19];
                }
                if (zArr2[bArr2[i19 + 24]]) {
                    iArr[i15] = iArr[i15] | f86619c[i19];
                }
            }
        }
        for (int i21 = 0; i21 != 32; i21 += 2) {
            int i22 = iArr[i21];
            int i23 = i21 + 1;
            int i24 = iArr[i23];
            iArr[i21] = ((16515072 & i24) >>> 10) | ((i22 & 16515072) << 6) | ((i22 & 4032) << 10) | ((i24 & 4032) >>> 6);
            iArr[i23] = ((i22 & 63) << 16) | ((i22 & 258048) << 12) | ((258048 & i24) >>> 4) | (i24 & 63);
        }
        return iArr;
    }
}
