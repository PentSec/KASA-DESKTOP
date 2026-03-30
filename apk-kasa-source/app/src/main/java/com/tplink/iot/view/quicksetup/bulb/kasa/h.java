package com.tplink.iot.view.quicksetup.bulb.kasa;

import android.os.Handler;
import android.text.TextUtils;
import cn.p;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.discovery.l;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.TaskManager;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.discovery.ClientConnectionType;
import java.util.List;
import java.util.concurrent.TimeUnit;
import sk.n;

/* JADX INFO: compiled from: ConnectingToDeviceMixPresenter.java */
/* JADX INFO: loaded from: classes5.dex */
public class h extends com.tplink.hellotp.ui.mvp.a<com.tplink.iot.view.quicksetup.bulb.kasa.b> implements com.tplink.iot.view.quicksetup.bulb.kasa.a, x7.f, i.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f56037q = "h";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppManager f56038b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TaskManager f56039c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f56040d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f56041e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final tk.d f56042f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f56043g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f56044i = new d(this, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private tk.c f56045k = new tk.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.discovery.i f56046o = P8();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private OnboardingDiscoveryTimeoutPersistence f56047p;

    /* JADX INFO: compiled from: ConnectingToDeviceMixPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            h.this.f56039c.i(TaskEnum.CONNECT_TO_NEW_HOST, SubTaskEnum.DISCOVER_APP_WIFI_HOST, "");
        }
    }

    /* JADX INFO: compiled from: ConnectingToDeviceMixPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f56049d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f56049d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(h.f56037q, "Completed performing post connection tasks");
            com.tplink.hellotp.features.onboarding.b bVar = (com.tplink.hellotp.features.onboarding.b) iOTResponse.getData();
            h.this.f56043g = new c.b(bVar).k();
            h.this.f56045k.h(h.this.f56043g);
            h.this.N8(this.f56049d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(h.f56037q, "Failed to perform post connection tasks");
            r.b(h.f56037q, r.d(iOTResponse.getException()));
            h.this.e9("device_api_failure");
            h.this.S8();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(h.f56037q, "Failed to perform post connection tasks");
            h.this.e9("device_api_failure");
            h.this.S8();
        }
    }

    /* JADX INFO: compiled from: ConnectingToDeviceMixPresenter.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56051a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f56052b;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f56052b = iArr;
            try {
                iArr[SubTaskEnum.CONNECT_TO_AP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56052b[SubTaskEnum.SLEEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56052b[SubTaskEnum.TASK_DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[TaskEnum.values().length];
            f56051a = iArr2;
            try {
                iArr2[TaskEnum.CONNECT_TO_NEW_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: ConnectingToDeviceMixPresenter.java */
    private class d implements Runnable {
        private d() {
        }

        void a(long j11) {
            h.this.f56040d.removeCallbacks(this);
            h.this.f56040d.postDelayed(this, j11);
        }

        void b() {
            h.this.f56040d.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            r.b(h.f56037q, "TimeoutRunnable(): Operation timed out!");
            if (h.this.f56045k.a() && !h.this.X8()) {
                r.b(h.f56037q, "TimeoutRunnable() Reason: Not Connected to Device WiFi");
                h.this.e9("not_connected_to_device_wifi");
            } else if (h.this.f56045k.c()) {
                r.b(h.f56037q, "TimeoutRunnable() Reason: Device Scan not Found");
                h.this.e9("device_scan_not_found");
            } else if (h.this.f56045k.b()) {
                r.b(h.f56037q, "TimeoutRunnable() Reason: Unknown");
            } else {
                r.b(h.f56037q, "TimeoutRunnable() Reason: Device Discovery Failed");
                h.this.e9("device_discovery_failed");
            }
            h.this.S8();
        }

        /* synthetic */ d(h hVar, a aVar) {
            this();
        }
    }

    public h(TaskManager taskManager, AppManager appManager, n nVar, tk.d dVar, Handler handler, OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence) {
        this.f56039c = taskManager;
        this.f56038b = appManager;
        this.f56041e = nVar;
        this.f56042f = dVar;
        this.f56040d = handler;
        this.f56047p = onboardingDiscoveryTimeoutPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(DeviceContext deviceContext) {
        r.a(f56037q, "completedSetup() - " + deviceContext.getDeviceAddress());
        if (C8()) {
            B8().J(this.f56043g);
        }
    }

    private void O8(APInfo aPInfo) {
        r.a(f56037q, "connectToDeviceWith() - " + aPInfo.getBSSID());
        this.f56044i.a(TimeUnit.SECONDS.toMillis(this.f56047p.c()));
        this.f56039c.l(aPInfo);
    }

    private com.tplink.hellotp.discovery.i P8() {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(1000);
        l lVar = new l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new com.tplink.hellotp.discovery.i(this, lVar);
    }

    private boolean Q8(DeviceContext deviceContext) {
        return DeviceType.getDeviceTypeFrom(deviceContext).equals(this.f56043g.e0().getDeviceType());
    }

    private boolean R8(String str) {
        boolean z11 = ("Connected".equalsIgnoreCase(str) || "Obtaining IP Address".equalsIgnoreCase(str)) && this.f56045k.a() && !X8();
        if (z11) {
            r.g(f56037q, "didNetworkSwitchErroneously() - true");
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8() {
        this.f56045k.g();
        d9();
        if (C8()) {
            B8().b0();
        }
    }

    private void T8() {
        d9();
        if (C8()) {
            B8().t0();
        }
    }

    private void U8(p pVar) {
        StatusType statusType = pVar.f2165c;
        int i11 = c.f56052b[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            if (X8() || statusType == StatusType.SUCCESS) {
                r.a(f56037q, "onboarding: connect finished - connected to AP. start discovery");
                b9();
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            r.a(f56037q, "onboarding: TASK_DONE");
        } else if (this.f56041e.c()) {
            r.a(f56037q, "onboarding: connected to a network. start discovery");
            b9();
        }
    }

    private void V8(DeviceContext deviceContext) {
        String deviceAddress = deviceContext.getDeviceAddress();
        boolean zD = org.apache.commons.lang.b.d(deviceContext.isLocal());
        boolean zH = this.f56041e.h(deviceAddress);
        boolean zQ8 = Q8(deviceContext);
        String str = f56037q;
        r.a(str, "handleDiscovering() -  device = " + deviceContext.getDeviceId() + " deviceAddress = " + deviceContext.getDeviceAddress() + " isLocalOnline = " + zD + " isMatchingMacAddress = " + zH + " isCorrectDeviceType = " + zQ8);
        if (!zD || ((!zH && (TextUtils.isEmpty(deviceAddress) || !this.f56038b.L())) || !zQ8 || !zk.c.b(deviceContext))) {
            r.g(str, "mac address not match: found device = " + deviceContext.getDeviceAddress());
            return;
        }
        r.a(str, "Device Discovered = " + deviceContext.getDeviceAddress());
        b();
        if (td0.b.D(deviceContext)) {
            if (C8()) {
                if (deviceContext.getHardwareVersion() != null) {
                    lj.a.b().d(deviceContext.getHardwareVersion());
                }
                B8().A0(deviceContext.getHardwareVersion());
                return;
            }
            return;
        }
        Z8(deviceContext);
        td0.b.n0(deviceContext);
        com.tplink.hellotp.features.onboarding.c cVarK = new c.b(this.f56043g).p(deviceContext).k();
        this.f56043g = cVarK;
        this.f56045k.h(cVarK);
        Y8(deviceContext);
    }

    private void W8() {
        this.f56044i.b();
        this.f56045k.f();
        List<APInfo> listC = this.f56038b.C(this.f56043g.e0().getDeviceType(), this.f56043g.getModel());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = f56037q;
        r.b(str, "FFS found wifi: " + jCurrentTimeMillis);
        if (listC.isEmpty()) {
            r.a(str, "handleFoundDevice: no device found");
            e9("device_scan_not_found");
            S8();
        } else {
            r.a(str, "handleFoundDevice: >1 device found");
            if (C8()) {
                B8().C0();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean X8() {
        APInfo aPInfoI0 = this.f56043g.i0();
        String ssid = aPInfoI0 != null ? aPInfoI0.getSSID() : "";
        r.a(f56037q, "isConnectedToSmartDevice() " + ssid);
        return this.f56041e.d(ssid) && this.f56041e.e();
    }

    private void Y8(DeviceContext deviceContext) {
        this.f56042f.o(this.f56043g, deviceContext, new b(new b.C0358b().i(Boolean.FALSE).g(deviceContext).f(), deviceContext));
    }

    private void Z8(DeviceContext deviceContext) {
        if (td0.b.y(deviceContext) && td0.b.B(deviceContext)) {
            ((DeviceContextImpl) deviceContext).setDeviceAlias(com.tplink.hellotp.features.device.setdevicename.a.b(deviceContext));
        }
    }

    private void a9() {
        this.f56044i.a(TimeUnit.SECONDS.toMillis(this.f56047p.d()));
        this.f56040d.postDelayed(new a(), 2000L);
    }

    private void b9() {
        com.tplink.hellotp.discovery.i iVar = this.f56046o;
        if (iVar != null) {
            if (iVar.m()) {
                return;
            } else {
                this.f56046o.o(false);
            }
        }
        if (!C8() || this.f56045k.c()) {
            return;
        }
        B8().Y2();
    }

    private void c9() {
        this.f56044i.a(TimeUnit.SECONDS.toMillis(this.f56047p.c()));
        b9();
    }

    private void d9() {
        this.f56044i.b();
        com.tplink.hellotp.discovery.i iVar = this.f56046o;
        if (iVar != null) {
            iVar.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e9(String str) {
        AnalyticsUtil.k((DeviceContext) this.f56043g.getData(), this.f56043g.e0(), str);
    }

    private void reset() {
        d9();
        this.f56045k.i();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.a
    public void D(com.tplink.hellotp.features.onboarding.b bVar) {
        this.f56045k.h(bVar);
        if (this.f56045k.e()) {
            if (C8()) {
                B8().b0();
            }
        } else if (this.f56045k.d()) {
            if (C8()) {
                B8().J(bVar);
            }
        } else {
            if (this.f56045k.b()) {
                return;
            }
            c9();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
        r.a(f56037q, "onWifiConnectError message = " + str);
        e9("not_connected_to_device_wifi");
        S8();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.a
    public void U0() {
        d9();
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.a
    public void a() {
        x7.l.x().g(this);
        ve0.c.b().n(this);
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.a
    public void b() {
        d9();
        x7.l.x().S(this);
        ve0.c.b().s(this);
    }

    @Override // com.tplink.iot.view.quicksetup.bulb.kasa.a
    public void g(com.tplink.hellotp.features.onboarding.b bVar) {
        reset();
        this.f56043g = bVar;
        this.f56045k.h(bVar);
        if (this.f56045k.a() && !X8()) {
            O8(bVar.i0());
        } else if (this.f56045k.c()) {
            a9();
        } else {
            if (this.f56045k.b()) {
                return;
            }
            c9();
        }
    }

    public void onEventMainThread(p pVar) {
        TaskEnum taskEnum = pVar.f2163a;
        SubTaskEnum subTaskEnum = pVar.f2164b;
        r.a(f56037q, "onEventMainThread: task =  subtask = " + subTaskEnum);
        if (c.f56051a[taskEnum.ordinal()] != 1) {
            return;
        }
        if (subTaskEnum == SubTaskEnum.DISCOVER_APP_WIFI_HOST) {
            W8();
        } else {
            U8(pVar);
        }
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        if (this.f56045k.a()) {
            V8(deviceContext);
        }
    }

    @Override // x7.f
    public void y3(String str) {
        r.a(f56037q, "onWifiStatusChanged status = " + str);
        if (R8(str)) {
            T8();
        }
    }
}
