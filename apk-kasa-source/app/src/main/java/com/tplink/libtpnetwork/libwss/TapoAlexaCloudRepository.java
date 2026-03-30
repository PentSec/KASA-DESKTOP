package com.tplink.libtpnetwork.libwss;

import android.util.Pair;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import com.google.gson.Gson;
import com.tplink.cloud.bean.ota.AppPlatform;
import com.tplink.libcloud.datapartition.PartitionIsolationGetManager;
import com.tplink.libtpnetwork.libwss.bean.LinkingInfoResult;
import com.tplink.libtpnetwork.libwss.bean.params.SkillActiveParams;
import com.tplink.libtpnetwork.libwss.bean.result.AppToAppLinkStatusResult;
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

/* JADX INFO: compiled from: TapoAlexaCloudRepository.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 .2\u00020\u00012\u00020\u00022\u00020\u0003:\u0001\u0013B\u000f\u0012\u0006\u0010\u001a\u001a\u00020\u0017¢\u0006\u0004\b,\u0010-J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\u0016\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bJ\u0014\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0007\u001a\u00020\u0006J\u000e\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0007\u001a\u00020\u0006J \u0010\u0013\u001a\u001a\u0012\u0004\u0012\u00020\u0006\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00120\u00110\u0010H\u0016J\u0018\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0006H\u0016R\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u001c\u0010\u001f\u001a\n \u001c*\u0004\u0018\u00010\u001b0\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u001a\u0010$\u001a\b\u0012\u0004\u0012\u00020!0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010#R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020%0 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010#R\u0017\u0010+\u001a\b\u0012\u0004\u0012\u00020!0(8F¢\u0006\u0006\u001a\u0004\b)\u0010*¨\u0006/"}, d2 = {"Lcom/tplink/libtpnetwork/libwss/TapoAlexaCloudRepository;", "Ls7/a;", "Lo7/c$a;", "Lo10/b;", "Lretrofit2/w;", "create", "", "skillCode", "Lcom/tplink/libtpnetwork/libwss/bean/params/SkillActiveParams;", "skillActiveParams", "Lze0/a;", "n", "Lze0/q;", "Lcom/tplink/libtpnetwork/libwss/bean/result/AppToAppLinkStatusResult;", "p", "t", "", "Landroid/util/Pair;", "", "a", "serviceUrl", "", "b", "Ln7/b;", "e", "Ln7/b;", "mTcAccountContext", "Lv80/b;", "kotlin.jvm.PlatformType", "f", "Lv80/b;", "tapoAlexaApi", "Landroidx/lifecycle/MutableLiveData;", "Lcom/tplink/libtpnetwork/libwss/enumerate/WssAccountBindState;", "g", "Landroidx/lifecycle/MutableLiveData;", "mAccountBindStateLiveData", "Lcom/tplink/libtpnetwork/libwss/bean/LinkingInfoResult;", "h", "alexaA2ALStateLiveData", "Landroidx/lifecycle/LiveData;", "s", "()Landroidx/lifecycle/LiveData;", "accountBindStateLiveData", "<init>", "(Ln7/b;)V", "i", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class TapoAlexaCloudRepository extends s7.a implements c.a, o10.b {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: j, reason: collision with root package name */
    private static final Gson f70729j = new com.google.gson.c().c().b();

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final n7.b mTcAccountContext;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final v80.b tapoAlexaApi;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<WssAccountBindState> mAccountBindStateLiveData;

    /* JADX INFO: renamed from: h, reason: collision with root package name and from kotlin metadata */
    private final MutableLiveData<LinkingInfoResult> alexaA2ALStateLiveData;

    /* JADX INFO: renamed from: com.tplink.libtpnetwork.libwss.TapoAlexaCloudRepository$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: TapoAlexaCloudRepository.kt */
    @Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0012\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b \u0010!J\b\u0010\u0003\u001a\u00020\u0002H\u0002R\u0014\u0010\u0004\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0006\u0010\u0005R\u0014\u0010\u0007\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0007\u0010\u0005R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\t\u0010\nR\u0014\u0010\u000b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000b\u0010\u0005R\u0014\u0010\f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\f\u0010\u0005R\u0014\u0010\r\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\r\u0010\nR\u0014\u0010\u000e\u001a\u00020\b8\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000e\u0010\nR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u000f\u0010\u0005R\u001c\u0010\u0012\u001a\n \u0011*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\u0014\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0014\u0010\u0005R\u0014\u0010\u0015\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0005R\u0014\u0010\u0016\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0016\u0010\u0005R\u0014\u0010\u0017\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0017\u0010\u0005R\u0014\u0010\u0018\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0018\u0010\u0005R\u0014\u0010\u0019\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u0019\u0010\u0005R\u0014\u0010\u001a\u001a\u00020\u00028\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001a\u0010\u0005R\u0014\u0010\u001b\u001a\u00020\u00028\u0002X\u0082T¢\u0006\u0006\n\u0004\b\u001b\u0010\u0005R\u0014\u0010\u001c\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001c\u0010\nR\u0014\u0010\u001d\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001d\u0010\nR\u0014\u0010\u001e\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001e\u0010\nR\u0014\u0010\u001f\u001a\u00020\b8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u001f\u0010\n¨\u0006\""}, d2 = {"Lcom/tplink/libtpnetwork/libwss/TapoAlexaCloudRepository$a;", "", "", "b", "CANCEL_ALEXA_LINKING_BY_USER_ERROR", "Ljava/lang/String;", "DEFAULT_APP_OS", "DEFAULT_APP_TYPE", "", "DEFAULT_CONNECT_TIMEOUT", "I", "DEFAULT_CONTENT_TYPE", "DEFAULT_LOCAL", "DEFAULT_READ_TIMEOUT", "DEFAULT_WRITE_TIMEOUT", "DEFAULT_X_STRICT", "Lcom/google/gson/Gson;", "kotlin.jvm.PlatformType", "GSON", "Lcom/google/gson/Gson;", "HEADER_APP_OS", "HEADER_APP_TYPE", "HEADER_APP_VER", "HEADER_AUTHORIZATION", "HEADER_CONTENT_TYPE", "HEADER_X_STRICT", "RETURN_INTENT_URL_CANCEL_ERROR", "TPLINK_IOT_CLOUD_URL_SUFFIX", "WSS_ERROR_CODE_KASA_NO_PERMISSION_UNBIND", "WSS_ERROR_CODE_TAPO_NO_PERMISSION_UNBIND", "WSS_ERROR_CODE_TOKEN_EXPIRED", "WSS_ERROR_CODE_UNBIND_AMAZON_ACCOUNT", "<init>", "()V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        /* JADX INFO: Access modifiers changed from: private */
        public final String b() {
            String strH = q10.a.h();
            j.g(strH, "getIoTAlexaAppServerUrl()");
            return strH;
        }

        private Companion() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TapoAlexaCloudRepository(n7.b mTcAccountContext) {
        super(mTcAccountContext);
        j.h(mTcAccountContext, "mTcAccountContext");
        this.mTcAccountContext = mTcAccountContext;
        this.tapoAlexaApi = (v80.b) o7.d.b(this).a("https://alexa-ffs.tplinknbu.com/").b(v80.b.class);
        MutableLiveData<WssAccountBindState> mutableLiveData = new MutableLiveData<>();
        this.mAccountBindStateLiveData = mutableLiveData;
        this.alexaA2ALStateLiveData = new MutableLiveData<>();
        mutableLiveData.postValue(WssAccountBindState.UNKNOWN);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean l(String hostname, SSLSession sSLSession) {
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
    public static final Response m(TapoAlexaCloudRepository this$0, Interceptor.Chain chain) {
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
        builderNewBuilder.addHeader("X-App-Type", "Tapo");
        builderNewBuilder.addHeader("X-App-Os", AppPlatform.ANDROID);
        builderNewBuilder.addHeader("X-App-Ver", this$0.mTcAccountContext.j().d());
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

    /* JADX INFO: Access modifiers changed from: private */
    public static final void o(TapoAlexaCloudRepository this$0) {
        j.h(this$0, "this$0");
        this$0.mAccountBindStateLiveData.postValue(WssAccountBindState.BIND);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void q(l tmp0, Object obj) {
        j.h(tmp0, "$tmp0");
        tmp0.invoke(obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void r(l tmp0, Object obj) {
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
        builderWriteTimeout.hostnameVerifier(new HostnameVerifier() { // from class: com.tplink.libtpnetwork.libwss.d
            @Override // javax.net.ssl.HostnameVerifier
            public final boolean verify(String str, SSLSession sSLSession) {
                return TapoAlexaCloudRepository.l(str, sSLSession);
            }
        });
        CertificatePinner.Builder builder2 = new CertificatePinner.Builder();
        builder2.add("*.tplinknbu.com", "sha256/1aRdjLcdKmZ5w7j8FqmNMee/emL17odWBLKhAnOEbmg=", "sha256/4H6OXny7MqJPbCOTpHyS0fSSUeHk/I5nKbIyuQwnfsA=", "sha256/r/mIkG3eEpVdm+u/ko/cwxzOMo1bk4TyHIlByibiA5E=");
        builderWriteTimeout.certificatePinner(builder2.build());
        builderWriteTimeout.addInterceptor(new Interceptor() { // from class: com.tplink.libtpnetwork.libwss.e
            @Override // okhttp3.Interceptor
            public final Response intercept(Interceptor.Chain chain) {
                return TapoAlexaCloudRepository.m(this.f70737a, chain);
            }
        });
        builderWriteTimeout.addInterceptor(new r(this));
        w wVarE = new w.b().c("https://alexa-ffs.tplinknbu.com/").g(builderWriteTimeout.build()).b(al0.a.f()).a(new m(this, zk0.g.d())).e();
        j.g(wVarE, "Builder().baseUrl(BuildC…()))\n            .build()");
        return wVarE;
    }

    public final ze0.a n(String skillCode, SkillActiveParams skillActiveParams) {
        j.h(skillCode, "skillCode");
        j.h(skillActiveParams, "skillActiveParams");
        ze0.a aVarG = this.tapoAlexaApi.a(INSTANCE.b(), skillCode, skillActiveParams).l(new df0.a() { // from class: com.tplink.libtpnetwork.libwss.h
            @Override // df0.a
            public final void run() {
                TapoAlexaCloudRepository.o(this.f70740a);
            }
        }).G(jf0.a.c());
        j.g(aVarG, "tapoAlexaApi.doAccountLi…scribeOn(Schedulers.io())");
        return aVarG;
    }

    public final q<AppToAppLinkStatusResult> p(String skillCode) {
        j.h(skillCode, "skillCode");
        q<AppToAppLinkStatusResult> qVarB = this.tapoAlexaApi.b(INSTANCE.b(), skillCode);
        final l<AppToAppLinkStatusResult, pf0.j> lVar = new l<AppToAppLinkStatusResult, pf0.j>() { // from class: com.tplink.libtpnetwork.libwss.TapoAlexaCloudRepository$getAccountAndSkillStatus$1
            {
                super(1);
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(AppToAppLinkStatusResult appToAppLinkStatusResult) {
                invoke2(appToAppLinkStatusResult);
                return pf0.j.f86523a;
            }

            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(AppToAppLinkStatusResult appToAppLinkStatusResult) {
                AppToAppLinkStatusResult.AppToAppLinking.Platform android2;
                AppToAppLinkStatusResult.AppToAppLinking.Platform ios;
                this.this$0.mAccountBindStateLiveData.postValue(org.apache.commons.lang.b.d(Boolean.valueOf(appToAppLinkStatusResult.getLinkStatus())) ? WssAccountBindState.BIND : WssAccountBindState.UNBIND);
                MutableLiveData mutableLiveData = this.this$0.alexaA2ALStateLiveData;
                boolean linkStatus = appToAppLinkStatusResult.getLinkStatus();
                String authorizationUrl = appToAppLinkStatusResult.getAuthorizationUrl();
                AppToAppLinkStatusResult.AppToAppLinking appToAppLinking = appToAppLinkStatusResult.getAppToAppLinking();
                String appToAppLinkingUrl = null;
                String appToAppLinkingUrl2 = (appToAppLinking == null || (ios = appToAppLinking.getIos()) == null) ? null : ios.getAppToAppLinkingUrl();
                AppToAppLinkStatusResult.AppToAppLinking appToAppLinking2 = appToAppLinkStatusResult.getAppToAppLinking();
                if (appToAppLinking2 != null && (android2 = appToAppLinking2.getAndroid()) != null) {
                    appToAppLinkingUrl = android2.getAppToAppLinkingUrl();
                }
                mutableLiveData.postValue(new LinkingInfoResult(linkStatus, authorizationUrl, appToAppLinkingUrl2, appToAppLinkingUrl));
            }
        };
        q<AppToAppLinkStatusResult> qVarG = qVarB.G(new df0.g() { // from class: com.tplink.libtpnetwork.libwss.f
            @Override // df0.g
            public final void accept(Object obj) {
                TapoAlexaCloudRepository.q(lVar, obj);
            }
        });
        final TapoAlexaCloudRepository$getAccountAndSkillStatus$2 tapoAlexaCloudRepository$getAccountAndSkillStatus$2 = new l<Throwable, pf0.j>() { // from class: com.tplink.libtpnetwork.libwss.TapoAlexaCloudRepository$getAccountAndSkillStatus$2
            /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2(Throwable th2) {
            }

            @Override // yf0.l
            public /* bridge */ /* synthetic */ pf0.j invoke(Throwable th2) {
                invoke2(th2);
                return pf0.j.f86523a;
            }
        };
        q<AppToAppLinkStatusResult> qVarR0 = qVarG.E(new df0.g() { // from class: com.tplink.libtpnetwork.libwss.g
            @Override // df0.g
            public final void accept(Object obj) {
                TapoAlexaCloudRepository.r(tapoAlexaCloudRepository$getAccountAndSkillStatus$2, obj);
            }
        }).R0(jf0.a.c());
        j.g(qVarR0, "fun getAccountAndSkillSt…On(Schedulers.io())\n    }");
        return qVarR0;
    }

    public final LiveData<WssAccountBindState> s() {
        return this.mAccountBindStateLiveData;
    }

    public final ze0.a t(String skillCode) {
        j.h(skillCode, "skillCode");
        ze0.a aVarG = this.tapoAlexaApi.c(INSTANCE.b(), skillCode).G(jf0.a.c());
        j.g(aVarG, "tapoAlexaApi.unbindAlexa…scribeOn(Schedulers.io())");
        return aVarG;
    }
}
