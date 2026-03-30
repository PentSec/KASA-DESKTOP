package dj0;

import java.security.AlgorithmParameters;
import java.security.KeyFactory;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.Signature;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;

/* JADX INFO: loaded from: classes8.dex */
public interface c {
    AlgorithmParameters a(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    CertificateFactory b(String str) throws CertificateException, NoSuchProviderException;

    Signature c(String str) throws NoSuchAlgorithmException, NoSuchProviderException;

    KeyFactory d(String str) throws NoSuchAlgorithmException, NoSuchProviderException;
}
