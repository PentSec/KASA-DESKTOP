package com.tplinkra.network.protocol;

import ch0.c;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.config.SSLCertificateConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Collection;

/* JADX INFO: loaded from: classes7.dex */
public class SSLUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKTrustManager f73363a = new SDKTrustManager(true);

    public static void a(SSLCertificateConfig sSLCertificateConfig) {
        Certificate certificateC;
        try {
            String resourcePath = sSLCertificateConfig.getResourcePath();
            if (!Utils.h0(sSLCertificateConfig.getResourcePath())) {
                certificateC = c(resourcePath);
            } else if (Utils.h0(sSLCertificateConfig.getUrl())) {
                certificateC = null;
            } else {
                FileInputStream fileInputStreamP = c.p(new File(sSLCertificateConfig.getUrl()));
                Certificate certificateGenerateCertificate = CertificateFactory.getInstance("X.509").generateCertificate(fileInputStreamP);
                fileInputStreamP.close();
                certificateC = certificateGenerateCertificate;
            }
            if (certificateC == null) {
                return;
            }
            f73363a.c(sSLCertificateConfig.getKey(), certificateC);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    public static void b(String str) {
        f73363a.d(str);
    }

    public static Certificate c(String str) {
        try {
            CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
            InputStream resourceAsStream = SSLUtils.class.getClassLoader().getResourceAsStream(str);
            Certificate certificateGenerateCertificate = certificateFactory.generateCertificate(resourceAsStream);
            resourceAsStream.close();
            return certificateGenerateCertificate;
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    public static X509Certificate[] d(String str) throws Exception {
        CertificateFactory certificateFactory = CertificateFactory.getInstance("X.509");
        InputStream resourceAsStream = SSLUtils.class.getClassLoader().getResourceAsStream(str);
        if (resourceAsStream != null) {
            Collection<? extends Certificate> collectionGenerateCertificates = certificateFactory.generateCertificates(resourceAsStream);
            resourceAsStream.close();
            return (X509Certificate[]) collectionGenerateCertificates.toArray(new X509Certificate[collectionGenerateCertificates.size()]);
        }
        throw new CertificateException("Certificate file does not exist: " + str);
    }

    public static SDKTrustManager getTrustManager() {
        return f73363a;
    }
}
