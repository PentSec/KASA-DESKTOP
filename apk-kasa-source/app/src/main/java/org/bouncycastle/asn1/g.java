package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public abstract class g extends ASN1Primitive {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected m f84906a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected j f84907b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected ASN1Primitive f84908c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected int f84909d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected ASN1Primitive f84910e;

    public g(e eVar) {
        int i11 = 0;
        ASN1Primitive aSN1PrimitiveS = s(eVar, 0);
        if (aSN1PrimitiveS instanceof m) {
            this.f84906a = (m) aSN1PrimitiveS;
            aSN1PrimitiveS = s(eVar, 1);
            i11 = 1;
        }
        if (aSN1PrimitiveS instanceof j) {
            this.f84907b = (j) aSN1PrimitiveS;
            i11++;
            aSN1PrimitiveS = s(eVar, i11);
        }
        if (!(aSN1PrimitiveS instanceof w)) {
            this.f84908c = aSN1PrimitiveS;
            i11++;
            aSN1PrimitiveS = s(eVar, i11);
        }
        if (eVar.c() != i11 + 1) {
            throw new IllegalArgumentException("input vector too large");
        }
        if (!(aSN1PrimitiveS instanceof w)) {
            throw new IllegalArgumentException("No tagged object found in vector. Structure doesn't seem to be of type External");
        }
        w wVar = (w) aSN1PrimitiveS;
        v(wVar.q());
        this.f84910e = wVar.p();
    }

    private ASN1Primitive s(e eVar, int i11) {
        if (eVar.c() > i11) {
            return eVar.b(i11).c();
        }
        throw new IllegalArgumentException("too few objects in input vector");
    }

    private void t(ASN1Primitive aSN1Primitive) {
        this.f84908c = aSN1Primitive;
    }

    private void u(m mVar) {
        this.f84906a = mVar;
    }

    private void v(int i11) {
        if (i11 >= 0 && i11 <= 2) {
            this.f84909d = i11;
            return;
        }
        throw new IllegalArgumentException("invalid encoding value: " + i11);
    }

    private void x(ASN1Primitive aSN1Primitive) {
        this.f84910e = aSN1Primitive;
    }

    private void y(j jVar) {
        this.f84907b = jVar;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean g(ASN1Primitive aSN1Primitive) {
        ASN1Primitive aSN1Primitive2;
        j jVar;
        m mVar;
        if (!(aSN1Primitive instanceof g)) {
            return false;
        }
        if (this == aSN1Primitive) {
            return true;
        }
        g gVar = (g) aSN1Primitive;
        m mVar2 = this.f84906a;
        if (mVar2 != null && ((mVar = gVar.f84906a) == null || !mVar.equals(mVar2))) {
            return false;
        }
        j jVar2 = this.f84907b;
        if (jVar2 != null && ((jVar = gVar.f84907b) == null || !jVar.equals(jVar2))) {
            return false;
        }
        ASN1Primitive aSN1Primitive3 = this.f84908c;
        if (aSN1Primitive3 == null || ((aSN1Primitive2 = gVar.f84908c) != null && aSN1Primitive2.equals(aSN1Primitive3))) {
            return this.f84910e.equals(gVar.f84910e);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        m mVar = this.f84906a;
        int iHashCode = mVar != null ? mVar.hashCode() : 0;
        j jVar = this.f84907b;
        if (jVar != null) {
            iHashCode ^= jVar.hashCode();
        }
        ASN1Primitive aSN1Primitive = this.f84908c;
        if (aSN1Primitive != null) {
            iHashCode ^= aSN1Primitive.hashCode();
        }
        return iHashCode ^ this.f84910e.hashCode();
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        return e().length;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return true;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    ASN1Primitive l() {
        return this instanceof m0 ? this : new m0(this.f84906a, this.f84907b, this.f84908c, this.f84909d, this.f84910e);
    }

    public ASN1Primitive n() {
        return this.f84908c;
    }

    public m o() {
        return this.f84906a;
    }

    public int p() {
        return this.f84909d;
    }

    public ASN1Primitive q() {
        return this.f84910e;
    }

    public j r() {
        return this.f84907b;
    }

    public g(m mVar, j jVar, ASN1Primitive aSN1Primitive, int i11, ASN1Primitive aSN1Primitive2) {
        u(mVar);
        y(jVar);
        t(aSN1Primitive);
        v(i11);
        x(aSN1Primitive2.c());
    }
}
