package pi0;

import org.bouncycastle.crypto.DataLengthException;
import org.bouncycastle.crypto.MaxBytesExceededException;
import org.bouncycastle.crypto.OutputLengthException;
import org.bouncycastle.crypto.m;
import vi0.g0;
import vi0.h0;

/* JADX INFO: loaded from: classes8.dex */
public class k implements m {

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final int[] f86654j = org.bouncycastle.util.f.i(org.bouncycastle.util.i.e("expand 16-byte kexpand 32-byte k"), 0, 8);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    protected static final byte[] f86655k = org.bouncycastle.util.i.e("expand 32-byte k");

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    protected static final byte[] f86656l = org.bouncycastle.util.i.e("expand 16-byte k");

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected int f86657a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f86658b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected int[] f86659c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int[] f86660d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private byte[] f86661e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f86662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f86663g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private int f86664h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private int f86665i;

    public k() {
        this(20);
    }

    private boolean g(int i11) {
        int i12 = this.f86663g + i11;
        this.f86663g = i12;
        if (i12 >= i11 || i12 < 0) {
            return false;
        }
        int i13 = this.f86664h + 1;
        this.f86664h = i13;
        if (i13 != 0) {
            return false;
        }
        int i14 = this.f86665i + 1;
        this.f86665i = i14;
        return (i14 & 32) != 0;
    }

    private void k() {
        this.f86663g = 0;
        this.f86664h = 0;
        this.f86665i = 0;
    }

    protected static int l(int i11, int i12) {
        return (i11 >>> (-i12)) | (i11 << i12);
    }

    @Override // org.bouncycastle.crypto.m
    public void a(boolean z11, org.bouncycastle.crypto.e eVar) {
        if (!(eVar instanceof h0)) {
            throw new IllegalArgumentException(e() + " Init parameters must include an IV");
        }
        h0 h0Var = (h0) eVar;
        byte[] bArrA = h0Var.a();
        if (bArrA == null || bArrA.length != f()) {
            throw new IllegalArgumentException(e() + " requires exactly " + f() + " bytes of IV");
        }
        org.bouncycastle.crypto.e eVarB = h0Var.b();
        if (eVarB == null) {
            if (!this.f86662f) {
                throw new IllegalStateException(e() + " KeyParameter can not be null for first initialisation");
            }
            m(null, bArrA);
        } else {
            if (!(eVarB instanceof g0)) {
                throw new IllegalArgumentException(e() + " Init parameters must contain a KeyParameter (or null for re-init)");
            }
            m(((g0) eVarB).a(), bArrA);
        }
        i();
        this.f86662f = true;
    }

    protected void b() {
        throw null;
    }

    @Override // org.bouncycastle.crypto.m
    public int c(byte[] bArr, int i11, int i12, byte[] bArr2, int i13) {
        if (!this.f86662f) {
            throw new IllegalStateException(e() + " not initialised");
        }
        if (i11 + i12 > bArr.length) {
            throw new DataLengthException("input buffer too short");
        }
        if (i13 + i12 > bArr2.length) {
            throw new OutputLengthException("output buffer too short");
        }
        if (g(i12)) {
            throw new MaxBytesExceededException("2^70 byte limit per IV would be exceeded; Change IV");
        }
        for (int i14 = 0; i14 < i12; i14++) {
            byte[] bArr3 = this.f86661e;
            int i15 = this.f86658b;
            bArr2[i14 + i13] = (byte) (bArr3[i15] ^ bArr[i14 + i11]);
            int i16 = (i15 + 1) & 63;
            this.f86658b = i16;
            if (i16 == 0) {
                b();
                d(this.f86661e);
            }
        }
        return i12;
    }

    protected void d(byte[] bArr) {
        throw null;
    }

    public String e() {
        throw null;
    }

    protected int f() {
        throw null;
    }

    protected void h(int i11, int[] iArr, int i12) {
        int i13 = (i11 - 16) / 4;
        int[] iArr2 = f86654j;
        iArr[i12] = iArr2[i13];
        iArr[i12 + 1] = iArr2[i13 + 1];
        iArr[i12 + 2] = iArr2[i13 + 2];
        iArr[i12 + 3] = iArr2[i13 + 3];
    }

    public void i() {
        this.f86658b = 0;
        k();
        j();
        d(this.f86661e);
    }

    protected void j() {
        throw null;
    }

    protected void m(byte[] bArr, byte[] bArr2) {
        throw null;
    }

    public k(int i11) {
        this.f86658b = 0;
        this.f86659c = new int[16];
        this.f86660d = new int[16];
        this.f86661e = new byte[64];
        this.f86662f = false;
        if (i11 <= 0 || (i11 & 1) != 0) {
            throw new IllegalArgumentException("'rounds' must be a positive, even number");
        }
        this.f86657a = i11;
    }
}
