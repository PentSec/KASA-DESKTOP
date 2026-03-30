package pl;

import android.os.Handler;
import android.text.TextUtils;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationRequest;
import com.tplinkra.iot.authentication.impl.CreateAuthorizationResponse;
import com.tplinkra.iot.authentication.impl.IsLinkedRequest;
import com.tplinkra.iot.authentication.impl.IsLinkedResponse;
import com.tplinkra.iot.authentication.model.Authorization;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.OnboardingSource;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iotclient.ClientFactory;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: FFSOnboardingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 02\b\u0012\u0004\u0012\u00020\u00020\u00012\b\u0012\u0004\u0012\u00020\u00020\u00032\u00020\u0004:\u00011B\u0017\u0012\u0006\u0010\u001e\u001a\u00020\u001b\u0012\u0006\u0010\"\u001a\u00020\u001f¢\u0006\u0004\b.\u0010/J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\b\u001a\u00020\u0007H\u0002J\u0010\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J\u0010\u0010\r\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u000e\u001a\u00020\u000bH\u0002J\u0010\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002J \u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\u00102\u0006\u0010\n\u001a\u00020\tH\u0002J\b\u0010\u0014\u001a\u00020\u0005H\u0002J\u001a\u0010\u0016\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0015\u001a\u00020\u000bH\u0002J\b\u0010\u0017\u001a\u00020\u0005H\u0016J\b\u0010\u0018\u001a\u00020\u0005H\u0016J\u0012\u0010\u0019\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0010\u0010\u001a\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\tH\u0016R\u0014\u0010\u001e\u001a\u00020\u001b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u001dR\u0016\u0010\"\u001a\u00020\u001f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010!R\u0014\u0010&\u001a\u00020#8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010%R\u0018\u0010)\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010-\u001a\u00020*8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b+\u0010,¨\u00062"}, d2 = {"Lpl/o;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lpl/i;", "Lpl/h;", "Lcom/tplink/hellotp/discovery/i$a;", "Lpf0/j;", "N8", "Lcom/tplink/hellotp/discovery/i;", "H8", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "L8", "I8", "M8", "K8", "", DefaultStatesBean.KEY_STATE, "authorizationUrl", "G8", "O8", "isSuccessful", "P8", "R5", "R2", "w6", "J8", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "c", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "onboardingDiscoveryTimeoutPersistence", "Landroid/os/Handler;", "d", "Landroid/os/Handler;", "handler", "e", "Lcom/tplink/hellotp/discovery/i;", "onboardingDiscovery", "Ljava/lang/Runnable;", "f", "Ljava/lang/Runnable;", "timeoutRunnable", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class o extends com.tplink.hellotp.ui.mvp.a<i> implements h<i>, i.a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f86714i;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.discovery.i onboardingDiscovery;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final Runnable timeoutRunnable;

    /* JADX INFO: renamed from: pl.o$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FFSOnboardingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\t¨\u0006\f"}, d2 = {"Lpl/o$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "LOCAL_DISCOVERY_INTERVAL", "I", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return o.f86714i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FFSOnboardingPresenter.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f86720a;

        static {
            int[] iArr = new int[OnboardingStatus.values().length];
            try {
                iArr[OnboardingStatus.AUTO_CONFIGURED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[OnboardingStatus.AUTO_ONBOARDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f86720a = iArr;
        }
    }

    /* JADX INFO: compiled from: FFSOnboardingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"pl/o$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o f86721d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f86722e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86723f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, o oVar, String str, DeviceContext deviceContext) {
            super(bVar);
            this.f86721d = oVar;
            this.f86722e = str;
            this.f86723f = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(o.INSTANCE.a(), "createAuthorization: onComplete");
            if (td0.c.c(iotResponse, CreateAuthorizationResponse.class)) {
                i iVarB8 = this.f86721d.B8();
                if (iVarB8 != null) {
                    iVarB8.ed(this.f86722e, this.f86723f);
                    return;
                }
                return;
            }
            i iVarB82 = this.f86721d.B8();
            if (iVarB82 != null) {
                iVarB82.J8("createAuth API: onComplete. Failure response", this.f86723f);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.c(o.INSTANCE.a(), "createAuthorization: onException", iotResponse.getException());
            i iVarB8 = this.f86721d.B8();
            if (iVarB8 != null) {
                iVarB8.J8("createAuth API: onException. " + iotResponse.getException(), this.f86723f);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(o.INSTANCE.a(), "createAuthorization: onFailed" + iotResponse.getMsg());
            i iVarB8 = this.f86721d.B8();
            if (iVarB8 != null) {
                iVarB8.J8("createAuth API: onFailed. " + iotResponse.getMsg(), this.f86723f);
            }
        }
    }

    /* JADX INFO: compiled from: FFSOnboardingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"pl/o$d", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ o f86724d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86725e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        d(com.tplink.hellotp.util.b bVar, o oVar, DeviceContext deviceContext) {
            super(bVar);
            this.f86724d = oVar;
            this.f86725e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.d(iotResponse);
            r.a(o.INSTANCE.a(), "isAccountLinked: onComplete");
            if (td0.c.c(iotResponse, IsLinkedResponse.class)) {
                Object data = iotResponse.getData();
                kotlin.jvm.internal.j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.authentication.impl.IsLinkedResponse");
                IsLinkedResponse isLinkedResponse = (IsLinkedResponse) data;
                Boolean isLinked = isLinkedResponse.getLinked();
                String authorizationUrl = isLinkedResponse.getAuthorizationUrl();
                String integrationState = isLinkedResponse.getIntegrationState();
                kotlin.jvm.internal.j.g(isLinked, "isLinked");
                if (isLinked.booleanValue()) {
                    i iVarB8 = this.f86724d.B8();
                    if (iVarB8 != null) {
                        iVarB8.q5(this.f86725e);
                        return;
                    }
                    return;
                }
                if (!TextUtils.isEmpty(integrationState) && !TextUtils.isEmpty(authorizationUrl)) {
                    o oVar = this.f86724d;
                    kotlin.jvm.internal.j.g(integrationState, "integrationState");
                    kotlin.jvm.internal.j.g(authorizationUrl, "authorizationUrl");
                    oVar.G8(integrationState, authorizationUrl, this.f86725e);
                    return;
                }
            }
            i iVarB82 = this.f86724d.B8();
            if (iVarB82 != null) {
                iVarB82.J8("isLinked API: onComplete. Failure response", this.f86725e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            super.f(iotResponse);
            r.c(o.INSTANCE.a(), "isAccountLinked: onException", iotResponse.getException());
            i iVarB8 = this.f86724d.B8();
            if (iVarB8 != null) {
                iVarB8.J8("isLinked API: onException. " + iotResponse.getException(), this.f86725e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(o.INSTANCE.a(), "isAccountLinked: onFailed" + iotResponse.getMsg());
            i iVarB8 = this.f86724d.B8();
            if (iVarB8 != null) {
                iVarB8.J8("isLinked API: onFailed. " + iotResponse.getMsg(), this.f86725e);
            }
        }
    }

    static {
        String simpleName = o.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "FFSOnboardingPresenter::class.java.simpleName");
        f86714i = simpleName;
    }

    public o(zd0.a appConfig, OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(onboardingDiscoveryTimeoutPersistence, "onboardingDiscoveryTimeoutPersistence");
        this.appConfig = appConfig;
        this.onboardingDiscoveryTimeoutPersistence = onboardingDiscoveryTimeoutPersistence;
        this.handler = new Handler();
        this.timeoutRunnable = new Runnable() { // from class: pl.n
            @Override // java.lang.Runnable
            public final void run() {
                o.Q8(this.f86712a);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void G8(String str, String str2, DeviceContext deviceContext) {
        CreateAuthorizationRequest createAuthorizationRequest = new CreateAuthorizationRequest();
        Authorization authorization = new Authorization();
        authorization.setEmail(this.appConfig.E());
        authorization.setPassword(this.appConfig.P());
        authorization.setState(str);
        authorization.setScope("device_control");
        authorization.setNetwork(ExternalNetwork.amazon);
        createAuthorizationRequest.setAuthorization(authorization);
        UserContext userContextO = td0.c.o(this.appConfig);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().withRequest(createAuthorizationRequest).withUserContext(userContextO).build(), new c(new b.C0358b().j(userContextO).f(), this, str2, deviceContext));
    }

    private final com.tplink.hellotp.discovery.i H8() {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(1000);
        com.tplink.hellotp.discovery.l lVar = new com.tplink.hellotp.discovery.l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new com.tplink.hellotp.discovery.i(this, lVar);
    }

    private final void I8(DeviceContext deviceContext) {
        J8(deviceContext);
    }

    private final boolean K8(DeviceContext deviceContext) {
        return deviceContext.getOnboardingSource() != null && deviceContext.getOnboardingSource() == OnboardingSource.AMAZON;
    }

    private final boolean L8(DeviceContext deviceContext) {
        OnboardingStatus onboardingStatus = deviceContext.getOnboardingStatus();
        int i11 = onboardingStatus == null ? -1 : b.f86720a[onboardingStatus.ordinal()];
        return i11 == 1 || i11 == 2;
    }

    private final boolean M8() {
        return true;
    }

    private final void N8() {
        this.handler.postDelayed(this.timeoutRunnable, TimeUnit.SECONDS.toMillis(this.onboardingDiscoveryTimeoutPersistence.b()));
    }

    private final void O8() {
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("device_discovery").e("context", "ffs_setup").h());
    }

    private final void P8(DeviceContext deviceContext, boolean z11) {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("device_discovery").e("context", "ffs_setup").d("is_bound", Boolean.valueOf(deviceContext != null && org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()))).f("is_successful", z11).g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void Q8(o this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.hellotp.discovery.i iVar = this$0.onboardingDiscovery;
        if (iVar != null) {
            iVar.p();
        }
        i iVarB8 = this$0.B8();
        if (iVarB8 != null) {
            iVarB8.lc();
        }
        this$0.P8(null, false);
    }

    public void J8(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        IsLinkedRequest isLinkedRequest = new IsLinkedRequest();
        isLinkedRequest.setNetwork(ExternalNetwork.amazon);
        isLinkedRequest.setCreateAuthorization(Boolean.TRUE);
        UserContext userContextO = td0.c.o(this.appConfig);
        ClientFactory.getAuthenticationClient().invoke(IOTRequest.builder().withRequest(isLinkedRequest).withUserContext(userContextO).build(), new d(new b.C0358b().j(userContextO).f(), this, deviceContext));
    }

    @Override // pl.h
    public void R2() {
        com.tplink.hellotp.discovery.i iVar = this.onboardingDiscovery;
        if (iVar != null) {
            iVar.p();
        }
        this.handler.removeCallbacks(this.timeoutRunnable);
    }

    @Override // pl.h
    public void R5() {
        com.tplink.hellotp.discovery.i iVarH8 = H8();
        this.onboardingDiscovery = iVarH8;
        if (iVarH8 != null) {
            iVarH8.o(false);
        }
        N8();
        O8();
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        if (deviceContext != null && K8(deviceContext) && L8(deviceContext) && M8()) {
            R2();
            I8(deviceContext);
            P8(deviceContext, true);
        }
    }
}
