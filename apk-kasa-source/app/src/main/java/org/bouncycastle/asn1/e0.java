package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class e0 implements r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f84878a;

    e0(u uVar) {
        this.f84878a = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new d0(this.f84878a.d());
    }

    @Override // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        try {
            return a();
        } catch (IOException e11) {
            throw new IllegalStateException(e11.getMessage());
        }
    }
}
