package com.tplink.hellotp.features.setup.smartre;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.Toast;
import androidx.annotation.NonNull;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment;
import com.tplink.hellotp.features.setup.AbstractQuickSetupActivity;
import com.tplink.hellotp.features.setup.SoftAPSetupActivity;
import com.tplink.hellotp.features.setup.UnsecuredNetworkFragment;
import com.tplink.hellotp.features.setup.quicksetup.NoWifiDetectedFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupChangeAliasFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupDeviceConfiguredFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupSetPasswordFragment;
import com.tplink.hellotp.features.setup.smartre.RESetupSuccessFragment;
import com.tplink.hellotp.features.setup.smartre.SmartREQuickSetupPresenter;
import com.tplink.hellotp.fragment.ConnectToYourWifiFragment;
import com.tplink.hellotp.fragment.MoveDeviceDialogFragment;
import com.tplink.hellotp.fragment.SetupProgressFragment;
import com.tplink.hellotp.fragment.TPFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.HostAP;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.util.r;
import com.tplink.hellotp.util.u;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplink.smarthome.CustomizeIconFragment;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.common.DeviceState;
import java.util.List;
import java.util.Stack;
import u7.i;
import u7.j;
import u7.p;
import vm.h;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREQuickSetupActivity extends AbstractQuickSetupActivity<com.tplink.hellotp.features.setup.smartre.b, com.tplink.hellotp.features.setup.smartre.a> implements com.tplink.hellotp.features.setup.smartre.b, jm.a, NoWifiDetectedFragment.d, um.b, MoveDeviceDialogFragment.b, QuickSetupChangeAliasFragment.d, CustomizeIconFragment.g, RESetupSuccessFragment.d {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private String f21055q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceType f21056r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private DeviceContext f21057s;

    class a implements CheckYourRouterDialogFragment.c {
        a() {
        }

        @Override // com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment.c
        public void w() {
            ((com.tplink.hellotp.features.setup.smartre.a) SmartREQuickSetupActivity.this.getPresenter()).l8(true);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREQuickSetupActivity.this.Xh("ChangeLabelFragment", null);
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            w00.a.i(SmartREQuickSetupActivity.this);
        }
    }

    private ConnectToYourWifiFragment Ah() {
        ConnectToYourWifiFragment connectToYourWifiFragment = (ConnectToYourWifiFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_CONNECT_TO_YOUR_WIFI_FRAGMENT");
        return connectToYourWifiFragment == null ? new ConnectToYourWifiFragment() : connectToYourWifiFragment;
    }

    private CustomizeIconFragment Bh() {
        CustomizeIconFragment customizeIconFragment = (CustomizeIconFragment) getSupportFragmentManager().findFragmentByTag(CustomizeIconFragment.H);
        return customizeIconFragment == null ? CustomizeIconFragment.fe(this.f21056r) : customizeIconFragment;
    }

    private QuickSetupDeviceConfiguredFragment Ch() {
        QuickSetupDeviceConfiguredFragment quickSetupDeviceConfiguredFragment = (QuickSetupDeviceConfiguredFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_DEVICE_CONFIGURED_FRAGMENT");
        return quickSetupDeviceConfiguredFragment == null ? QuickSetupDeviceConfiguredFragment.Sd(Dh(), this.f21056r) : quickSetupDeviceConfiguredFragment;
    }

    private NoWifiDetectedFragment Eh() {
        NoWifiDetectedFragment noWifiDetectedFragment = (NoWifiDetectedFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_NO_WIFI_DETECTED_FRAGMENT");
        return noWifiDetectedFragment == null ? new NoWifiDetectedFragment() : noWifiDetectedFragment;
    }

    private QuickSetupSetPasswordFragment Jh() {
        QuickSetupSetPasswordFragment quickSetupSetPasswordFragment = (QuickSetupSetPasswordFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT");
        return quickSetupSetPasswordFragment == null ? QuickSetupSetPasswordFragment.fe(Dh(), DeviceType.EXTENDER_SMART_PLUG) : quickSetupSetPasswordFragment;
    }

    private QuickSetupNetWorkListFragment Kh() {
        QuickSetupNetWorkListFragment quickSetupNetWorkListFragment = (QuickSetupNetWorkListFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_NETWORK_LIST");
        return quickSetupNetWorkListFragment == null ? new QuickSetupNetWorkListFragment() : quickSetupNetWorkListFragment;
    }

    private SetupProgressFragment Lh() {
        SetupProgressFragment setupProgressFragment = (SetupProgressFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_PROGRESS_FRAGMENT");
        if (setupProgressFragment == null) {
            setupProgressFragment = new SetupProgressFragment();
        }
        setupProgressFragment.ud(getString(p.almost_done_title));
        setupProgressFragment.td(getString(p.almost_done_config_message, getString(p.wifi_extender)));
        return setupProgressFragment;
    }

    private RESetupSuccessFragment Mh() {
        RESetupSuccessFragment rESetupSuccessFragment = (RESetupSuccessFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_SUCCESS_FRAGMENT");
        return rESetupSuccessFragment == null ? new RESetupSuccessFragment() : rESetupSuccessFragment;
    }

    private SetupWifiInfoFragment Nh() {
        SetupWifiInfoFragment setupWifiInfoFragment = (SetupWifiInfoFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT");
        return setupWifiInfoFragment == null ? new SetupWifiInfoFragment() : setupWifiInfoFragment;
    }

    private UnsecuredNetworkFragment Oh() {
        UnsecuredNetworkFragment unsecuredNetworkFragment = (UnsecuredNetworkFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_UNSECURED_NETWORK_FRAGMENT");
        return unsecuredNetworkFragment == null ? new UnsecuredNetworkFragment() : unsecuredNetworkFragment;
    }

    private void Ph() {
        if (!wh()) {
            Toast.makeText(this, "Unexpected Error, Please try again later", 0).show();
            w00.a.i(this);
        } else {
            nh(getString(p.toast_processing), "SmartREQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).j1(j7.c.a());
            Sh(false);
        }
    }

    private static String Th(DeviceContext deviceContext) {
        try {
            return new com.google.gson.c().d(DeviceState.class, DeviceState.DeviceStateSerializer.class.newInstance()).b().u(deviceContext);
        } catch (IllegalAccessException e11) {
            r.c("REQuickSetupActivity", "Failed to serialize DeviceContext", e11);
            return "";
        } catch (InstantiationException e12) {
            r.c("REQuickSetupActivity", "Failed to serialize DeviceContext", e12);
            return "";
        }
    }

    private boolean wh() {
        return this.f21057s != null;
    }

    public static Intent yh(Context context, String str, DeviceType deviceType, DeviceContext deviceContext) {
        Intent intent = new Intent(context, (Class<?>) SmartREQuickSetupActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("SmartREQuickSetupActivity.EXTRA_SAVED_SSID", str);
        }
        if (deviceType != null) {
            intent.putExtra(AbstractQuickSetupActivity.f20570p, deviceType);
        }
        if (deviceContext != null) {
            intent.putExtra("SmartREQuickSetupActivity.EXTRA_DEVICE_CONTEXT", Th(deviceContext));
        }
        return intent;
    }

    private QuickSetupChangeAliasFragment zh() {
        QuickSetupChangeAliasFragment quickSetupChangeAliasFragmentWd = QuickSetupChangeAliasFragment.Wd(Dh(), this.f21056r);
        return quickSetupChangeAliasFragmentWd == null ? new QuickSetupChangeAliasFragment() : quickSetupChangeAliasFragmentWd;
    }

    public DeviceContextImpl Dh() {
        return ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).getDeviceContext();
    }

    @Override // com.tplink.hellotp.fragment.MoveDeviceDialogFragment.b
    public void E() {
        w00.a.i(this);
    }

    public boolean Fh() {
        return ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).B0();
    }

    public AccessPoint Gh() {
        return ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).E1();
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void H() {
        fh("SmartREQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // jm.a
    public void H5(AccessPoint accessPoint) {
        Vh(accessPoint);
    }

    public boolean Hh() {
        return ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).i6();
    }

    public AccessPoint Ih() {
        return ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).n8();
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void M1(List<HostAP> list, WirelessBand wirelessBand) {
        Bundle bundle = new Bundle();
        bundle.putString("QuickSetupNetWorkListFragment.ARG_DEVICE_TYPE", this.f21056r.name());
        bundle.putString("QuickSetupNetWorkListFragment.TAG_CURRENT_SSID", this.f21055q);
        bundle.putString("QuickSetupNetWorkListFragment.ARG_LIST_TYPE", QuickSetupNetWorkListFragment.ListType.HOST_AP_LIST.name());
        bundle.putString("QuickSetupNetWorkListFragment.ARG_WIRELESS_BAND", wirelessBand.name());
        bundle.putInt("num", list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            bundle.putSerializable(String.valueOf(i11), list.get(i11));
        }
        Xh("SmartREQuickSetupActivity.TAG_NETWORK_LIST", bundle);
    }

    @Override // com.tplink.hellotp.features.setup.quicksetup.QuickSetupChangeAliasFragment.d
    public void P9() {
        Xh(CustomizeIconFragment.H, null);
    }

    public void Qh(boolean z11) {
        if (((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).V2()) {
            ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).n3();
        } else {
            ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).N2(z11);
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void R9() {
        fh("SmartREQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (this.f10593e) {
            if (((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).H5()) {
                Xh("SmartREQuickSetupActivity.TAG_DEVICE_CONFIGURED_FRAGMENT", null);
            } else {
                Xh("SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT", null);
            }
        }
    }

    public void Rh(WirelessBand wirelessBand) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).k(wirelessBand);
    }

    public void Sh(boolean z11) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).l8(z11);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void U(String str) {
        nh(str, "SmartREQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // com.tplink.hellotp.features.setup.quicksetup.QuickSetupChangeAliasFragment.d
    public void U6() {
        Wh();
    }

    public void Uh(AccessPoint accessPoint) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).j7(accessPoint);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void V3(AccessPoint accessPoint, AccessPoint accessPoint2, boolean z11, boolean z12, boolean z13) {
        this.f10592d.clear();
        this.f10592d.add(new TPActivity.e("SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT", null));
        Bundle bundle = new Bundle();
        bundle.putSerializable("SetupWifiInfoFragment.ARG_SELECTED_2G_NETWORK", accessPoint);
        bundle.putSerializable("SetupWifiInfoFragment.ARG_SELECTED_5G_NETWORK", accessPoint2);
        bundle.putBoolean("SetupWifiInfoFragmentis5G.ARG_IS_2G_MANUAL", z11);
        bundle.putBoolean("SetupWifiInfoFragmentis5G.ARG_IS_5G_MANUAL", z12);
        bundle.putBoolean("SetupWifiInfoFragmentis5G.ARG_IS_From_5G", z13);
        Xh("SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT", bundle);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void V4(SmartREQuickSetupPresenter.SuccessType successType, String str, String str2) {
        h hVarB = this.f10589a.i().b();
        hVarB.q();
        hVarB.s().d().b();
        if (!this.f10593e) {
            r.b("REQuickSetupActivity", "unable to show re setup success - activity not running");
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putString("RESetupSuccessDialogFragment.ARG_SUCCESS_TYPE", successType.name());
        bundle.putString("RESetupSuccessDialogFragment.ARG_2G_SSID", str);
        bundle.putString("RESetupSuccessDialogFragment.ARG_5G_SSID", str2);
        Xh("SmartREQuickSetupActivity.TAG_SUCCESS_FRAGMENT", bundle);
    }

    @Override // com.tplink.smarthome.CustomizeIconFragment.g
    public void Va() {
        w00.a.i(this);
    }

    @Override // jm.a
    public void Ve(AccessPoint accessPoint) {
        Uh(accessPoint);
    }

    public void Vh(AccessPoint accessPoint) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).f0(accessPoint);
    }

    public void Wh() {
        DoubleChoiceDialogFragment doubleChoiceDialogFragment = (DoubleChoiceDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_CUSTOMIZE_PLUG_DIALOG");
        if (doubleChoiceDialogFragment == null) {
            doubleChoiceDialogFragment = new DoubleChoiceDialogFragment();
        }
        try {
            if (!doubleChoiceDialogFragment.isAdded()) {
                doubleChoiceDialogFragment.show(getSupportFragmentManager(), "SmartREQuickSetupActivity.TAG_CUSTOMIZE_PLUG_DIALOG");
                getSupportFragmentManager().executePendingTransactions();
            }
            doubleChoiceDialogFragment.kd(u7.h.icon_socket_64);
            doubleChoiceDialogFragment.yd(getString(p.customize_plug_dialog_title));
            doubleChoiceDialogFragment.rd(SSLClient.WHITE_SPACE);
            doubleChoiceDialogFragment.ud(getString(p.customize_plug_dialog_text));
            doubleChoiceDialogFragment.sd(getString(p.button_exit_setup));
            doubleChoiceDialogFragment.qd(getString(p.button_customize_uppercase));
            doubleChoiceDialogFragment.pd(new b());
            doubleChoiceDialogFragment.td(new c());
        } catch (Exception e11) {
            e11.printStackTrace();
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.InstallationFailedDialogFragment.b
    public void Xf() {
        Intent intent = new Intent(this, (Class<?>) SoftAPSetupActivity.class);
        intent.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", this.f21056r.toString());
        intent.putExtra("SoftAPSetupActivity.EXTRA_START_CONFIG", true);
        startActivity(intent);
        finish();
    }

    public void Xh(String str, Bundle bundle) {
        r.e("REQuickSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("SmartREQuickSetupActivity.TAG_DEVICE_CONFIGURED_FRAGMENT") ? Ch() : str.equals("SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT") ? Jh() : str.equals("SmartREQuickSetupActivity.TAG_SETUP_WIFI_INFO_FRAGMENT") ? Nh() : str.equals("SmartREQuickSetupActivity.TAG_NO_WIFI_DETECTED_FRAGMENT") ? Eh() : str.equals("SmartREQuickSetupActivity.TAG_NETWORK_LIST") ? Kh() : str.equals("ChangeLabelFragment") ? zh() : str.equals(CustomizeIconFragment.H) ? Bh() : str.equals("SmartREQuickSetupActivity.TAG_PROGRESS_FRAGMENT") ? Lh() : str.equals("SmartREQuickSetupActivity.TAG_SUCCESS_FRAGMENT") ? Mh() : str.equals("SmartREQuickSetupActivity.TAG_CONNECT_TO_YOUR_WIFI_FRAGMENT") ? Ah() : str.equals("SmartREQuickSetupActivity.TAG_UNSECURED_NETWORK_FRAGMENT") ? Oh() : null, str, bundle);
    }

    @Override // um.b
    public void Y() {
        Intent intent = new Intent(this, (Class<?>) SoftAPSetupActivity.class);
        intent.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", DeviceType.EXTENDER_SMART_PLUG.toString());
        intent.putExtra("SoftAPSetupActivity.EXTRA_START_CONFIG", true);
        startActivity(intent);
        finish();
    }

    public void Yh() {
        Xh("SmartREQuickSetupActivity.TAG_PROGRESS_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void c1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("NoWifiDetectedFragment.TAG_FRAGMENT_SRC", str);
        bundle.putString("NoWifiDetectedFragment.EXTRA_TEXT", getString(p.wifi_not_detected_extend_message));
        Xh("SmartREQuickSetupActivity.TAG_NO_WIFI_DETECTED_FRAGMENT", bundle);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.RESetupSuccessFragment.d
    public void dc(WirelessBand wirelessBand) {
        startActivity(SmartREReconfigActivity.xh(this, ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).getDeviceContext().getDeviceId(), this.f21056r, wirelessBand));
        finish();
    }

    @Override // com.tplink.hellotp.features.setup.quicksetup.NoWifiDetectedFragment.d
    public void f() {
        CheckYourRouterDialogFragment.Vc(this.f21056r, new a()).show(getSupportFragmentManager(), "CheckYourRouterDialogFragment");
    }

    @Override // com.tplink.hellotp.activity.TPActivity
    public void fh(String str) {
        if (this.f10593e) {
            u.a(getSupportFragmentManager(), str);
        }
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void i7(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("ConnectToYourWifiFragment.ARG_SSID", str);
        if (Dh() != null) {
            bundle.putString("ConnectToYourWifiFragment.ARG_DEVICE", Utils.A0(Dh()));
        }
        Xh("SmartREQuickSetupActivity.TAG_CONNECT_TO_YOUR_WIFI_FRAGMENT", bundle);
    }

    @Override // com.tplink.hellotp.features.setup.quicksetup.NoWifiDetectedFragment.d
    public void l6(String str) {
        if (str != null) {
            U(getString(p.scanning_for_networks));
            ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).l8(true);
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity
    public void nh(String str, String str2) {
        if (this.f10593e) {
            u.b(this, getSupportFragmentManager(), str, str2);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("REQuickSetupActivity", "onBackPressed");
        TPFragment tPFragment = (TPFragment) getSupportFragmentManager().findFragmentById(i.content);
        if (this.f10592d.size() <= 1 || (tPFragment instanceof SetupProgressFragment)) {
            r.e("REQuickSetupActivity", "don't allow back if one page left");
            return;
        }
        if (this.f10592d.isEmpty()) {
            return;
        }
        r.e("REQuickSetupActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        Xh(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.features.setup.AbstractQuickSetupActivity, com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        uh("SmartREQuickSetupActivity.TAG_DEVICE_CONFIGURED_FRAGMENT", "SmartREQuickSetupActivity.TAG_SET_PASSWORD_FRAGMENT");
        Ph();
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (menuItem.getItemId() == 16908332) {
            onBackPressed();
        }
        return super.onOptionsItemSelected(menuItem);
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onPause() {
        super.onPause();
        this.f10589a.c().getDiscoveryManager().D();
    }

    @Override // com.tplink.hellotp.fragment.MoveDeviceDialogFragment.b
    public void pe() {
        Intent intent = new Intent(this, (Class<?>) SoftAPSetupActivity.class);
        intent.putExtra("SoftAPSetupActivity.EXTRA_START_CONFIG", true);
        intent.putExtra("SoftAPSetupActivity.EXTRA_DEVICE_TYPE", this.f21056r.name());
        startActivity(intent);
        finish();
    }

    @Override // jm.a
    public void qc(boolean z11) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).Q1(z11);
    }

    @Override // jm.a
    public void rd(boolean z11) {
        ((com.tplink.hellotp.features.setup.smartre.a) getPresenter()).d5(z11);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.RESetupSuccessFragment.d
    public void s2() {
        Wh();
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: xh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.setup.smartre.a i1() {
        if (getIntent().getExtras() != null) {
            this.f21055q = getIntent().getExtras().getString("SmartREQuickSetupActivity.EXTRA_SAVED_SSID");
            this.f21056r = (DeviceType) getIntent().getExtras().getSerializable(AbstractQuickSetupActivity.f20570p);
            String stringExtra = getIntent().getStringExtra("SmartREQuickSetupActivity.EXTRA_DEVICE_CONTEXT");
            if (!TextUtils.isEmpty(stringExtra)) {
                DeviceContext deviceContext = (DeviceContext) JsonUtils.c(stringExtra, DeviceContextImpl.class);
                this.f21057s = deviceContext;
                if (deviceContext != null) {
                    ((DeviceContextImpl) deviceContext).setUsername("admin");
                    ((DeviceContextImpl) this.f21057s).setPassword("admin");
                }
            }
        }
        return new SmartREQuickSetupPresenter(this.f10589a, getApplicationContext(), this.f21057s, this.f21055q);
    }

    @Override // com.tplink.hellotp.features.setup.smartre.b
    public void z() {
        InstallFailedDialogFragment.Wc(this, getString(p.re_setup_failed_title), getString(p.installation_failed_text), getString(p.installation_failed_sub_text, getString(p.wifi_extender)), getString(p.installation_start_over)).show(getSupportFragmentManager(), "InstallFailedDialogFragment");
    }

    @Override // um.b
    public void Dd() {
    }

    @Override // um.b
    public void d() {
    }

    @Override // um.b
    public void wf() {
    }
}
