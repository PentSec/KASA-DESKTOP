package aq;

import java.net.UnknownHostException;
import java.util.Collections;
import java.util.List;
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
import retrofit2.w;

/* JADX INFO: compiled from: IoTRetrofitFactory.java */
/* JADX INFO: loaded from: classes4.dex */
public class r implements c.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static HttpLoggingInterceptor.Logger f843d;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f844a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private a f845b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private o10.b f846c;

    /* JADX INFO: compiled from: IoTRetrofitFactory.java */
    public interface a {
        String a();

        String b();

        String e();

        String f();

        r7.k g();

        String getAppType();

        String getLocale();

        String getUserAgent();

        HttpLoggingInterceptor.Logger h();

        String i();

        String j();

        boolean k();

        String l();
    }

    public r(String str, a aVar, o10.b bVar) {
        this.f844a = str;
        this.f845b = aVar;
        this.f846c = bVar;
    }

    private static o c() {
        return f843d != null ? new o(f843d) : new o();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean d(String str, SSLSession sSLSession) {
        if ((str.equals(sSLSession.getPeerHost()) && str.endsWith("tplinknbu.com")) || HttpsURLConnection.getDefaultHostnameVerifier().verify(str, sSLSession)) {
            return true;
        }
        return OkHostnameVerifier.INSTANCE.verify(str, sSLSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ List e(String str) throws UnknownHostException {
        this.f845b.g();
        return Dns.SYSTEM.lookup(str);
    }

    public static void f(HttpLoggingInterceptor.Logger logger) {
        f843d = logger;
    }

    @Override // o7.c.a
    public w create() throws Throwable {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        a.b bVarE = o7.a.e(Collections.singletonList("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----"));
        builderWriteTimeout.sslSocketFactory(bVarE.c(), bVarE.d());
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: aq.p
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return r.d(str, sSLSession);
            }
        });
        builderWriteTimeout.dns(new Dns() { // from class: aq.q
            @Override // okhttp3.Dns
            public final List lookup(String str) {
                return this.f842a.e(str);
            }
        });
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.iot.i.tplinknbu.com", "sha256/czChulbLa+RN7mJdSNLup0uD+Kjvx5zUk3kqYpJ9AIU=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=").add("*.i.tplinknbu.com", "sha256/czChulbLa+RN7mJdSNLup0uD+Kjvx5zUk3kqYpJ9AIU=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.addInterceptor(new aq.a(this.f845b, this.f846c));
        builderWriteTimeout.addInterceptor(new s(this.f846c));
        builderWriteTimeout.addNetworkInterceptor(this.f845b.h() != null ? new o(this.f845b.h()) : c());
        return new w.b().c(this.f844a).g(builderWriteTimeout.build()).b(al0.a.g(new com.google.gson.c().c().b())).a(new l(this.f846c)).e();
    }
}
