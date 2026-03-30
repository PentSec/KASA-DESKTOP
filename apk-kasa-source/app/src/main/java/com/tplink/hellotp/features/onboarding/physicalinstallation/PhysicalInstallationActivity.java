package com.tplink.hellotp.features.onboarding.physicalinstallation;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import jj.b;
import pn.a;
import qi.d;
import qi.g;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class PhysicalInstallationActivity extends TPActivity implements d {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19163o = "PhysicalInstallationActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f19164p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final String f19165q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f19166r;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f19167f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f19168g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f19169i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private AddDeviceViewType f19170k;

    static {
        String simpleName = PhysicalInstallationActivity.class.getSimpleName();
        f19164p = simpleName + ".EXTRA_KEY_DEVICE_ID";
        f19165q = simpleName + ".EXTRA_KEY_IS_FROM_ONBOARDING";
        f19166r = a.a();
    }

    private void oh() {
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            String str = f19164p;
            if (extras.containsKey(str)) {
                this.f19167f = getIntent().getStringExtra(str);
            }
        }
        if (getIntent() != null) {
            Bundle extras2 = getIntent().getExtras();
            String str2 = f19165q;
            if (extras2.containsKey(str2)) {
                this.f19169i = getIntent().getBooleanExtra(str2, true);
            }
        }
        if (getIntent() == null || !getIntent().getExtras().containsKey("EXTRA_ADD_DEVICE_TYPE")) {
            return;
        }
        this.f19170k = AddDeviceViewType.fromValue(getIntent().getStringExtra("EXTRA_ADD_DEVICE_TYPE"));
    }

    private void ph() {
        Fragment fragmentA;
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f19167f);
        this.f19168g = deviceContextZ;
        if (deviceContextZ == null && this.f19170k == null) {
            th();
        }
        DeviceContext deviceContext = this.f19168g;
        if (deviceContext != null) {
            fragmentA = wj.a.b(deviceContext, this.f19169i);
        } else {
            AddDeviceViewType addDeviceViewType = this.f19170k;
            fragmentA = addDeviceViewType != null ? wj.a.a(addDeviceViewType, this.f19169i) : null;
        }
        g gVar = (g) fragmentA;
        if (fragmentA == null) {
            return;
        }
        gVar.q8(this);
        L2(fragmentA, b.f80171d4);
    }

    private boolean qh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean rh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    private void sh() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP));
        finish();
    }

    private void th() {
        setResult(-1);
        finish();
    }

    public static void uh(Activity activity, String str, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) PhysicalInstallationActivity.class);
        intent.putExtra(f19164p, str);
        intent.putExtra(f19165q, z11);
        activity.startActivityForResult(intent, f19166r);
    }

    public static void vh(Activity activity, boolean z11, String str) {
        Intent intent = new Intent(activity, (Class<?>) PhysicalInstallationActivity.class);
        intent.putExtra("EXTRA_ADD_DEVICE_TYPE", str);
        intent.putExtra(f19165q, z11);
        activity.startActivityForResult(intent, f19166r);
    }

    @Override // qi.d
    public void A6() {
        th();
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f19163o, r.d(e11));
        }
    }

    @Override // qi.d
    public void ga() {
        if (getSupportFragmentManager() != null && rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    @Override // qi.d
    public void o8() {
        th();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            return;
        }
        if (rh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else if (this.f19169i) {
            sh();
        } else {
            finish();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        oh();
        ph();
    }

    @Override // qi.d
    public void p2() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP));
        finish();
    }
}
