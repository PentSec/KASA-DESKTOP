package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class b0 extends y {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91547c;

    public b0(BigInteger bigInteger, z zVar) {
        super(false, zVar);
        this.f91547c = bigInteger;
    }

    public BigInteger c() {
        return this.f91547c;
    }

    @Override // vi0.y
    public boolean equals(Object obj) {
        return (obj instanceof b0) && ((b0) obj).c().equals(this.f91547c) && super.equals(obj);
    }

    @Override // vi0.y
    public int hashCode() {
        return this.f91547c.hashCode() ^ super.hashCode();
    }
}
