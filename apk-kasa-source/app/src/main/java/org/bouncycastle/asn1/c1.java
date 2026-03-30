package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class c1 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f84875a;

    c1(u uVar) {
        this.f84875a = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new b1(this.f84875a.d(), false);
    }

    @Override // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        try {
            return a();
        } catch (IOException e11) {
            throw new ASN1ParsingException(e11.getMessage(), e11);
        }
    }
}
