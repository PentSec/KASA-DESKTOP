package org.bouncycastle.cert.jcajce;

import java.security.Provider;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes8.dex */
class d extends a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final Provider f84990a;

    d(Provider provider) {
        this.f84990a = provider;
    }

    @Override // org.bouncycastle.cert.jcajce.a
    protected CertificateFactory a(String str) throws CertificateException {
        return CertificateFactory.getInstance(str, this.f84990a);
    }
}
