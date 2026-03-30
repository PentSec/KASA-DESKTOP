package org.bouncycastle.cert.jcajce;

import ii0.i;
import java.security.cert.CRLException;
import java.security.cert.X509CRL;
import org.bouncycastle.cert.X509CRLHolder;

/* JADX INFO: loaded from: classes8.dex */
public class JcaX509CRLHolder extends X509CRLHolder {
    public JcaX509CRLHolder(X509CRL x509crl) throws CRLException {
        super(i.g(x509crl.getEncoded()));
    }
}
