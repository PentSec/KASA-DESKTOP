package u20;

import android.annotation.SuppressLint;
import android.text.TextUtils;
import com.google.gson.Gson;
import com.tplink.libtapocameranetwork.model.TypeAdapter;
import com.tplink.libtapocameranetwork.model.Wrapper;
import com.tplink.libtapocameranetwork.model.Wrappers;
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
import okhttp3.ConnectionPool;
import okhttp3.Dispatcher;
import okhttp3.OkHttpClient;
import okhttp3.logging.HttpLoggingInterceptor;
import org.eclipse.paho.client.mqttv3.internal.security.SSLSocketFactoryFactory;
import retrofit2.w;

/* JADX INFO: compiled from: LocalRetrofitTransportFactory.java */
/* JADX INFO: loaded from: classes6.dex */
public class d8 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private X509TrustManager f90453a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SSLSocketFactory f90454b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Gson f90455c = new com.google.gson.c().d(Wrapper.class, TypeAdapter.getWrapperSerializer()).d(Wrapper.class, TypeAdapter.getWrapperDeserializer()).d(Wrappers.class, TypeAdapter.getWrapperListSerializer()).d(Wrappers.class, TypeAdapter.getWrapperListDeserializer()).b();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ConnectionPool f90456d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private ConnectionPool f90457e;

    public d8(InputStream inputStream) {
        try {
            SSLContext sSLContext = SSLContext.getInstance(SSLSocketFactoryFactory.DEFAULT_PROTOCOL);
            if (inputStream != null) {
                this.f90453a = h(inputStream);
            } else {
                this.f90453a = new b();
            }
            sSLContext.init(null, new TrustManager[]{this.f90453a}, null);
            this.f90454b = sSLContext.getSocketFactory();
        } catch (GeneralSecurityException e11) {
            throw new RuntimeException(e11);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ void d(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        qb0.a.d("Cam-OkHttp", str);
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

    private retrofit2.w g(String str, w20.b bVar, v20.a aVar, String str2, boolean z11) {
        new aq.o(new HttpLoggingInterceptor.Logger() { // from class: u20.b8
            @Override // okhttp3.logging.HttpLoggingInterceptor.Logger
            public final void log(String str3) {
                d8.d(str3);
            }
        });
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        builder.hostnameVerifier(new HostnameVerifier() { // from class: u20.c8
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str3, SSLSession sSLSession) {
                return d8.e(str3, sSLSession);
            }
        });
        builder.cookieJar(new w20.a(bVar, str2));
        builder.addInterceptor(new v20.b(str, aVar, str2));
        TimeUnit timeUnit = TimeUnit.SECONDS;
        builder.readTimeout(30L, timeUnit);
        builder.writeTimeout(30L, timeUnit);
        builder.connectTimeout(30L, timeUnit);
        builder.sslSocketFactory(this.f90454b, this.f90453a);
        if (z11) {
            ConnectionPool connectionPool = new ConnectionPool(4, 5L, TimeUnit.MINUTES);
            this.f90456d = connectionPool;
            builder.connectionPool(connectionPool);
            Dispatcher dispatcher = new Dispatcher();
            dispatcher.setMaxRequestsPerHost(4);
            builder.dispatcher(dispatcher);
        } else {
            ConnectionPool connectionPool2 = new ConnectionPool(0, 5L, TimeUnit.MINUTES);
            this.f90457e = connectionPool2;
            builder.connectionPool(connectionPool2);
        }
        return new w.b().c(str).b(al0.a.g(this.f90455c)).a(z11 ? zk0.g.e() : zk0.g.d()).g(builder.build()).e();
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

    public y20.y c(String str, w20.b bVar, v20.a aVar, String str2, boolean z11) {
        return new y20.y(str2, (y20.a) g(str, bVar, aVar, str2, z11).b(y20.a.class));
    }

    /* JADX INFO: compiled from: LocalRetrofitTransportFactory.java */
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
