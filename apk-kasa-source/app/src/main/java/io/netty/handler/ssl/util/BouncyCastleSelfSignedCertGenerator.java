package io.netty.handler.ssl.util;

import gi0.c;
import java.math.BigInteger;
import java.security.KeyPair;
import java.security.PrivateKey;
import java.security.Provider;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import java.util.Date;
import org.bouncycastle.cert.jcajce.JcaX509CertificateConverter;
import org.bouncycastle.jce.provider.BouncyCastleProvider;
import sj0.a;

/* JADX INFO: loaded from: classes7.dex */
final class BouncyCastleSelfSignedCertGenerator {
    private static final Provider PROVIDER = new BouncyCastleProvider();

    private BouncyCastleSelfSignedCertGenerator() {
    }

    static String[] generate(String str, KeyPair keyPair, SecureRandom secureRandom, Date date, Date date2, String str2) throws Exception {
        PrivateKey privateKey = keyPair.getPrivate();
        c cVar = new c("CN=" + str);
        X509Certificate x509CertificateA = new JcaX509CertificateConverter().b(PROVIDER).a(new org.bouncycastle.cert.jcajce.c(cVar, new BigInteger(64, secureRandom), date, date2, cVar, keyPair.getPublic()).a(new a(str2.equalsIgnoreCase("EC") ? "SHA256withECDSA" : "SHA256WithRSAEncryption").b(privateKey)));
        x509CertificateA.verify(keyPair.getPublic());
        return SelfSignedCertificate.newSelfSignedCertificate(str, privateKey, x509CertificateA);
    }
}
