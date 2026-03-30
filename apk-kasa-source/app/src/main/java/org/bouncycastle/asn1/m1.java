package org.bouncycastle.asn1;

import java.io.ByteArrayOutputStream;
import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class m1 extends g {
    public m1(e eVar) {
        super(eVar);
    }

    @Override // org.bouncycastle.asn1.ASN1Primitive
    void h(p pVar) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        m mVar = this.f84906a;
        if (mVar != null) {
            byteArrayOutputStream.write(mVar.f("DL"));
        }
        j jVar = this.f84907b;
        if (jVar != null) {
            byteArrayOutputStream.write(jVar.f("DL"));
        }
        ASN1Primitive aSN1Primitive = this.f84908c;
        if (aSN1Primitive != null) {
            byteArrayOutputStream.write(aSN1Primitive.f("DL"));
        }
        byteArrayOutputStream.write(new e1(true, this.f84909d, this.f84910e).f("DL"));
        pVar.f(32, 8, byteArrayOutputStream.toByteArray());
    }

    @Override // org.bouncycastle.asn1.g, org.bouncycastle.asn1.ASN1Primitive
    int i() throws IOException {
        return e().length;
    }
}
