package io.netty.util.internal;

/* JADX INFO: loaded from: classes7.dex */
public final class ConstantTimeUtils {
    private ConstantTimeUtils() {
    }

    public static int equalsConstantTime(int i11, int i12) {
        int i13 = (i11 ^ i12) ^ (-1);
        int i14 = i13 & (i13 >> 16);
        int i15 = i14 & (i14 >> 8);
        int i16 = i15 & (i15 >> 4);
        int i17 = i16 & (i16 >> 2);
        return i17 & (i17 >> 1) & 1;
    }

    public static int equalsConstantTime(long j11, long j12) {
        long j13 = (j11 ^ j12) ^ (-1);
        long j14 = j13 & (j13 >> 32);
        long j15 = j14 & (j14 >> 16);
        long j16 = j15 & (j15 >> 8);
        long j17 = j16 & (j16 >> 4);
        long j18 = j17 & (j17 >> 2);
        return (int) (j18 & (j18 >> 1) & 1);
    }

    public static int equalsConstantTime(byte[] bArr, int i11, byte[] bArr2, int i12, int i13) {
        int i14 = i13 + i11;
        int i15 = 0;
        while (i11 < i14) {
            i15 |= bArr[i11] ^ bArr2[i12];
            i11++;
            i12++;
        }
        return equalsConstantTime(i15, 0);
    }

    public static int equalsConstantTime(CharSequence charSequence, CharSequence charSequence2) {
        if (charSequence.length() != charSequence2.length()) {
            return 0;
        }
        int iCharAt = 0;
        for (int i11 = 0; i11 < charSequence.length(); i11++) {
            iCharAt |= charSequence.charAt(i11) ^ charSequence2.charAt(i11);
        }
        return equalsConstantTime(iCharAt, 0);
    }
}
