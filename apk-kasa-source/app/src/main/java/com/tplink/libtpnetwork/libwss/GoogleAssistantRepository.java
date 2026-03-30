package com.tplink.libtpnetwork.libwss;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import com.tplink.libtpnetwork.libwss.bean.result.GoogleAssistantLinkInfoResult;
import com.tplink.libtpnetwork.libwss.enumerate.WssAccountBindState;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSession;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlin.text.t;
import o10.m;
import o10.r;
import o7.c;
import okhttp3.CertificatePinner;
import okhttp3.HttpUrl;
import okhttp3.Interceptor;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.internal.tls.OkHostnameVerifier;
import retrofit2.w;
import yf0.l;
import ze0.q;

/* JADX INFO: compiled from: GoogleAssistantRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 (2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0011B\u000f\u0012\u0006\u0010\u0018\u001a\u00020\u0015¢\u0006\u0004\b&\u0010'J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\t2\b\u0010\b\u001a\u0004\u0018\u00010\u0004J\u0014\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\u0006\u0010\b\u001a\u00020\u0004J \u0010\u0011\u001a\u001a\u0012\u0004\u0012\u00020\u0004\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00100\u000f0\u000eH\u0016J\u0018\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u000b2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0004H\u0016R\u0014\u0010\u0018\u001a\u00020\u00158\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017R\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0017\u0010%\u001a\b\u0012\u0004\u0012\u00020\u001e0\"8F¢\u0006\u0006\u001a\u0004\b#\u0010$¨\u0006)"}, d2 = {"Lcom/tplink/libtpnetwork/libwss/GoogleAssistantRepository;", "Ls7/a;", "Lo7/c$a;", "Lo10/b;", "", "l", "Lretrofit2/w;", "create", "skillCode", "Lze0/a;", "o", "Lze0/q;", "Lcom/tplink/libtpnetwork/libwss/bean/result/GoogleAssistantLinkInfoResult;", "m", "", "Landroid/util/Pair;", "", "a", "serviceUrl", "", "b", "Ln7/b;", "e", "Ln7/b;", "mTcAccountContext", "Lv80/a;", "f", "Lv80/a;", "mGoogleSmartHomeApi", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/libwss/enumerate/WssAccountBindState;", "g", "Landroidx/lifecycle/MutableLiveData;", "mAccountBindStateLiveData", "Landroidx/lifecycle/LiveData;", "k", "()Landroidx/lifecycle/LiveData;", "accountBindStateLiveData", "<init>", "(Ln7/b;)V", "h", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class GoogleAssistantRepository extends s7.a implements c.a, o10.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final Gson f70724i = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n7.b mTcAccountContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final v80.a mGoogleSmartHomeApi;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<WssAccountBindState> mAccountBindStateLiveData;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GoogleAssistantRepository(n7.b mTcAccountContext) {
        super(mTcAccountContext);
        j.h(mTcAccountContext, "mTcAccountContext");
        this.mTcAccountContext = mTcAccountContext;
        Object objB = o7.d.b(this).a("https://api-aog-smart-home.tplinknbu.com").b(v80.a.class);
        j.g(objB, "RetrofitProviders.of(thi…SmartHomeApi::class.java)");
        this.mGoogleSmartHomeApi = (v80.a) objB;
        MutableLiveData<WssAccountBindState> mutableLiveData = new MutableLiveData<>();
        this.mAccountBindStateLiveData = mutableLiveData;
        mutableLiveData.postValue(WssAccountBindState.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean i(String hostname, SSLSession sSLSession) {
        if (j.c(hostname, sSLSession.getPeerHost())) {
            j.g(hostname, "hostname");
            if (t.q(hostname, "tplinknbu.com", false, 2, null)) {
                return true;
            }
        }
        if (HttpsURLConnection.getDefaultHostnameVerifier().verify(hostname, sSLSession)) {
            return true;
        }
        return OkHostnameVerifier.INSTANCE.verify(hostname, sSLSession);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Response j(GoogleAssistantRepository this$0, Interceptor.Chain chain) {
        j.h(this$0, "this$0");
        j.h(chain, "chain");
        Request request = chain.request();
        Request request2 = chain.request();
        Request.Builder builderNewBuilder = request2.newBuilder();
        if (this$0.mTcAccountContext.e() != null && this$0.mTcAccountContext.e().getToken() != null && request.header("Authorization") == null) {
            builderNewBuilder.addHeader("Authorization", this$0.mTcAccountContext.e().getToken());
        }
        if (request2.header("Content-Type") == null) {
            builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        } else {
            builderNewBuilder.removeHeader("Content-Type");
            builderNewBuilder.addHeader("Content-Type", "application/json;charset=UTF-8");
        }
        builderNewBuilder.addHeader("Locale", g80.t.e(Locale.getDefault()));
        builderNewBuilder.addHeader("X-App-Type", AppPlatform.ANDROID);
        builderNewBuilder.addHeader("x-strict", "0");
        String strHost = request2.url().host();
        Map<String, Pair<String, Long>> mapA = this$0.a();
        if (mapA.containsKey(strHost)) {
            Pair<String, Long> pair = mapA.get(strHost);
            if (pair == null) {
                return o10.a.a(request2, strHost);
            }
            String str = (String) pair.first;
            Long l11 = (Long) pair.second;
            long jLongValue = l11 == null ? 0L : l11.longValue();
            if (str != null) {
                if (!(str.length() == 0) && (jLongValue <= 0 || System.currentTimeMillis() < jLongValue)) {
                    builderNewBuilder.url(request2.url().newBuilder().host(HttpUrl.get(str).host()).build());
                }
            }
            return o10.a.a(request2, strHost);
        }
        return chain.proceed(builderNewBuilder.build());
    }

    private final String l() {
        String strJ = q10.a.j();
        j.g(strJ, "getIoTGoogleAppServerUrl()");
        return strJ;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void n(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    @Override // o10.b
    public Map<String, Pair<String, Long>> a() {
        Map<String, Pair<String, Long>> mapF = this.mTcAccountContext.f();
        j.g(mapF, "mTcAccountContext.accountServerMap");
        return mapF;
    }

    @Override // o10.b
    public q<Boolean> b(String serviceUrl) {
        q<Boolean> qVarB = ((PartitionIsolationGetManager) s7.b.a(this.f88749b, PartitionIsolationGetManager.class)).b(serviceUrl);
        j.g(qVarB, "create(\n            mAcc…tionDomainUrl(serviceUrl)");
        return qVarB;
    }

    @Override // o7.c.a
    public w create() {
        OkHttpClient.Builder builder = new OkHttpClient.Builder();
        TimeUnit timeUnit = TimeUnit.SECONDS;
        OkHttpClient.Builder builderWriteTimeout = builder.connectTimeout(30L, timeUnit).readTimeout(30L, timeUnit).writeTimeout(30L, timeUnit);
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: com.tplink.libtpnetwork.libwss.a
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return GoogleAssistantRepository.i(str, sSLSession);
            }
        });
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.tplinknbu.com", "sha256/1aRdjLcdKmZ5w7j8FqmNMee/emL17odWBLKhAnOEbmg=", "sha256/4H6OXny7MqJPbCOTpHyS0fSSUeHk/I5nKbIyuQwnfsA=", "sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=");
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.addInterceptor(new Interceptor() { // from class: com.tplink.libtpnetwork.libwss.b
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return GoogleAssistantRepository.j(this.f70734a, chain);
            }
        });
        builderWriteTimeout.addInterceptor(new r(this));
        w wVarE = new w.b().c("https://api-aog-smart-home.tplinknbu.com").g(builderWriteTimeout.build()).b(al0.a.f()).a(new m(this, zk0.g.d())).e();
        j.g(wVarE, "Builder().baseUrl(BuildC…()))\n            .build()");
        return wVarE;
    }

    public final LiveData<WssAccountBindState> k() {
        return this.mAccountBindStateLiveData;
    }

    public final q<GoogleAssistantLinkInfoResult> m(String skillCode) {
        j.h(skillCode, "skillCode");
        q<GoogleAssistantLinkInfoResult> qVarA = this.mGoogleSmartHomeApi.a(l(), skillCode);
        final l<GoogleAssistantLinkInfoResult, pf0.j> lVar = new l<GoogleAssistantLinkInfoResult, pf0.j>() { // from class: com.tplink.libtpnetwork.libwss.GoogleAssistantRepository$isGoogleAssistantLinked$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(GoogleAssistantLinkInfoResult googleAssistantLinkInfoResult) {
                invoke2(googleAssistantLinkInfoResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(GoogleAssistantLinkInfoResult googleAssistantLinkInfoResult) {
                this.this$0.mAccountBindStateLiveData.postValue(org.apache.commons.lang.b.d(googleAssistantLinkInfoResult.getLinked()) ? WssAccountBindState.BIND : WssAccountBindState.UNBIND);
            }
        };
        q<GoogleAssistantLinkInfoResult> qVarR0 = qVarA.G(new df0.g() { // from class: com.tplink.libtpnetwork.libwss.c
            @Override // df0.g
            public final void accept(Object obj) {
                GoogleAssistantRepository.n(lVar, obj);
            }
        }).R0(jf0.a.c());
        j.g(qVarR0, "fun isGoogleAssistantLin…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final ze0.a o(String skillCode) {
        ze0.a aVarG = this.mGoogleSmartHomeApi.b(l(), skillCode).G(jf0.a.c());
        j.g(aVarG, "mGoogleSmartHomeApi.unbi…scribeOn(Schedulers.io())");
        return aVarG;
    }
}
