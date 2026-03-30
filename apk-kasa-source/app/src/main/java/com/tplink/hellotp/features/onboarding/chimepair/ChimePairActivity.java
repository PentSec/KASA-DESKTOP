package com.tplink.hellotp.features.onboarding.chimepair;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplinkra.iot.devices.DeviceContext;
import jj.b;
import qi.d;
import qi.g;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class ChimePairActivity extends TPActivity implements d {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f18648k = "ChimePairActivity";

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final String f18649o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final String f18650p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f18651q;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f18652f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f18653g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18654i;

    static {
        String simpleName = ChimePairActivity.class.getSimpleName();
        f18649o = simpleName + ".EXTRA_KEY_DEVICE_ID";
        f18650p = simpleName + ".EXTRA_KEY_IS_FROM_ONBOARDING";
        f18651q = pn.a.a();
    }

    private void oh() {
        if (getIntent() != null) {
            Bundle extras = getIntent().getExtras();
            String str = f18649o;
            if (extras.containsKey(str)) {
                this.f18652f = getIntent().getStringExtra(str);
            }
        }
        if (getIntent() != null) {
            Bundle extras2 = getIntent().getExtras();
            String str2 = f18650p;
            if (extras2.containsKey(str2)) {
                this.f18654i = getIntent().getBooleanExtra(str2, true);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    private void ph() {
        DeviceContext deviceContextZ = this.f10589a.c().z(this.f18652f);
        this.f18653g = deviceContextZ;
        if (deviceContextZ == null) {
            th();
        }
        Fragment fragmentCe = ChimePairFragment.ce(this.f18652f, this.f18654i);
        g gVar = (g) fragmentCe;
        if (fragmentCe == 0) {
            return;
        }
        gVar.q8(this);
        L2(fragmentCe, b.f80171d4);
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

    public static void uh(Activity activity, boolean z11, String str) {
        Intent intent = new Intent(activity, (Class<?>) ChimePairActivity.class);
        intent.putExtra(f18650p, z11);
        intent.putExtra(f18649o, str);
        activity.startActivityForResult(intent, f18651q);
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
            Log.e(f18648k, Log.getStackTraceString(e11));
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
        } else if (this.f18654i) {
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
