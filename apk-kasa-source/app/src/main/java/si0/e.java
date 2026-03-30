package si0;

import androidx.databinding.library.baseAdapters.BR;
import io.netty.handler.codec.memcache.binary.DefaultBinaryMemcacheRequest;
import java.util.Vector;
import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.InvalidCipherTextException;
import org.bouncycastle.crypto.OutputLengthException;
import vi0.g0;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class e implements a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private org.bouncycastle.crypto.c f89040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private org.bouncycastle.crypto.c f89041b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f89042c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private int f89043d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f89044e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private Vector f89045f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f89046g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f89047h;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private byte[] f89051l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private byte[] f89052m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private int f89053n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f89054o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private long f89055p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private long f89056q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private byte[] f89057r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private byte[] f89058s;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    private byte[] f89060u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private byte[] f89061v;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private byte[] f89048i = null;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private byte[] f89049j = new byte[24];

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private byte[] f89050k = new byte[16];

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    private byte[] f89059t = new byte[16];

    public e(org.bouncycastle.crypto.c cVar, org.bouncycastle.crypto.c cVar2) {
        if (cVar == null) {
            throw new IllegalArgumentException("'hashCipher' cannot be null");
        }
        if (cVar.getBlockSize() != 16) {
            throw new IllegalArgumentException("'hashCipher' must have a block size of 16");
        }
        if (cVar2 == null) {
            throw new IllegalArgumentException("'mainCipher' cannot be null");
        }
        if (cVar2.getBlockSize() != 16) {
            throw new IllegalArgumentException("'mainCipher' must have a block size of 16");
        }
        if (!cVar.b().equals(cVar2.b())) {
            throw new IllegalArgumentException("'hashCipher' and 'mainCipher' must be the same algorithm");
        }
        this.f89040a = cVar;
        this.f89041b = cVar2;
    }

    protected static byte[] d(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int iN = n(bArr, bArr2);
        bArr2[15] = (byte) ((BR.mapName >>> ((1 - iN) << 3)) ^ bArr2[15]);
        return bArr2;
    }

    protected static void e(byte[] bArr, int i11) {
        bArr[i11] = DefaultBinaryMemcacheRequest.REQUEST_MAGIC_BYTE;
        while (true) {
            i11++;
            if (i11 >= 16) {
                return;
            } else {
                bArr[i11] = 0;
            }
        }
    }

    protected static int f(long j11) {
        if (j11 == 0) {
            return 64;
        }
        int i11 = 0;
        while ((1 & j11) == 0) {
            i11++;
            j11 >>>= 1;
        }
        return i11;
    }

    protected static int n(byte[] bArr, byte[] bArr2) {
        int i11 = 16;
        int i12 = 0;
        while (true) {
            i11--;
            if (i11 < 0) {
                return i12;
            }
            int i13 = bArr[i11] & 255;
            bArr2[i11] = (byte) (i12 | (i13 << 1));
            i12 = (i13 >>> 7) & 1;
        }
    }

    protected static void p(byte[] bArr, byte[] bArr2) {
        for (int i11 = 15; i11 >= 0; i11--) {
            bArr[i11] = (byte) (bArr[i11] ^ bArr2[i11]);
        }
    }

    @Override // si0.a
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) throws IllegalArgumentException {
        byte[] bArrA;
        g0 g0VarB;
        boolean z12 = this.f89042c;
        this.f89042c = z11;
        this.f89061v = null;
        if (eVar instanceof vi0.a) {
            vi0.a aVar = (vi0.a) eVar;
            bArrA = aVar.d();
            this.f89044e = aVar.a();
            int iC = aVar.c();
            if (iC < 64 || iC > 128 || iC % 8 != 0) {
                throw new IllegalArgumentException("Invalid value for MAC size: " + iC);
            }
            this.f89043d = iC / 8;
            g0VarB = aVar.b();
        } else {
            if (!(eVar instanceof h0)) {
                throw new IllegalArgumentException("invalid parameters passed to OCB");
            }
            h0 h0Var = (h0) eVar;
            bArrA = h0Var.a();
            this.f89044e = null;
            this.f89043d = 16;
            g0VarB = (g0) h0Var.b();
        }
        this.f89051l = new byte[16];
        this.f89052m = new byte[z11 ? 16 : this.f89043d + 16];
        if (bArrA == null) {
            bArrA = new byte[0];
        }
        if (bArrA.length > 15) {
            throw new IllegalArgumentException("IV must be no more than 15 bytes");
        }
        if (g0VarB != null) {
            this.f89040a.a(true, g0VarB);
            this.f89041b.a(z11, g0VarB);
            this.f89048i = null;
        } else if (z12 != z11) {
            throw new IllegalArgumentException("cannot change encrypting state without providing key.");
        }
        byte[] bArr = new byte[16];
        this.f89046g = bArr;
        this.f89040a.d(bArr, 0, bArr, 0);
        this.f89047h = d(this.f89046g);
        Vector vector = new Vector();
        this.f89045f = vector;
        vector.addElement(d(this.f89047h));
        int iL = l(bArrA);
        int i11 = iL % 8;
        int i12 = iL / 8;
        if (i11 == 0) {
            System.arraycopy(this.f89049j, i12, this.f89050k, 0, 16);
        } else {
            for (int i13 = 0; i13 < 16; i13++) {
                byte[] bArr2 = this.f89049j;
                int i14 = bArr2[i12] & 255;
                i12++;
                this.f89050k[i13] = (byte) (((bArr2[i12] & 255) >>> (8 - i11)) | (i14 << i11));
            }
        }
        this.f89053n = 0;
        this.f89054o = 0;
        this.f89055p = 0L;
        this.f89056q = 0L;
        this.f89057r = new byte[16];
        this.f89058s = new byte[16];
        System.arraycopy(this.f89050k, 0, this.f89059t, 0, 16);
        this.f89060u = new byte[16];
        byte[] bArr3 = this.f89044e;
        if (bArr3 != null) {
            i(bArr3, 0, bArr3.length);
        }
    }

    @Override // si0.a
    public int b(int i11) {
        int i12 = i11 + this.f89054o;
        if (this.f89042c) {
            return i12 + this.f89043d;
        }
        int i13 = this.f89043d;
        if (i12 < i13) {
            return 0;
        }
        return i12 - i13;
    }

    @Override // si0.a
    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) throws DataLengthException {
        if (bArr.length < i11 + i12) {
            throw new DataLengthException("Input buffer too short");
        }
        int i14 = 0;
        for (int i15 = 0; i15 < i12; i15++) {
            byte[] bArr3 = this.f89052m;
            int i16 = this.f89054o;
            bArr3[i16] = bArr[i11 + i15];
            int i17 = i16 + 1;
            this.f89054o = i17;
            if (i17 == bArr3.length) {
                k(bArr2, i13 + i14);
                i14 += 16;
            }
        }
        return i14;
    }

    @Override // si0.a
    public int doFinal(byte[] bArr, int i11) throws InvalidCipherTextException, IllegalStateException {
        byte[] bArr2;
        if (this.f89042c) {
            bArr2 = null;
        } else {
            int i12 = this.f89054o;
            int i13 = this.f89043d;
            if (i12 < i13) {
                throw new InvalidCipherTextException("data too short");
            }
            int i14 = i12 - i13;
            this.f89054o = i14;
            bArr2 = new byte[i13];
            System.arraycopy(this.f89052m, i14, bArr2, 0, i13);
        }
        int i15 = this.f89053n;
        if (i15 > 0) {
            e(this.f89051l, i15);
            o(this.f89046g);
        }
        int i16 = this.f89054o;
        if (i16 > 0) {
            if (this.f89042c) {
                e(this.f89052m, i16);
                p(this.f89060u, this.f89052m);
            }
            p(this.f89059t, this.f89046g);
            byte[] bArr3 = new byte[16];
            this.f89040a.d(this.f89059t, 0, bArr3, 0);
            p(this.f89052m, bArr3);
            int length = bArr.length;
            int i17 = this.f89054o;
            if (length < i11 + i17) {
                throw new OutputLengthException("Output buffer too short");
            }
            System.arraycopy(this.f89052m, 0, bArr, i11, i17);
            if (!this.f89042c) {
                e(this.f89052m, this.f89054o);
                p(this.f89060u, this.f89052m);
            }
        }
        p(this.f89060u, this.f89059t);
        p(this.f89060u, this.f89047h);
        org.bouncycastle.crypto.c cVar = this.f89040a;
        byte[] bArr4 = this.f89060u;
        cVar.d(bArr4, 0, bArr4, 0);
        p(this.f89060u, this.f89058s);
        int i18 = this.f89043d;
        byte[] bArr5 = new byte[i18];
        this.f89061v = bArr5;
        System.arraycopy(this.f89060u, 0, bArr5, 0, i18);
        int i19 = this.f89054o;
        if (this.f89042c) {
            int length2 = bArr.length;
            int i21 = i11 + i19;
            int i22 = this.f89043d;
            if (length2 < i21 + i22) {
                throw new OutputLengthException("Output buffer too short");
            }
            System.arraycopy(this.f89061v, 0, bArr, i21, i22);
            i19 += this.f89043d;
        } else if (!org.bouncycastle.util.a.o(this.f89061v, bArr2)) {
            throw new InvalidCipherTextException("mac check in OCB failed");
        }
        m(false);
        return i19;
    }

    protected void g(byte[] bArr) {
        if (bArr != null) {
            org.bouncycastle.util.a.u(bArr, (byte) 0);
        }
    }

    protected byte[] h(int i11) {
        while (i11 >= this.f89045f.size()) {
            Vector vector = this.f89045f;
            vector.addElement(d((byte[]) vector.lastElement()));
        }
        return (byte[]) this.f89045f.elementAt(i11);
    }

    public void i(byte[] bArr, int i11, int i12) {
        for (int i13 = 0; i13 < i12; i13++) {
            byte[] bArr2 = this.f89051l;
            int i14 = this.f89053n;
            bArr2[i14] = bArr[i11 + i13];
            int i15 = i14 + 1;
            this.f89053n = i15;
            if (i15 == bArr2.length) {
                j();
            }
        }
    }

    protected void j() {
        long j11 = this.f89055p + 1;
        this.f89055p = j11;
        o(h(f(j11)));
        this.f89053n = 0;
    }

    protected void k(byte[] bArr, int i11) {
        if (bArr.length < i11 + 16) {
            throw new OutputLengthException("Output buffer too short");
        }
        if (this.f89042c) {
            p(this.f89060u, this.f89052m);
            this.f89054o = 0;
        }
        byte[] bArr2 = this.f89059t;
        long j11 = this.f89056q + 1;
        this.f89056q = j11;
        p(bArr2, h(f(j11)));
        p(this.f89052m, this.f89059t);
        org.bouncycastle.crypto.c cVar = this.f89041b;
        byte[] bArr3 = this.f89052m;
        cVar.d(bArr3, 0, bArr3, 0);
        p(this.f89052m, this.f89059t);
        System.arraycopy(this.f89052m, 0, bArr, i11, 16);
        if (this.f89042c) {
            return;
        }
        p(this.f89060u, this.f89052m);
        byte[] bArr4 = this.f89052m;
        System.arraycopy(bArr4, 16, bArr4, 0, this.f89043d);
        this.f89054o = this.f89043d;
    }

    protected int l(byte[] bArr) {
        byte[] bArr2 = new byte[16];
        int i11 = 0;
        System.arraycopy(bArr, 0, bArr2, 16 - bArr.length, bArr.length);
        bArr2[0] = (byte) (this.f89043d << 4);
        int length = 15 - bArr.length;
        bArr2[length] = (byte) (bArr2[length] | 1);
        byte b11 = bArr2[15];
        int i12 = b11 & 63;
        bArr2[15] = (byte) (b11 & 192);
        byte[] bArr3 = this.f89048i;
        if (bArr3 == null || !org.bouncycastle.util.a.c(bArr2, bArr3)) {
            byte[] bArr4 = new byte[16];
            this.f89048i = bArr2;
            this.f89040a.d(bArr2, 0, bArr4, 0);
            System.arraycopy(bArr4, 0, this.f89049j, 0, 16);
            while (i11 < 8) {
                byte[] bArr5 = this.f89049j;
                int i13 = i11 + 16;
                byte b12 = bArr4[i11];
                i11++;
                bArr5[i13] = (byte) (b12 ^ bArr4[i11]);
            }
        }
        return i12;
    }

    protected void m(boolean z11) {
        this.f89040a.reset();
        this.f89041b.reset();
        g(this.f89051l);
        g(this.f89052m);
        this.f89053n = 0;
        this.f89054o = 0;
        this.f89055p = 0L;
        this.f89056q = 0L;
        g(this.f89057r);
        g(this.f89058s);
        System.arraycopy(this.f89050k, 0, this.f89059t, 0, 16);
        g(this.f89060u);
        if (z11) {
            this.f89061v = null;
        }
        byte[] bArr = this.f89044e;
        if (bArr != null) {
            i(bArr, 0, bArr.length);
        }
    }

    protected void o(byte[] bArr) {
        p(this.f89057r, bArr);
        p(this.f89051l, this.f89057r);
        org.bouncycastle.crypto.c cVar = this.f89040a;
        byte[] bArr2 = this.f89051l;
        cVar.d(bArr2, 0, bArr2, 0);
        p(this.f89058s, this.f89051l);
    }
}
