package com.tplinkra.network.protocol;

import android.util.Log;
import ch0.d;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.io.InputStream;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.SecureRandom;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;

/* JADX INFO: loaded from: classes7.dex */
public class SDKTrustManager implements X509TrustManager {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final SDKLogger f73355f = SDKLogger.w(SDKTrustManager.class.getName());

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static X509Certificate[] f73356g;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KeyStore f73357a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private X509TrustManager f73358b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private List<String> f73359c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HostnameVerifier f73360d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private boolean f73361e;

    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            if (Utils.h0(str)) {
                return false;
            }
            if (str.endsWith(".tplinkra.com") || str.endsWith(".tplinkcloud.com")) {
                try {
                    javax.security.cert.X509Certificate[] peerCertificateChain = sSLSession.getPeerCertificateChain();
                    if (peerCertificateChain != null && peerCertificateChain.length > 0) {
                        for (javax.security.cert.X509Certificate x509Certificate : peerCertificateChain) {
                            if (SDKTrustManager.this.h(x509Certificate)) {
                                return true;
                            }
                        }
                    }
                } catch (Exception e11) {
                    qb0.a.f("0000000TLS_TAG_hostnameVerifier", Log.getStackTraceString(e11));
                    return false;
                }
            } else {
                Iterator it = SDKTrustManager.this.f73359c.iterator();
                while (it.hasNext()) {
                    if (str.endsWith((String) it.next())) {
                        return true;
                    }
                }
            }
            return false;
        }
    }

    public SDKTrustManager(boolean z11) {
        f();
        this.f73359c = new ArrayList();
        this.f73360d = new a();
        this.f73361e = z11;
    }

    private X509Certificate[] e() throws Exception {
        if (f73356g == null) {
            if (!i()) {
                throw new CertificateException("checksum failed for certificate file: mergedCA.pem");
            }
            f73356g = SSLUtils.d("mergedCA.pem");
        }
        return f73356g;
    }

    private void f() {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            this.f73357a = keyStore;
            keyStore.load(null, null);
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }

    private boolean g(X509Certificate x509Certificate) throws Exception {
        if (x509Certificate == null) {
            return false;
        }
        for (X509Certificate x509Certificate2 : e()) {
            if (x509Certificate2.getPublicKey().equals(x509Certificate.getPublicKey())) {
                return true;
            }
            x509Certificate.checkValidity();
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean h(javax.security.cert.X509Certificate x509Certificate) throws Exception {
        if (x509Certificate == null) {
            return false;
        }
        for (X509Certificate x509Certificate2 : e()) {
            if (x509Certificate2.getPublicKey().equals(x509Certificate.getPublicKey())) {
                return true;
            }
            x509Certificate.checkValidity();
        }
        return false;
    }

    private boolean i() throws Exception {
        InputStream resourceAsStream = SDKTrustManager.class.getClassLoader().getResourceAsStream("mergedCA.pem");
        if (resourceAsStream == null) {
            throw new CertificateException("Certificate file does not exist: mergedCA.pem");
        }
        String strD0 = Utils.d0(d.j(resourceAsStream));
        resourceAsStream.close();
        return "a695d6fa89e2f75818144973bd33e12a9beaf769bd42ddbb9c326f191b69b919491609a3f417d356a667e249902e9c88a58ae1c8166efde5a99ee943e5f702d2".equalsIgnoreCase(strD0) || "03f77f179a2fe6dfca08e25ce1ce91052107f80c68f6ae3b8d0d5f4e5da0690f40c208c2bda67495599dbc6e720998d819512c0d5f51674d96edcabe2b171ad3".equalsIgnoreCase(strD0);
    }

    private void j() {
        if (this.f73361e) {
            try {
                HttpsURLConnection.setDefaultHostnameVerifier(this.f73360d);
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    private void k() {
        if (this.f73361e) {
            try {
                HttpsURLConnection.setDefaultSSLSocketFactory(getSSLContext().getSocketFactory());
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
    }

    public void c(String str, Certificate certificate) {
        try {
            this.f73357a.setCertificateEntry(str, certificate);
            k();
        } catch (KeyStoreException e11) {
            throw new RuntimeException(e11);
        }
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        this.f73358b.checkClientTrusted(x509CertificateArr, str);
    }

    @Override // javax.net.ssl.X509TrustManager
    public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        if (x509CertificateArr == null || x509CertificateArr.length <= 0) {
            throw new IllegalArgumentException();
        }
        try {
            for (X509Certificate x509Certificate : x509CertificateArr) {
                if (g(x509Certificate)) {
                    return;
                }
            }
            throw new CertificateException("Cloud server validation failed");
        } catch (CertificateException e11) {
            throw new CertificateException("Cloud server validation failed", e11);
        } catch (Exception e12) {
            f73355f.n(e12.getMessage(), e12);
        }
    }

    public void d(String str) {
        if (!this.f73359c.contains(str)) {
            this.f73359c.add(str);
        }
        j();
    }

    @Override // javax.net.ssl.X509TrustManager
    public X509Certificate[] getAcceptedIssuers() {
        if (f73356g == null) {
            try {
                if (i()) {
                    f73356g = SSLUtils.d("mergedCA.pem");
                }
            } catch (Exception e11) {
                throw new RuntimeException(e11);
            }
        }
        return f73356g;
    }

    public SSLContext getSSLContext() {
        try {
            TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
            trustManagerFactory.init(this.f73357a);
            this.f73358b = (X509TrustManager) trustManagerFactory.getTrustManagers()[0];
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            sSLContext.init(null, new TrustManager[]{this}, new SecureRandom());
            return sSLContext;
        } catch (Exception e11) {
            throw new RuntimeException(e11);
        }
    }
}
