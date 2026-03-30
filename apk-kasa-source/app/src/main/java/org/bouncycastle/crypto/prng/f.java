package org.bouncycastle.crypto.prng;

/* JADX INFO: loaded from: classes8.dex */
public class f {
    public static byte[] a(d dVar, int i11) {
        byte[] bArr = new byte[i11];
        if (i11 * 8 <= dVar.b()) {
            System.arraycopy(dVar.a(), 0, bArr, 0, i11);
        } else {
            int iB = dVar.b() / 8;
            for (int i12 = 0; i12 < i11; i12 += iB) {
                byte[] bArrA = dVar.a();
                int i13 = i11 - i12;
                if (bArrA.length <= i13) {
                    System.arraycopy(bArrA, 0, bArr, i12, bArrA.length);
                } else {
                    System.arraycopy(bArrA, 0, bArr, i12, i13);
                }
            }
        }
        return bArr;
    }
}
