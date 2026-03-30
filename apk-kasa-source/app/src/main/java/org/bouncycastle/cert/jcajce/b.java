package org.bouncycastle.cert.jcajce;

import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes8.dex */
class b extends a {
    b() {
    }

    @Override // org.bouncycastle.cert.jcajce.a
    protected CertificateFactory a(String str) throws CertificateException {
        return CertificateFactory.getInstance(str);
    }
}
