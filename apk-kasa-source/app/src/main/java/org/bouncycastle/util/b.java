package org.bouncycastle.util;

import java.math.BigInteger;
import java.security.SecureRandom;

/* JADX INFO: loaded from: classes8.dex */
public final class b {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final BigInteger f85476a = BigInteger.valueOf(0);

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final BigInteger f85477b = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final BigInteger f85478c = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f85479d = BigInteger.valueOf(3);

    public static byte[] a(int i11, BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray.length == i11) {
            return byteArray;
        }
        int i12 = byteArray[0] == 0 ? 1 : 0;
        int length = byteArray.length - i12;
        if (length > i11) {
            throw new IllegalArgumentException("standard length exceeded for value");
        }
        byte[] bArr = new byte[i11];
        System.arraycopy(byteArray, i12, bArr, i11 - length, length);
        return bArr;
    }

    public static byte[] b(BigInteger bigInteger) {
        byte[] byteArray = bigInteger.toByteArray();
        if (byteArray[0] != 0) {
            return byteArray;
        }
        int length = byteArray.length - 1;
        byte[] bArr = new byte[length];
        System.arraycopy(byteArray, 1, bArr, 0, length);
        return bArr;
    }

    private static byte[] c(int i11, SecureRandom secureRandom) throws IllegalArgumentException {
        if (i11 < 1) {
            throw new IllegalArgumentException("bitLength must be at least 1");
        }
        int i12 = (i11 + 7) / 8;
        byte[] bArr = new byte[i12];
        secureRandom.nextBytes(bArr);
        bArr[0] = (byte) (bArr[0] & ((byte) (255 >>> ((i12 * 8) - i11))));
        return bArr;
    }

    public static BigInteger d(int i11, SecureRandom secureRandom) {
        return new BigInteger(1, c(i11, secureRandom));
    }

    public static BigInteger e(BigInteger bigInteger, BigInteger bigInteger2, SecureRandom secureRandom) {
        BigInteger bigIntegerD;
        int iCompareTo = bigInteger.compareTo(bigInteger2);
        if (iCompareTo >= 0) {
            if (iCompareTo <= 0) {
                return bigInteger;
            }
            throw new IllegalArgumentException("'min' may not be greater than 'max'");
        }
        if (bigInteger.bitLength() > bigInteger2.bitLength() / 2) {
            bigIntegerD = e(f85476a, bigInteger2.subtract(bigInteger), secureRandom);
        } else {
            for (int i11 = 0; i11 < 1000; i11++) {
                BigInteger bigIntegerD2 = d(bigInteger2.bitLength(), secureRandom);
                if (bigIntegerD2.compareTo(bigInteger) >= 0 && bigIntegerD2.compareTo(bigInteger2) <= 0) {
                    return bigIntegerD2;
                }
            }
            bigIntegerD = d(bigInteger2.subtract(bigInteger).bitLength() - 1, secureRandom);
        }
        return bigIntegerD.add(bigInteger);
    }

    public static BigInteger f(byte[] bArr, int i11, int i12) {
        if (i11 != 0 || i12 != bArr.length) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            bArr = bArr2;
        }
        return new BigInteger(1, bArr);
    }
}
