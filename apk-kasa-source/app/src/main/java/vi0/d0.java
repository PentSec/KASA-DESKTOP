package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class d0 implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f91551a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f91552b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91553c;

    public d0(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f91551a = bigInteger;
        this.f91552b = bigInteger2;
        this.f91553c = bigInteger3;
    }

    public BigInteger a() {
        return this.f91553c;
    }

    public BigInteger b() {
        return this.f91551a;
    }

    public BigInteger c() {
        return this.f91552b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof d0)) {
            return false;
        }
        d0 d0Var = (d0) obj;
        return d0Var.b().equals(this.f91551a) && d0Var.c().equals(this.f91552b) && d0Var.a().equals(this.f91553c);
    }

    public int hashCode() {
        return (this.f91551a.hashCode() ^ this.f91552b.hashCode()) ^ this.f91553c.hashCode();
    }
}
