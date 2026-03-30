package dj0;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes8.dex */
public class b implements c {
    @Override // dj0.c
    public AlgorithmParameters a(String str) throws NoSuchAlgorithmException {
        return AlgorithmParameters.getInstance(str);
    }

    @Override // dj0.c
    public CertificateFactory b(String str) throws CertificateException {
        return CertificateFactory.getInstance(str);
    }

    @Override // dj0.c
    public Signature c(String str) throws NoSuchAlgorithmException {
        return Signature.getInstance(str);
    }

    @Override // dj0.c
    public KeyFactory d(String str) throws NoSuchAlgorithmException {
        return KeyFactory.getInstance(str);
    }
}
