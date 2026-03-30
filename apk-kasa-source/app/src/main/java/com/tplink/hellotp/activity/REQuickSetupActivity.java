package com.tplink.hellotp.activity;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentTransaction;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.DoubleChoiceDialogFragment;
import com.tplink.hellotp.dialogfragment.SetupSuccessfulDualBandDialogFragment;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import com.tplink.hellotp.fragment.SetupNameFragment;
import com.tplink.hellotp.fragment.SetupPasswordFragment;
import com.tplink.hellotp.model.LocationAssistantManager;
import com.tplink.hellotp.model.WirelessBand;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.util.r;
import java.util.Date;
import java.util.Stack;
import org.json.JSONException;
import u7.h;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
public class REQuickSetupActivity extends RECompatTPActivity implements SetupNameFragment.e, SetupPasswordFragment.f, SetupSuccessfulDualBandDialogFragment.b {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f10568g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private LocationAssistantManager f10569i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private int f10570k = 0;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private int f10571o;

    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            REQuickSetupActivity.this.vh();
        }
    }

    class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            w00.a.i(REQuickSetupActivity.this);
        }
    }

    static /* synthetic */ class c {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10574a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f10574a = iArr;
            try {
                iArr[SubTaskEnum.SET_DEVICE_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10574a[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void Ah() {
        DoubleChoiceDialogFragment doubleChoiceDialogFragment = (DoubleChoiceDialogFragment) getSupportFragmentManager().findFragmentByTag("REQuickSetupActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
        if (doubleChoiceDialogFragment == null) {
            doubleChoiceDialogFragment = new DoubleChoiceDialogFragment();
        }
        if (!doubleChoiceDialogFragment.isAdded()) {
            doubleChoiceDialogFragment.show(getSupportFragmentManager(), "REQuickSetupActivity.TAG_BAD_SIGNAL_DIALOG_FRAGMENT");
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

    private void R9() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        SetupNameFragment setupNameFragmentTh = th();
        this.f10592d.push(new TPActivity.e("REQuickSetupActivity.TAG_SETUP_NAME_FRAGMENT", null));
        fragmentTransactionBeginTransaction.add(i.content, setupNameFragmentTh, "REQuickSetupActivity.TAG_SETUP_NAME_FRAGMENT").commit();
    }

    /* JADX WARN: Removed duplicated region for block: B:45:0x012f A[Catch: JSONException -> 0x014f, TryCatch #6 {JSONException -> 0x014f, blocks: (B:43:0x012b, B:45:0x012f, B:46:0x013d, B:48:0x0141), top: B:69:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:46:0x013d A[Catch: JSONException -> 0x014f, TryCatch #6 {JSONException -> 0x014f, blocks: (B:43:0x012b, B:45:0x012f, B:46:0x013d, B:48:0x0141), top: B:69:0x012b }] */
    /* JADX WARN: Removed duplicated region for block: B:54:0x0161  */
    /* JADX WARN: Removed duplicated region for block: B:73:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private void sh() {
        /*
            Method dump skipped, instruction units count: 432
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.activity.REQuickSetupActivity.sh():void");
    }

    private SetupNameFragment th() {
        SetupNameFragment setupNameFragment = (SetupNameFragment) getSupportFragmentManager().findFragmentByTag("REQuickSetupActivity.TAG_SETUP_NAME_FRAGMENT");
        if (setupNameFragment == null) {
            setupNameFragment = new SetupNameFragment();
        }
        setupNameFragment.Dd(getString(p.name_device_title));
        setupNameFragment.Cd(getString(p.name_device_desc));
        return setupNameFragment;
    }

    private SetupPasswordFragment uh() {
        SetupPasswordFragment setupPasswordFragment = (SetupPasswordFragment) getSupportFragmentManager().findFragmentByTag("REQuickSetupActivity.TAG_SETUP_PASSWORD_FRAGMENT");
        if (setupPasswordFragment == null) {
            setupPasswordFragment = new SetupPasswordFragment();
        }
        setupPasswordFragment.Ed(getString(p.set_password_title));
        setupPasswordFragment.Cd(getString(p.set_password_desc));
        return setupPasswordFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        int rawUpLinkRssi = this.f10589a.l().getRawUpLinkRssi();
        Intent intent = new Intent(this, (Class<?>) LocationAssistantActivity.class);
        intent.putExtra("LOCATION_ASSISTANCE_RSSI_RAW_RSSI", rawUpLinkRssi);
        startActivity(intent);
        finish();
    }

    private void wh(StatusType statusType, String str) {
        fh("REQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (statusType == StatusType.SUCCESS) {
            zh();
            this.f10589a.q().w(this.f10589a.l().f21718s, WirelessBand.getWirelessBand(this.f10589a.k().getObBand().toString()), Boolean.TRUE, 0);
            Bh("REQuickSetupActivity.TAG_SETUP_PASSWORD_FRAGMENT", null);
            return;
        }
        r.f("REQuickSetupActivity", "on set device name error: " + str);
        if (statusType == StatusType.FAILED_UNREACHABLE) {
            int i11 = this.f10571o + 1;
            this.f10571o = i11;
            if (i11 >= 5) {
                kh(getString(p.alert_device_unreachable_title), getString(p.alert_device_unreachable_message));
            }
        }
    }

    private void xh(StatusType statusType, String str) {
        fh("REQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (statusType == StatusType.SUCCESS) {
            r.f("REQuickSetupActivity", "on set login credentials success");
            sh();
        } else {
            r.f("REQuickSetupActivity", "on set login credentials error: " + str);
        }
    }

    private void yh() {
        if (this.f10569i == null) {
            this.f10569i = this.f10589a.l().getLocationManager();
        }
        this.f10569i.v();
    }

    private void zh() {
        org.json.b bVar;
        JSONException e11;
        org.json.b currentDevice = null;
        try {
            currentDevice = this.f10589a.l().getCurrentDevice();
        } catch (JSONException e12) {
            bVar = currentDevice;
            e11 = e12;
        }
        if (currentDevice == null) {
            bVar = new org.json.b();
            try {
                bVar.put("KEY_DEVICE_DATE_ADDED", new Date().getTime());
            } catch (JSONException e13) {
                e11 = e13;
                e11.printStackTrace();
            }
            currentDevice = bVar;
        }
        this.f10589a.l().setDevice(currentDevice);
    }

    public void Bh(String str, Bundle bundle) {
        r.e("REQuickSetupActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        ih(str.equals("REQuickSetupActivity.TAG_SETUP_NAME_FRAGMENT") ? th() : str.equals("REQuickSetupActivity.TAG_SETUP_PASSWORD_FRAGMENT") ? uh() : null, str, bundle);
    }

    @Override // com.tplink.hellotp.fragment.SetupNameFragment.e
    public void Hb(String str) {
        nh(getString(p.toast_waiting), "REQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().k(str);
    }

    @Override // com.tplink.hellotp.fragment.SetupPasswordFragment.f
    public void S9(String str) {
        this.f10568g = str;
        nh(getString(p.toast_waiting), "REQuickSetupActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().C("admin", str);
    }

    @Override // com.tplink.hellotp.dialogfragment.SetupSuccessfulDualBandDialogFragment.b
    public void o3() {
        if (!this.f10569i.s()) {
            w00.a.i(this);
        } else {
            Ah();
            this.f10589a.l().setInBadSignal(false);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        r.e("REQuickSetupActivity", "onBackPressed");
        if (this.f10592d.size() <= 1) {
            r.e("REQuickSetupActivity", "back button disabled");
            return;
        }
        r.e("REQuickSetupActivity", "popping page stack: " + this.f10592d.peek().f10597a);
        Stack<TPActivity.e> stack = this.f10592d;
        stack.remove(stack.pop());
        TPActivity.e eVarPop = this.f10592d.pop();
        Bh(eVarPop.f10597a, eVarPop.f10598b);
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(true);
        if (bundle == null) {
            R9();
        }
        this.f10589a.q().x();
        try {
            this.f10589a.l().f21718s.put("KEY_DEVICE_NAME", "My Extender");
        } catch (JSONException e11) {
            e11.printStackTrace();
        }
        this.f10571o = 0;
        yh();
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    protected void onDestroy() {
        super.onDestroy();
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(false);
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("REQuickSetupActivity", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        int i11 = c.f10574a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            wh(statusType, str);
        } else {
            if (i11 != 2) {
                return;
            }
            xh(statusType, str);
        }
    }

    @Override // com.tplink.hellotp.dialogfragment.SetupSuccessfulDualBandDialogFragment.b
    public void qf(WirelessBand wirelessBand, String str) {
        this.f10589a.l().setInBadSignal(this.f10569i.s());
        Intent intent = new Intent(this, (Class<?>) REReconfigActivity.class);
        intent.putExtra("REReconfigActivity.ARGS_WIRELESS_BAND", wirelessBand.toString());
        intent.putExtra("REReconfigActivity.ARGS_MAC_ADDRESS", str);
        startActivity(intent);
        finish();
    }
}
