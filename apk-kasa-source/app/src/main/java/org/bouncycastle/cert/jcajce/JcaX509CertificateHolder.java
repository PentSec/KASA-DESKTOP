package org.bouncycastle.cert.jcajce;

import ii0.h;
import java.security.cert.CertificateEncodingException;
import java.security.cert.X509Certificate;
import org.bouncycastle.cert.X509CertificateHolder;

/* JADX INFO: loaded from: classes8.dex */
public class JcaX509CertificateHolder extends X509CertificateHolder {
    public JcaX509CertificateHolder(X509Certificate x509Certificate) throws CertificateEncodingException {
        super(h.h(x509Certificate.getEncoded()));
    }
}
