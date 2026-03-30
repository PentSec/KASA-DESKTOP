package com.tplink.hellotp.features.onboarding.roomsetting;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.roomsetting.custom.CustomLocationFragment;
import com.tplink.hellotp.features.onboarding.roomsetting.location.RoomSettingFragment;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class RoomSettingActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public static final int f19334o = pn.a.a();

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f19335p = RoomSettingActivity.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19336f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private DeviceContext f19337g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f19338i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private nk.a f19339k = new b();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f19340a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ nk.b f19341b;

        a(Fragment fragment, nk.b bVar) {
            this.f19340a = fragment;
            this.f19341b = bVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            RoomSettingActivity.this.L2(this.f19340a, this.f19341b.f());
        }
    }

    class b implements nk.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void b0() {
            RoomSettingActivity.this.sh();
            RoomSettingActivity.this.finish();
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void c0() {
            RoomSettingActivity.this.setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
            RoomSettingActivity.this.finish();
        }

        @Override // nk.a
        public void i() {
            RoomSettingActivity roomSettingActivity = RoomSettingActivity.this;
            roomSettingActivity.uh(CustomLocationFragment.me(roomSettingActivity.f19337g.getDeviceId()));
        }
    }

    private com.tplink.hellotp.features.onboarding.b rh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void sh() {
        Intent intent = new Intent();
        d.c(intent, this.f19336f);
        setResult(-1, intent);
    }

    private void th() {
        uh(RoomSettingFragment.de(this.f19337g, true));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void uh(Fragment fragment) {
        nk.b bVar = (nk.b) fragment;
        bVar.a2(this.f19339k);
        this.f19338i.post(new a(fragment, bVar));
    }

    public static void vh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        wh(activity, bVar, null);
    }

    public static void wh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        Intent intent = new Intent(activity, (Class<?>) RoomSettingActivity.class);
        d.c(intent, bVar);
        if (onboardingFlowControlState != null) {
            OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
        }
        activity.startActivityForResult(intent, f19334o);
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
            r.b(f19335p, r.d(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getSupportFragmentManager().getBackStackEntryCount() > 1) {
            getSupportFragmentManager().popBackStack();
        } else {
            this.f19339k.c0();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f19338i = new Handler();
        com.tplink.hellotp.features.onboarding.b bVarRh = rh();
        this.f19336f = bVarRh;
        this.f19337g = (DeviceContext) bVarRh.getData();
        th();
    }
}
