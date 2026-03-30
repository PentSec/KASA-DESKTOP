package zk;

import android.os.Handler;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import cn.f;
import cn.p;
import com.tplink.hellotp.discovery.i;
import com.tplink.hellotp.discovery.l;
import com.tplink.hellotp.features.onboarding.common.timeoutconfig.OnboardingDiscoveryTimeoutPersistence;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.model.TaskManager;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.discovery.DiscoveryContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.config.DiscoveryAgentConfig;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.discovery.ClientConnectionType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

/* JADX INFO: compiled from: ConfigDeviceProgressPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends e<zk.b> implements zk.a, i.a {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private static final String f93888w = "d";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private AccessPoint f93889c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private TaskManager f93890d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private Handler f93891e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f93892f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private UserContext f93893g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private x7.i f93894i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a f93895k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private i f93896o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private zd0.a f93897p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private OnboardingNetworkChecker f93898q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private OnboardingDiscoveryTimeoutPersistence f93899r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private Runnable f93900s = new a();

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private Runnable f93901v = new b();

    /* JADX INFO: compiled from: ConfigDeviceProgressPresenter.java */
    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            r.a(d.f93888w, "onboarding : startDiscoveryIfNotRunning");
            d.this.N8();
        }
    }

    /* JADX INFO: compiled from: ConfigDeviceProgressPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.K8();
        }
    }

    /* JADX INFO: compiled from: ConfigDeviceProgressPresenter.java */
    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f93904a;

        static {
            int[] iArr = new int[TaskEnum.values().length];
            f93904a = iArr;
            try {
                iArr[TaskEnum.FINISH_QUICK_SETUP_SP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    public d(x7.i iVar, zd0.a aVar, com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a aVar2, DeviceContext deviceContext, UserContext userContext) {
        this.f93894i = iVar;
        this.f93897p = aVar;
        this.f93895k = aVar2;
        aVar2.l(this);
        this.f93892f = deviceContext;
        this.f93893g = userContext;
        this.f93890d = iVar.q();
        this.f93891e = new Handler();
        this.f93896o = G8();
        this.f93898q = new OnboardingNetworkChecker();
        this.f93899r = OnboardingDiscoveryTimeoutPersistence.INSTANCE.a(x7.i.e());
    }

    private i G8() {
        DiscoveryAgentConfig discoveryAgentConfig = new DiscoveryAgentConfig();
        discoveryAgentConfig.setLocalTTL(2);
        discoveryAgentConfig.setLocalDiscoveryInterval(1000);
        discoveryAgentConfig.setRemoteDiscoveryInterval(3000);
        l lVar = new l(discoveryAgentConfig);
        DiscoveryContext discoveryContext = new DiscoveryContext();
        discoveryContext.setClientConnectionType(ClientConnectionType.LOCAL);
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.f93892f);
        discoveryContext.setParentDeviceContexts(arrayList);
        discoveryContext.setUserContext(this.f93893g);
        discoveryContext.setHub(Boolean.FALSE);
        lVar.setDiscoveryContext(discoveryContext);
        return new i(this, lVar);
    }

    private void H8(DeviceContext deviceContext) {
        r.a(f93888w, "onboarding: discovered device, show success");
        Q8(deviceContext, true);
        qb0.a.d("11111111", JsonUtils.p(deviceContext));
        b();
        L8(deviceContext);
        M8();
        this.f93895k.j(this.f93892f);
    }

    private DeviceContext I8(boolean z11) {
        i iVar = this.f93896o;
        if (iVar == null) {
            return null;
        }
        return z11 ? iVar.i() : iVar.h();
    }

    private boolean J8() {
        if (this.f93894i == null) {
            return false;
        }
        String strW = x7.l.x().w(x7.i.e());
        if (this.f93889c != null) {
            return this.f93894i.c().L() || (!TextUtils.isEmpty(strW) && strW.equals(this.f93889c.getSsid()));
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8() {
        if (C8()) {
            DeviceContext deviceContextI8 = I8(false);
            if (deviceContextI8 != null) {
                r.a(f93888w, "onboarding: inTimeOut onFinishSetup, find device");
                H8(deviceContextI8);
                return;
            }
            if (td0.b.F(this.f93892f)) {
                r.a(f93888w, "onboarding: Gss device onboarding failed");
                ((zk.b) B8()).e8();
            } else if (!J8()) {
                r.a(f93888w, "onboarding: inTimeOut onFinishSetup, showConnectToHomeWifi");
                ((zk.b) B8()).R4();
            } else {
                r.a(f93888w, "onboarding: inTimeOut onFinishSetup, showUnableToConnect");
                Q8(this.f93892f, false);
                ((zk.b) B8()).t3();
            }
        }
    }

    private void M8() {
        if (C8()) {
            r.a(f93888w, "show onboarding success view");
            ((zk.b) B8()).Q();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8() {
        r.a(f93888w, "onboarding: startDiscoveryIfNotRunning");
        i iVar = this.f93896o;
        if (iVar == null || iVar.m()) {
            return;
        }
        P8();
        this.f93896o.o(true);
    }

    private void O8() {
        this.f93891e.removeCallbacks(this.f93901v);
        this.f93891e.postDelayed(this.f93901v, TimeUnit.SECONDS.toMillis(this.f93899r.c()));
    }

    private void P8() {
        com.tplink.hellotp.tpanalytics.a.e(com.tplink.hellotp.tpanalytics.b.c().i("device_discovery").e("context", "wifi_setup").h());
    }

    private void Q8(@Nullable DeviceContext deviceContext, boolean z11) {
        com.tplink.hellotp.tpanalytics.a.a(com.tplink.hellotp.tpanalytics.b.c().i("device_discovery").e("context", "wifi_setup").d("is_bound", Boolean.valueOf(deviceContext != null && org.apache.commons.lang.b.d(deviceContext.isBoundToCloud()))).f("is_successful", z11).g(AnalyticsUtil.a(deviceContext)).h());
    }

    private void R8() {
        if (DeviceRegistry.IOT_CAMERA.equals(this.f93892f.getDeviceType()) && Utils.O(this.f93892f.isRemote(), false)) {
            ((DeviceContextImpl) this.f93892f).setUsername(this.f93897p.E());
            ((DeviceContextImpl) this.f93892f).setPassword(this.f93897p.P());
        }
    }

    public void L8(DeviceContext deviceContext) {
        R8();
        this.f93894i.c().getDiscoveryManager().z(this.f93892f);
        if (!td0.b.Q(deviceContext) || deviceContext.getChildDevices() == null) {
            return;
        }
        Iterator<DeviceContext> it = deviceContext.getChildDevices().iterator();
        while (it.hasNext()) {
            this.f93894i.c().getDiscoveryManager().z(it.next());
        }
    }

    @Override // zk.a
    public void a() {
        ve0.c.b().n(this);
    }

    @Override // zk.a
    public void b() {
        if (ve0.c.b().g(this)) {
            ve0.c.b().s(this);
        }
        i iVar = this.f93896o;
        if (iVar != null) {
            iVar.p();
        }
        this.f93891e.removeCallbacks(this.f93901v);
    }

    @Override // zk.a
    public void l1() {
        N8();
        O8();
    }

    @Override // zk.a
    public void l7(AccessPoint accessPoint) {
        this.f93889c = accessPoint;
        APInfo aPInfo = new APInfo();
        aPInfo.setSSID(accessPoint.getSsid());
        aPInfo.setPassphrase(accessPoint.getPassword());
        this.f93890d.o(aPInfo, f.f2102m);
        O8();
    }

    public void onEventMainThread(p pVar) {
        TaskEnum taskEnum = pVar.f2163a;
        SubTaskEnum subTaskEnum = pVar.f2164b;
        StatusType statusType = pVar.f2165c;
        String str = f93888w;
        r.e(str, "onboarding: onEventMainThread " + subTaskEnum + ", status: " + statusType);
        if (c.f93904a[taskEnum.ordinal()] == 1 && x7.l.x().F(x7.i.e())) {
            if (this.f93894i.c().L() || !this.f93898q.d(x7.i.e())) {
                r.a(str, "onboarding: connected to a network. start discovery");
                this.f93891e.post(this.f93900s);
            }
        }
    }

    @Override // zk.a
    public void p7() {
        if (J8()) {
            DeviceContext deviceContextI8 = I8(zk.c.a(this.f93892f));
            if (deviceContextI8 != null) {
                r.a(f93888w, "onboarding: onResume, show success");
                H8(deviceContextI8);
                return;
            } else {
                r.a(f93888w, "onboarding: onResume, startDiscoveryIfNotRunning");
                N8();
            }
        }
        if (this.f93894i.x()) {
            String str = f93888w;
            r.a(str, "onboarding: onResume wasApplicationInBackground");
            if (J8() || !C8()) {
                return;
            }
            r.a(str, "onboarding: onResume wasApplicationInBackground, showConnectToYourWifiFragment");
            ((zk.b) B8()).R4();
        }
    }

    @Override // com.tplink.hellotp.discovery.i.a
    public void w6(DeviceContext deviceContext) {
        r.a(f93888w, "onboarding: new device found");
        H8(deviceContext);
    }
}
