package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class g extends d {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f91564d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f91565e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91566c;

    public g(BigInteger bigInteger, e eVar) {
        super(false, eVar);
        this.f91566c = d(bigInteger, eVar);
    }

    private BigInteger d(BigInteger bigInteger, e eVar) {
        if (bigInteger == null) {
            throw new NullPointerException("y value cannot be null");
        }
        BigInteger bigInteger2 = f91565e;
        if (bigInteger.compareTo(bigInteger2) < 0 || bigInteger.compareTo(eVar.f().subtract(bigInteger2)) > 0) {
            throw new IllegalArgumentException("invalid DH public key");
        }
        if (eVar.g() == null || f91564d.equals(bigInteger.modPow(eVar.g(), eVar.f()))) {
            return bigInteger;
        }
        throw new IllegalArgumentException("Y value does not appear to be in correct group");
    }

    public BigInteger c() {
        return this.f91566c;
    }

    @Override // vi0.d
    public boolean equals(Object obj) {
        return (obj instanceof g) && ((g) obj).c().equals(this.f91566c) && super.equals(obj);
    }

    @Override // vi0.d
    public int hashCode() {
        return this.f91566c.hashCode() ^ super.hashCode();
    }
}
