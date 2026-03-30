package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class k0 extends ASN1Primitive implements v {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final char[] f84928a;

    k0(char[] cArr) {
        this.f84928a = cArr;
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    protected boolean g(ASN1Primitive aSN1Primitive) {
        if (aSN1Primitive instanceof k0) {
            return org.bouncycastle.util.a.d(this.f84928a, ((k0) aSN1Primitive).f84928a);
        }
        return false;
    }

    @Override // org.bouncycastle.asn1.v
    public String getString() {
        return new String(this.f84928a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        pVar.c(30);
        pVar.i(this.f84928a.length * 2);
        int i11 = 0;
        while (true) {
            char[] cArr = this.f84928a;
            if (i11 == cArr.length) {
                return;
            }
            char c11 = cArr[i11];
            pVar.c((byte) (c11 >> '\b'));
            pVar.c((byte) c11);
            i11++;
        }
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive, org.bouncycastle.asn1.l
    public int hashCode() {
        return org.bouncycastle.util.a.x(this.f84928a);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    int i() {
        return z1.a(this.f84928a.length * 2) + 1 + (this.f84928a.length * 2);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    boolean k() {
        return false;
    }

    public String toString() {
        return getString();
    }
}
