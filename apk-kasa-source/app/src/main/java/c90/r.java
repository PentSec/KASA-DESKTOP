package c90;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.gson.Gson;
import java.io.IOException;
import java.io.InputStream;
import java.security.GeneralSecurityException;
import java.security.KeyStore;
import java.security.cert.Certificate;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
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
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import retrofit2.w;

/* JADX INFO: compiled from: RobotRetrofitFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class r {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X509TrustManager f1859a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocketFactory f1860b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Gson f1861c = new com.google.gson.c().b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final ArrayList<ConnectionPool> f1862d = new ArrayList<>();

    public r(InputStream inputStream) {
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            if (inputStream != null) {
                this.f1859a = h(inputStream);
            } else {
                this.f1859a = new b();
            }
            sSLContext.init(null, new TrustManager[]{this.f1859a}, null);
            this.f1860b = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qb0.a.d("Robot_HTTP:", str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean e(String str, SSLSession sSLSession) {
        return true;
    }

    private KeyStore f(char[] cArr) throws GeneralSecurityException {
        try {
            KeyStore keyStore = KeyStore.getInstance(KeyStore.getDefaultType());
            keyStore.load(null, cArr);
            return keyStore;
        } catch (IOException e11) {
            throw new AssertionError(e11);
        }
    }

    private w g(String str, b90.b bVar, z80.a aVar, String str2, int i11, int i12) {
        new aq.o(new HttpLoggingInterceptor.Logger() { // from class: c90.p
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str3) {
                r.d(str3);
            }
        });
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.hostnameVerifier(new HostnameVerifier() { // from class: c90.q
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str3, SSLSession sSLSession) {
                return r.e(str3, sSLSession);
            }
        });
        builder.cookieJar(new b90.a(bVar, str2));
        builder.addInterceptor(new z80.b(str, aVar, str2));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        builder.connectTimeout(30L, timeUnit);
        builder.retryOnConnectionFailure(true);
        builder.sslSocketFactory(this.f1860b, this.f1859a);
        ConnectionPool connectionPool = new ConnectionPool(i11, i12, timeUnit);
        builder.connectionPool(connectionPool);
        this.f1862d.add(connectionPool);
        Dispatcher dispatcher = new Dispatcher();
        dispatcher.setMaxRequestsPerHost(i11);
        builder.dispatcher(dispatcher);
        return new w.b().c(str).b(al0.a.g(this.f1861c)).a(zk0.g.e()).g(builder.build()).e();
    }

    private X509TrustManager h(InputStream inputStream) throws GeneralSecurityException {
        Collection<? extends Certificate> collectionGenerateCertificates = CertificateFactory.getInstance("X.509").generateCertificates(inputStream);
        if (collectionGenerateCertificates.isEmpty()) {
            throw new IllegalArgumentException("expected non-empty set of trusted certificates");
        }
        char[] charArray = "password".toCharArray();
        KeyStore keyStoreF = f(charArray);
        Iterator<? extends Certificate> it = collectionGenerateCertificates.iterator();
        int i11 = 0;
        while (it.hasNext()) {
            keyStoreF.setCertificateEntry(Integer.toString(i11), it.next());
            i11++;
        }
        KeyManagerFactory.getInstance(KeyManagerFactory.getDefaultAlgorithm()).init(keyStoreF, charArray);
        TrustManagerFactory trustManagerFactory = TrustManagerFactory.getInstance(TrustManagerFactory.getDefaultAlgorithm());
        trustManagerFactory.init(keyStoreF);
        TrustManager[] trustManagers = trustManagerFactory.getTrustManagers();
        if (trustManagers.length == 1) {
            TrustManager trustManager = trustManagers[0];
            if (trustManager instanceof X509TrustManager) {
                return (X509TrustManager) trustManager;
            }
        }
        throw new IllegalStateException("Unexpected default trust managers:" + Arrays.toString(trustManagers));
    }

    public c90.a c(String str, b90.b bVar, z80.a aVar, String str2, int i11, int i12) {
        return (c90.a) g(str, bVar, aVar, str2, i11, i12).b(c90.a.class);
    }

    /* JADX INFO: compiled from: RobotRetrofitFactory.java */
    private static class b implements X509TrustManager {
        private b() {
        }

        @Override // javax.net.ssl.X509TrustManager
        public X509Certificate[] getAcceptedIssuers() {
            return new X509Certificate[0];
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
}
