package com.tplink.hellotp.features.onboarding.wifisetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.c;
import com.tplink.hellotp.features.onboarding.wifisetup.configprogress.ConfigDeviceProgressFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.AutoJoinNetworkFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.JoinOpenNetworkDialogFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.joinnetwork.ManualJoinNetworkFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.networklist.NetworkListFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.nodetectednetworks.NoNetworkDetectedFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.preconfigureddevice.PreconfiguredDeviceFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult.ConnectToHomeWifiFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult.UnableConnectGssDeviceFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.wifisetupresult.UnableConnectHomeWifiFragment;
import com.tplink.hellotp.model.ScanNetwork;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import u7.i;
import u7.j;
import yk.e;

/* JADX INFO: loaded from: classes3.dex */
public class WifiSetupActivity extends AbstractWifiSetupActivity<Object, com.tplink.hellotp.features.onboarding.wifisetup.a<Object>> implements yk.b, yk.a, e {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public static final int f19746y = pn.a.a();

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public static final String f19747z = WifiSetupActivity.class.getSimpleName();

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b<DeviceContext> f19748s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private ScanNetwork f19749v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private AccessPoint f19750w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b f19751x = new a();

    class a implements com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b {
        a() {
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void a() {
            r.a(WifiSetupActivity.f19747z, "onNewFirmwareAvailable");
            WifiSetupActivity.this.Gh(true);
            WifiSetupActivity.this.Fh();
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void b() {
            WifiSetupActivity.this.Gh(false);
            WifiSetupActivity.this.Fh();
        }
    }

    private void Ch() {
        new c(zd0.a.t(this.f10589a)).g(this.f10589a.c().z(this.f19743o.getDeviceId()), this.f19751x);
    }

    private com.tplink.hellotp.features.onboarding.b Dh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    private yk.d Eh() {
        try {
            LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
            if (lifecycleOwnerFindFragmentById instanceof yk.d) {
                return (yk.d) lifecycleOwnerFindFragmentById;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f19747z, r.d(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        Intent intent = new Intent();
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f19743o.getDeviceId());
        if (deviceContextZ != null) {
            this.f19748s = new c.b(this.f19748s).p(deviceContextZ).k();
        }
        d.c(intent, this.f19748s);
        setResult(-1, intent);
        finish();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh(boolean z11) {
        this.f19748s = new c.b(this.f19748s).q(Boolean.valueOf(z11)).k();
    }

    public static void Hh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Intent intent = new Intent(activity, (Class<?>) WifiSetupActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, f19746y);
    }

    private void Ih(String str) {
        AnalyticsUtil.k(this.f19748s.getData(), this.f19748s.e0(), str);
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void L2(Fragment fragment, String str) {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        try {
            if (fragment instanceof yk.d) {
                ((yk.d) fragment).Xb(this);
            }
        } catch (ClassCastException e11) {
            r.b(f19747z, r.d(e11));
        }
        supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commitAllowingStateLoss();
    }

    @Override // yk.e
    public void A2() {
        L2(new UnableConnectGssDeviceFragment(), UnableConnectGssDeviceFragment.f19964k);
    }

    public void Bh() {
        DeviceContext deviceContext = this.f19743o;
        if (deviceContext != null && td0.b.F(deviceContext)) {
            k2();
        } else if (td0.b.B(this.f19743o)) {
            L2(new PreconfiguredDeviceFragment(), PreconfiguredDeviceFragment.f19946v);
        } else {
            kd();
        }
    }

    @Override // yk.c
    public void G7(AccessPoint accessPoint) {
        if (accessPoint != null) {
            this.f19750w = accessPoint;
        }
        ((DeviceContextImpl) this.f19743o).setProtocol(null);
        Bundle bundle = new Bundle();
        bundle.putSerializable(ConfigDeviceProgressFragment.f19815z, this.f19750w);
        d.d(bundle, this.f19748s);
        L2(ConfigDeviceProgressFragment.Gd(bundle), ConfigDeviceProgressFragment.f19814y);
    }

    @Override // yk.a
    public void J9(AccessPoint accessPoint) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(JoinOpenNetworkDialogFragment.f19844q, accessPoint);
        JoinOpenNetworkDialogFragment.jd(bundle).kd(this, JoinOpenNetworkDialogFragment.f19843p);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.AbstractWifiSetupActivity, yk.c
    public void P2() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT));
        finish();
    }

    @Override // yk.e
    public void P3() {
        L2(new UnableConnectHomeWifiFragment(), UnableConnectHomeWifiFragment.f19970p);
    }

    @Override // yk.c
    public void Qb() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.RESTART));
        finish();
    }

    @Override // yk.e
    public void U8() {
        Ih("not_connected_to_home_wifi");
        Bundle bundle = new Bundle();
        bundle.putSerializable(ConnectToHomeWifiFragment.f19958o, this.f19750w);
        L2(ConnectToHomeWifiFragment.Cd(bundle), ConnectToHomeWifiFragment.f19957k);
    }

    @Override // yk.b
    public ScanNetwork Vc() {
        return this.f19749v;
    }

    @Override // yk.a
    public void Yc(AccessPoint accessPoint) {
        Bundle bundle = new Bundle();
        bundle.putSerializable(AutoJoinNetworkFragment.f19829z, accessPoint);
        L2(AutoJoinNetworkFragment.pe(bundle), AutoJoinNetworkFragment.f19827x);
    }

    @Override // yk.c
    public ScanNetwork getNetwork() {
        return this.f19749v;
    }

    @Override // yk.c
    public void h4(AccessPoint accessPoint) {
        if (accessPoint != null) {
            this.f19750w = accessPoint;
        }
        Ih("not_connected_to_home_wifi");
        Bundle bundle = new Bundle();
        bundle.putSerializable(ConnectToHomeWifiFragment.f19958o, this.f19750w);
        L2(ConnectToHomeWifiFragment.Cd(bundle), ConnectToHomeWifiFragment.f19957k);
    }

    @Override // yk.c
    public void k2() {
        AccessPoint accessPoint = new AccessPoint();
        accessPoint.setSsid("");
        accessPoint.setPassword("");
        G7(accessPoint);
    }

    @Override // yk.b
    public void kd() {
        Fragment noNetworkDetectedFragment;
        String str;
        ScanNetwork scanNetwork = this.f19749v;
        if (scanNetwork == null || scanNetwork.getAccessPointList() == null || this.f19749v.getAccessPointList().size() <= 0) {
            Ih("device_network_scan_failed");
            noNetworkDetectedFragment = new NoNetworkDetectedFragment();
            str = NoNetworkDetectedFragment.f19939q;
        } else {
            noNetworkDetectedFragment = new NetworkListFragment();
            str = NetworkListFragment.A;
        }
        L2(noNetworkDetectedFragment, str);
    }

    @Override // yk.e
    public void m8() {
        Ch();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        yk.d dVarEh = Eh();
        if (dVarEh == null || !dVarEh.onBackPressed()) {
            super.onBackPressed();
            return;
        }
        r.a(f19747z, "block backPress on page" + dVarEh.f());
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.AbstractWifiSetupActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        com.tplink.hellotp.features.onboarding.b<DeviceContext> bVarDh = Dh();
        this.f19748s = bVarDh;
        if (bVarDh != null && bVarDh.j0() != null) {
            this.f19749v = this.f19748s.j0();
        }
        xh(PreconfiguredDeviceFragment.f19946v, NoNetworkDetectedFragment.f19939q, NetworkListFragment.A);
        Bh();
    }

    @Override // yk.a
    public void tg() {
        L2(new ManualJoinNetworkFragment(), ManualJoinNetworkFragment.B);
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.AbstractWifiSetupActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: th, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.wifisetup.a i1() {
        return super.i1();
    }

    @Override // yk.b
    public void yg(ScanNetwork scanNetwork) {
        this.f19749v = scanNetwork;
    }

    @Override // com.tplink.hellotp.features.onboarding.wifisetup.AbstractWifiSetupActivity
    protected void yh() {
        Ih("not_connected_to_device_wifi");
        com.tplink.hellotp.features.setup.a.d(this, this.f19748s.e0());
    }
}
