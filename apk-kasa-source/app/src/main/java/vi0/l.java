package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class l extends i {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final BigInteger f91589d = BigInteger.valueOf(1);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final BigInteger f91590e = BigInteger.valueOf(2);

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91591c;

    public l(BigInteger bigInteger, j jVar) {
        super(false, jVar);
        this.f91591c = d(bigInteger, jVar);
    }

    private BigInteger d(BigInteger bigInteger, j jVar) {
        if (jVar == null) {
            return bigInteger;
        }
        BigInteger bigInteger2 = f91590e;
        if (bigInteger2.compareTo(bigInteger) > 0 || jVar.b().subtract(bigInteger2).compareTo(bigInteger) < 0 || !f91589d.equals(bigInteger.modPow(jVar.c(), jVar.b()))) {
            throw new IllegalArgumentException("y value does not appear to be in correct group");
        }
        return bigInteger;
    }

    public BigInteger c() {
        return this.f91591c;
    }
}
