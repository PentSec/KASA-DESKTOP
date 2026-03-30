package com.tplink.hellotp.features.setup.smartre;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.CheckYourRouterDialogFragment;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment;
import com.tplink.hellotp.dialogfragment.REUnableToReconfigureDialogFragment;
import com.tplink.hellotp.dialogfragment.SetupSuccessfulDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootMoveCloserDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment;
import com.tplink.hellotp.features.locationassistant.IOTLocationAssistantActivity;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantEnum;
import com.tplink.hellotp.features.locationassistant.model.LocationAssistantModel;
import com.tplink.hellotp.features.setup.UnsecuredNetworkFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupManualSetWifiFragment;
import com.tplink.hellotp.features.setup.quicksetup.QuickSetupNetWorkListFragment;
import com.tplink.hellotp.fragment.MoveDeviceDialogFragment;
import com.tplink.hellotp.fragment.NoWifiDetectedFragment;
import com.tplink.hellotp.fragment.SetupProgressFragment;
import com.tplink.hellotp.fragment.SetupSelectNetworkFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplink.hellotp.model.HostAP;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.AccessPoint;
import com.tplinkra.iot.devices.rangeextender.impl.RangeExtenderDeviceState;
import java.util.List;
import java.util.Stack;
import jm.e;
import jm.f;
import jm.g;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class SmartREReconfigActivity extends AbstractMvpActivity<f, e> implements f, NoWifiDetectedFragment.d, SetupSelectNetworkFragment.e, SetupSuccessfulDialogFragment.b, um.b, InstallFailedDialogFragment.b, TroubleshootDualBandDialogFragment.b, TroubleshootReconfigureDialogFragment.b, TroubleshootMoveCloserDialogFragment.b, CheckYourRouterDialogFragment.c, MoveDeviceDialogFragment.b {

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private DeviceContext f21091r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private String f21092s;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private DeviceType f21093v;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private WirelessBand f21087k = WirelessBand.BAND_2G;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private APInfo f21088o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private AccessPoint f21089p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private boolean f21090q = false;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private String f21094w = "SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT";

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private String f21095x = "SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT";

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREReconfigActivity.this.Fh();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            SmartREReconfigActivity.this.finish();
        }
    }

    class c implements Runnable {
        c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartREReconfigActivity.this.getPresenter().E3(SmartREReconfigActivity.this.f21089p);
        }
    }

    class d implements Runnable {
        d() {
        }

        @Override // java.lang.Runnable
        public void run() {
            SmartREReconfigActivity.this.getPresenter().E3(SmartREReconfigActivity.this.f21089p);
        }
    }

    private QuickSetupManualSetWifiFragment Ah() {
        QuickSetupManualSetWifiFragment quickSetupManualSetWifiFragment = (QuickSetupManualSetWifiFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_MANUAL_SET_WIFI_FRAGMENT");
        return quickSetupManualSetWifiFragment == null ? QuickSetupManualSetWifiFragment.Wd(this.f21087k, this.f21091r) : quickSetupManualSetWifiFragment;
    }

    private QuickSetupNetWorkListFragment Bh() {
        QuickSetupNetWorkListFragment quickSetupNetWorkListFragment = (QuickSetupNetWorkListFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT");
        return quickSetupNetWorkListFragment == null ? new QuickSetupNetWorkListFragment() : quickSetupNetWorkListFragment;
    }

    private SetupProgressFragment Ch() {
        SetupProgressFragment setupProgressFragment = (SetupProgressFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT");
        if (setupProgressFragment == null) {
            setupProgressFragment = new SetupProgressFragment();
        }
        setupProgressFragment.ud(getString(p.range_extender_reconfigure_progress_title));
        setupProgressFragment.td(getString(p.range_extender_reconfigure_progress_message));
        return setupProgressFragment;
    }

    private SetupSelectNetworkFragment Dh() {
        SetupSelectNetworkFragment setupSelectNetworkFragment = (SetupSelectNetworkFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT");
        this.f10592d.empty();
        if (setupSelectNetworkFragment == null) {
            setupSelectNetworkFragment = new SetupSelectNetworkFragment();
        }
        setupSelectNetworkFragment.Od(getString(p.re_extending_network_title));
        setupSelectNetworkFragment.Gd(getString(p.re_extending_network_message1));
        setupSelectNetworkFragment.Sd(getString(p.re_extending_network_message2));
        setupSelectNetworkFragment.Ld(this.f21088o);
        setupSelectNetworkFragment.Ed(this.f21087k);
        return setupSelectNetworkFragment;
    }

    private UnsecuredNetworkFragment Eh() {
        UnsecuredNetworkFragment unsecuredNetworkFragment = (UnsecuredNetworkFragment) getSupportFragmentManager().findFragmentByTag("SmartREQuickSetupActivity.TAG_UNSECURED_NETWORK_FRAGMENT");
        return unsecuredNetworkFragment == null ? new UnsecuredNetworkFragment() : unsecuredNetworkFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Fh() {
        startActivity(IOTLocationAssistantActivity.ph(this, yh()));
        finish();
    }

    private void Gh() {
        U(getString(p.scanning_for_networks));
        getPresenter().G2(this.f21087k, "SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT");
    }

    private boolean Hh() {
        int iIntValue;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        int iIntValue2;
        boolean z15;
        boolean z16;
        RangeExtenderDeviceState rangeExtenderDeviceState = (RangeExtenderDeviceState) td0.b.k(this.f21091r, RangeExtenderDeviceState.class, "IOT.RANGEEXTENDER.SMARTPLUG");
        if (this.f21087k.equals(WirelessBand.BAND_2G)) {
            boolean zBooleanValue = rangeExtenderDeviceState.getEnabledUplink2G().booleanValue();
            boolean z17 = !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid2g());
            boolean zBooleanValue2 = rangeExtenderDeviceState.getConnectedUplink2G().booleanValue();
            iIntValue2 = rangeExtenderDeviceState.getRssi2G().intValue();
            z12 = zBooleanValue;
            z11 = false;
            z15 = false;
            z16 = false;
            iIntValue = 0;
            z13 = z17;
            z14 = zBooleanValue2;
        } else {
            boolean zBooleanValue3 = rangeExtenderDeviceState.getEnabledUplink5G().booleanValue();
            boolean z18 = !TextUtils.isEmpty(rangeExtenderDeviceState.getSsid5g());
            boolean zBooleanValue4 = rangeExtenderDeviceState.getConnectedUplink5G().booleanValue();
            iIntValue = rangeExtenderDeviceState.getRssi5G().intValue();
            z11 = zBooleanValue3;
            z12 = false;
            z13 = false;
            z14 = false;
            iIntValue2 = 0;
            z15 = z18;
            z16 = zBooleanValue4;
        }
        LocationAssistantEnum locationAssistantEnumA = new LocationAssistantModel(z12, z11, z13, z15, z14, z16, iIntValue2, iIntValue).a();
        return locationAssistantEnumA.equals(LocationAssistantEnum.TOO_FAR) || locationAssistantEnumA.equals(LocationAssistantEnum.TOO_CLOSE);
    }

    private void Lh() {
        DoubleChoiceDialogFragment doubleChoiceDialogFragment = (DoubleChoiceDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
        if (doubleChoiceDialogFragment == null) {
            doubleChoiceDialogFragment = new DoubleChoiceDialogFragment();
        }
        if (!doubleChoiceDialogFragment.isAdded()) {
            doubleChoiceDialogFragment.show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
            getSupportFragmentManager().executePendingTransactions();
        }
        doubleChoiceDialogFragment.yd(getString(p.re_location_assistant_bad_location_title));
        doubleChoiceDialogFragment.ud(getString(p.re_location_assistant_bad_location_message));
        doubleChoiceDialogFragment.kd(h.icon_bad_location);
        doubleChoiceDialogFragment.sd(getString(p.re_location_assistant_bad_location_button_text2));
        doubleChoiceDialogFragment.qd(getString(p.re_location_assistant_bad_location_button_text));
        doubleChoiceDialogFragment.cd();
        doubleChoiceDialogFragment.pd(new a());
        doubleChoiceDialogFragment.td(new b());
    }

    private void Mh() {
        CheckYourRouterDialogFragment checkYourRouterDialogFragment = new CheckYourRouterDialogFragment();
        checkYourRouterDialogFragment.Zc(this);
        checkYourRouterDialogFragment.show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_CHECK_ROUTER_DIALOG_FRAGMENT");
    }

    private void Oh() {
        if (((InstallFailedDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_SETUP_FAILED_DIALOG_FRAGMENT")) == null) {
            InstallFailedDialogFragment installFailedDialogFragment = new InstallFailedDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InstallFailedDialogFragment.ARGS_TITLE", getString(p.re_setup_failed_title));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE1", getString(p.re_setup_failed_message1));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE2", getString(p.re_setup_failed_message2));
            bundle.putString("InstallFailedDialogFragment.ARGS_BUTTON_TEXT", getString(p.button_home_uppercase));
            installFailedDialogFragment.setArguments(bundle);
            installFailedDialogFragment.setCancelable(false);
            installFailedDialogFragment.show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_SETUP_FAILED_DIALOG_FRAGMENT");
        }
    }

    private void Ph() {
        if (((TroubleshootDualBandDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_TROUBLESHOOT_DUAL_BAND_DIALOG_FRAGMENT")) == null) {
            new TroubleshootDualBandDialogFragment().show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_TROUBLESHOOT_DUAL_BAND_DIALOG_FRAGMENT");
        }
    }

    private void Qh() {
        if (((TroubleshootMoveCloserDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_TROUBLESHOOT_MOVE_CLOSER_DIALOG_FRAGMENT")) == null) {
            new TroubleshootMoveCloserDialogFragment().show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_TROUBLESHOOT_MOVE_CLOSER_DIALOG_FRAGMENT");
        }
    }

    private void Rh() {
        if (((TroubleshootReconfigureDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_TROUBLESHOOT_RECONFIG_DIALOG_FRAGMENT")) == null) {
            new TroubleshootReconfigureDialogFragment().show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_TROUBLESHOOT_RECONFIG_DIALOG_FRAGMENT");
        }
    }

    private void wh() {
        if (Hh()) {
            Lh();
        } else {
            finish();
        }
    }

    public static Intent xh(Context context, String str, DeviceType deviceType, WirelessBand wirelessBand) {
        Intent intent = new Intent(context, (Class<?>) SmartREReconfigActivity.class);
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("SmartREReconfigActivity.EXTRA_DEVICE_ID", str);
        }
        if (deviceType != null) {
            intent.putExtra("SmartREReconfigActivity.EXTRA_DEVICE_TYPE", deviceType);
        }
        if (wirelessBand != null) {
            intent.putExtra("SmartREReconfigActivity.EXTRA_WIRELESS_BAND", wirelessBand);
        }
        return intent;
    }

    private NoWifiDetectedFragment zh() {
        NoWifiDetectedFragment noWifiDetectedFragment = (NoWifiDetectedFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_NO_WIFI_FRAGMENT");
        if (noWifiDetectedFragment == null) {
            noWifiDetectedFragment = new NoWifiDetectedFragment();
        }
        noWifiDetectedFragment.ud(this.f21087k);
        return noWifiDetectedFragment;
    }

    @Override // com.tplink.hellotp.fragment.MoveDeviceDialogFragment.b
    public void E() {
        wh();
    }

    @Override // jm.f
    public void H() {
        super.fh("SmartREReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment.b
    public void H2() {
        wh();
    }

    public void Ih(AccessPoint accessPoint) {
        Nh("SmartREReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT", null);
        if (accessPoint != null) {
            this.f21089p = accessPoint;
            this.f21092s = accessPoint.getSsid();
            new Thread(new d()).start();
        }
    }

    @Override // com.tplink.hellotp.fragment.SetupSelectNetworkFragment.e
    public void J7() {
        getPresenter().k(this.f21087k);
    }

    public void Jh(String str) {
        this.f21094w = str;
    }

    public void Kh(String str) {
        this.f21095x = str;
    }

    @Override // com.tplink.hellotp.dialogfragment.SetupSuccessfulDialogFragment.b
    public void L1() {
        wh();
    }

    @Override // jm.f
    public void M1(List<HostAP> list, WirelessBand wirelessBand) {
        Bundle bundle = new Bundle();
        bundle.putString("QuickSetupNetWorkListFragment.ARG_DEVICE_TYPE", this.f21093v.name());
        bundle.putString("QuickSetupNetWorkListFragment.TAG_CURRENT_SSID", this.f21092s);
        bundle.putString("QuickSetupNetWorkListFragment.ARG_LIST_TYPE", QuickSetupNetWorkListFragment.ListType.HOST_AP_LIST.name());
        bundle.putString("QuickSetupNetWorkListFragment.ARG_WIRELESS_BAND", wirelessBand.name());
        bundle.putInt("num", list.size());
        for (int i11 = 0; i11 < list.size(); i11++) {
            bundle.putSerializable(String.valueOf(i11), list.get(i11));
        }
        Nh("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT", bundle);
    }

    public void Nh(String str, Bundle bundle) {
        r.e("SmartREReconfigActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT") ? Dh() : str.equals("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT") ? Bh() : str.equals("SmartREReconfigActivity.TAG_NO_WIFI_FRAGMENT") ? zh() : str.equals("SmartREReconfigActivity.TAG_MANUAL_SET_WIFI_FRAGMENT") ? Ah() : str.equals("SmartREReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT") ? Ch() : str.equals("SmartREQuickSetupActivity.TAG_UNSECURED_NETWORK_FRAGMENT") ? Eh() : null, str, bundle);
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment.b
    public void P4() {
        Oh();
    }

    @Override // com.tplink.hellotp.fragment.SetupSelectNetworkFragment.e
    public void Sd(APInfo aPInfo, WirelessBand wirelessBand) {
        Nh("SmartREReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT", null);
        AccessPoint accessPoint = this.f21089p;
        if (accessPoint != null) {
            accessPoint.setPassword(aPInfo.getPassphrase());
            new Thread(new c()).start();
        }
    }

    @Override // jm.f
    public void U(String str) {
        super.nh(str, "SmartREReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    @Override // um.b
    public void Y() {
        if (this.f21095x.equals("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT")) {
            Nh("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT", null);
        } else {
            Nh("SmartREReconfigActivity.TAG_MANUAL_SET_WIFI_FRAGMENT", null);
        }
    }

    @Override // jm.f
    public void c1(String str) {
        Bundle bundle = new Bundle();
        bundle.putString("NoWifiDetectedFragment.TAG_FRAGMENT_SRC", str);
        bundle.putString("NoWifiDetectedFragment.EXTRA_TEXT", getString(p.wifi_not_detected_extend_message));
        Nh("SmartREReconfigActivity.TAG_NO_WIFI_FRAGMENT", bundle);
    }

    @Override // um.b
    public void d() {
        Oh();
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d, com.tplink.hellotp.fragment.SetupNetworkListFragment.f
    public void f() {
        if (this.f21087k != WirelessBand.BAND_5G) {
            Mh();
        } else if (this.f21090q) {
            Qh();
        } else {
            Ph();
            this.f21090q = true;
        }
    }

    @Override // jm.f
    public void f2() {
        if (((REUnableToReconfigureDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_SETUP_UNSUCCESSFUL_DIALOG_FRAGMENT")) == null) {
            REUnableToReconfigureDialogFragment rEUnableToReconfigureDialogFragment = new REUnableToReconfigureDialogFragment();
            rEUnableToReconfigureDialogFragment.setCancelable(false);
            rEUnableToReconfigureDialogFragment.show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_SETUP_UNSUCCESSFUL_DIALOG_FRAGMENT");
        }
    }

    public DeviceType getDeviceType() {
        return this.f21093v;
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment.b
    public void h6() {
        Qh();
    }

    @Override // jm.f
    public void he(AccessPoint accessPoint) {
        if (accessPoint == null || TextUtils.isEmpty(accessPoint.getSsid())) {
            Nh("SmartREReconfigActivity.TAG_NO_WIFI_FRAGMENT", null);
            return;
        }
        this.f21088o = APInfo.getAPInfo(accessPoint);
        this.f21089p = accessPoint;
        if (this.f21087k.equals(WirelessBand.BAND_2G)) {
            this.f21089p.setWirelessBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_2G.getValue());
        } else {
            this.f21089p.setWirelessBand(com.tplinkra.iot.devices.common.WirelessBand.BAND_5G.getValue());
        }
        this.f21092s = this.f21088o.getSSID();
        Nh("SmartREReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d
    public void j2() {
        Nh("SmartREReconfigActivity.TAG_MANUAL_SET_WIFI_FRAGMENT", null);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("SmartREReconfigActivity", "onBackPressed");
        if (this.f10592d.size() <= 1) {
            r.e("SmartREReconfigActivity", "popping last fragment from stack, finishing activity");
            finish();
            return;
        }
        r.e("SmartREReconfigActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        if (this.f10592d.peek().f10597a == "SmartREReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT") {
            r.e("SmartREReconfigActivity", "disable back for setup progress fragment");
            return;
        }
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        Nh(eVarPop.f10597a, eVarPop.a());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_re_reconfig);
        Gh();
    }

    @Override // com.tplink.hellotp.fragment.MoveDeviceDialogFragment.b
    public void pe() {
        w();
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment.b
    public void u3() {
        Rh();
    }

    @Override // jm.f
    public void uf(List list) {
        QuickSetupNetWorkListFragment quickSetupNetWorkListFragment = (QuickSetupNetWorkListFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_NETWORK_LIST_FRAGMENT");
        if (quickSetupNetWorkListFragment != null) {
            quickSetupNetWorkListFragment.Cf(list);
        }
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: vh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public e i1() {
        if (getIntent().getExtras() != null) {
            this.f21091r = this.f10589a.c().z(getIntent().getExtras().getString("SmartREReconfigActivity.EXTRA_DEVICE_ID"));
            this.f21093v = (DeviceType) getIntent().getExtras().getSerializable("SmartREReconfigActivity.EXTRA_DEVICE_TYPE");
            this.f21087k = (WirelessBand) getIntent().getExtras().getSerializable("SmartREReconfigActivity.EXTRA_WIRELESS_BAND");
        }
        return new g(this.f10589a, getApplicationContext(), this.f21091r);
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d, com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment.b, com.tplink.hellotp.dialogfragment.TroubleshootMoveCloserDialogFragment.b
    public void w() {
        U(getString(p.scanning_for_networks));
        getPresenter().G2(this.f21087k, this.f21094w);
    }

    @Override // jm.f
    public void yb(String str) {
        if (((SetupSuccessfulDialogFragment) getSupportFragmentManager().findFragmentByTag("SmartREReconfigActivity.TAG_SETUP_SUCCESSFUL_DIALOG_FRAGMENT")) == null) {
            SetupSuccessfulDialogFragment setupSuccessfulDialogFragment = new SetupSuccessfulDialogFragment();
            setupSuccessfulDialogFragment.Uc(getString(p.popup_re_great_msg_is_extended_auto, this.f21092s, str));
            setupSuccessfulDialogFragment.Tc(h.success_se);
            setupSuccessfulDialogFragment.show(getSupportFragmentManager(), "SmartREReconfigActivity.TAG_SETUP_SUCCESSFUL_DIALOG_FRAGMENT");
        }
    }

    public DeviceContextImpl yh() {
        return getPresenter().getDeviceContext();
    }

    @Override // um.b
    public void Dd() {
    }

    @Override // um.b
    public void wf() {
    }
}
