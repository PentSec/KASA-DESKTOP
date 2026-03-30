package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class z implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f91618a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f91619b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private int f91620c;

    public z(BigInteger bigInteger, BigInteger bigInteger2) {
        this(bigInteger, bigInteger2, 0);
    }

    public BigInteger a() {
        return this.f91618a;
    }

    public int b() {
        return this.f91620c;
    }

    public BigInteger c() {
        return this.f91619b;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        return zVar.c().equals(this.f91619b) && zVar.a().equals(this.f91618a) && zVar.b() == this.f91620c;
    }

    public int hashCode() {
        return (c().hashCode() ^ a().hashCode()) + this.f91620c;
    }

    public z(BigInteger bigInteger, BigInteger bigInteger2, int i11) {
        this.f91618a = bigInteger2;
        this.f91619b = bigInteger;
        this.f91620c = i11;
    }
}
