package com.tplink.hellotp.features.onboarding.dimmercalibration;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.dimmercalibration.configminmaxthreshold.SetMaxThresholdFragment;
import com.tplink.hellotp.features.onboarding.dimmercalibration.configminmaxthreshold.SetMinThresholdFragment;
import com.tplink.hellotp.features.onboarding.dimmercalibration.testcalibration.TestCalibrationFragment;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.setup.installguide.installguideitems.InstallGuideWithWebViewFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import pn.d;
import u7.i;
import u7.j;
import ui.a;

/* JADX INFO: loaded from: classes3.dex */
public class DimmerCalibrationActivity extends TPActivity implements a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f18715k = pn.a.a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f18716o = DimmerCalibrationActivity.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private DeviceContext f18717f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private boolean f18718g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private boolean f18719i = false;

    private void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(f18716o).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f18716o, r.d(e11));
        }
    }

    private void oh() {
        FragmentManager supportFragmentManager = getSupportFragmentManager();
        for (int i11 = 0; i11 < supportFragmentManager.getBackStackEntryCount(); i11++) {
            supportFragmentManager.popBackStack();
        }
    }

    private void ph() {
        if (getIntent() == null) {
            return;
        }
        this.f18717f = (DeviceContextImpl) getIntent().getSerializableExtra("EXTRA_DEVICE_CONTEXT");
        boolean z11 = false;
        this.f18718g = getIntent().getBooleanExtra("EXTRA_START_FOR_RESULT", false);
        if (this.f18717f.getMaxThresholdEnable() != null && this.f18717f.getMaxThresholdEnable().intValue() == 1) {
            z11 = true;
        }
        this.f18719i = z11;
    }

    private boolean qh() {
        LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
        if (lifecycleOwnerFindFragmentById == null || !(lifecycleOwnerFindFragmentById instanceof d)) {
            return false;
        }
        return ((d) lifecycleOwnerFindFragmentById).onBackPressed();
    }

    public static void sh(Activity activity, DeviceContext deviceContext, boolean z11) {
        Intent intent = new Intent(activity, (Class<?>) DimmerCalibrationActivity.class);
        intent.putExtra("EXTRA_DEVICE_CONTEXT", (DeviceContextImpl) deviceContext);
        intent.putExtra("EXTRA_START_FOR_RESULT", z11);
        if (z11) {
            activity.startActivityForResult(intent, f18715k);
        } else {
            activity.startActivity(intent);
        }
    }

    @Override // ui.a
    public void E6() {
        L2(SetMinThresholdFragment.pe(this.f18717f, this.f18718g), SetMinThresholdFragment.L);
    }

    @Override // ui.a
    public void Eb() {
        oh();
        if (this.f18719i) {
            L2(SetMaxThresholdFragment.je(this.f18717f, this.f18718g), SetMaxThresholdFragment.A);
        } else {
            L2(SetMinThresholdFragment.pe(this.f18717f, false), SetMinThresholdFragment.L);
        }
    }

    @Override // ui.a
    public void H3() {
        L2(FlickeringHelpFragment.yd(), FlickeringHelpFragment.f18740k);
    }

    @Override // ui.a
    public void V9() {
        if (this.f18718g) {
            setResult(-1);
        }
        finish();
    }

    @Override // ui.a
    public void a8() {
        L2(FlickeringCheckFragment.Ad(), FlickeringCheckFragment.f18730q);
    }

    @Override // ui.a
    public void g2() {
        L2(CalibrationCompleteFragment.yd(this.f18718g, this.f18717f), CalibrationCompleteFragment.f18709o);
    }

    @Override // ui.a
    public void la() {
        Bundle bundle = new Bundle();
        bundle.putString(InstallGuideWithWebViewFragment.f20750b, "https://www.tp-link.com/us/faq-2101.html");
        InstallGuideWithWebViewFragment.Jc(bundle).show(getSupportFragmentManager(), InstallGuideWithWebViewFragment.f20749a);
    }

    @Override // ui.a
    public void o9() {
        L2(DimmerCalibrationHelpFragment.Ad(this.f18717f), DimmerCalibrationHelpFragment.f18720r);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (qh()) {
            return;
        }
        super.onBackPressed();
        if (getSupportFragmentManager().getBackStackEntryCount() == 0) {
            rh();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        ph();
        if (this.f18719i) {
            L2(SetMaxThresholdFragment.je(this.f18717f, this.f18718g), SetMaxThresholdFragment.A);
        } else {
            L2(SetMinThresholdFragment.pe(this.f18717f, this.f18718g), SetMinThresholdFragment.L);
        }
    }

    public void rh() {
        if (this.f18718g) {
            setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP));
        }
        finish();
    }

    @Override // ui.a
    public void v3() {
        L2(TestCalibrationFragment.Ed(this.f18717f), TestCalibrationFragment.f18781q);
    }
}
