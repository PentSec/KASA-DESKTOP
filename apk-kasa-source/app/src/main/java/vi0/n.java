package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class n implements hj0.c {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private hj0.d f91597g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    private byte[] f91598h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private hj0.h f91599i;

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private BigInteger f91600j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private BigInteger f91601k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    private BigInteger f91602l;

    public n(hj0.d dVar, hj0.h hVar, BigInteger bigInteger) {
        this(dVar, hVar, bigInteger, hj0.c.f77352b, null);
    }

    static hj0.h g(hj0.d dVar, hj0.h hVar) {
        if (hVar == null) {
            throw new IllegalArgumentException("Point has null value");
        }
        hj0.h hVarA = hj0.b.f(dVar, hVar).A();
        if (hVarA.u()) {
            throw new IllegalArgumentException("Point at infinity");
        }
        if (hVarA.w()) {
            return hVarA;
        }
        throw new IllegalArgumentException("Point not on curve");
    }

    public hj0.d a() {
        return this.f91597g;
    }

    public hj0.h b() {
        return this.f91599i;
    }

    public BigInteger c() {
        return this.f91601k;
    }

    public synchronized BigInteger d() {
        if (this.f91602l == null) {
            this.f91602l = this.f91601k.modInverse(this.f91600j);
        }
        return this.f91602l;
    }

    public BigInteger e() {
        return this.f91600j;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        return this.f91597g.m(nVar.f91597g) && this.f91599i.e(nVar.f91599i) && this.f91600j.equals(nVar.f91600j) && this.f91601k.equals(nVar.f91601k);
    }

    public byte[] f() {
        return org.bouncycastle.util.a.g(this.f91598h);
    }

    public int hashCode() {
        return (((((this.f91597g.hashCode() * 37) ^ this.f91599i.hashCode()) * 37) ^ this.f91600j.hashCode()) * 37) ^ this.f91601k.hashCode();
    }

    public n(hj0.d dVar, hj0.h hVar, BigInteger bigInteger, BigInteger bigInteger2) {
        this(dVar, hVar, bigInteger, bigInteger2, null);
    }

    public n(hj0.d dVar, hj0.h hVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        this.f91602l = null;
        if (dVar == null) {
            throw new NullPointerException("curve");
        }
        if (bigInteger == null) {
            throw new NullPointerException("n");
        }
        this.f91597g = dVar;
        this.f91599i = g(dVar, hVar);
        this.f91600j = bigInteger;
        this.f91601k = bigInteger2;
        this.f91598h = org.bouncycastle.util.a.g(bArr);
    }
}
