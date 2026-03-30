package pl;

import android.os.Handler;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.BindCloudRequest;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.exceptions.InvalidRequestException;
import java.util.ArrayList;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;

/* JADX INFO: compiled from: FFSDiscoveryPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001,B\u001f\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0019\u001a\u00020\u0016\u0012\u0006\u0010\u001d\u001a\u00020\u001a¢\u0006\u0004\b)\u0010*J\b\u0010\u0006\u001a\u00020\u0005H\u0002J\b\u0010\u0007\u001a\u00020\u0005H\u0002J\u0010\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\bH\u0002J\u0010\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0002J\u0018\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0012\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016J\u0010\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\bH\u0016R\u0016\u0010\u0010\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015R\u0016\u0010\u0019\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001d\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001cR\u0014\u0010!\u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u0018\u0010$\u001a\u0004\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0014\u0010(\u001a\u00020%8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'¨\u0006-"}, d2 = {"Lpl/g;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lpl/e;", "Lpl/d;", "Lcom/tplink/hellotp/discovery/i$a;", "Lpf0/j;", "J8", "R2", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplink/hellotp/discovery/i;", "G8", "", "H8", "I8", "Lzd0/a;", "appConfig", "J7", "M0", "w6", "b", "Lzd0/a;", "Lcom/tplink/hellotp/discovery/d;", "c", "Lcom/tplink/hellotp/discovery/d;", "discoveryManager", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "d", "Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;", "onboardingDiscoveryTimeoutPersistence", "Landroid/os/Handler;", "e", "Landroid/os/Handler;", "handler", "f", "Lcom/tplink/hellotp/discovery/i;", "onboardingDiscovery", "Ljava/lang/Runnable;", "g", "Ljava/lang/Runnable;", "timeoutRunnable", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/discovery/d;Lcom/tplink/hellotp/features/onboarding/common/timeoutconfig/OnboardingDiscoveryTimeoutPersistence;)V", "i", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class g extends com.tplink.hellotp.ui.mvp.a<e> implements d, i.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f86699k;

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private zd0.a appConfig;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.discovery.d discoveryManager;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final Handler handler;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private com.tplink.hellotp.discovery.i onboardingDiscovery;

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    private final Runnable timeoutRunnable;

    /* JADX INFO: renamed from: pl.g$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: FFSDiscoveryPresenter.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00078\u0002X\u0082T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\r"}, d2 = {"Lpl/g$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "", "LOCAL_DISCOVERY_INTERVAL", "I", "REMOTE_DISCOVERY_INTERVAL", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return g.f86699k;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: FFSDiscoveryPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"pl/g$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g f86706d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86707e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, g gVar, DeviceContext deviceContext) {
            super(bVar);
            this.f86706d = gVar;
            this.f86707e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.a(g.INSTANCE.a(), "bindCloud onComplete");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(g.INSTANCE.a(), "bindCloud onException " + iotResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(g.INSTANCE.a(), "bindCloud onFailed " + iotResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            this.f86706d.M0(this.f86707e);
        }
    }

    /* JADX INFO: compiled from: FFSDiscoveryPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\t\u001a\u00020\u00042\f\u0010\b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\n"}, d2 = {"pl/g$c", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ g f86708d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f86709e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        c(com.tplink.hellotp.util.b bVar, g gVar, DeviceContext deviceContext) {
            super(bVar);
            this.f86708d = gVar;
            this.f86709e = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.a(o.INSTANCE.a(), "SetOnboardingStatus onComplete");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(o.INSTANCE.a(), "SetOnboardingStatus onException" + iotResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            kotlin.jvm.internal.j.h(iotResponse, "iotResponse");
            r.b(o.INSTANCE.a(), "SetOnboardingStatus onFailed" + iotResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            e eVarB8 = this.f86708d.B8();
            if (eVarB8 != null) {
                eVarB8.vd(this.f86709e);
            }
            this.f86708d.discoveryManager.z(this.f86709e);
        }
    }

    static {
        String simpleName = g.class.getSimpleName();
        kotlin.jvm.internal.j.g(simpleName, "FFSDiscoveryPresenter::class.java.simpleName");
        f86699k = simpleName;
    }

    public g(zd0.a appConfig, com.tplink.hellotp.discovery.d discoveryManager, OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(discoveryManager, "discoveryManager");
        kotlin.jvm.internal.j.h(onboardingDiscoveryTimeoutPersistence, "onboardingDiscoveryTimeoutPersistence");
        this.appConfig = appConfig;
        this.discoveryManager = discoveryManager;
        this.onboardingDiscoveryTimeoutPersistence = onboardingDiscoveryTimeoutPersistence;
        this.handler = new Handler();
        this.timeoutRunnable = new Runnable() { // from class: pl.f
            @Override // java.lang.Runnable
            public final void run() {
                g.K8(this.f86697a);
            }
        };
    }

    private final com.tplink.hellotp.discovery.i G8(DeviceContext deviceContext) {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(1000);
        discoveryAgentConfig.setRemoteDiscoveryInterval(Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED));
        com.tplink.hellotp.discovery.l lVar = new com.tplink.hellotp.discovery.l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceContext);
        discoveryContext.setParentDeviceContexts(arrayList);
        discoveryContext.setUserContext(td0.c.o(this.appConfig));
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new com.tplink.hellotp.discovery.i(this, lVar);
    }

    private final boolean H8(DeviceContext deviceContext) {
        return deviceContext.getOnboardingStatus() != null && deviceContext.getOnboardingStatus() == OnboardingStatus.AUTO_CONFIGURED;
    }

    private final void I8(DeviceContext deviceContext) {
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        try {
            UserContext userContextO = td0.c.o(this.appConfig);
            IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(userContextO, deviceContext), setOnboardingStatusRequest);
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequest, deviceContext);
            com.tplink.hellotp.util.b bVarF = new b.C0358b().j(userContextO).f();
            if (smartDeviceResolve != null) {
                smartDeviceResolve.invoke(iOTRequest, new c(bVarF, this, deviceContext));
            }
        } catch (UnknownDeviceException e11) {
            r.b(f86699k, r.d(e11));
        } catch (InvalidRequestException e12) {
            r.b(f86699k, r.d(e12));
        }
    }

    private final void J8() {
        this.handler.postDelayed(this.timeoutRunnable, TimeUnit.SECONDS.toMillis(this.onboardingDiscoveryTimeoutPersistence.a()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void K8(g this$0) {
        kotlin.jvm.internal.j.h(this$0, "this$0");
        com.tplink.hellotp.discovery.i iVar = this$0.onboardingDiscovery;
        if (iVar != null) {
            iVar.p();
        }
        e eVarB8 = this$0.B8();
        if (eVarB8 != null) {
            eVarB8.be();
        }
    }

    private final void R2() {
        com.tplink.hellotp.discovery.i iVar = this.onboardingDiscovery;
        if (iVar != null) {
            iVar.p();
        }
        this.handler.removeCallbacks(this.timeoutRunnable);
    }

    @Override // pl.d
    public void J7(zd0.a appConfig, DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(appConfig, "appConfig");
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        BindCloudRequest bindCloudRequest = new BindCloudRequest();
        bindCloudRequest.setUsername(appConfig.E());
        bindCloudRequest.setPassword(appConfig.P());
        try {
            UserContext userContextO = td0.c.o(appConfig);
            IOTRequest iOTRequest = new IOTRequest(new IOTContextImpl(userContextO, deviceContext), bindCloudRequest);
            SmartDevice smartDeviceResolve = DeviceFactory.resolve(iOTRequest, deviceContext);
            com.tplink.hellotp.util.b bVarF = new b.C0358b().j(userContextO).f();
            if (smartDeviceResolve != null) {
                smartDeviceResolve.invoke(iOTRequest, new b(bVarF, this, deviceContext));
            }
        } catch (UnknownDeviceException e11) {
            r.b(f86699k, r.d(e11));
        } catch (InvalidRequestException e12) {
            r.b(f86699k, r.d(e12));
        }
    }

    @Override // pl.d
    public void M0(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        com.tplink.hellotp.discovery.i iVarG8 = G8(deviceContext);
        this.onboardingDiscovery = iVarG8;
        if (iVarG8 != null) {
            iVarG8.o(true);
        }
        J8();
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        kotlin.jvm.internal.j.h(deviceContext, "deviceContext");
        R2();
        if (H8(deviceContext)) {
            I8(deviceContext);
            return;
        }
        e eVarB8 = B8();
        if (eVarB8 != null) {
            eVarB8.vd(deviceContext);
        }
    }
}
