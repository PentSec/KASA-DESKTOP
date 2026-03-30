package com.tplink.hellotp.features.onboarding.softap.connecting;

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
import x7.f;

/* JADX INFO: compiled from: ConnectingToDevicePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<tk.b> implements tk.a, f, i.a {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19613q = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppManager f19614b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final TaskManager f19615c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final Handler f19616d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final n f19617e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final tk.d f19618f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19619g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private d f19620i = new d(this, null);

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private tk.c f19621k = new tk.c();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f19622o = P8();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private OnboardingDiscoveryTimeoutPersistence f19623p;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.onboarding.softap.connecting.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ConnectingToDevicePresenter.java */
    class RunnableC0325a implements Runnable {
        RunnableC0325a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            a.this.f19615c.i(TaskEnum.CONNECT_TO_NEW_HOST, SubTaskEnum.DISCOVER_APP_WIFI_HOST, "");
        }
    }

    /* JADX INFO: compiled from: ConnectingToDevicePresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f19625d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f19625d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(a.f19613q, "Completed performing post connection tasks");
            com.tplink.hellotp.features.onboarding.b bVar = (com.tplink.hellotp.features.onboarding.b) iOTResponse.getData();
            a.this.f19619g = new c.b(bVar).k();
            a.this.f19621k.h(a.this.f19619g);
            a.this.N8(this.f19625d);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f19613q, "Failed to perform post connection tasks");
            r.b(a.f19613q, r.d(iOTResponse.getException()));
            a.this.e9("device_api_failure");
            a.this.S8();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f19613q, "Failed to perform post connection tasks");
            a.this.e9("device_api_failure");
            a.this.S8();
        }
    }

    /* JADX INFO: compiled from: ConnectingToDevicePresenter.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19627a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        static final /* synthetic */ int[] f19628b;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f19628b = iArr;
            try {
                iArr[SubTaskEnum.CONNECT_TO_AP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19628b[SubTaskEnum.SLEEP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19628b[SubTaskEnum.TASK_DONE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            int[] iArr2 = new int[TaskEnum.values().length];
            f19627a = iArr2;
            try {
                iArr2[TaskEnum.CONNECT_TO_NEW_HOST.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* JADX INFO: compiled from: ConnectingToDevicePresenter.java */
    private class d implements Runnable {
        private d() {
        }

        void a(long j11) {
            a.this.f19616d.removeCallbacks(this);
            a.this.f19616d.postDelayed(this, j11);
        }

        void b() {
            a.this.f19616d.removeCallbacks(this);
        }

        @Override // java.lang.Runnable
        public void run() {
            r.b(a.f19613q, "TimeoutRunnable(): Operation timed out!");
            if (a.this.f19621k.a() && !a.this.X8()) {
                r.b(a.f19613q, "TimeoutRunnable() Reason: Not Connected to Device WiFi");
                a.this.e9("not_connected_to_device_wifi");
            } else if (a.this.f19621k.c()) {
                r.b(a.f19613q, "TimeoutRunnable() Reason: Device Scan not Found");
                a.this.e9("device_scan_not_found");
            } else if (a.this.f19621k.b()) {
                r.b(a.f19613q, "TimeoutRunnable() Reason: Unknown");
            } else {
                r.b(a.f19613q, "TimeoutRunnable() Reason: Device Discovery Failed");
                a.this.e9("device_discovery_failed");
            }
            a.this.S8();
        }

        /* synthetic */ d(a aVar, RunnableC0325a runnableC0325a) {
            this();
        }
    }

    a(TaskManager taskManager, AppManager appManager, n nVar, tk.d dVar, Handler handler, OnboardingDiscoveryTimeoutPersistence onboardingDiscoveryTimeoutPersistence) {
        this.f19615c = taskManager;
        this.f19614b = appManager;
        this.f19617e = nVar;
        this.f19618f = dVar;
        this.f19616d = handler;
        this.f19623p = onboardingDiscoveryTimeoutPersistence;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(DeviceContext deviceContext) {
        r.a(f19613q, "completedSetup() - " + deviceContext.getDeviceAddress());
        if (C8()) {
            B8().J(this.f19619g);
        }
    }

    private void O8(APInfo aPInfo) {
        r.a(f19613q, "connectToDeviceWith() - " + aPInfo.getBSSID());
        this.f19620i.a(TimeUnit.SECONDS.toMillis(this.f19623p.c()));
        this.f19615c.l(aPInfo);
    }

    private i P8() {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(1000);
        l lVar = new l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new i(this, lVar);
    }

    private boolean Q8(DeviceContext deviceContext) {
        return DeviceType.getDeviceTypeFrom(deviceContext).equals(this.f19619g.e0().getDeviceType());
    }

    private boolean R8(String str) {
        boolean z11 = ("Connected".equalsIgnoreCase(str) || "Obtaining IP Address".equalsIgnoreCase(str)) && this.f19621k.a() && !X8();
        if (z11) {
            r.g(f19613q, "didNetworkSwitchErroneously() - true");
        }
        return z11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void S8() {
        this.f19621k.g();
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
        int i11 = c.f19628b[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            if (X8() || statusType == StatusType.SUCCESS) {
                r.a(f19613q, "onboarding: connect finished - connected to AP. start discovery");
                b9();
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            r.a(f19613q, "onboarding: TASK_DONE");
        } else if (this.f19617e.c()) {
            r.a(f19613q, "onboarding: connected to a network. start discovery");
            b9();
        }
    }

    private void V8(DeviceContext deviceContext) {
        String deviceAddress = deviceContext.getDeviceAddress();
        boolean zD = org.apache.commons.lang.b.d(deviceContext.isLocal());
        boolean zH = this.f19617e.h(deviceAddress);
        boolean zQ8 = Q8(deviceContext);
        String str = f19613q;
        r.a(str, "handleDiscovering() -  device = " + deviceContext.getDeviceId() + " deviceAddress = " + deviceContext.getDeviceAddress() + " isLocalOnline = " + zD + " isMatchingMacAddress = " + zH + " isCorrectDeviceType = " + zQ8);
        if (!zD || ((!zH && (TextUtils.isEmpty(deviceAddress) || !this.f19614b.L())) || !zQ8 || !zk.c.b(deviceContext))) {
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
        com.tplink.hellotp.features.onboarding.c cVarK = new c.b(this.f19619g).p(deviceContext).k();
        this.f19619g = cVarK;
        this.f19621k.h(cVarK);
        Y8(deviceContext);
    }

    private void W8() {
        this.f19620i.b();
        this.f19621k.f();
        List<APInfo> listC = this.f19614b.C(this.f19619g.e0().getDeviceType(), this.f19619g.getModel());
        long jCurrentTimeMillis = System.currentTimeMillis();
        String str = f19613q;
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
        APInfo aPInfoI0 = this.f19619g.i0();
        String ssid = aPInfoI0 != null ? aPInfoI0.getSSID() : "";
        r.a(f19613q, "isConnectedToSmartDevice() " + ssid);
        return this.f19617e.d(ssid) && this.f19617e.e();
    }

    private void Y8(DeviceContext deviceContext) {
        this.f19618f.o(this.f19619g, deviceContext, new b(new b.C0358b().i(Boolean.FALSE).g(deviceContext).f(), deviceContext));
    }

    private void Z8(DeviceContext deviceContext) {
        if (td0.b.y(deviceContext) && td0.b.B(deviceContext)) {
            ((DeviceContextImpl) deviceContext).setDeviceAlias(com.tplink.hellotp.features.device.setdevicename.a.b(deviceContext));
        }
    }

    private void a9() {
        this.f19620i.a(TimeUnit.SECONDS.toMillis(this.f19623p.d()));
        this.f19616d.postDelayed(new RunnableC0325a(), 2000L);
    }

    private void b9() {
        i iVar = this.f19622o;
        if (iVar == null || iVar.m()) {
            return;
        }
        this.f19622o.o(false);
    }

    private void c9() {
        this.f19620i.a(TimeUnit.SECONDS.toMillis(this.f19623p.c()));
        b9();
    }

    private void d9() {
        this.f19620i.b();
        i iVar = this.f19622o;
        if (iVar != null) {
            iVar.p();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e9(String str) {
        AnalyticsUtil.k((DeviceContext) this.f19619g.getData(), this.f19619g.e0(), str);
    }

    private void reset() {
        d9();
        this.f19621k.i();
    }

    @Override // tk.a
    public void D(com.tplink.hellotp.features.onboarding.b bVar) {
        this.f19621k.h(bVar);
        if (this.f19621k.e()) {
            if (C8()) {
                B8().b0();
            }
        } else if (this.f19621k.d()) {
            if (C8()) {
                B8().J(bVar);
            }
        } else {
            if (this.f19621k.b()) {
                return;
            }
            c9();
        }
    }

    @Override // x7.f
    public void Rf(String str) {
        r.a(f19613q, "onWifiConnectError message = " + str);
        e9("not_connected_to_device_wifi");
        S8();
    }

    @Override // tk.a
    public void a() {
        x7.l.x().g(this);
        ve0.c.b().n(this);
    }

    @Override // tk.a
    public void b() {
        d9();
        x7.l.x().S(this);
        ve0.c.b().s(this);
    }

    @Override // tk.a
    public void g(com.tplink.hellotp.features.onboarding.b bVar) {
        reset();
        this.f19619g = bVar;
        this.f19621k.h(bVar);
        if (this.f19621k.a() && !X8()) {
            O8(bVar.i0());
        } else if (this.f19621k.c()) {
            a9();
        } else {
            if (this.f19621k.b()) {
                return;
            }
            c9();
        }
    }

    public void onEventMainThread(p pVar) {
        TaskEnum taskEnum = pVar.f2163a;
        SubTaskEnum subTaskEnum = pVar.f2164b;
        r.a(f19613q, "onEventMainThread: task =  subtask = " + subTaskEnum);
        if (c.f19627a[taskEnum.ordinal()] != 1) {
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
        if (this.f19621k.a()) {
            V8(deviceContext);
        }
    }

    @Override // x7.f
    public void y3(String str) {
        r.a(f19613q, "onWifiStatusChanged status = " + str);
        if (R8(str)) {
            T8();
        }
    }
}
