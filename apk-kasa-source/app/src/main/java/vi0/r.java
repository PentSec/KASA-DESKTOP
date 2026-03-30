package vi0;

import java.math.BigInteger;

/* JADX INFO: loaded from: classes8.dex */
public class r extends n {

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    private org.bouncycastle.asn1.m f91610m;

    public r(org.bouncycastle.asn1.m mVar, hj0.d dVar, hj0.h hVar, BigInteger bigInteger, BigInteger bigInteger2, byte[] bArr) {
        super(dVar, hVar, bigInteger, bigInteger2, bArr);
        this.f91610m = mVar;
    }

    public org.bouncycastle.asn1.m h() {
        return this.f91610m;
    }

    public r(org.bouncycastle.asn1.m mVar, n nVar) {
        super(nVar.a(), nVar.b(), nVar.e(), nVar.c(), nVar.f());
        this.f91610m = mVar;
    }
}
