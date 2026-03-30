package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class f extends d {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91562c;

    public f(BigInteger bigInteger, e eVar) {
        super(true, eVar);
        this.f91562c = bigInteger;
    }

    public BigInteger c() {
        return this.f91562c;
    }

    @Override // vi0.d
    public boolean equals(Object obj) {
        return (obj instanceof f) && ((f) obj).c().equals(this.f91562c) && super.equals(obj);
    }

    @Override // vi0.d
    public int hashCode() {
        return this.f91562c.hashCode() ^ super.hashCode();
    }
}
