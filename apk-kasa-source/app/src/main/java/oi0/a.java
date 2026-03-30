package oi0;

import java.security.AccessController;
import java.security.PrivilegedAction;
import java.security.SecureRandom;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.e;
import org.bouncycastle.crypto.f;
import vi0.i0;

/* JADX INFO: loaded from: classes8.dex */
public class a implements org.bouncycastle.crypto.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private SecureRandom f84181a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.crypto.a f84182b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f84183c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private boolean f84184d;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f84188h;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f84186f = -1;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f84187g = null;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f84185e = j();

    /* JADX INFO: renamed from: oi0.a$a, reason: collision with other inner class name */
    class C0639a implements PrivilegedAction {
        C0639a() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty("org.bouncycastle.pkcs1.strict");
        }
    }

    class b implements PrivilegedAction {
        b() {
        }

        @Override // java.security.PrivilegedAction
        public Object run() {
            return System.getProperty("org.bouncycastle.pkcs1.not_strict");
        }
    }

    public a(org.bouncycastle.crypto.a aVar) {
        this.f84182b = aVar;
    }

    private static int e(byte[] bArr, int i11) {
        int i12 = 0 | (bArr[0] ^ 2);
        int i13 = i11 + 1;
        int length = bArr.length - i13;
        for (int i14 = 1; i14 < length; i14++) {
            byte b11 = bArr[i14];
            int i15 = b11 | (b11 >> 1);
            int i16 = i15 | (i15 >> 2);
            i12 |= ((i16 | (i16 >> 4)) & 1) - 1;
        }
        int i17 = bArr[bArr.length - i13] | i12;
        int i18 = i17 | (i17 >> 1);
        int i19 = i18 | (i18 >> 2);
        return ~(((i19 | (i19 >> 4)) & 1) - 1);
    }

    private byte[] f(byte[] bArr, int i11, int i12) throws InvalidCipherTextException {
        if (this.f84186f != -1) {
            return g(bArr, i11, i12);
        }
        byte[] bArrB = this.f84182b.b(bArr, i11, i12);
        boolean z11 = this.f84185e & (bArrB.length != this.f84182b.c());
        if (bArrB.length < c()) {
            bArrB = this.f84188h;
        }
        byte b11 = bArrB[0];
        boolean z12 = !this.f84184d ? b11 == 1 : b11 == 2;
        int i13 = i(b11, bArrB) + 1;
        if (z12 || (i13 < 10)) {
            org.bouncycastle.util.a.u(bArrB, (byte) 0);
            throw new InvalidCipherTextException("block incorrect");
        }
        if (z11) {
            org.bouncycastle.util.a.u(bArrB, (byte) 0);
            throw new InvalidCipherTextException("block incorrect size");
        }
        int length = bArrB.length - i13;
        byte[] bArr2 = new byte[length];
        System.arraycopy(bArrB, i13, bArr2, 0, length);
        return bArr2;
    }

    private byte[] g(byte[] bArr, int i11, int i12) throws InvalidCipherTextException {
        if (!this.f84184d) {
            throw new InvalidCipherTextException("sorry, this method is only for decryption, not for signing");
        }
        byte[] bArrB = this.f84182b.b(bArr, i11, i12);
        byte[] bArr2 = this.f84187g;
        if (bArr2 == null) {
            bArr2 = new byte[this.f84186f];
            this.f84181a.nextBytes(bArr2);
        }
        if (this.f84185e & (bArrB.length != this.f84182b.c())) {
            bArrB = this.f84188h;
        }
        int iE = e(bArrB, this.f84186f);
        byte[] bArr3 = new byte[this.f84186f];
        int i13 = 0;
        while (true) {
            int i14 = this.f84186f;
            if (i13 >= i14) {
                org.bouncycastle.util.a.u(bArrB, (byte) 0);
                return bArr3;
            }
            bArr3[i13] = (byte) ((bArrB[(bArrB.length - i14) + i13] & (~iE)) | (bArr2[i13] & iE));
            i13++;
        }
    }

    private byte[] h(byte[] bArr, int i11, int i12) throws InvalidCipherTextException {
        if (i12 > d()) {
            throw new IllegalArgumentException("input data too large");
        }
        int iD = this.f84182b.d();
        byte[] bArr2 = new byte[iD];
        if (this.f84184d) {
            bArr2[0] = 1;
            for (int i13 = 1; i13 != (iD - i12) - 1; i13++) {
                bArr2[i13] = -1;
            }
        } else {
            this.f84181a.nextBytes(bArr2);
            bArr2[0] = 2;
            for (int i14 = 1; i14 != (iD - i12) - 1; i14++) {
                while (bArr2[i14] == 0) {
                    bArr2[i14] = (byte) this.f84181a.nextInt();
                }
            }
        }
        int i15 = iD - i12;
        bArr2[i15 - 1] = 0;
        System.arraycopy(bArr, i11, bArr2, i15, i12);
        return this.f84182b.b(bArr2, 0, iD);
    }

    private int i(byte b11, byte[] bArr) throws InvalidCipherTextException {
        int i11 = -1;
        boolean z11 = false;
        for (int i12 = 1; i12 != bArr.length; i12++) {
            byte b12 = bArr[i12];
            if ((b12 == 0) & (i11 < 0)) {
                i11 = i12;
            }
            z11 |= (b12 != -1) & (b11 == 1) & (i11 < 0);
        }
        if (z11) {
            return -1;
        }
        return i11;
    }

    private boolean j() {
        String str = (String) AccessController.doPrivileged(new C0639a());
        return ((String) AccessController.doPrivileged(new b())) != null ? !r1.equals("true") : str == null || str.equals("true");
    }

    @Override // org.bouncycastle.crypto.a
    public void a(boolean z11, e eVar) {
        vi0.b bVar;
        if (eVar instanceof i0) {
            i0 i0Var = (i0) eVar;
            this.f84181a = i0Var.b();
            bVar = (vi0.b) i0Var.a();
        } else {
            bVar = (vi0.b) eVar;
            if (!bVar.a() && z11) {
                this.f84181a = f.b();
            }
        }
        this.f84182b.a(z11, eVar);
        this.f84184d = bVar.a();
        this.f84183c = z11;
        this.f84188h = new byte[this.f84182b.c()];
        if (this.f84186f > 0 && this.f84187g == null && this.f84181a == null) {
            throw new IllegalArgumentException("encoder requires random");
        }
    }

    @Override // org.bouncycastle.crypto.a
    public byte[] b(byte[] bArr, int i11, int i12) throws InvalidCipherTextException {
        return this.f84183c ? h(bArr, i11, i12) : f(bArr, i11, i12);
    }

    @Override // org.bouncycastle.crypto.a
    public int c() {
        int iC = this.f84182b.c();
        return this.f84183c ? iC : iC - 10;
    }

    @Override // org.bouncycastle.crypto.a
    public int d() {
        int iD = this.f84182b.d();
        return this.f84183c ? iD - 10 : iD;
    }
}
