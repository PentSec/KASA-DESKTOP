package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.os.Handler;
import android.util.Log;
import androidx.work.WorkRequest;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.SetOnboardingStatusRequest;
import com.tplinkra.iot.devices.hub.impl.StartDiscoveryRequest;
import com.tplinkra.iot.discovery.ClientConnectionType;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b> implements com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a, i.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18925p = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private zd0.a f18926c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private AppManager f18927d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private com.tplink.hellotp.discovery.d f18928e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f18929f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private li.b f18930g;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.data.kasacare.d f18932k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    Runnable f18933o = new d();

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f18931i = new Handler();

    /* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f18928e.D();
            List<DeviceContext> listA = c.this.f18927d.A(Arrays.asList(DeviceRegistry.IOT_HUB));
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b) c.this.B8()).Rd(listA);
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f18935c;

        b(DeviceContext deviceContext) {
            this.f18935c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.P8(this.f18935c);
            r.e(c.f18925p, "setOnboardingStatus:  onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            c.this.P8(this.f18935c);
            r.b(c.f18925p, "setOnboardingStatus: onException " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.P8(this.f18935c);
            r.b(c.f18925p, "setOnboardingStatus: onFailed " + iOTResponse.getMsg());
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
    class C0319c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f18937c;

        C0319c(DeviceContext deviceContext) {
            this.f18937c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            c.this.R8(this.f18937c);
            r.e(c.f18925p, "setDiscoveryMode:  onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f18925p, "setDiscoveryMode: onException " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b) c.this.B8()).xg();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f18925p, "setDiscoveryMode: onFailed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b) c.this.B8()).xg();
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.S8();
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b) c.this.B8()).xg();
                r.a(c.f18925p, " discoveryTimeoutRunnable: showSetupFailure()");
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubChildSetupPresenter.java */
    class e extends AndroidResponseHandler {
        e() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f18925p, "setOnboardingStatus:  onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f18925p, "setOnboardingStatus: onException " + iOTResponse.getException().getMessage());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f18925p, "setOnboardingStatus: onFailed " + iOTResponse.getMsg());
        }
    }

    public c(zd0.a aVar, AppManager appManager, li.b bVar, com.tplink.hellotp.data.kasacare.d dVar) {
        this.f18927d = appManager;
        this.f18928e = appManager.getDiscoveryManager();
        this.f18926c = aVar;
        this.f18930g = bVar;
        this.f18932k = dVar;
        this.f18932k.c(this);
    }

    private i K8(DeviceContext deviceContext) {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED));
        com.tplink.hellotp.discovery.b bVar = new com.tplink.hellotp.discovery.b(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceContext);
        discoveryContext.setParentDeviceContexts(arrayList);
        discoveryContext.setHub(Boolean.TRUE);
        bVar.setDiscoveryContext(discoveryContext);
        return new i(this, bVar);
    }

    private void L8(final DeviceContext deviceContext) {
        U8(deviceContext);
        O8(deviceContext);
        Q8(deviceContext);
        N8(deviceContext);
        T8();
        if (C8()) {
            this.f18931i.post(new Runnable() { // from class: gj.d
                @Override // java.lang.Runnable
                public final void run() {
                    this.f76665a.M8(deviceContext);
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void M8(DeviceContext deviceContext) {
        ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b) B8()).q0(deviceContext);
    }

    private void N8(DeviceContext deviceContext) {
        this.f18930g.a().o(new ArrayList(Arrays.asList(deviceContext)), td0.c.o(this.f18926c));
    }

    private void O8(DeviceContext deviceContext) {
        ((DeviceContextImpl) deviceContext).setIsBoundToCloud(Boolean.TRUE);
        this.f18928e.z(deviceContext);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void P8(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f18926c), deviceContext);
        StartDiscoveryRequest startDiscoveryRequest = new StartDiscoveryRequest();
        startDiscoveryRequest.setTimeout(60);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(startDiscoveryRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            r.b(f18925p, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.b(f18925p, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new C0319c(deviceContext));
        }
    }

    private void Q8(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f18926c), deviceContext);
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(setOnboardingStatusRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            r.b(f18925p, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.b(f18925p, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new e());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(DeviceContext deviceContext) {
        i iVarK8 = K8(deviceContext);
        this.f18929f = iVarK8;
        iVarK8.o(false);
        r.a(f18925p, " startLocalDiscovery");
        this.f18931i.removeCallbacks(this.f18933o);
        this.f18931i.postDelayed(this.f18933o, 60000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8() {
        i iVar = this.f18929f;
        if (iVar != null) {
            iVar.p();
            r.a(f18925p, " stopDiscovery");
        }
        this.f18931i.removeCallbacks(this.f18933o);
    }

    private void T8() {
        com.tplink.hellotp.data.kasacare.d dVar = this.f18932k;
        if (dVar == null) {
            return;
        }
        dVar.x(CachePolicy.Type.NETWORK_ONLY);
        this.f18932k.Y();
    }

    private void U8(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
        deviceContextImpl.setUsername(this.f18926c.E());
        deviceContextImpl.setPassword(this.f18926c.P());
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a
    public void B7(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f18926c), deviceContext);
        SetOnboardingStatusRequest setOnboardingStatusRequest = new SetOnboardingStatusRequest();
        setOnboardingStatusRequest.setStatus("done");
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(setOnboardingStatusRequest).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, deviceContext);
        } catch (UnknownDeviceException e11) {
            r.b(f18925p, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.b(f18925p, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b(deviceContext));
        }
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        if (DeviceRegistry.IOT_CAMERA.equals(deviceContext.getDeviceType())) {
            S8();
            L8(deviceContext);
            r.a(f18925p, " onDiscoverNewDevice: discovered local kc300, showSetupSuccess()");
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a
    public void x0() {
        this.f18928e.C(new com.tplink.hellotp.discovery.e());
        new Handler().postDelayed(new a(), WorkRequest.MIN_BACKOFF_MILLIS);
    }
}
