package org.bouncycastle.openssl;

import java.io.IOException;
import org.bouncycastle.asn1.ASN1Primitive;
import org.bouncycastle.asn1.i;
import org.bouncycastle.cert.X509CertificateHolder;

/* JADX INFO: loaded from: classes8.dex */
public class f {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final X509CertificateHolder f85359a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final a f85360b;

    public f(byte[] bArr) throws IOException {
        i iVar = new i(bArr);
        this.f85359a = new X509CertificateHolder(iVar.l().e());
        ASN1Primitive aSN1PrimitiveL = iVar.l();
        if (aSN1PrimitiveL != null) {
            this.f85360b = new a(aSN1PrimitiveL.e());
        } else {
            this.f85360b = null;
        }
    }
}
