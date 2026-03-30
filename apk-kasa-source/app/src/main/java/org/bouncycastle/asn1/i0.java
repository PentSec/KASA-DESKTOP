package org.bouncycastle.asn1;

import java.io.IOException;

/* JADX INFO: loaded from: classes8.dex */
public class i0 implements ASN1Encodable, t1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private boolean f84919a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private int f84920b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private u f84921c;

    i0(boolean z11, int i11, u uVar) {
        this.f84919a = z11;
        this.f84920b = i11;
        this.f84921c = uVar;
    }

    @Override // org.bouncycastle.asn1.t1
    public ASN1Primitive a() throws IOException {
        return this.f84921c.c(this.f84919a, this.f84920b);
    }

    @Override // org.bouncycastle.asn1.ASN1Encodable
    public ASN1Primitive c() {
        try {
            return a();
        } catch (IOException e11) {
            throw new ASN1ParsingException(e11.getMessage());
        }
    }
}
