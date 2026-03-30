package j30;

import android.annotation.SuppressLint;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.KeyManagerFactory;
import javax.net.ssl.SSLContext;
import javax.net.ssl.SSLSession;
import javax.net.ssl.SSLSocketFactory;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import javax.net.ssl.X509TrustManager;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import retrofit2.w;
import zk0.g;

/* JADX INFO: compiled from: RetrofitFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    protected X509TrustManager f79840a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SSLSocketFactory f79841b;

    /* JADX INFO: compiled from: RetrofitFactory.java */
    class a implements HostnameVerifier {
        a() {
        }

        @Override // javax.net.ssl.HostnameVerifier
        public boolean verify(String str, SSLSession sSLSession) {
            return true;
        }
    }

    /* JADX INFO: compiled from: RetrofitFactory.java */
    private static class b implements X509TrustManager {
        private b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
        }

        /* synthetic */ b(a aVar) {
            this();
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkClientTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }

        @Override // javax.net.ssl.X509TrustManager
        @SuppressLint({"TrustAllX509TrustManager"})
        public void checkServerTrusted(X509Certificate[] x509CertificateArr, String str) throws CertificateException {
        }
    }

    public d(InputStream inputStream) {
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            a aVar = null;
            if (inputStream != null) {
                this.f79840a = d(inputStream);
            } else {
                this.f79840a = new b(aVar);
            }
            sSLContext.init(null, new TrustManager[]{this.f79840a}, null);
            this.f79841b = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw new RuntimeException(e11);
        }
    }

    private KeyStore c(char[] cArr) throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, cArr);
            return keyStore;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    private X509TrustManager d(InputStream inputStream) throws GeneralSecurityException {
        Collection<? extends Certificate> collectionGenerateCertificates = CertificateFactory.getInstance("X.509").generateCertificates(inputStream);
        if (collectionGenerateCertificates.isEmpty()) {
            throw new IllegalArgumentException("expected non-empty set of trusted certificates");
        }
        char[] charArray = "password".toCharArray();
        KeyStore keyStoreC = c(charArray);
        Iterator<? extends Certificate> it = collectionGenerateCertificates.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            keyStoreC.setCertificateEntry(Integer.toString(i11), it.next());
            i11++;
        }
        KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).init(keyStoreC, charArray);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStoreC);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
    }

    public <T> T a(String str, Class<T> cls, l30.c cVar, boolean z11) {
        return (T) b(str, cVar, z11).b(cls);
    }

    public w b(String str, l30.c cVar, boolean z11) {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.hostnameVerifier(new a());
        builder.cookieJar(new l30.a(cVar));
        builder.addInterceptor(new m30.a(str));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        builder.connectTimeout(30L, timeUnit);
        builder.sslSocketFactory(this.f79841b, this.f79840a);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequestsPerHost(4);
        builder.dispatcher(dispatcher);
        return new w.b().c(str).g(builder.build()).b(al0.a.g(new com.google.gson.c().c().b())).a(z11 ? g.e() : g.d()).e();
    }
}
