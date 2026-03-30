package com.tplink.hellotp.activity;

import android.os.Bundle;
import android.view.MenuItem;
import androidx.fragment.app.FragmentTransaction;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.dialogfragment.DeleteDeviceDialogFragment;
import com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity;
import com.tplink.hellotp.fragment.DashboardFragment;
import com.tplink.hellotp.fragment.REChangePassowrdFragment;
import com.tplink.hellotp.fragment.REClientListFragment;
import com.tplink.hellotp.fragment.REDeviceSettingsFragment;
import com.tplink.hellotp.fragment.SetupNameFragment;
import com.tplink.hellotp.fragment.SetupPasswordFragment;
import com.tplink.hellotp.shared.StatusType;
import com.tplink.hellotp.shared.SubTaskEnum;
import com.tplink.hellotp.shared.TaskEnum;
import com.tplink.hellotp.util.r;
import java.util.Date;
import org.json.JSONException;
import org.json.b;
import u7.i;
import u7.j;
import u7.p;

/* JADX INFO: loaded from: classes3.dex */
@Route(path = "/kasarangeextender/reDetail")
public class REDetailActivity extends RECompatTPActivity implements SetupNameFragment.e, SetupPasswordFragment.f, DeleteDeviceDialogFragment.c {

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f10567a;

        static {
            int[] iArr = new int[SubTaskEnum.values().length];
            f10567a = iArr;
            try {
                iArr[SubTaskEnum.SET_DEVICE_NAME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f10567a[SubTaskEnum.SET_CREDENTIAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private void R9() {
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        DashboardFragment dashboardFragmentSh = sh();
        this.f10592d.push(new TPActivity.e("REDetailActivity.TAG_DASHBOARD_FRAGMENT", null));
        fragmentTransactionBeginTransaction.add(i.content, dashboardFragmentSh, "REDetailActivity.TAG_DASHBOARD_FRAGMENT").commit();
    }

    private REChangePassowrdFragment rh() {
        REChangePassowrdFragment rEChangePassowrdFragment = (REChangePassowrdFragment) getSupportFragmentManager().findFragmentByTag("REDetailActivity.TAG_CHANGE_PASSWORD_FRAGMENT");
        if (rEChangePassowrdFragment == null) {
            rEChangePassowrdFragment = new REChangePassowrdFragment();
        }
        rEChangePassowrdFragment.Wd(getString(p.device_setting_change_admin_password));
        return rEChangePassowrdFragment;
    }

    private DashboardFragment sh() {
        DashboardFragment dashboardFragment = (DashboardFragment) getSupportFragmentManager().findFragmentByTag("REDetailActivity.TAG_DASHBOARD_FRAGMENT");
        return dashboardFragment == null ? new DashboardFragment() : dashboardFragment;
    }

    private REClientListFragment th() {
        REClientListFragment rEClientListFragment = (REClientListFragment) getSupportFragmentManager().findFragmentByTag("REDetailActivity.TAG_RE_CLIENTS_LIST_FRAGMENT");
        return rEClientListFragment == null ? new REClientListFragment() : rEClientListFragment;
    }

    private REDeviceSettingsFragment uh() {
        REDeviceSettingsFragment rEDeviceSettingsFragment = (REDeviceSettingsFragment) getSupportFragmentManager().findFragmentByTag("REDetailActivity.TAG_SETTINGS_FRAGMENT");
        return rEDeviceSettingsFragment == null ? new REDeviceSettingsFragment() : rEDeviceSettingsFragment;
    }

    private SetupNameFragment vh() {
        SetupNameFragment setupNameFragment = (SetupNameFragment) getSupportFragmentManager().findFragmentByTag("REDetailActivity.TAG_SETUP_NAME_FRAGMENT");
        if (setupNameFragment == null) {
            setupNameFragment = new SetupNameFragment();
        }
        setupNameFragment.yd();
        setupNameFragment.Cd(getString(p.device_setting_change_name_message));
        setupNameFragment.Ld(getString(p.device_settings_change_name));
        setupNameFragment.Ad(getString(p.device_setting_save_button));
        return setupNameFragment;
    }

    private void wh(StatusType statusType, String str) {
        fh("REDetailActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().i(TaskEnum.SETTINGS, SubTaskEnum.GET_DEVICE_NAME, "");
        if (statusType == StatusType.SUCCESS) {
            r.f("REDetailActivity", "set device name success");
            if (this.f10592d.peek().f10597a.equals("REDetailActivity.TAG_SETUP_NAME_FRAGMENT")) {
                onBackPressed();
                return;
            }
            return;
        }
        r.f("REDetailActivity", "on set device name error: " + str);
    }

    private void xh(StatusType statusType, String str) {
        fh("REDetailActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        if (statusType == StatusType.SUCCESS) {
            r.f("REDetailActivity", "on set login credentials success");
            if (this.f10592d.peek().f10597a.equals("REDetailActivity.TAG_CHANGE_PASSWORD_FRAGMENT")) {
                onBackPressed();
            }
            zh();
            return;
        }
        r.f("REDetailActivity", "on set login credentials error: " + str);
    }

    private void zh() {
        b bVar;
        JSONException e11;
        b currentDevice = null;
        try {
            currentDevice = this.f10589a.l().getCurrentDevice();
        } catch (JSONException e12) {
            bVar = currentDevice;
            e11 = e12;
        }
        if (currentDevice == null) {
            bVar = new b();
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

    @Override // com.tplink.hellotp.fragment.SetupNameFragment.e
    public void Hb(String str) {
        nh(getString(p.toast_waiting), "REDetailActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().k(str);
    }

    @Override // com.tplink.hellotp.dialogfragment.DeleteDeviceDialogFragment.c
    public void Ia() {
        this.f10589a.c().getDiscoveryManager().v(this.f10589a.c().z(this.f10589a.l().getDeviceIndex()));
        hh();
        finish();
    }

    @Override // com.tplink.hellotp.fragment.SetupPasswordFragment.f
    public void S9(String str) {
        nh(getString(p.toast_waiting), "REDetailActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
        this.f10589a.q().C("admin", str);
    }

    protected void m() {
        if (this.f10592d.isEmpty()) {
            return;
        }
        if (this.f10592d.peek().f10597a.equals("REDetailActivity.TAG_DASHBOARD_FRAGMENT")) {
            r.e("REDetailActivity", "going back from dashboard");
            finish();
        } else if (this.f10592d.size() > 1) {
            r.e("REDetailActivity", "popping page stack: " + this.f10592d.peek().f10597a);
            this.f10592d.pop();
            TPActivity.e eVarPop = this.f10592d.pop();
            yh(eVarPop.f10597a, eVarPop.f10598b);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        m();
    }

    @Override // com.tplink.hellotp.features.device.rangeextender.RECompatTPActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(false);
        if (bundle == null) {
            R9();
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        this.f10589a.l().setIgnoreConnectionUnavailableTracking(true);
        fh("REDetailActivity.TAG_PROGRESS_DIALOG_FRAGMENT");
    }

    public void onEventMainThread(cn.p pVar) {
        r.e("REDetailActivity", "on event: " + pVar.f2164b);
        StatusType statusType = pVar.f2165c;
        String str = pVar.f2166d;
        int i11 = a.f10567a[pVar.f2164b.ordinal()];
        if (i11 == 1) {
            wh(statusType, str);
        } else {
            if (i11 != 2) {
                return;
            }
            xh(statusType, str);
        }
    }

    @Override // android.app.Activity
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        menuItem.getItemId();
        if (menuItem.getItemId() != 16908332) {
            return super.onOptionsItemSelected(menuItem);
        }
        m();
        return true;
    }

    public void yh(String str, Bundle bundle) {
        r.e("REDetailActivity", "showing fragment: " + str);
        if (bundle == null) {
            bundle = new Bundle();
        }
        invalidateOptionsMenu();
        ih(str.equals("REDetailActivity.TAG_DASHBOARD_FRAGMENT") ? sh() : str.equals("REDetailActivity.TAG_SETTINGS_FRAGMENT") ? uh() : str.equals("REDetailActivity.TAG_SETUP_NAME_FRAGMENT") ? vh() : str.equals("REDetailActivity.TAG_CHANGE_PASSWORD_FRAGMENT") ? rh() : str.equals("REDetailActivity.TAG_RE_CLIENTS_LIST_FRAGMENT") ? th() : null, str, bundle);
    }
}
