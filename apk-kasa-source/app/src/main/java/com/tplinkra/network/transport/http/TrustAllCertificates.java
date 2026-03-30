package com.tplinkra.network.transport.http;

import com.tplinkra.common.utils.Utils;
import java.security.KeyManagementException;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;

/* JADX INFO: loaded from: classes7.dex */
public final class TrustAllCertificates implements X509TrustManager, HostnameVerifier {
    public static void a() {
        try {
            TrustAllCertificates trustAllCertificates = new TrustAllCertificates();
            SSLContext sSLContext = SSLContext.getInstance("SSL");
            sSLContext.init(null, new TrustManager[]{trustAllCertificates}, new SecureRandom());
            HttpsURLConnection.setDefaultSSLSocketFactory(sSLContext.getSocketFactory());
        } catch (KeyManagementException e11) {
            throw new RuntimeException("Failed setting up all thrusting certificate manager.", e11);
        } catch (NoSuchAlgorithmException e12) {
            throw new RuntimeException("Failed setting up all thrusting certificate manager.", e12);
        }
    }

    public static void b() {
        HttpsURLConnection.setDefaultHostnameVerifier(new TrustAllCertificates());
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        return null;
    }

    @Override // javax.net.ssl.HostnameVerifier
    public boolean verify(String str, SSLSession sSLSession) {
        return !Utils.h0(str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) {
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) {
    }
}
