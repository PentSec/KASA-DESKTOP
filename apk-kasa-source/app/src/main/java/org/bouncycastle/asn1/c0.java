package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class c0 implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private u f84874a;

    c0(u uVar) {
        this.f84874a = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new b0(hk0.b.b(b()));
    }

    @Override // org.bouncycastle.asn1.o
    public InputStream b() {
        return new j0(this.f84874a);
    }

    @Override // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        try {
            return a();
        } catch (IOException e11) {
            throw new ASN1ParsingException("IOException converting stream to byte array: " + e11.getMessage(), e11);
        }
    }
}
