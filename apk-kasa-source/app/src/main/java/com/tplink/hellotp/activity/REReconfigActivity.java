package com.tplink.hellotp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment;
import com.tplink.hellotp.dialogfragment.REUnableToReconfigureDialogFragment;
import com.tplink.hellotp.dialogfragment.SetupSuccessfulDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootMoveCloserDialogFragment;
import com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import com.tplink.hellotp.fragment.NoWifiDetectedFragment;
import com.tplink.hellotp.fragment.SetupNetworkListFragment;
import com.tplink.hellotp.fragment.SetupProgressFragment;
import com.tplink.hellotp.fragment.SetupSelectNetworkFragment;
import com.tplink.hellotp.model.HostInfo;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.iot.devices.common.APInfo;
import com.tplinkra.iot.devices.common.EncryptionCrypto;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Stack;
import org.json.JSONException;
import u7.h;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REReconfigActivity extends RECompatTPActivity implements SetupSelectNetworkFragment.e, NoWifiDetectedFragment.d, SetupNetworkListFragment.f, um.b, TroubleshootDualBandDialogFragment.b, TroubleshootReconfigureDialogFragment.b, TroubleshootMoveCloserDialogFragment.b, SetupSuccessfulDialogFragment.b, InstallFailedDialogFragment.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f10575g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private WirelessBand f10576i = WirelessBand.BAND_2G;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f10577k = null;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private String f10578o = null;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private APInfo f10579p = null;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private HostInfo f10580q = null;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private List<APInfo> f10581r = null;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private boolean f10582s = false;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            REReconfigActivity.this.f10589a.q().B(REReconfigActivity.this.f10576i);
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REReconfigActivity.this.Ah();
        }
    }

    class c implements View.OnClickListener {
        c() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REReconfigActivity.this.finish();
        }
    }

    class d implements Comparator<APInfo> {
        d() {
        }

        @Override // java.util.Comparator
        /* JADX INFO: renamed from: a, reason: merged with bridge method [inline-methods] */
        public int compare(APInfo aPInfo, APInfo aPInfo2) {
            if (aPInfo == null || aPInfo2 == null) {
                return -1;
            }
            if (!TextUtils.isEmpty(REReconfigActivity.this.f10578o) && aPInfo.getSSID().trim().equals(REReconfigActivity.this.f10578o.trim())) {
                return -1;
            }
            if (TextUtils.isEmpty(REReconfigActivity.this.f10578o) || !aPInfo2.getSSID().trim().equals(REReconfigActivity.this.f10578o.trim())) {
                return Integer.compare(aPInfo2.getRSSI(), aPInfo.getRSSI());
            }
            return 1;
        }
    }

    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            REReconfigActivity.this.f10589a.q().B(REReconfigActivity.this.f10576i);
        }
    }

    static /* synthetic */ class f {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10588a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f10588a = iArr;
            try {
                iArr[SubTaskEnum.DISCOVER_WIFI_2G_HOSTS.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10588a[SubTaskEnum.DISCOVER_WIFI_5G_HOSTS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f10588a[SubTaskEnum.DISCOVER_NEARBY_RE_HOST.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ah() {
        int rawUpLinkRssi = this.f10589a.l().getRawUpLinkRssi();
        Intent intent = new Intent(this, (Class<?>) LocationAssistantActivity.class);
        intent.putExtra("LOCATION_ASSISTANCE_RSSI_RAW_RSSI", rawUpLinkRssi);
        startActivity(intent);
        finish();
    }

    private void Bh() {
        this.f10589a.l().b();
        if (getIntent().getExtras() != null) {
            this.f10576i = WirelessBand.getWirelessBand(getIntent().getExtras().getString("REReconfigActivity.ARGS_WIRELESS_BAND", WirelessBand.BAND_2G.toString()));
            this.f10577k = getIntent().getExtras().getString("REReconfigActivity.ARGS_MAC_ADDRESS", "");
        }
        nh(getString(p.toast_waiting), "REReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().F(this.f10576i);
        this.f10575g.postDelayed(new a(), cn.f.f2108s.intValue());
    }

    private void Ch(WirelessBand wirelessBand) {
        List<APInfo> list;
        org.json.b bVar = this.f10589a.l().f21717r;
        this.f10592d.empty();
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f10578o = bVar.optString("KEY_DOWNLINK_2G_SSID", "");
            this.f10581r = this.f10589a.l().getWifi2GList();
        } else {
            this.f10578o = bVar.optString("KEY_DOWNLINK_5G_SSID", "");
            this.f10581r = this.f10589a.l().getWifi5GList();
        }
        if (this.f10581r != null) {
            Lh();
            if (!TextUtils.isEmpty(this.f10578o)) {
                this.f10579p = uh(this.f10581r, this.f10578o);
            }
        }
        if (this.f10579p == null && (list = this.f10581r) != null && list.size() > 0) {
            this.f10579p = this.f10581r.get(0);
        }
        APInfo aPInfo = this.f10579p;
        if (aPInfo == null || TextUtils.isEmpty(aPInfo.getSSID())) {
            Eh("REReconfigActivity.TAG_NO_WIFI_FRAGMENT", null);
        } else {
            Eh("REReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT", null);
        }
    }

    private void Dh() {
        DoubleChoiceDialogFragment doubleChoiceDialogFragment = (DoubleChoiceDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
        if (doubleChoiceDialogFragment == null) {
            doubleChoiceDialogFragment = new DoubleChoiceDialogFragment();
        }
        if (!doubleChoiceDialogFragment.isAdded()) {
            doubleChoiceDialogFragment.show(getSupportFragmentManager(), "REReconfigActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
            getSupportFragmentManager().executePendingTransactions();
        }
        doubleChoiceDialogFragment.yd(getString(p.re_location_assistant_bad_location_title));
        doubleChoiceDialogFragment.ud(getString(p.re_location_assistant_bad_location_message));
        doubleChoiceDialogFragment.kd(h.icon_bad_location);
        doubleChoiceDialogFragment.sd(getString(p.re_location_assistant_bad_location_button_text2));
        doubleChoiceDialogFragment.qd(getString(p.re_location_assistant_bad_location_button_text));
        doubleChoiceDialogFragment.cd();
        doubleChoiceDialogFragment.pd(new b());
        doubleChoiceDialogFragment.td(new c());
    }

    private void Fh() {
        if (((InstallFailedDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_SETUP_FAILED_DIALOG_FRAGMENT")) == null) {
            InstallFailedDialogFragment installFailedDialogFragment = new InstallFailedDialogFragment();
            Bundle bundle = new Bundle();
            bundle.putString("InstallFailedDialogFragment.ARGS_TITLE", getString(p.re_install_setup_fail_title));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE1", getString(p.re_install_fail_desc1));
            bundle.putString("InstallFailedDialogFragment.ARGS_MESSAGE2", getString(p.re_install_fail_desc2));
            bundle.putString("InstallFailedDialogFragment.ARGS_BUTTON_TEXT", getString(p.button_home_uppercase));
            installFailedDialogFragment.setArguments(bundle);
            installFailedDialogFragment.setCancelable(false);
            installFailedDialogFragment.show(getSupportFragmentManager(), "REReconfigActivity.TAG_SETUP_FAILED_DIALOG_FRAGMENT");
        }
    }

    private void Gh() {
        SetupSuccessfulDialogFragment setupSuccessfulDialogFragment = (SetupSuccessfulDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_SETUP_SUCCESSFUL_DIALOG_FRAGMENT");
        String strOptString = this.f10576i == WirelessBand.BAND_5G ? this.f10589a.l().f21718s.optString("KEY_UPLINK_5G_SSID", "") : this.f10589a.l().f21718s.optString("KEY_UPLINK_2G_SSID", "");
        if (setupSuccessfulDialogFragment == null) {
            SetupSuccessfulDialogFragment setupSuccessfulDialogFragment2 = new SetupSuccessfulDialogFragment();
            setupSuccessfulDialogFragment2.Uc(strOptString + SSLClient.WHITE_SPACE + getString(p.setup_success_now_extended) + SSLClient.WHITE_SPACE + this.f10578o + ".");
            setupSuccessfulDialogFragment2.Tc(h.re_success);
            setupSuccessfulDialogFragment2.show(getSupportFragmentManager(), "REReconfigActivity.TAG_SETUP_SUCCESSFUL_DIALOG_FRAGMENT");
        }
    }

    private void Hh() {
        if (((TroubleshootDualBandDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_TROUBLESHOOT_DUAL_BAND_DIALOG_FRAGMENT")) == null) {
            new TroubleshootDualBandDialogFragment().show(getSupportFragmentManager(), "REReconfigActivity.TAG_TROUBLESHOOT_DUAL_BAND_DIALOG_FRAGMENT");
        }
    }

    private void Ih() {
        if (((TroubleshootMoveCloserDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_TROUBLESHOOT_MOVE_CLOSER_DIALOG_FRAGMENT")) == null) {
            new TroubleshootMoveCloserDialogFragment().show(getSupportFragmentManager(), "REReconfigActivity.TAG_TROUBLESHOOT_MOVE_CLOSER_DIALOG_FRAGMENT");
        }
    }

    private void Jh() {
        if (((TroubleshootReconfigureDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_TROUBLESHOOT_RECONFIG_DIALOG_FRAGMENT")) == null) {
            new TroubleshootReconfigureDialogFragment().show(getSupportFragmentManager(), "REReconfigActivity.TAG_TROUBLESHOOT_RECONFIG_DIALOG_FRAGMENT");
        }
    }

    private void Kh() {
        if (((REUnableToReconfigureDialogFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_SETUP_UNSUCCESSFUL_DIALOG_FRAGMENT")) == null) {
            REUnableToReconfigureDialogFragment rEUnableToReconfigureDialogFragment = new REUnableToReconfigureDialogFragment();
            rEUnableToReconfigureDialogFragment.setCancelable(false);
            rEUnableToReconfigureDialogFragment.show(getSupportFragmentManager(), "REReconfigActivity.TAG_SETUP_UNSUCCESSFUL_DIALOG_FRAGMENT");
        }
    }

    private void Lh() {
        Collections.sort(this.f10581r, new d());
    }

    private void Mh() {
        if (this.f10579p != null) {
            if (this.f10576i == WirelessBand.BAND_2G) {
                this.f10589a.l().setConfigUplink2G(this.f10579p);
                this.f10589a.l().setConfigDownlink2G(this.f10579p);
            } else {
                this.f10589a.l().setConfigUplink5G(this.f10579p);
                this.f10589a.l().setConfigDownlink5G(this.f10579p);
            }
        }
    }

    private APInfo uh(List<APInfo> list, String str) {
        for (APInfo aPInfo : list) {
            if (aPInfo.getSSID().trim().equals(str.trim())) {
                return aPInfo;
            }
        }
        return null;
    }

    private void vh() {
        if (this.f10589a.l().X()) {
            Dh();
        } else {
            finish();
        }
        this.f10589a.l().setInBadSignal(false);
    }

    private NoWifiDetectedFragment wh() {
        NoWifiDetectedFragment noWifiDetectedFragment = (NoWifiDetectedFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_NO_WIFI_FRAGMENT");
        if (noWifiDetectedFragment == null) {
            noWifiDetectedFragment = new NoWifiDetectedFragment();
        }
        noWifiDetectedFragment.ud(this.f10576i);
        return noWifiDetectedFragment;
    }

    private SetupNetworkListFragment xh() {
        SetupNetworkListFragment setupNetworkListFragment = (SetupNetworkListFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_NETWORK_LIST_FRAGMENT");
        if (setupNetworkListFragment == null) {
            setupNetworkListFragment = new SetupNetworkListFragment();
        }
        setupNetworkListFragment.Ed(this.f10578o);
        setupNetworkListFragment.Dd(this.f10581r);
        setupNetworkListFragment.Gd(this.f10576i);
        return setupNetworkListFragment;
    }

    private SetupProgressFragment yh() {
        SetupProgressFragment setupProgressFragment = (SetupProgressFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT");
        if (setupProgressFragment == null) {
            setupProgressFragment = new SetupProgressFragment();
        }
        setupProgressFragment.ud(getString(p.re_reconfig_progress_title));
        setupProgressFragment.td(getString(p.re_reconfig_progress_desc));
        return setupProgressFragment;
    }

    private SetupSelectNetworkFragment zh() {
        SetupSelectNetworkFragment setupSelectNetworkFragment = (SetupSelectNetworkFragment) getSupportFragmentManager().findFragmentByTag("REReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT");
        this.f10592d.empty();
        if (setupSelectNetworkFragment == null) {
            setupSelectNetworkFragment = new SetupSelectNetworkFragment();
        }
        setupSelectNetworkFragment.Od(getString(p.re_extending_network_title));
        setupSelectNetworkFragment.Gd(getString(p.re_extending_network_message1));
        setupSelectNetworkFragment.Sd(getString(p.re_extending_network_message2));
        setupSelectNetworkFragment.Ld(this.f10579p);
        setupSelectNetworkFragment.Ed(this.f10576i);
        return setupSelectNetworkFragment;
    }

    public void Eh(String str, Bundle bundle) {
        r.e("REReconfigActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("REReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT") ? zh() : str.equals("REReconfigActivity.TAG_NETWORK_LIST_FRAGMENT") ? xh() : str.equals("REReconfigActivity.TAG_NO_WIFI_FRAGMENT") ? wh() : str.equals("REReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT") ? yh() : null, str, bundle);
    }

    @Override // com.tplink.hellotp.dialogfragment.InstallFailedDialogFragment.b
    public void H2() {
        vh();
    }

    @Override // com.tplink.hellotp.fragment.SetupSelectNetworkFragment.e
    public void J7() {
        Eh("REReconfigActivity.TAG_NETWORK_LIST_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.dialogfragment.SetupSuccessfulDialogFragment.b
    public void L1() {
        vh();
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment.b
    public void P4() {
        Fh();
    }

    @Override // com.tplink.hellotp.fragment.SetupSelectNetworkFragment.e
    public void Sd(APInfo aPInfo, WirelessBand wirelessBand) {
        Eh("REReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT", null);
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f10589a.l().setPendingUplink2G(aPInfo);
            this.f10589a.l().setPendingDownlink2G(aPInfo);
            try {
                this.f10589a.l().f21718s.put("KEY_DOWNLINK_2G_BSSID", this.f10577k);
            } catch (JSONException e11) {
                e11.printStackTrace();
            }
            if (aPInfo.getEncryption() == EncryptionCrypto.WEP) {
                this.f10589a.l().setPendingUplink2GWepIndex(1);
                this.f10589a.l().setPendingDownlink2GWepIndex(1);
            }
        } else {
            this.f10589a.l().setPendingUplink5G(aPInfo);
            this.f10589a.l().setPendingDownlink5G(aPInfo);
            try {
                this.f10589a.l().f21718s.put("KEY_DOWNLINK_5G_BSSID", this.f10577k);
            } catch (JSONException e12) {
                e12.printStackTrace();
            }
            if (aPInfo.getEncryption() == EncryptionCrypto.WEP) {
                this.f10589a.l().setPendingUplink5GWepIndex(1);
                this.f10589a.l().setPendingDownlink5GWepIndex(1);
            }
        }
        org.json.b bVar = this.f10589a.l().f21718s;
        if (wirelessBand == WirelessBand.BAND_2G) {
            this.f10578o = bVar.optString("KEY_DOWNLINK_2G_SSID", "");
        } else {
            this.f10578o = bVar.optString("KEY_DOWNLINK_5G_SSID", "");
        }
        this.f10589a.q().w(this.f10589a.l().f21718s, this.f10576i, Boolean.FALSE, cn.f.f2092c.intValue());
    }

    @Override // com.tplink.hellotp.fragment.SetupNetworkListFragment.f, um.b
    public void Y() {
        Eh("REReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT", null);
    }

    @Override // com.tplink.hellotp.fragment.SetupNetworkListFragment.f
    public void cg(APInfo aPInfo) {
        this.f10579p = aPInfo;
        this.f10578o = aPInfo.getSSID();
        Lh();
        Eh("REReconfigActivity.TAG_SELECT_NETWORK_FRAGMENT", null);
    }

    @Override // um.b
    public void d() {
        Fh();
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d, com.tplink.hellotp.fragment.SetupNetworkListFragment.f
    public void f() {
        if (this.f10582s || this.f10576i != WirelessBand.BAND_5G) {
            Jh();
        } else {
            Hh();
            this.f10582s = true;
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment.b
    public void h6() {
        Ih();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("REReconfigActivity", "onBackPressed");
        if (this.f10592d.size() <= 1) {
            r.e("REReconfigActivity", "popping last fragment from stack, finishing activity");
            finish();
            return;
        }
        r.e("REReconfigActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        if (this.f10592d.peek().f10597a == "REReconfigActivity.TAG_SETUP_PROGRESS_FRAGMENT") {
            r.e("REReconfigActivity", "disable back for setup progress fragment");
            return;
        }
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        Eh(eVarPop.f10597a, eVarPop.f10598b);
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_re_reconfig);
        this.f10575g = new Handler();
        getSupportActionBar().hide();
        Bh();
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("REReconfigActivity", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        int i11 = f.f10588a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            WirelessBand wirelessBand = this.f10576i;
            WirelessBand wirelessBand2 = WirelessBand.BAND_2G;
            if (wirelessBand == wirelessBand2) {
                fh("REReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
                if (this.f10592d.size() == 0 || !this.f10592d.peek().f10597a.equals("REReconfigActivity.TAG_NETWORK_LIST_FRAGMENT")) {
                    Ch(wirelessBand2);
                    return;
                }
                return;
            }
            return;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return;
            }
            if (statusType != StatusType.SUCCESS) {
                Kh();
                return;
            } else {
                Gh();
                Mh();
                return;
            }
        }
        WirelessBand wirelessBand3 = this.f10576i;
        WirelessBand wirelessBand4 = WirelessBand.BAND_5G;
        if (wirelessBand3 == wirelessBand4) {
            fh("REReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
            if (this.f10592d.size() == 0 || !this.f10592d.peek().f10597a.equals("REReconfigActivity.TAG_NETWORK_LIST_FRAGMENT")) {
                Ch(wirelessBand4);
            }
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.TroubleshootDualBandDialogFragment.b
    public void u3() {
        Jh();
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d, com.tplink.hellotp.dialogfragment.TroubleshootReconfigureDialogFragment.b, com.tplink.hellotp.dialogfragment.TroubleshootMoveCloserDialogFragment.b
    public void w() {
        nh(getString(p.toast_waiting), "REReconfigActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().F(this.f10576i);
        this.f10575g.postDelayed(new e(), cn.f.f2108s.intValue());
    }

    @Override // um.b
    public void Dd() {
    }

    @Override // com.tplink.hellotp.fragment.NoWifiDetectedFragment.d
    public void j2() {
    }

    @Override // um.b
    public void wf() {
    }
}
