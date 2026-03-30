package com.tplink.libtpgoogleassistant.repository;

import android.util.Pair;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import com.tplink.libtpgoogleassistant.bean.params.AuthCodeParams;
import com.tplink.libtpgoogleassistant.bean.result.AuthCodeResult;
import com.tplink.libtpgoogleassistant.bean.result.AuthResult;
import com.tplink.libtpgoogleassistant.repository.OAuthCloudRepository;
import java.io.IOException;
import java.util.Collections;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;
import o10.b;
import o10.m;
import o10.r;
import o7.a;
import o7.c;
import o7.d;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import retrofit2.w;
import s7.a;
import ze0.q;
import zk0.g;

/* JADX INFO: loaded from: classes6.dex */
public class OAuthCloudRepository extends a implements c.a, b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private p60.a f69638e;

    public OAuthCloudRepository(n7.b bVar) {
        super(bVar);
        this.f69638e = (p60.a) d.b(this).a("https://n-oauth.tplinkcloud.com").b(p60.a.class);
    }

    private static String h() {
        return q10.a.n();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ boolean i(String str, SSLSession sSLSession) {
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ Response j(OkHttpClient.Builder builder, Interceptor.Chain chain) throws IOException {
        Request request = chain.request();
        Request.Builder builderNewBuilder = request.newBuilder();
        if (request.header("Content-Type") != null) {
            builderNewBuilder.removeHeader("Content-Type");
        }
        builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        if (a() != null) {
            String strHost = request.url().host();
            Map<String, Pair<String, Long>> mapA = a();
            if (mapA.containsKey(strHost)) {
                Pair<String, Long> pair = mapA.get(strHost);
                if (pair == null) {
                    return o10.a.a(request, strHost);
                }
                String str = (String) pair.first;
                Object obj = pair.second;
                long jLongValue = obj == null ? 0L : ((Long) obj).longValue();
                if (str == null || str.isEmpty() || (jLongValue > 0 && System.currentTimeMillis() >= jLongValue)) {
                    return o10.a.a(request, strHost);
                }
                builderNewBuilder.url(request.url().newBuilder().host(HttpUrl.get(str).host()).build());
            }
        }
        builder.addInterceptor(new r(this));
        return chain.proceed(builderNewBuilder.build());
    }

    @Override // o10.b
    public Map<String, Pair<String, Long>> a() {
        return this.f88749b.f();
    }

    @Override // o10.b
    public q<Boolean> b(String str) {
        return ((PartitionIsolationGetManager) s7.b.a(this.f88749b, PartitionIsolationGetManager.class)).b(str);
    }

    @Override // o7.c.a
    public w create() throws Throwable {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        final OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        a.b bVarE = o7.a.e(Collections.singletonList("-----BEGIN CERTIFICATE-----\nMIIDBzCCAe+gAwIBAgIQT5x0ma7QnINHCQvhnmzR9zANBgkqhkiG9w0BAQsFADAV\nMRMwEQYDVQQDEwp0cC1saW5rLUNBMCAXDTE4MDExOTA4Mjc1MloYDzIwNjgwMTE5\nMDgzNzUyWjAVMRMwEQYDVQQDEwp0cC1saW5rLUNBMIIBIjANBgkqhkiG9w0BAQEF\nAAOCAQ8AMIIBCgKCAQEAuGG8n5zEUN1j5wuvUz4pAIMurhKHbpfUUu+b2acFHKS6\niU9hNJWvDyhXcihY5Wz6aq9m4D5SZcgW3k31YoNNtrztDjdg2qw7AaX85S99/G0B\nVbIXktrhs34OW19WA/haDwut3dFhLem+gCRRKUXcmuqchZc84dY7JFVfhPcJci4m\nsRjLCFNO0ho9OX+MZwfO4BLaeAqKVoAor6rf4BXVtO0xjYHDKO0fb3AWLLJ4EjGe\nq6YieqPiYlPFEqRm5PrvBXTm0IuQogygyVpK4LHr/K207ZLyV33DxLLbsUgSEJVn\npZUv/WUujXjlIDgxIvyZZCYiXO3dle2/MEvpmZk6JQIDAQABo1EwTzALBgNVHQ8E\nBAMCAYYwDwYDVR0TAQH/BAUwAwEB/zAdBgNVHQ4EFgQUxu2iBRTsef5iNnsADVhM\nJDQWi6kwEAYJKwYBBAGCNxUBBAMCAQAwDQYJKoZIhvcNAQELBQADggEBAB52Majd\n+wo3cb5BsTo63z2Psbbyl4ACMUaw68NxUMy61Oihx3mcLzLJqiIZcKePiHskLqLJ\nF7QfT9TqjvizMjFJVgsLuVubUBXKBzqyN+3KKlQci0PO3mH+ObhyaE7BzV+qrS3P\ndVTgsCWFv8DkgLTRudSWxL7VwVoedc7lRz5EroGgJ33nRGCR0ngcW919tLTARDQO\npULmzulcdWeZgG+0PLX0xjJQIjFEvbOxR1Z+gxMupBz0rWFokmWYrcga8eWiWzjQ\nIa3/ASBVJ69srV77trWlfLumkChbXk9i64NXBKnce0Jmll0Y9OC1nMPqrbQKnzcn\ndSAA4fejD/qMQn0=\n-----END CERTIFICATE-----"));
        builderWriteTimeout.sslSocketFactory(bVarE.c(), bVarE.d());
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: s60.a
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return OAuthCloudRepository.i(str, sSLSession);
            }
        });
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.tplinkcloud.com", "sha256/hAHh3ODubSpeYae2zl9Pr1Q7dfzqgrk9H++q9r3Qg20=", "sha256/FWN0bUK+G5UtW1TnZEs2o7RvMbuwcVO5Dv69SGU/xwQ=", "sha256/esp3Rf3jZTN/NshwLAi/Yv76ZLtGJYHByPCPpCDc2Kg=");
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.addInterceptor(new Interceptor() { // from class: s60.b
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return this.f88745a.j(builderWriteTimeout, chain);
            }
        });
        return new w.b().c("https://n-oauth.tplinkcloud.com").g(builderWriteTimeout.build()).b(al0.a.f()).a(new m(this, g.d())).e();
    }

    public q<AuthResult<AuthCodeResult>> g(AuthCodeParams authCodeParams) {
        return this.f69638e.a(h(), authCodeParams).R0(jf0.a.c());
    }
}
