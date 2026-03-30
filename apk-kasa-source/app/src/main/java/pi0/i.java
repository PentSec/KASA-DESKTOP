package pi0;

import java.math.BigInteger;
import org.bouncycastle.crypto.DataLengthException;
import vi0.i0;
import vi0.j0;
import vi0.k0;

/* JADX INFO: loaded from: classes8.dex */
class i {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private j0 f86644a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f86645b;

    i() {
    }

    public BigInteger a(byte[] bArr, int i11, int i12) {
        if (i12 > c() + 1) {
            throw new DataLengthException("input too large for RSA cipher.");
        }
        if (i12 == c() + 1 && !this.f86645b) {
            throw new DataLengthException("input too large for RSA cipher.");
        }
        if (i11 != 0 || i12 != bArr.length) {
            byte[] bArr2 = new byte[i12];
            System.arraycopy(bArr, i11, bArr2, 0, i12);
            bArr = bArr2;
        }
        BigInteger bigInteger = new BigInteger(1, bArr);
        if (bigInteger.compareTo(this.f86644a.c()) < 0) {
            return bigInteger;
        }
        throw new DataLengthException("input too large for RSA cipher.");
    }

    public byte[] b(BigInteger bigInteger) {
        byte[] bArr;
        byte[] byteArray = bigInteger.toByteArray();
        if (!this.f86645b) {
            if (byteArray[0] == 0) {
                int length = byteArray.length - 1;
                bArr = new byte[length];
                System.arraycopy(byteArray, 1, bArr, 0, length);
            } else {
                int length2 = byteArray.length;
                bArr = new byte[length2];
                System.arraycopy(byteArray, 0, bArr, 0, length2);
            }
            org.bouncycastle.util.a.u(byteArray, (byte) 0);
            return bArr;
        }
        if (byteArray[0] == 0 && byteArray.length > d()) {
            int length3 = byteArray.length - 1;
            byte[] bArr2 = new byte[length3];
            System.arraycopy(byteArray, 1, bArr2, 0, length3);
            return bArr2;
        }
        if (byteArray.length >= d()) {
            return byteArray;
        }
        int iD = d();
        byte[] bArr3 = new byte[iD];
        System.arraycopy(byteArray, 0, bArr3, iD - byteArray.length, byteArray.length);
        return bArr3;
    }

    public int c() {
        int iBitLength = (this.f86644a.c().bitLength() + 7) / 8;
        return this.f86645b ? iBitLength - 1 : iBitLength;
    }

    public int d() {
        int iBitLength = (this.f86644a.c().bitLength() + 7) / 8;
        return this.f86645b ? iBitLength : iBitLength - 1;
    }

    public void e(boolean z11, org.bouncycastle.crypto.e eVar) {
        if (eVar instanceof i0) {
            eVar = ((i0) eVar).a();
        }
        this.f86644a = (j0) eVar;
        this.f86645b = z11;
    }

    public BigInteger f(BigInteger bigInteger) {
        j0 j0Var = this.f86644a;
        if (!(j0Var instanceof k0)) {
            return bigInteger.modPow(j0Var.b(), this.f86644a.c());
        }
        k0 k0Var = (k0) j0Var;
        BigInteger bigIntegerG = k0Var.g();
        BigInteger bigIntegerI = k0Var.i();
        BigInteger bigIntegerE = k0Var.e();
        BigInteger bigIntegerF = k0Var.f();
        BigInteger bigIntegerJ = k0Var.j();
        BigInteger bigIntegerModPow = bigInteger.remainder(bigIntegerG).modPow(bigIntegerE, bigIntegerG);
        BigInteger bigIntegerModPow2 = bigInteger.remainder(bigIntegerI).modPow(bigIntegerF, bigIntegerI);
        return bigIntegerModPow.subtract(bigIntegerModPow2).multiply(bigIntegerJ).mod(bigIntegerG).multiply(bigIntegerI).add(bigIntegerModPow2);
    }
}
