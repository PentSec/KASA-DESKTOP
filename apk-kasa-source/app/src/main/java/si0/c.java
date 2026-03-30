package si0;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class c implements si0.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.crypto.c f89005a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f89006b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89007c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private byte[] f89008d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f89009e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private int f89010f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private org.bouncycastle.crypto.e f89011g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f89012h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private a f89013i = new a();

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private a f89014j = new a();

    private class a extends ByteArrayOutputStream {
        public a() {
        }

        public byte[] a() {
            return ((ByteArrayOutputStream) this).buf;
        }
    }

    public c(org.bouncycastle.crypto.c cVar) {
        this.f89005a = cVar;
        int blockSize = cVar.getBlockSize();
        this.f89006b = blockSize;
        this.f89012h = new byte[blockSize];
        if (blockSize != 16) {
            throw new IllegalArgumentException("cipher required with a block size of 16.");
        }
    }

    private int d(byte[] bArr, int i11, int i12, byte[] bArr2) {
        ri0.a aVar = new ri0.a(this.f89005a, this.f89010f * 8);
        aVar.d(this.f89011g);
        byte[] bArr3 = new byte[16];
        if (f()) {
            bArr3[0] = (byte) (bArr3[0] | 64);
        }
        int i13 = 2;
        byte bA = (byte) (bArr3[0] | ((((aVar.a() - 2) / 2) & 7) << 3));
        bArr3[0] = bA;
        byte[] bArr4 = this.f89008d;
        bArr3[0] = (byte) (bA | (((15 - bArr4.length) - 1) & 7));
        System.arraycopy(bArr4, 0, bArr3, 1, bArr4.length);
        int i14 = i12;
        int i15 = 1;
        while (i14 > 0) {
            bArr3[16 - i15] = (byte) (i14 & 255);
            i14 >>>= 8;
            i15++;
        }
        aVar.update(bArr3, 0, 16);
        if (f()) {
            int iE = e();
            if (iE < 65280) {
                aVar.c((byte) (iE >> 8));
                aVar.c((byte) iE);
            } else {
                aVar.c((byte) -1);
                aVar.c((byte) -2);
                aVar.c((byte) (iE >> 24));
                aVar.c((byte) (iE >> 16));
                aVar.c((byte) (iE >> 8));
                aVar.c((byte) iE);
                i13 = 6;
            }
            byte[] bArr5 = this.f89009e;
            if (bArr5 != null) {
                aVar.update(bArr5, 0, bArr5.length);
            }
            if (this.f89013i.size() > 0) {
                aVar.update(this.f89013i.a(), 0, this.f89013i.size());
            }
            int i16 = (i13 + iE) % 16;
            if (i16 != 0) {
                while (i16 != 16) {
                    aVar.c((byte) 0);
                    i16++;
                }
            }
        }
        aVar.update(bArr, i11, i12);
        return aVar.doFinal(bArr2, 0);
    }

    private int e() {
        int size = this.f89013i.size();
        byte[] bArr = this.f89009e;
        return size + (bArr == null ? 0 : bArr.length);
    }

    private boolean f() {
        return e() > 0;
    }

    @Override // si0.a
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException {
        org.bouncycastle.crypto.e eVarB;
        this.f89007c = z11;
        if (eVar instanceof vi0.a) {
            vi0.a aVar = (vi0.a) eVar;
            this.f89008d = aVar.d();
            this.f89009e = aVar.a();
            this.f89010f = aVar.c() / 8;
            eVarB = aVar.b();
        } else {
            if (!(eVar instanceof h0)) {
                throw new IllegalArgumentException("invalid parameters passed to CCM: " + eVar.getClass().getName());
            }
            h0 h0Var = (h0) eVar;
            this.f89008d = h0Var.a();
            this.f89009e = null;
            this.f89010f = this.f89012h.length / 2;
            eVarB = h0Var.b();
        }
        if (eVarB != null) {
            this.f89011g = eVarB;
        }
        byte[] bArr = this.f89008d;
        if (bArr == null || bArr.length < 7 || bArr.length > 13) {
            throw new IllegalArgumentException("nonce must have length from 7 to 13 octets");
        }
        h();
    }

    @Override // si0.a
    public int b(int i11) {
        int size = i11 + this.f89014j.size();
        if (this.f89007c) {
            return size + this.f89010f;
        }
        int i12 = this.f89010f;
        if (size < i12) {
            return 0;
        }
        return size - i12;
    }

    @Override // si0.a
    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws IllegalStateException, DataLengthException, IOException {
        if (bArr.length < i11 + i12) {
            throw new DataLengthException("Input buffer too short");
        }
        this.f89014j.write(bArr, i11, i12);
        return 0;
    }

    @Override // si0.a
    public int doFinal(byte[] bArr, int i11) throws InvalidCipherTextException, IllegalStateException {
        int iG = g(this.f89014j.a(), 0, this.f89014j.size(), bArr, i11);
        h();
        return iG;
    }

    public int g(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws InvalidCipherTextException, IllegalStateException, DataLengthException {
        int i14;
        if (this.f89011g == null) {
            throw new IllegalStateException("CCM cipher unitialized.");
        }
        byte[] bArr3 = this.f89008d;
        int length = 15 - bArr3.length;
        if (length < 4 && i12 >= (1 << (length * 8))) {
            throw new IllegalStateException("CCM packet too large for choice of q.");
        }
        byte[] bArr4 = new byte[this.f89006b];
        bArr4[0] = (byte) ((length - 1) & 7);
        System.arraycopy(bArr3, 0, bArr4, 1, bArr3.length);
        f fVar = new f(this.f89005a);
        fVar.a(this.f89007c, new h0(this.f89011g, bArr4));
        if (!this.f89007c) {
            int i15 = this.f89010f;
            if (i12 < i15) {
                throw new InvalidCipherTextException("data too short");
            }
            int i16 = i12 - i15;
            if (bArr2.length < i16 + i13) {
                throw new OutputLengthException("Output buffer too short.");
            }
            int i17 = i11 + i16;
            System.arraycopy(bArr, i17, this.f89012h, 0, i15);
            byte[] bArr5 = this.f89012h;
            fVar.d(bArr5, 0, bArr5, 0);
            int i18 = this.f89010f;
            while (true) {
                byte[] bArr6 = this.f89012h;
                if (i18 == bArr6.length) {
                    break;
                }
                bArr6[i18] = 0;
                i18++;
            }
            int i19 = i11;
            int i21 = i13;
            while (true) {
                i14 = this.f89006b;
                if (i19 >= i17 - i14) {
                    break;
                }
                fVar.d(bArr, i19, bArr2, i21);
                int i22 = this.f89006b;
                i21 += i22;
                i19 += i22;
            }
            byte[] bArr7 = new byte[i14];
            int i23 = i16 - (i19 - i11);
            System.arraycopy(bArr, i19, bArr7, 0, i23);
            fVar.d(bArr7, 0, bArr7, 0);
            System.arraycopy(bArr7, 0, bArr2, i21, i23);
            byte[] bArr8 = new byte[this.f89006b];
            d(bArr2, i13, i16, bArr8);
            if (org.bouncycastle.util.a.o(this.f89012h, bArr8)) {
                return i16;
            }
            throw new InvalidCipherTextException("mac check in CCM failed");
        }
        int i24 = this.f89010f + i12;
        if (bArr2.length < i24 + i13) {
            throw new OutputLengthException("Output buffer too short.");
        }
        d(bArr, i11, i12, this.f89012h);
        byte[] bArr9 = new byte[this.f89006b];
        fVar.d(this.f89012h, 0, bArr9, 0);
        int i25 = i11;
        int i26 = i13;
        while (true) {
            int i27 = i11 + i12;
            int i28 = this.f89006b;
            if (i25 >= i27 - i28) {
                byte[] bArr10 = new byte[i28];
                int i29 = i27 - i25;
                System.arraycopy(bArr, i25, bArr10, 0, i29);
                fVar.d(bArr10, 0, bArr10, 0);
                System.arraycopy(bArr10, 0, bArr2, i26, i29);
                System.arraycopy(bArr9, 0, bArr2, i13 + i12, this.f89010f);
                return i24;
            }
            fVar.d(bArr, i25, bArr2, i26);
            int i31 = this.f89006b;
            i26 += i31;
            i25 += i31;
        }
    }

    public void h() {
        this.f89005a.reset();
        this.f89013i.reset();
        this.f89014j.reset();
    }
}
