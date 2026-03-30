package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class j implements org.bouncycastle.crypto.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private BigInteger f91575a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private BigInteger f91576b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private BigInteger f91577c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private m f91578d;

    public j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3) {
        this.f91575a = bigInteger3;
        this.f91577c = bigInteger;
        this.f91576b = bigInteger2;
    }

    public BigInteger a() {
        return this.f91575a;
    }

    public BigInteger b() {
        return this.f91577c;
    }

    public BigInteger c() {
        return this.f91576b;
    }

    public m d() {
        return this.f91578d;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        return jVar.b().equals(this.f91577c) && jVar.c().equals(this.f91576b) && jVar.a().equals(this.f91575a);
    }

    public int hashCode() {
        return (b().hashCode() ^ c().hashCode()) ^ a().hashCode();
    }

    public j(BigInteger bigInteger, BigInteger bigInteger2, BigInteger bigInteger3, m mVar) {
        this.f91575a = bigInteger3;
        this.f91577c = bigInteger;
        this.f91576b = bigInteger2;
        this.f91578d = mVar;
    }
}
