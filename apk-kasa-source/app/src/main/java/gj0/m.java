package gj0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class m {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f76680a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f76681b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f76682c;

    public m(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f76680a = bigInteger;
        this.f76681b = bigInteger2;
        this.f76682c = bigInteger3;
    }

    public BigInteger a() {
        return this.f76682c;
    }

    public BigInteger b() {
        return this.f76680a;
    }

    public BigInteger c() {
        return this.f76681b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        return this.f76682c.equals(mVar.f76682c) && this.f76680a.equals(mVar.f76680a) && this.f76681b.equals(mVar.f76681b);
    }

    public int hashCode() {
        return (this.f76682c.hashCode() ^ this.f76680a.hashCode()) ^ this.f76681b.hashCode();
    }
}
