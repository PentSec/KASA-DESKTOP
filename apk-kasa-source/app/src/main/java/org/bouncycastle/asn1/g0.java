package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class g0 implements t {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f84911a;

    g0(u uVar) {
        this.f84911a = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new f0(this.f84911a.d());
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
