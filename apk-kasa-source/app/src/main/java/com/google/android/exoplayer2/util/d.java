package com.google.android.exoplayer2.util;

import android.util.Pair;
import androidx.exifinterface.media.ExifInterface;
import java.util.Collections;
import java.util.List;

/* JADX INFO: compiled from: CodecSpecificDataUtil.java */
/* JADX INFO: loaded from: classes.dex */
public final class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static final byte[] f6588a = {0, 0, 0, 1};

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final String[] f6589b = {"", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "C"};

    public static String a(int profileIdc, int constraintsFlagsAndReservedZero2Bits, int levelIdc) {
        return String.format("avc1.%02X%02X%02X", Integer.valueOf(profileIdc), Integer.valueOf(constraintsFlagsAndReservedZero2Bits), Integer.valueOf(levelIdc));
    }

    public static List<byte[]> b(boolean isWideAspectRatio) {
        return Collections.singletonList(isWideAspectRatio ? new byte[]{1} : new byte[]{0});
    }

    public static String c(e0 bitArray) {
        bitArray.l(24);
        int iE = bitArray.e(2);
        boolean zD = bitArray.d();
        int iE2 = bitArray.e(5);
        int i11 = 0;
        for (int i12 = 0; i12 < 32; i12++) {
            if (bitArray.d()) {
                i11 |= 1 << i12;
            }
        }
        int i13 = 6;
        int[] iArr = new int[6];
        for (int i14 = 0; i14 < 6; i14++) {
            iArr[i14] = bitArray.e(8);
        }
        int iE3 = bitArray.e(8);
        Object[] objArr = new Object[5];
        objArr[0] = f6589b[iE];
        objArr[1] = Integer.valueOf(iE2);
        objArr[2] = Integer.valueOf(i11);
        objArr[3] = Character.valueOf(zD ? 'H' : 'L');
        objArr[4] = Integer.valueOf(iE3);
        StringBuilder sb2 = new StringBuilder(s0.B("hvc1.%s%d.%X.%c%d", objArr));
        while (i13 > 0 && iArr[i13 - 1] == 0) {
            i13--;
        }
        for (int i15 = 0; i15 < i13; i15++) {
            sb2.append(String.format(".%02X", Integer.valueOf(iArr[i15])));
        }
        return sb2.toString();
    }

    public static byte[] d(byte[] data, int offset, int length) {
        byte[] bArr = f6588a;
        byte[] bArr2 = new byte[bArr.length + length];
        System.arraycopy(bArr, 0, bArr2, 0, bArr.length);
        System.arraycopy(data, offset, bArr2, bArr.length, length);
        return bArr2;
    }

    public static Pair<Integer, Integer> e(byte[] audioSpecificConfig) {
        d0 d0Var = new d0(audioSpecificConfig);
        d0Var.P(9);
        int iD = d0Var.D();
        d0Var.P(20);
        return Pair.create(Integer.valueOf(d0Var.H()), Integer.valueOf(iD));
    }

    public static boolean f(List<byte[]> initializationData) {
        return initializationData.size() == 1 && initializationData.get(0).length == 1 && initializationData.get(0)[0] == 1;
    }
}
