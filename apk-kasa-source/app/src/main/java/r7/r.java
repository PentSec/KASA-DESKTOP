package r7;

import android.net.Uri;
import android.util.Pair;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import o7.a;
import o7.c;
import okhttp3.CertificatePinner;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.internal.tls.OkHostnameVerifier;
import okhttp3.logging.HttpLoggingInterceptor;
import r7.h;
import retrofit2.w;

/* JADX INFO: compiled from: SimpleInstanceFactory.java */
/* JADX INFO: loaded from: classes3.dex */
public class r implements c.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final a f87760a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private h.b f87761b;

    /* JADX INFO: compiled from: SimpleInstanceFactory.java */
    public interface a {
        String a();

        String b();

        String c();

        String d();

        String e();

        String f();

        k g();

        String getAccessKey();

        String getLocale();

        String getModel();

        String getSecret();

        String getToken();

        HttpLoggingInterceptor.Logger h();

        Map<String, List<Pair<String, String>>> i();

        String j();

        List<String> k();

        String l();
    }

    public r(a aVar) {
        this.f87760a = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean c(String str, SSLSession sSLSession) {
        String host = Uri.parse(this.f87760a.j()).getHost();
        if (host != null) {
            int iLastIndexOf = host.lastIndexOf(".");
            int iLastIndexOf2 = iLastIndexOf > 0 ? host.substring(0, iLastIndexOf).lastIndexOf(".") : -1;
            if (str.equals(sSLSession.getPeerHost()) && str.endsWith(host.substring(iLastIndexOf2 + 1))) {
                return true;
            }
        }
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return true;
        }
        return OkHostnameVerifier.INSTANCE.verify(str, sSLSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List d(String str) throws UnknownHostException {
        this.f87760a.g();
        return Dns.SYSTEM.lookup(str);
    }

    @Override // o7.c.a
    public w create() {
        HttpLoggingInterceptor httpLoggingInterceptorL;
        List<Pair<String, String>> list;
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        a.b bVarE = this.f87760a.k() != null ? o7.a.e(this.f87760a.k()) : o7.a.e(Collections.singletonList("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----"));
        builderWriteTimeout.sslSocketFactory(bVarE.c(), bVarE.d());
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: r7.p
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return this.f87758a.c(str, sSLSession);
            }
        });
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.tplinkcloud.com", "sha256/hAHh3ODubSpeYae2zl9Pr1Q7dfzqgrk9H++q9r3Qg20=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        Map<String, List<Pair<String, String>>> mapI = this.f87760a.i();
        if (mapI != null && mapI.size() > 0 && (list = mapI.get("base_cloud_pin_type")) != null && list.size() > 0) {
            for (Pair<String, String> pair : list) {
                builder2.add((String) pair.first, (String) pair.second);
            }
        }
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.dns(new Dns() { // from class: r7.q
            @Override // okhttp3.Dns
            public final List lookup(String str) {
                return this.f87759a.d(str);
            }
        });
        builderWriteTimeout.addInterceptor(new n(this.f87760a));
        if (this.f87760a.getAccessKey() != null && this.f87760a.getSecret() != null) {
            builderWriteTimeout.addInterceptor(new o(this.f87760a.getAccessKey(), this.f87760a.getSecret()));
        }
        builderWriteTimeout.addInterceptor(new l());
        if (this.f87760a.h() != null) {
            httpLoggingInterceptorL = new HttpLoggingInterceptor(this.f87760a.h());
            httpLoggingInterceptorL.setLevel(HttpLoggingInterceptor.Level.BODY);
        } else {
            httpLoggingInterceptorL = n7.a.l();
        }
        if (httpLoggingInterceptorL != null) {
            builderWriteTimeout.addNetworkInterceptor(httpLoggingInterceptorL);
        }
        if (n7.a.r() != null) {
            builderWriteTimeout.addNetworkInterceptor(n7.a.r());
        }
        return new w.b().c(this.f87760a.j()).g(builderWriteTimeout.build()).b(al0.a.f()).a(new h(this.f87761b, null)).e();
    }

    public void e(h.b bVar) {
        this.f87761b = bVar;
    }
}
