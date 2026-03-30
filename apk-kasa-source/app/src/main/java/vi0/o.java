package vi0;

/* JADX INFO: loaded from: classes8.dex */
public class o extends r {

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    private final org.bouncycastle.asn1.m f91604n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private final org.bouncycastle.asn1.m f91605o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private final org.bouncycastle.asn1.m f91606p;

    public o(n nVar, org.bouncycastle.asn1.m mVar, org.bouncycastle.asn1.m mVar2, org.bouncycastle.asn1.m mVar3) {
        super(mVar, nVar.a(), nVar.b(), nVar.e(), nVar.c(), nVar.f());
        if ((nVar instanceof r) && !mVar.equals(((r) nVar).h())) {
            throw new IllegalArgumentException("named parameters do not match publicKeyParamSet value");
        }
        this.f91604n = mVar;
        this.f91605o = mVar2;
        this.f91606p = mVar3;
    }

    public org.bouncycastle.asn1.m i() {
        return this.f91605o;
    }

    public org.bouncycastle.asn1.m j() {
        return this.f91606p;
    }

    public org.bouncycastle.asn1.m k() {
        return this.f91604n;
    }
}
