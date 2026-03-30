package com.tplink.hellotp.features.device.camera.network.upnp.provider;

import android.net.Network;
import com.tplinkra.network.transport.URLConnectionProvider;
import com.tplinkra.network.transport.http.TrustAllCertificates;
import java.io.IOException;
import java.net.URL;
import java.net.URLConnection;
import java.security.SecureRandom;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class UpnpURLConnectionProvider implements URLConnectionProvider<URLConnection> {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final String f12669a = UpnpURLConnectionProvider.class.getSimpleName();

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private URL f12670b;

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
    public URLConnection getUrlConnection() {
        URLConnection uRLConnectionOpenConnection;
        Network networkU = l.x().u();
        if (networkU != null) {
            try {
                uRLConnectionOpenConnection = networkU.openConnection(this.f12670b);
            } catch (IOException e11) {
                e11.printStackTrace();
                uRLConnectionOpenConnection = null;
            }
        } else {
            uRLConnectionOpenConnection = null;
        }
        if (uRLConnectionOpenConnection == null) {
            try {
                uRLConnectionOpenConnection = this.f12670b.openConnection();
            } catch (IOException e12) {
                e12.printStackTrace();
            }
        }
        if (uRLConnectionOpenConnection instanceof HttpsURLConnection) {
            try {
                TrustAllCertificates trustAllCertificates = new TrustAllCertificates();
                SSLContext sSLContext = SSLContext.getInstance("SSL");
                sSLContext.init(null, new TrustManager[]{trustAllCertificates}, new SecureRandom());
                ((HttpsURLConnection) uRLConnectionOpenConnection).setSSLSocketFactory(sSLContext.getSocketFactory());
                ((HttpsURLConnection) uRLConnectionOpenConnection).setHostnameVerifier(trustAllCertificates);
            } catch (Exception e13) {
                e13.printStackTrace();
            }
        }
        return uRLConnectionOpenConnection;
    }

    @Override // com.tplinkra.network.transport.URLConnectionProvider
    public void setURL(URL url) {
        this.f12670b = url;
    }
}
