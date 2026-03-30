package com.tplink.hellotp.activity;

import android.content.Intent;
import android.net.wifi.WifiManager;
import android.os.Bundle;
import android.text.TextUtils;
import android.text.format.Formatter;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment;
import com.tplink.hellotp.dialogfragment.REUnableToSetupDialogFragment;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import com.tplink.hellotp.features.setup.installguide.AbstractInstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragment;
import com.tplink.hellotp.features.setup.installguide.InstallGuideFragmentResolver;
import com.tplink.hellotp.fragment.InstallInfoFragment;
import com.tplink.hellotp.fragment.REPressConfigButtonFragment;
import com.tplink.hellotp.fragment.SetupJoinNetworkFragment;
import com.tplink.hellotp.fragment.SetupProgressFragment;
import com.tplink.hellotp.fragment.WifiDisconnectedFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.AppManagerNotification;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.t;
import com.tplink.libtpnetwork.robotnetwork.datamodel.ResetParams;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.Stack;
import org.json.JSONException;
import u7.i;
import u7.j;
import u7.p;
import u7.q;
import vm.g;
import vm.h;
import x7.f;
import x7.l;

/* JADX INFO: loaded from: classes3.dex */
public class PromiscuousSetupActivity extends RECompatTPActivity implements um.b, SetupJoinNetworkFragment.e, REPressConfigButtonFragment.b, InstallInfoFragment.b, f {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f10559p = pn.a.a();

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private APInfo f10560g = null;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WirelessBand f10561i = null;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f10562k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private g f10563o = new b();

    class a extends an.c {
        a() {
        }

        @Override // an.c
        public void b(an.b bVar) {
            super.b(bVar);
            PromiscuousSetupActivity.this.th();
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10566a;

        static {
            int[] iArr = new int[AppManagerNotification.values().length];
            f10566a = iArr;
            try {
                iArr[AppManagerNotification.ONBOARDING_REQ_ACTION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    private Fragment Ah() {
        InstallInfoFragment installInfoFragment = (InstallInfoFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_WAIT_FOR_POWER_UP_FRAGMENT");
        return installInfoFragment == null ? new InstallInfoFragment() : installInfoFragment;
    }

    private void Bh() {
        r.e("PromiscuousSetupActivity", "make onboarding request");
        org.json.b bVar = new org.json.b();
        String ipAddress = Formatter.formatIpAddress(((WifiManager) getApplicationContext().getSystemService(ResetParams.WIFI)).getConnectionInfo().getIpAddress());
        try {
            bVar.put("ONBOARD_CONFIG_FILE", this.f10562k);
            if (l.x().E(this.f10560g.getChannel())) {
                WirelessBand wirelessBand = WirelessBand.BAND_2G;
                bVar.put("ONBOARD_UPLINK_BAND", wirelessBand.toString());
                this.f10561i = wirelessBand;
            } else {
                WirelessBand wirelessBand2 = WirelessBand.BAND_5G;
                bVar.put("ONBOARD_UPLINK_BAND", wirelessBand2.toString());
                this.f10561i = wirelessBand2;
            }
            String string = (this.f10560g.getEncryption() == null ? EncryptionCrypto.NONE : this.f10560g.getEncryption()).toString();
            bVar.put("ssid", this.f10560g.getSSID());
            bVar.put("bssid", this.f10560g.getBSSID());
            bVar.put("passphrase", this.f10560g.getPassphrase());
            bVar.put("security", this.f10560g.getSecurityOnboardingString());
            bVar.put("encryption", string);
            bVar.put("channel", this.f10560g.getChannel());
            bVar.put(RtspHeaders.Values.PORT, 9658);
            bVar.put("ip_address", ipAddress);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        r.e("PromiscuousSetupActivity", "onboarding data: " + bVar.toString());
        this.f10589a.k().g(bVar.toString());
    }

    private void Ch(String str) {
        r.e("PromiscuousSetupActivity", "saveOnboardInfo: " + str);
        try {
            org.json.b bVar = new org.json.b(str);
            org.json.b bVar2 = this.f10589a.l().f21718s;
            String strOptString = bVar.optString("W2.4G Mac");
            String strOptString2 = bVar.optString("W5G Mac");
            bVar2.put("KEY_DEVICE_NAME", "My Extender");
            if (this.f10589a.k().getObBand() == WirelessBand.BAND_5G) {
                APInfo wireless5 = this.f10589a.k().getOBHostInfo().getWireless5();
                this.f10589a.l().setPendingDownlink5G(wireless5);
                this.f10589a.l().f21717r.put("KEY_UPLINK_5G_SSID", wireless5.getSSID());
            } else {
                APInfo wireless24 = this.f10589a.k().getOBHostInfo().getWireless24();
                this.f10589a.l().setPendingDownlink2G(wireless24);
                this.f10589a.l().f21717r.put("KEY_UPLINK_2G_SSID", wireless24.getSSID());
            }
            if (!TextUtils.isEmpty(strOptString)) {
                bVar2.put("KEY_DOWNLINK_2G_BSSID", strOptString);
            }
            if (TextUtils.isEmpty(strOptString2)) {
                return;
            }
            bVar2.put("KEY_DOWNLINK_5G_BSSID", strOptString2);
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
    }

    private void Eh() {
        if (((InstallFailedDialogFragment) getSupportFragmentManager().findFragmentByTag("InstallFailedDialogFragment")) == null) {
            InstallFailedDialogFragment installFailedDialogFragment = new InstallFailedDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InstallFailedDialogFragment.ARGS_TITLE", getString(p.re_install_fail_title));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE1", getString(p.re_install_fail_desc1));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE2", getString(p.re_install_fail_desc2));
            if (getSupportFragmentManager() == null || installFailedDialogFragment.isVisible() || isFinishing()) {
                return;
            }
            installFailedDialogFragment.setArguments(bundle);
            installFailedDialogFragment.setCancelable(false);
            installFailedDialogFragment.show(getSupportFragmentManager(), "InstallFailedDialogFragment");
        }
    }

    private void Fh() {
        if (((REUnableToSetupDialogFragment) getSupportFragmentManager().findFragmentByTag("REUnableToSetupDialogFragment")) == null) {
            REUnableToSetupDialogFragment rEUnableToSetupDialogFragment = new REUnableToSetupDialogFragment();
            if (getSupportFragmentManager() == null || rEUnableToSetupDialogFragment.isVisible() || isFinishing()) {
                return;
            }
            rEUnableToSetupDialogFragment.setCancelable(false);
            if (this.f10561i == WirelessBand.BAND_2G) {
                rEUnableToSetupDialogFragment.Tc();
            } else {
                rEUnableToSetupDialogFragment.Uc();
            }
            rEUnableToSetupDialogFragment.show(getSupportFragmentManager(), "REUnableToSetupDialogFragment");
        }
    }

    private void Gh() {
        r.e("PromiscuousSetupActivity", "start onboarding countdown");
        this.f10589a.k().m(cn.f.f2102m.intValue());
    }

    private void R9() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        AbstractInstallGuideFragment abstractInstallGuideFragmentWh = wh();
        this.f10592d.push(new TPActivity.e("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null));
        fragmentTransactionBeginTransaction.add(i.content, abstractInstallGuideFragmentWh, "PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT").commit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void th() {
        h hVarB = this.f10589a.i().b();
        if (t.f(this)) {
            hVarB.n(this, this.f10563o, f10559p);
        } else {
            hVarB.j(this, q.AppDialogAlert).sd(this, "TAG_REQUEST_LOCATION_SETTINGS");
        }
    }

    private void uh(boolean z11) {
        String str;
        Fragment fragmentFindFragmentByTag;
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (fragmentFindFragmentById != null) {
            if ((fragmentFindFragmentById instanceof InstallGuideFragment) || (fragmentFindFragmentById instanceof WifiDisconnectedFragment)) {
                if (z11) {
                    l.x().S(this);
                    str = "PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT";
                    fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT");
                    if (fragmentFindFragmentByTag == null) {
                        fragmentFindFragmentByTag = wh();
                    }
                } else {
                    l.x().g(this);
                    str = "PromiscuousSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT";
                    fragmentFindFragmentByTag = getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT");
                    if (fragmentFindFragmentByTag == null) {
                        fragmentFindFragmentByTag = WifiDisconnectedFragment.td(DeviceType.RANGE_EXTENDER.ordinal());
                    }
                }
                ih(fragmentFindFragmentByTag, str, null);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        Dh("PromiscuousSetupActivity.TAG_JOIN_NETWORK_FRAGMENT", null);
    }

    private AbstractInstallGuideFragment wh() {
        AbstractInstallGuideFragment abstractInstallGuideFragmentA = (AbstractInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT");
        if (abstractInstallGuideFragmentA == null) {
            abstractInstallGuideFragmentA = InstallGuideFragmentResolver.a(DeviceType.RANGE_EXTENDER);
        }
        Bundle arguments = abstractInstallGuideFragmentA.getArguments();
        if (arguments != null) {
            arguments.putSerializable("InstallGuideFragment_deviceType", DeviceType.RANGE_EXTENDER);
        } else {
            Bundle bundle = new Bundle();
            bundle.putSerializable("InstallGuideFragment_deviceType", DeviceType.RANGE_EXTENDER);
            abstractInstallGuideFragmentA.setArguments(bundle);
        }
        return abstractInstallGuideFragmentA;
    }

    private REPressConfigButtonFragment xh() {
        REPressConfigButtonFragment rEPressConfigButtonFragment = (REPressConfigButtonFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_PRESS_CONFIG_BUTTON_FRAGMENT");
        return rEPressConfigButtonFragment == null ? new REPressConfigButtonFragment() : rEPressConfigButtonFragment;
    }

    private SetupJoinNetworkFragment yh() {
        SetupJoinNetworkFragment setupJoinNetworkFragment = (SetupJoinNetworkFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_JOIN_NETWORK_FRAGMENT");
        return setupJoinNetworkFragment == null ? new SetupJoinNetworkFragment() : setupJoinNetworkFragment;
    }

    private SetupProgressFragment zh() {
        SetupProgressFragment setupProgressFragment = (SetupProgressFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_SETUP_PROGRESS_FRAGMENT");
        if (setupProgressFragment == null) {
            setupProgressFragment = new SetupProgressFragment();
        }
        setupProgressFragment.ud(getString(p.re_install_configuring_title));
        setupProgressFragment.td(getString(p.re_reconfig_progress_desc));
        return setupProgressFragment;
    }

    @Override // um.b
    public void Dd() {
        h hVarB = this.f10589a.i().b();
        if (!hVarB.k()) {
            an.f.c("android.permission.ACCESS_FINE_LOCATION").h(this).j(getString(p.alert_location_allow_permission_configure_message, DeviceType.RANGE_EXTENDER.getDisplayString(this))).k(getResources().getString(p.alert_location_allow_permission_title)).i(new a()).f();
        } else if (hVarB.g()) {
            vh();
        } else {
            th();
        }
    }

    public void Dh(String str, Bundle bundle) {
        r.e("PromiscuousSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        invalidateOptionsMenu();
        ih(str.equals("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT") ? wh() : str.equals("PromiscuousSetupActivity.TAG_JOIN_NETWORK_FRAGMENT") ? yh() : str.equals("PromiscuousSetupActivity.TAG_PRESS_CONFIG_BUTTON_FRAGMENT") ? xh() : str.equals("PromiscuousSetupActivity.TAG_SETUP_PROGRESS_FRAGMENT") ? zh() : str.equalsIgnoreCase("PromiscuousSetupActivity.TAG_WAIT_FOR_POWER_UP_FRAGMENT") ? Ah() : null, str, bundle);
    }

    @Override // com.tplink.hellotp.fragment.REPressConfigButtonFragment.b
    public void Ed() {
        Dh("PromiscuousSetupActivity.TAG_SETUP_PROGRESS_FRAGMENT", null);
        Gh();
    }

    @Override // um.b
    public void Y() {
        this.f10592d.empty();
        this.f10592d.push(new TPActivity.e("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT", null));
        Dh("PromiscuousSetupActivity.TAG_JOIN_NETWORK_FRAGMENT", null);
    }

    @Override // um.b
    public void d() {
        r.e("PromiscuousSetupActivity", "onExit");
        Eh();
    }

    @Override // com.tplink.hellotp.fragment.InstallInfoFragment.b
    public void j() {
        r.e("PromiscuousSetupActivity", "onNext");
        if (this.f10592d.peek().f10597a.equals("PromiscuousSetupActivity.TAG_WAIT_FOR_POWER_UP_FRAGMENT")) {
            Dh("PromiscuousSetupActivity.TAG_PRESS_CONFIG_BUTTON_FRAGMENT", null);
            Bh();
        }
    }

    protected void m() {
        finish();
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        if (i11 == f10559p) {
            if (i12 == -1) {
                r.a("PromiscuousSetupActivity", "onActivityResult: Location Settings are now satisfied");
                vh();
            } else {
                if (i12 != 0) {
                    return;
                }
                r.a("PromiscuousSetupActivity", "onActivityResult: Location Settings were not changed by the user");
            }
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("PromiscuousSetupActivity", "onBackPressed");
        Stack<TPActivity.e> stack = this.f10592d;
        if (stack == null || stack.isEmpty()) {
            return;
        }
        String str = this.f10592d.peek().f10597a;
        r.e("PromiscuousSetupActivity", "popping page stack: " + str);
        if (str.equals("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT")) {
            if (((InstallGuideFragment) getSupportFragmentManager().findFragmentByTag("PromiscuousSetupActivity.TAG_INSTALL_GUIDE_FRAGMENT")).td()) {
                return;
            }
            m();
        } else {
            if (str.equals("PromiscuousSetupActivity.TAG_SETUP_PROGRESS_FRAGMENT")) {
                return;
            }
            if (str.equals("PromiscuousSetupActivity.TAG_WIFI_DISCONNECTED_FRAGMENT")) {
                m();
                return;
            }
            Stack<TPActivity.e> stack2 = this.f10592d;
            stack2.remove(stack2.pop());
            TPActivity.e eVarPop = this.f10592d.pop();
            Dh(eVarPop.f10597a, eVarPop.f10598b);
        }
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        if (bundle == null) {
            R9();
        }
        if (getIntent().getExtras() != null) {
            this.f10562k = getIntent().getExtras().getString("PromiscuousSetupActivity.ARGS_CONFIG_FILE_TAG");
        }
    }

    public void onEventMainThread(cn.c cVar) {
        AppManagerNotification appManagerNotification = cVar.f2081a;
        StatusType statusType = cVar.f2082b;
        String str = cVar.f2083c;
        r.e("PromiscuousSetupActivity", "onEventMainThread: " + appManagerNotification.toString());
        if (c.f10566a[appManagerNotification.ordinal()] != 1) {
            return;
        }
        if (statusType != StatusType.SUCCESS) {
            r.a("PromiscuousSetupActivity", "onboarding failed");
            Fh();
        } else {
            r.a("PromiscuousSetupActivity", "onboarding success");
            Ch(str);
            startActivity(new Intent(this, (Class<?>) REQuickSetupActivity.class));
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onResume() {
        r.e("PromiscuousSetupActivity", "on resume");
        super.onResume();
        uh(l.x().F(this));
    }

    @Override // com.tplink.hellotp.fragment.SetupJoinNetworkFragment.e
    public void v5(APInfo aPInfo, WirelessBand wirelessBand) {
        r.a("PromiscuousSetupActivity", "onOBInfoReceived: " + aPInfo.getSSID() + ", band: " + wirelessBand);
        this.f10560g = aPInfo;
        this.f10561i = wirelessBand;
        Bundle bundle = new Bundle();
        bundle.putString("InstallInfoFragment.ARGS_TITLE", getString(p.re_install_wait_power_up_title));
        bundle.putString("InstallInfoFragment.ARGS_MESSAGE", getString(p.re_install_wait_power_up_desc));
        bundle.putInt("InstallInfoFragment.ARGS_RES_ID", u7.h.graphic_powerup);
        Dh("PromiscuousSetupActivity.TAG_WAIT_FOR_POWER_UP_FRAGMENT", bundle);
    }

    @Override // x7.f
    public void y3(String str) {
        r.a("PromiscuousSetupActivity", "onWifiStatusChanged: " + str);
        if (str.equals("Connected") || str.equals("Disconnected")) {
            uh(l.x().F(this));
        }
    }

    @Override // x7.f
    public void Rf(String str) {
    }

    class b implements g {
        b() {
        }

        @Override // vm.g
        public void Z5() {
            PromiscuousSetupActivity.this.vh();
        }

        @Override // vm.g
        public void Pc() {
        }
    }

    @Override // um.b
    public void wf() {
    }
}
