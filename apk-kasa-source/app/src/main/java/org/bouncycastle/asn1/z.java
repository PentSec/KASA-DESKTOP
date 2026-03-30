package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class z implements ASN1Encodable, t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final int f84980a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u f84981b;

    z(int i11, u uVar) {
        this.f84980a = i11;
        this.f84981b = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new y(this.f84980a, this.f84981b.d());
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
