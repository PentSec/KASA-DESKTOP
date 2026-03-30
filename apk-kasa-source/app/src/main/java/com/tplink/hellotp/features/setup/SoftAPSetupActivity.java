package com.tplink.hellotp.features.setup;

import an.f;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import androidx.annotation.NonNull;
import com.tplink.hellotp.dialogfragment.ManualConnectionDialogFragment;
import com.tplink.hellotp.dialogfragment.UnableToConneSPDialogFragment;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragmentResolver;
import com.tplink.hellotp.features.setup.installguide.SRInstallGuideFragment;
import com.tplink.hellotp.features.setup.smartiotrouter.SRQuickSetupActivity;
import com.tplink.hellotp.features.setup.smartiotrouter.SmartRouterManualConnectFragment;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupActivity;
import com.tplink.hellotp.fragment.SelectNewDeviceFragment;
import com.tplink.hellotp.fragment.SoftAPProgressFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.fragment.WifiDisconnectedFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.APInfo;
import u7.i;
import u7.j;
import u7.p;
import u7.q;
import vm.g;
import vm.h;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class SoftAPSetupActivity extends AbstractMvpActivity<d, com.tplink.hellotp.features.setup.c> implements d, um.b, SelectNewDeviceFragment.b, com.tplink.hellotp.features.setup.b, SoftAPProgressFragment.d {

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public static final int f20576w = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f20577k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceType f20578o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AddDeviceViewType f20579p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f20580q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private boolean f20581r = false;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f20582s = false;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private g f20583v = new b();

    class a extends an.c {
        a() {
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            SoftAPSetupActivity.this.wh();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f20586a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f20586a = iArr;
            try {
                iArr[DeviceType.SMART_BULB.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f20586a[DeviceType.SMART_PLUG.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f20586a[DeviceType.SMART_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f20586a[DeviceType.SMART_ROUTER.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f20586a[DeviceType.SMART_PLUG_MINI.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f20586a[DeviceType.EXTENDER_SMART_PLUG.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f20586a[DeviceType.IP_CAMERA.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    private AbstractInstallGuideFragment Ah(boolean z11) {
        AbstractInstallGuideFragment abstractInstallGuideFragmentA = (AbstractInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT");
        if (abstractInstallGuideFragmentA == null) {
            abstractInstallGuideFragmentA = InstallGuideFragmentResolver.a(this.f20578o);
        }
        Bundle arguments = abstractInstallGuideFragmentA.getArguments();
        if (arguments != null) {
            arguments.putSerializable("InstallGuideFragment_deviceType", this.f20578o);
        } else {
            Bundle bundle = new Bundle();
            bundle.putSerializable("InstallGuideFragment_deviceType", this.f20578o);
            abstractInstallGuideFragmentA.setArguments(bundle);
        }
        if (abstractInstallGuideFragmentA instanceof InstallGuideFragment) {
            ((InstallGuideFragment) abstractInstallGuideFragmentA).Dd(z11);
        }
        if (abstractInstallGuideFragmentA instanceof SRInstallGuideFragment) {
            ((SRInstallGuideFragment) abstractInstallGuideFragmentA).Ed(z11);
        }
        return abstractInstallGuideFragmentA;
    }

    private SelectNewDeviceFragment Bh() {
        SelectNewDeviceFragment selectNewDeviceFragment = (SelectNewDeviceFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_CHOOSE_NEW_DEVICE_FRAGMENT");
        if (selectNewDeviceFragment == null) {
            selectNewDeviceFragment = new SelectNewDeviceFragment();
        }
        selectNewDeviceFragment.Ed(this.f20578o);
        Bundle bundle = new Bundle();
        bundle.putSerializable("SoftAPSetupActivity.EXTRA_DEVICE_MODEL", this.f20577k);
        selectNewDeviceFragment.setArguments(bundle);
        return selectNewDeviceFragment;
    }

    private SmartRouterManualConnectFragment Ch() {
        SmartRouterManualConnectFragment smartRouterManualConnectFragment = (SmartRouterManualConnectFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_MANUAL_CONNECT_FRAGMENT");
        return smartRouterManualConnectFragment == null ? new SmartRouterManualConnectFragment() : smartRouterManualConnectFragment;
    }

    private SoftAPProgressFragment Dh() {
        SoftAPProgressFragment softAPProgressFragment = (SoftAPProgressFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_PROGRESS_FRAGMENT");
        return softAPProgressFragment == null ? SoftAPProgressFragment.Gd(this.f20578o, this.f20577k, zh()) : softAPProgressFragment;
    }

    private WifiDisconnectedFragment Eh() {
        WifiDisconnectedFragment wifiDisconnectedFragmentTd = (WifiDisconnectedFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT");
        if (wifiDisconnectedFragmentTd == null) {
            wifiDisconnectedFragmentTd = WifiDisconnectedFragment.td(this.f20578o.ordinal());
        }
        AnalyticsUtil.k(null, this.f20579p, "not_connected_to_wifi");
        return wifiDisconnectedFragmentTd;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        if (this.f20578o == DeviceType.SMART_ROUTER) {
            wf();
        } else {
            this.f20580q = l.x().w(this);
            ((com.tplink.hellotp.features.setup.c) this.f22603g).s5();
        }
    }

    private boolean Gh(String str) {
        return !this.f10592d.isEmpty() && this.f10592d.peek().f10597a.equals(str);
    }

    private boolean Hh() {
        return ((AbstractInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT")) != null;
    }

    private boolean Ih() {
        return ((SoftAPProgressFragment) getSupportFragmentManager().findFragmentByTag("SoftAPSetupActivity.TAG_PROGRESS_FRAGMENT")) != null;
    }

    private String Jh(DeviceType deviceType) {
        switch (c.f20586a[deviceType.ordinal()]) {
            case 1:
                return getString(p.smart_bulb_unable_to_connect_dialog_tip_message2);
            case 2:
                return getString(p.smart_plug_unable_to_connect_dialog_tip_message2);
            case 3:
            case 4:
            case 5:
                return getString(p.smart_plug_mini_unable_to_connect_dialog_tip_message2);
            case 6:
                return getString(p.extender_smart_plug_unable_to_connect_dialog_tip_message2);
            case 7:
                return getString(p.kc_obd_install_troubleshoot_popup_2nd_detail);
            default:
                return "";
        }
    }

    private void Mh(boolean z11) {
        r.e("SoftAPSetupActivity", "show install guide Fragment");
        this.f10592d.clear();
        ih(Ah(z11), "SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null);
    }

    private void Nh() {
        ManualConnectionDialogFragment manualConnectionDialogFragment = (ManualConnectionDialogFragment) getSupportFragmentManager().findFragmentByTag("ManualConnectionDialogFragment");
        String string = DeviceType.SMART_PLUG.toString();
        DeviceType deviceType = this.f20578o;
        if (deviceType != null) {
            string = deviceType.toString();
        }
        Bundle bundle = new Bundle();
        bundle.putString("ManualConnectionDialogFragment.ARG_DEVICE_TYPE", string);
        if (manualConnectionDialogFragment == null) {
            ManualConnectionDialogFragment manualConnectionDialogFragment2 = new ManualConnectionDialogFragment();
            manualConnectionDialogFragment2.setArguments(bundle);
            if (getSupportFragmentManager() == null || !this.f10593e || isFinishing()) {
                return;
            }
            manualConnectionDialogFragment2.show(getSupportFragmentManager(), "ManualConnectionDialogFragment");
        }
    }

    private void Oh() {
        r.b("SoftAPSetupActivity", "show manual connection screen");
        if (this.f20578o == DeviceType.SMART_ROUTER) {
            Lh("SoftAPSetupActivity.TAG_MANUAL_CONNECT_FRAGMENT", null);
        } else {
            Nh();
        }
    }

    private void Ph() {
        AnalyticsUtil.b(null, false);
    }

    private void vh() {
        AbstractInstallGuideFragment abstractInstallGuideFragmentA = InstallGuideFragmentResolver.a(this.f20578o);
        Bundle arguments = abstractInstallGuideFragmentA.getArguments();
        if (arguments != null) {
            arguments.putSerializable("InstallGuideFragment_deviceType", this.f20578o);
            AddDeviceViewType addDeviceViewType = this.f20579p;
            if (addDeviceViewType != null) {
                arguments.putString("InstallGuideFragment_addDeviceViewType", addDeviceViewType.getValue());
            }
        } else {
            Bundle bundle = new Bundle();
            bundle.putSerializable("InstallGuideFragment_deviceType", this.f20578o);
            AddDeviceViewType addDeviceViewType2 = this.f20579p;
            if (addDeviceViewType2 != null) {
                bundle.putString("InstallGuideFragment_addDeviceViewType", addDeviceViewType2.getValue());
            }
            abstractInstallGuideFragmentA.setArguments(bundle);
        }
        abstractInstallGuideFragmentA.Ad(this.f20581r);
        this.f20581r = false;
        getSupportFragmentManager().beginTransaction().add(i.content, abstractInstallGuideFragmentA, "SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void wh() {
        h hVarB = this.f10589a.i().b();
        if (t.f(this)) {
            hVarB.n(this, this.f20583v, f20576w);
        } else {
            hVarB.j(this, q.AppDialogAlert).sd(this, "TAG_REQUEST_LOCATION_SETTINGS");
        }
    }

    private void yh() {
        if (getIntent().getExtras() != null) {
            if (getIntent().getExtras().containsKey("SoftAPSetupActivity.EXTRA_DEVICE_TYPE")) {
                this.f20578o = DeviceType.valueOf(getIntent().getExtras().getString("SoftAPSetupActivity.EXTRA_DEVICE_TYPE"));
            }
            if (getIntent().getExtras().containsKey("SoftAPSetupActivity.EXTRA_START_CONFIG")) {
                this.f20581r = getIntent().getExtras().getBoolean("SoftAPSetupActivity.EXTRA_START_CONFIG");
            }
            if (getIntent().getExtras().containsKey("SoftAPSetupActivity.EXTRA_ADD_DEVICE_VIEW_TYPE")) {
                this.f20579p = AddDeviceViewType.fromValue(getIntent().getExtras().getString("SoftAPSetupActivity.EXTRA_ADD_DEVICE_VIEW_TYPE"));
            }
            if (getIntent().getExtras().containsKey("SoftAPSetupActivity.EXTRA_DEVICE_MODEL")) {
                this.f20577k = getIntent().getExtras().getString("SoftAPSetupActivity.EXTRA_DEVICE_MODEL");
            }
        }
    }

    @Override // um.b
    public void Dd() {
        r.a("SoftAPSetupActivity", "on device setup");
        h hVarB = this.f10589a.i().b();
        if (hVarB.k()) {
            if (hVarB.g()) {
                Fh();
                return;
            } else {
                wh();
                return;
            }
        }
        int i11 = p.alert_location_allow_permission_configure_message;
        Object[] objArr = new Object[1];
        DeviceType deviceType = this.f20578o;
        objArr[0] = deviceType == null ? "" : deviceType.getDisplayString(this);
        f.c("android.permission.ACCESS_FINE_LOCATION").h(this).j(getString(i11, objArr)).k(getResources().getString(p.alert_location_allow_permission_title)).i(new a()).f();
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void G5() {
        Lh("SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void H() {
        fh("SoftAPSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    public void Kh(boolean z11) {
        this.f20582s = z11;
    }

    public void Lh(String str, Bundle bundle) {
        r.e("SoftAPSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("SoftAPSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT") ? Eh() : str.equals("SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT") ? Ah(false) : str.equals("SoftAPSetupActivity.TAG_CHOOSE_NEW_DEVICE_FRAGMENT") ? Bh() : str.equals("SoftAPSetupActivity.TAG_PROGRESS_FRAGMENT") ? Dh() : str.equals("SoftAPSetupActivity.TAG_MANUAL_CONNECT_FRAGMENT") ? Ch() : null, str, bundle);
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void M0(boolean z11) {
        if (z11 && Ih()) {
            Dh().je();
        }
        Lh("SoftAPSetupActivity.TAG_PROGRESS_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void Q9() {
        Lh("SoftAPSetupActivity.TAG_CHOOSE_NEW_DEVICE_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void S2() {
        r.b("SoftAPSetupActivity", "onboarding failed");
        if (Ih() || Hh()) {
            AnalyticsUtil.k(null, this.f20579p, "not_connected_to_device_wifi");
            if (((UnableToConneSPDialogFragment) getSupportFragmentManager().findFragmentByTag("UnableToConneSPDialogFragment")) == null) {
                UnableToConneSPDialogFragment unableToConneSPDialogFragment = new UnableToConneSPDialogFragment();
                if (getSupportFragmentManager() == null || !this.f10593e || isFinishing()) {
                    return;
                }
                String string = getResources().getString(p.unable_to_connect_dialog_tip_title1, this.f20578o.getDisplayString(this));
                String string2 = getResources().getString(p.smart_plug_unable_to_connect_dialog_tip_message1);
                String string3 = getResources().getString(p.smart_plug_mini_and_smart_bulb_unable_to_connect_dialog_tip_title2);
                String strJh = Jh(this.f20578o);
                unableToConneSPDialogFragment.Pc(string);
                unableToConneSPDialogFragment.Lc(string2);
                unableToConneSPDialogFragment.Tc(string3);
                unableToConneSPDialogFragment.Rc(strJh);
                unableToConneSPDialogFragment.show(getSupportFragmentManager(), "UnableToConneSPDialogFragment");
            }
        }
    }

    @Override // com.tplink.hellotp.features.setup.b
    public void T6() {
        fh("SoftAPSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        Mh(true);
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void Ug() {
        Lh("SoftAPSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT", null);
    }

    @Override // um.b
    public void Y() {
        r.a("SoftAPSetupActivity", "find device failed, try again");
        if (this.f20578o == DeviceType.SMART_ROUTER) {
            M0(true);
        } else {
            fh("SoftAPSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            ((com.tplink.hellotp.features.setup.c) this.f22603g).o1();
        }
    }

    @Override // com.tplink.hellotp.fragment.SoftAPProgressFragment.d
    public void Y5(DeviceContext deviceContext) {
        DeviceType deviceType;
        if (deviceContext == null || (deviceType = this.f20578o) == null) {
            return;
        }
        int i11 = c.f20586a[deviceType.ordinal()];
        if (i11 == 4) {
            startActivity(SRQuickSetupActivity.vh(this, deviceContext));
        } else {
            if (i11 != 6) {
                return;
            }
            startActivity(SmartREQuickSetupActivity.yh(this, this.f20580q, this.f20578o, deviceContext));
        }
    }

    @Override // com.tplink.hellotp.fragment.SelectNewDeviceFragment.b
    public void b3(APInfo aPInfo) {
        ((com.tplink.hellotp.features.setup.c) this.f22603g).v2(aPInfo);
    }

    @Override // um.b
    public void d() {
        if (this.f20578o == DeviceType.SMART_ROUTER) {
            hh();
        }
    }

    protected void m() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == f20576w) {
            if (i12 == -1) {
                r.a("SoftAPSetupActivity", "onActivityResult: Location Settings are now satisfied");
                Fh();
            } else {
                if (i12 != 0) {
                    return;
                }
                r.a("SoftAPSetupActivity", "onActivityResult: Location Settings were not changed by the user");
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (tPFragment == null) {
            m();
            return;
        }
        if (tPFragment instanceof SmartRouterManualConnectFragment) {
            Mh(true);
            return;
        }
        if (!(tPFragment instanceof AbstractInstallGuideFragment)) {
            if (tPFragment instanceof SoftAPProgressFragment) {
                return;
            }
            m();
            return;
        }
        r.e("SoftAPSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", InstallGuideFragment.class.getSimpleName() + " back pressed");
        if (((AbstractInstallGuideFragment) tPFragment).td()) {
            return;
        }
        Ph();
        m();
    }

    @Override // com.tplink.hellotp.features.setup.b
    public void onConnected() {
        if (this.f20578o == DeviceType.SMART_ROUTER) {
            M0(false);
        } else {
            M0(true);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        getSupportActionBar().hide();
        if (bundle == null) {
            vh();
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getItemId();
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // androidx.fragment.app.FragmentActivity
    protected void onResumeFragments() {
        super.onResumeFragments();
        r.e("SoftAPSetupActivity", "onResumeFragments");
        if (this.f10592d.empty() || !Gh("SoftAPSetupActivity.TAG_PROGRESS_FRAGMENT")) {
            ((com.tplink.hellotp.features.setup.c) this.f22603g).c2();
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStart() {
        super.onStart();
        r.e("SoftAPSetupActivity", "on start");
        ((com.tplink.hellotp.features.setup.c) this.f22603g).a();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onStop() {
        r.e("SoftAPSetupActivity", "on stop");
        ((com.tplink.hellotp.features.setup.c) this.f22603g).b();
        super.onStop();
    }

    @Override // com.tplink.hellotp.features.setup.d
    public void t() {
        if (this.f10593e) {
            nh(getString(p.toast_waiting), "SoftAPSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        }
    }

    @Override // um.b
    public void wf() {
        Oh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: xh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.setup.c i1() {
        yh();
        return new e(this.f20578o, this.f20577k, this, this.f10589a);
    }

    public APInfo zh() {
        return getPresenter().K2();
    }

    class b implements g {
        b() {
        }

        @Override // vm.g
        public void Z5() {
            SoftAPSetupActivity.this.Fh();
        }

        @Override // vm.g
        public void Pc() {
        }
    }
}
