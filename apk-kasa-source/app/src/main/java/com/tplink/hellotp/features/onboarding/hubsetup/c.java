package com.tplink.hellotp.features.onboarding.hubsetup;

import android.os.Handler;
import com.google.android.exoplayer2.PlaybackException;
import com.tplink.hellotp.discovery.d;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.discovery.l;
import com.tplink.hellotp.util.r;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.OnboardingStatus;
import com.tplinkra.iot.discovery.ClientConnectionType;
import java.util.ArrayList;
import java.util.HashSet;

/* JADX INFO: compiled from: CameraHubSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.onboarding.hubsetup.b> implements com.tplink.hellotp.features.onboarding.hubsetup.a, i.a {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18864s = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private DeviceContext f18865b;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private UserContext f18868e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private i f18869f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private d f18870g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c f18871i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a f18872k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private zd0.a f18873o;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Runnable f18875q = new a();

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private Runnable f18876r = new b();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HashSet<DeviceContext> f18866c = new HashSet<>();

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private HashSet<DeviceContext> f18867d = new HashSet<>();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private Handler f18874p = new Handler();

    /* JADX INFO: compiled from: CameraHubSetupPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.L8();
            if (c.this.C8()) {
                if (c.this.f18866c.isEmpty()) {
                    c.this.B8().D6();
                    r.a(c.f18864s, " localDiscoveryTimeoutRunnable: showSetupFailure()");
                } else if (c.this.f18866c.size() != 1) {
                    c.this.B8().t8(new ArrayList<>(c.this.f18866c));
                    r.a(c.f18864s, " localDiscoveryTimeoutRunnable: showSelectHubView()");
                } else {
                    c.this.B8().Ta((DeviceContext) new ArrayList(c.this.f18866c).get(0));
                    r.a(c.f18864s, " localDiscoveryTimeoutRunnable: showConfigProgress()");
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraHubSetupPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.L8();
            ArrayList<DeviceContext> arrayList = new ArrayList(c.this.f18867d);
            if (!arrayList.isEmpty()) {
                for (DeviceContext deviceContext : arrayList) {
                    if (c.this.f18865b != null && deviceContext.equals(c.this.f18865b)) {
                        c.this.K8(deviceContext);
                        r.a(c.f18864s, " cloudDiscoveryTimeoutRunnable: discovered cloud device, showSetupSuccess()");
                        return;
                    }
                }
            }
            if (c.this.C8()) {
                c.this.B8().d8();
            }
            r.a(c.f18864s, " cloudDiscoveryTimeoutRunnable: discovered local device, showSetupSuccess()");
        }
    }

    public c(zd0.a aVar, UserContext userContext, d dVar, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c cVar, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a aVar2) {
        this.f18873o = aVar;
        this.f18868e = userContext;
        this.f18870g = dVar;
        this.f18871i = cVar;
        this.f18872k = aVar2;
    }

    private i I8(DeviceContext deviceContext) {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setRemoteDiscoveryInterval(3000);
        l lVar = new l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        ArrayList arrayList = new ArrayList();
        arrayList.add(deviceContext);
        discoveryContext.setParentDeviceContexts(arrayList);
        discoveryContext.setUserContext(this.f18868e);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new i(this, lVar);
    }

    private i J8() {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(Integer.valueOf(PlaybackException.ERROR_CODE_IO_UNSPECIFIED));
        l lVar = new l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        discoveryContext.setUserContext(this.f18868e);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new i(this, lVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceContext deviceContext) {
        M8(deviceContext);
        this.f18870g.z(deviceContext);
        this.f18872k.j(deviceContext);
        if (C8()) {
            B8().q0(deviceContext);
        }
    }

    private void M8(DeviceContext deviceContext) {
        if (org.apache.commons.lang.b.d(deviceContext.isBoundToCloud())) {
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext;
            deviceContextImpl.setUsername(this.f18873o.E());
            deviceContextImpl.setPassword(this.f18873o.P());
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.a
    public void A3(DeviceContext deviceContext) {
        td0.b.n0(deviceContext);
        this.f18871i.d(deviceContext);
    }

    public void L8() {
        i iVar = this.f18869f;
        if (iVar != null) {
            iVar.p();
            r.a(f18864s, " stopDiscovery");
        }
        this.f18874p.removeCallbacks(this.f18875q);
        this.f18874p.removeCallbacks(this.f18876r);
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.a
    public void o6() {
        i iVarJ8 = J8();
        this.f18869f = iVarJ8;
        iVarJ8.o(false);
        r.a(f18864s, " startLocalDiscovery");
        this.f18874p.removeCallbacks(this.f18875q);
        this.f18874p.postDelayed(this.f18875q, 20000L);
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        if (DeviceRegistry.IOT_HUB.equals(deviceContext.getDeviceType())) {
            if (OnboardingStatus.NEW.equals(deviceContext.getOnboardingStatus())) {
                this.f18866c.add(deviceContext);
                String str = f18864s;
                r.a(str, " added local device: " + deviceContext.getDeviceId());
                if (org.apache.commons.lang.b.d(deviceContext.isRemote())) {
                    this.f18867d.add(deviceContext);
                    r.a(str, " added cloud device: " + deviceContext.getDeviceId());
                    if (deviceContext.equals(this.f18865b)) {
                        L8();
                        K8(deviceContext);
                        r.a(str, " onDiscoverNewDevice: discovered cloud device, showSetupSuccess()");
                    }
                }
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.a
    public void y4(DeviceContext deviceContext) {
        i iVarI8 = I8(deviceContext);
        this.f18869f = iVarI8;
        iVarI8.o(true);
        this.f18865b = deviceContext;
        r.a(f18864s, " startCloudDiscovery");
        this.f18874p.removeCallbacks(this.f18876r);
        this.f18874p.postDelayed(this.f18876r, 90000L);
    }
}
