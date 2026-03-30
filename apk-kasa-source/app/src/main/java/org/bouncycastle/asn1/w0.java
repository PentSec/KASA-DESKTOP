package org.bouncycastle.asn1;

import java.io.IOException;
import java.io.InputStream;

/* JADX INFO: loaded from: classes8.dex */
public class w0 implements o {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private s1 f84972a;

    w0(s1 s1Var) {
        this.f84972a = s1Var;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return new v0(this.f84972a.c());
    }

    @Override // org.bouncycastle.asn1.o
    public InputStream b() {
        return this.f84972a;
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
