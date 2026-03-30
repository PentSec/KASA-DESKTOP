package com.tplink.hellotp.features.onboarding.installguide;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.util.r;
import pn.a;
import qi.d;
import qi.g;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class InstallGuideActivity extends TPActivity implements d {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f18983i = "InstallGuideActivity";

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f18984k = a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private b f18985f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f18986g;

    private b oh() {
        if (getIntent() == null) {
            return null;
        }
        setResult(0);
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    private void ph() {
        if (getIntent() == null) {
            return;
        }
        if (getIntent().getExtras().containsKey("EXTRA_ADD_DEVICE_TYPE")) {
            this.f18986g = getIntent().getStringExtra("EXTRA_ADD_DEVICE_TYPE");
        } else {
            this.f18985f = oh();
        }
    }

    private void qh() {
        Fragment fragmentC;
        b bVar = this.f18985f;
        if (bVar != null) {
            fragmentC = jj.a.a(bVar.e0());
        } else {
            String str = this.f18986g;
            fragmentC = str != null ? fl.a.c(AddDeviceViewType.fromValue(str), true) : null;
        }
        if (fragmentC == null) {
            return;
        }
        ((g) fragmentC).q8(this);
        L2(fragmentC, jj.b.f80171d4);
    }

    private boolean rh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof pn.d)) {
            return false;
        }
        return ((pn.d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    private boolean sh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    private void th() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
        finish();
    }

    public static void uh(Activity activity, b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        Intent intent = new Intent(activity, (Class<?>) InstallGuideActivity.class);
        com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
        if (onboardingFlowControlState != null) {
            OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
        }
        activity.startActivityForResult(intent, f18984k);
    }

    public static void vh(Activity activity, b bVar, OnboardingFlowControlState onboardingFlowControlState, int i11) {
        Intent intent = new Intent(activity, (Class<?>) InstallGuideActivity.class);
        com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
        if (onboardingFlowControlState != null) {
            OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
        }
        OnboardingFlowControlState.setFor(intent, i11);
        activity.startActivityForResult(intent, f18984k);
    }

    public static void wh(Activity activity, String str) {
        Intent intent = new Intent(activity, (Class<?>) InstallGuideActivity.class);
        intent.putExtra("EXTRA_ADD_DEVICE_TYPE", str);
        activity.startActivity(intent);
    }

    @Override // qi.d
    public void A6() {
        setResult(-1);
        finish();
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
            r.b(f18983i, r.d(e11));
        }
    }

    @Override // qi.d
    public void ga() {
        if (getSupportFragmentManager() == null) {
            return;
        }
        if (sh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else if (this.f18986g != null) {
            finish();
        }
    }

    @Override // qi.d
    public void o8() {
        setResult(0);
        finish();
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (rh()) {
            return;
        }
        if (sh()) {
            getSupportFragmentManager().popBackStackImmediate();
        } else {
            th();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
        qh();
    }

    @Override // qi.d
    public void p2() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
        finish();
    }
}
