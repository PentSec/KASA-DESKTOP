package bx;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import df0.l;
import java.security.SecureRandom;
import java.security.cert.CertificateException;
import java.security.cert.X509Certificate;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.X509TrustManager;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.ResponseBody;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import ze0.q;
import ze0.t;

/* JADX INFO: compiled from: ImgDownloaderUtil.java */
/* JADX INFO: loaded from: classes5.dex */
public class b {

    /* JADX INFO: compiled from: ImgDownloaderUtil.java */
    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: renamed from: bx.b$b, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ImgDownloaderUtil.java */
    private static class C0037b implements X509TrustManager {
        private C0037b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        /* synthetic */ C0037b(a aVar) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }
    }

    private static SSLSocketFactory b() {
        a aVar = null;
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            sSLContext.init(null, new TrustManager[]{new C0037b(aVar)}, new SecureRandom());
            return sSLContext.getSocketFactory();
        } catch (Exception unused) {
            return null;
        }
    }

    public static q<Bitmap> c(final String str) {
        return q.h0(1).P(new l() { // from class: bx.a
            @Override // df0.l
            public final Object apply(Object obj) {
                return b.e(str, (Integer) obj);
            }
        }).R0(jf0.a.c());
    }

    private static OkHttpClient d() {
        return new OkHttpClient.Builder().hostnameVerifier(new a()).sslSocketFactory(b()).build();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ t e(String str, Integer num) throws Exception {
        try {
            ResponseBody responseBodyBody = d().newCall(new Request.Builder().url(str).build()).execute().body();
            return responseBodyBody == null ? q.L(new Exception("get img body is empty")) : q.h0(BitmapFactory.decodeStream(responseBodyBody.byteStream()));
        } catch (Exception e11) {
            e11.printStackTrace();
            return q.L(e11);
        }
    }
}
