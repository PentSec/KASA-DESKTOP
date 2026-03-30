package org.bouncycastle.crypto;

/* JADX INFO: loaded from: classes8.dex */
public abstract class k {
    public static byte[] a(char[] cArr) {
        if (cArr == null || cArr.length <= 0) {
            return new byte[0];
        }
        byte[] bArr = new byte[(cArr.length + 1) * 2];
        for (int i11 = 0; i11 != cArr.length; i11++) {
            int i12 = i11 * 2;
            char c11 = cArr[i11];
            bArr[i12] = (byte) (c11 >>> '\b');
            bArr[i12 + 1] = (byte) c11;
        }
        return bArr;
    }

    public static byte[] b(char[] cArr) {
        if (cArr == null) {
            return new byte[0];
        }
        int length = cArr.length;
        byte[] bArr = new byte[length];
        for (int i11 = 0; i11 != length; i11++) {
            bArr[i11] = (byte) cArr[i11];
        }
        return bArr;
    }

    public static byte[] c(char[] cArr) {
        return cArr != null ? org.bouncycastle.util.i.i(cArr) : new byte[0];
    }
}
