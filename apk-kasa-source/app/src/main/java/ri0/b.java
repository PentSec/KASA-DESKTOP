package ri0;

import java.util.Hashtable;
import org.bouncycastle.crypto.g;
import org.bouncycastle.crypto.h;
import org.bouncycastle.crypto.j;
import org.bouncycastle.util.d;
import org.bouncycastle.util.e;
import vi0.g0;

/* JADX INFO: loaded from: classes8.dex */
public class b implements j {

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private static Hashtable f88331h;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private g f88332a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f88333b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f88334c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private e f88335d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private e f88336e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private byte[] f88337f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private byte[] f88338g;

    static {
        Hashtable hashtable = new Hashtable();
        f88331h = hashtable;
        hashtable.put("GOST3411", d.b(32));
        f88331h.put("MD2", d.b(16));
        f88331h.put("MD4", d.b(64));
        f88331h.put("MD5", d.b(64));
        f88331h.put("RIPEMD128", d.b(64));
        f88331h.put("RIPEMD160", d.b(64));
        f88331h.put("SHA-1", d.b(64));
        f88331h.put("SHA-224", d.b(64));
        f88331h.put("SHA-256", d.b(64));
        f88331h.put("SHA-384", d.b(128));
        f88331h.put("SHA-512", d.b(128));
        f88331h.put("Tiger", d.b(64));
        f88331h.put("Whirlpool", d.b(64));
    }

    public b(g gVar) {
        this(gVar, e(gVar));
    }

    private static int e(g gVar) {
        if (gVar instanceof h) {
            return ((h) gVar).i();
        }
        Integer num = (Integer) f88331h.get(gVar.b());
        if (num != null) {
            return num.intValue();
        }
        throw new IllegalArgumentException("unknown digest passed: " + gVar.b());
    }

    private static void f(byte[] bArr, int i11, byte b11) {
        for (int i12 = 0; i12 < i11; i12++) {
            bArr[i12] = (byte) (bArr[i12] ^ b11);
        }
    }

    @Override // org.bouncycastle.crypto.j
    public int a() {
        return this.f88333b;
    }

    @Override // org.bouncycastle.crypto.j
    public String b() {
        return this.f88332a.b() + "/HMAC";
    }

    @Override // org.bouncycastle.crypto.j
    public void c(byte b11) {
        this.f88332a.c(b11);
    }

    @Override // org.bouncycastle.crypto.j
    public void d(org.bouncycastle.crypto.e eVar) {
        byte[] bArr;
        this.f88332a.reset();
        byte[] bArrA = ((g0) eVar).a();
        int length = bArrA.length;
        if (length > this.f88334c) {
            this.f88332a.update(bArrA, 0, length);
            this.f88332a.doFinal(this.f88337f, 0);
            length = this.f88333b;
        } else {
            System.arraycopy(bArrA, 0, this.f88337f, 0, length);
        }
        while (true) {
            bArr = this.f88337f;
            if (length >= bArr.length) {
                break;
            }
            bArr[length] = 0;
            length++;
        }
        System.arraycopy(bArr, 0, this.f88338g, 0, this.f88334c);
        f(this.f88337f, this.f88334c, (byte) 54);
        f(this.f88338g, this.f88334c, (byte) 92);
        g gVar = this.f88332a;
        if (gVar instanceof e) {
            e eVarCopy = ((e) gVar).copy();
            this.f88336e = eVarCopy;
            ((g) eVarCopy).update(this.f88338g, 0, this.f88334c);
        }
        g gVar2 = this.f88332a;
        byte[] bArr2 = this.f88337f;
        gVar2.update(bArr2, 0, bArr2.length);
        g gVar3 = this.f88332a;
        if (gVar3 instanceof e) {
            this.f88335d = ((e) gVar3).copy();
        }
    }

    @Override // org.bouncycastle.crypto.j
    public int doFinal(byte[] bArr, int i11) {
        this.f88332a.doFinal(this.f88338g, this.f88334c);
        e eVar = this.f88336e;
        if (eVar != null) {
            ((e) this.f88332a).k(eVar);
            g gVar = this.f88332a;
            gVar.update(this.f88338g, this.f88334c, gVar.g());
        } else {
            g gVar2 = this.f88332a;
            byte[] bArr2 = this.f88338g;
            gVar2.update(bArr2, 0, bArr2.length);
        }
        int iDoFinal = this.f88332a.doFinal(bArr, i11);
        int i12 = this.f88334c;
        while (true) {
            byte[] bArr3 = this.f88338g;
            if (i12 >= bArr3.length) {
                break;
            }
            bArr3[i12] = 0;
            i12++;
        }
        e eVar2 = this.f88335d;
        if (eVar2 != null) {
            ((e) this.f88332a).k(eVar2);
        } else {
            g gVar3 = this.f88332a;
            byte[] bArr4 = this.f88337f;
            gVar3.update(bArr4, 0, bArr4.length);
        }
        return iDoFinal;
    }

    @Override // org.bouncycastle.crypto.j
    public void reset() {
        this.f88332a.reset();
        g gVar = this.f88332a;
        byte[] bArr = this.f88337f;
        gVar.update(bArr, 0, bArr.length);
    }

    @Override // org.bouncycastle.crypto.j
    public void update(byte[] bArr, int i11, int i12) {
        this.f88332a.update(bArr, i11, i12);
    }

    private b(g gVar, int i11) {
        this.f88332a = gVar;
        int iG = gVar.g();
        this.f88333b = iG;
        this.f88334c = i11;
        this.f88337f = new byte[i11];
        this.f88338g = new byte[i11 + iG];
    }
}
