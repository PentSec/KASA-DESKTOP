package ji0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class o {
    public int a(hj0.d dVar) {
        return (dVar.t() + 7) / 8;
    }

    public int b(hj0.e eVar) {
        return (eVar.f() + 7) / 8;
    }

    public byte[] c(BigInteger bigInteger, int i11) {
        byte[] byteArray = bigInteger.toByteArray();
        if (i11 < byteArray.length) {
            byte[] bArr = new byte[i11];
            System.arraycopy(byteArray, byteArray.length - i11, bArr, 0, i11);
            return bArr;
        }
        if (i11 <= byteArray.length) {
            return byteArray;
        }
        byte[] bArr2 = new byte[i11];
        System.arraycopy(byteArray, 0, bArr2, i11 - byteArray.length, byteArray.length);
        return bArr2;
    }
}
