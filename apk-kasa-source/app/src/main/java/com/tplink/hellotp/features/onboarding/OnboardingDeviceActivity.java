package com.tplink.hellotp.features.onboarding;

import android.app.Activity;
import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcelable;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.device.deviceavailability.AddNewDeviceActivity;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.r;
import com.tplink.iot.view.quicksetup.common.FurtherSelectDeviceModelActivity;
import com.tplink.libbaseui.base.core.l;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes3.dex */
public class OnboardingDeviceActivity extends TPActivity {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f18609s = "OnboardingDeviceActivity";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static final String f18610v = OnboardingDeviceActivity.class.getSimpleName() + ".EXTRA_ONBOARDING_CRITERIA";

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private AddDeviceViewType f18611f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f18612g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f18613i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private OnboardingCriteria f18614k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.flow.b f18615o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private b f18616p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private Handler f18617q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private String f18618r;

    class a implements Runnable {
        a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            OnboardingDeviceActivity onboardingDeviceActivity = OnboardingDeviceActivity.this;
            com.tplink.hellotp.features.onboarding.flow.b bVar = onboardingDeviceActivity.f18615o;
            OnboardingDeviceActivity onboardingDeviceActivity2 = OnboardingDeviceActivity.this;
            onboardingDeviceActivity.f18616p = bVar.d(onboardingDeviceActivity2, onboardingDeviceActivity2.f18616p, null);
            if (OnboardingDeviceActivity.this.f18616p.k0() == null) {
                r.a(OnboardingDeviceActivity.f18609s, "No more onboarding steps. Exit.");
                OnboardingDeviceActivity.this.finish();
                try {
                    AddNewDeviceActivity.Companion companion = AddNewDeviceActivity.INSTANCE;
                    l.b(AddNewDeviceActivity.class);
                    FurtherSelectDeviceModelActivity.Companion companion2 = FurtherSelectDeviceModelActivity.INSTANCE;
                    l.b(FurtherSelectDeviceModelActivity.class);
                } catch (ClassNotFoundException e11) {
                    e11.printStackTrace();
                }
            }
        }
    }

    private void Ah(b bVar, boolean z11) {
        try {
            AnalyticsUtil.b((DeviceContext) bVar.getData(), z11);
        } catch (ClassCastException e11) {
            r.b(f18609s, r.d(e11));
        }
    }

    private b Bh(b bVar) {
        DeviceContext deviceContext = (DeviceContext) bVar.getData();
        if (deviceContext == null) {
            return bVar;
        }
        ((DeviceContextImpl) deviceContext).mergeFrom((DeviceContextImpl) this.f10589a.c().z(deviceContext.getDeviceId()));
        return new c.b(bVar).p(deviceContext).k();
    }

    @NonNull
    private b sh() {
        this.f18616p = new c(this.f18611f, this.f18612g, this.f18613i, this.f18615o.e());
        DeviceContext deviceContextTh = th();
        if (deviceContextTh != null) {
            this.f18616p = new c.b(this.f18616p).p(deviceContextTh).m(this.f18618r).k();
        }
        return this.f18616p;
    }

    @Nullable
    private DeviceContext th() {
        OnboardingCriteria onboardingCriteria = this.f18614k;
        if (onboardingCriteria == null) {
            return null;
        }
        String discoveredDeviceId = onboardingCriteria.getDiscoveredDeviceId();
        if (TextUtils.isEmpty(discoveredDeviceId)) {
            return null;
        }
        return this.f18614k.getSupportGSSFlow() ? this.f10589a.c().B(discoveredDeviceId) : this.f10589a.c().z(discoveredDeviceId);
    }

    @Nullable
    private void uh() {
        if (getIntent() == null) {
            return;
        }
        Intent intent = getIntent();
        String str = f18610v;
        if (intent.hasExtra(str)) {
            Parcelable parcelableExtra = getIntent().getParcelableExtra(str);
            if (parcelableExtra instanceof OnboardingCriteria) {
                OnboardingCriteria onboardingCriteria = (OnboardingCriteria) parcelableExtra;
                this.f18614k = onboardingCriteria;
                AddDeviceViewType addDeviceViewTypeFromValue = AddDeviceViewType.fromValue(onboardingCriteria.getAddDeviceViewTypeVal());
                this.f18611f = addDeviceViewTypeFromValue;
                this.f18612g = addDeviceViewTypeFromValue.getDeviceType().toString();
                this.f18613i = this.f18611f.getModel();
                this.f18618r = this.f18614k.getLinkingAuthorizationUrl();
            }
        }
    }

    private void vh(int i11, int i12, Intent intent) {
        if (i12 == 0) {
            Ah(this.f18616p, false);
            finish();
            return;
        }
        if (i12 == -1) {
            OnboardingFlowControlState onboardingFlowControlStateExtractFrom = OnboardingFlowControlState.extractFrom(intent);
            b bVarA = d.a(intent);
            if (bVarA != null) {
                this.f18616p = bVarA;
            }
            if (OnboardingFlowControlState.NAVIGATE_PREV_STEP.equals(onboardingFlowControlStateExtractFrom)) {
                b bVarB = this.f18615o.b(this, this.f18616p, null);
                this.f18616p = bVarB;
                if (bVarB.k0() == null) {
                    Ah(this.f18616p, false);
                    finish();
                    return;
                }
                return;
            }
            if (OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP.equals(onboardingFlowControlStateExtractFrom)) {
                this.f18616p = this.f18615o.b(this, this.f18616p, OnboardingFlowControlState.NAVIGATE_END_OF_STEP);
                return;
            }
            if (OnboardingFlowControlState.EXIT.equals(onboardingFlowControlStateExtractFrom)) {
                Ah(this.f18616p, false);
                yh();
                finish();
                return;
            }
            if (OnboardingFlowControlState.RESTART.equals(onboardingFlowControlStateExtractFrom)) {
                b bVarSh = sh();
                this.f18616p = bVarSh;
                this.f18616p = this.f18615o.a(this, bVarSh, null);
                return;
            }
            OnboardingFlowControlState onboardingFlowControlState = OnboardingFlowControlState.NAVIGATE_CERTAIN_OF_PREV_STEP;
            if (onboardingFlowControlState.equals(onboardingFlowControlStateExtractFrom)) {
                this.f18616p = this.f18615o.f(this, this.f18616p, onboardingFlowControlState, OnboardingFlowControlState.extractStepFrom(intent));
                return;
            }
            if (wh() || xh()) {
                this.f18616p = Bh(this.f18616p);
            }
            if (wh()) {
                Ah(this.f18616p, true);
                yh();
            }
            this.f18617q.postDelayed(new a(), this.f18615o.c(this.f18616p) ? 2000L : 0L);
        }
    }

    private boolean wh() {
        return OnboardingStep.SUCCESSFUL_SETUP.equals(this.f18616p.k0());
    }

    private boolean xh() {
        return OnboardingStep.FIRMWARE_UPDATE.equals(this.f18616p.k0());
    }

    private void yh() {
        com.tplink.hellotp.features.onboarding.a.a();
    }

    public static void zh(Activity activity, @NonNull OnboardingCriteria onboardingCriteria) {
        Intent intent = new Intent(activity, (Class<?>) OnboardingDeviceActivity.class);
        intent.putExtra(f18610v, onboardingCriteria);
        activity.startActivity(intent);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        vh(i11, i12, intent);
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (Build.VERSION.SDK_INT != 26) {
            setRequestedOrientation(1);
        }
        this.f18617q = new Handler();
        uh();
        if (this.f18611f == null) {
            finish();
        } else {
            this.f18615o = com.tplink.hellotp.features.onboarding.flow.c.b(this.f18614k);
            this.f18616p = sh();
        }
        this.f18616p = this.f18615o.a(this, this.f18616p, null);
    }
}
