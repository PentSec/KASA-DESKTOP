package com.tplink.hellotp.features.onboarding.softble;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.softap.ConnectingErrorWiringDeviceFragment;
import com.tplink.hellotp.features.onboarding.softap.selectdevice.SelectDeviceFragment;
import com.tplink.hellotp.features.onboarding.softble.connecting.ConnectingToBLEDeviceFragment;
import com.tplink.hellotp.util.r;
import sk.k;
import sk.l;
import u7.i;
import u7.j;
import vm.h;

/* JADX INFO: loaded from: classes3.dex */
public class SoftBleSetupActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public static final int f19661k = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19662f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private Handler f19663g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private k f19664i = new b();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f19665a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f19666b;

        a(Fragment fragment, l lVar) {
            this.f19665a = fragment;
            this.f19666b = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SoftBleSetupActivity.this.L2(this.f19665a, this.f19666b.getTAG());
        }
    }

    private Fragment Ah(boolean z11, boolean z12) {
        return (z11 && z12) ? ConnectingToBLEDeviceFragment.Dd(this.f19662f) : EnableBLELocationFragment.Gd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        Intent intent = new Intent();
        d.c(intent, this.f19662f);
        setResult(-1, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void Ch(Fragment fragment) {
        l lVar = (l) fragment;
        lVar.ma(this.f19664i);
        this.f19663g.post(new a(fragment, lVar));
    }

    public static void Dh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Intent intent = new Intent(activity, (Class<?>) SoftBleSetupActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, f19661k);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void vh() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT));
        finish();
    }

    private com.tplink.hellotp.features.onboarding.b wh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    @Nullable
    private l xh() {
        try {
            return (l) getSupportFragmentManager().findFragmentById(i.content);
        } catch (ClassCastException e11) {
            r.b("SoftBleSetupActivity", r.d(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void yh() {
        h hVarB = this.f10589a.i().b();
        Ch(Ah(hVarB.k(), hVarB.g()));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        this.f19662f = new c.b(this.f19662f).n(null).p(null).k();
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b("SoftBleSetupActivity", r.d(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        l lVarXh = xh();
        if (lVarXh == null || !lVarXh.onBackPressed()) {
            super.onBackPressed();
            return;
        }
        r.a("SoftBleSetupActivity", "onBackPressed handled by " + lVarXh.getTAG());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f19663g = new Handler();
        this.f19662f = wh();
        yh();
    }

    class b implements k {
        b() {
        }

        @Override // sk.k
        public void a(int i11) {
            SoftBleSetupActivity.this.setResult(-1, OnboardingFlowControlState.setFor(OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_CERTAIN_OF_PREV_STEP), i11));
            SoftBleSetupActivity.this.finish();
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void a0() {
            SoftBleSetupActivity.this.zh();
            SoftBleSetupActivity.this.yh();
        }

        @Override // sk.k
        public void b() {
            SoftBleSetupActivity.this.Ch(ConnectingToBLEDeviceFragment.Dd(SoftBleSetupActivity.this.f19662f));
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void b0() {
            SoftBleSetupActivity.this.Bh();
            SoftBleSetupActivity.this.finish();
        }

        @Override // sk.k
        public void c() {
            SoftBleSetupActivity.this.Ch(SelectDeviceFragment.Dd(SoftBleSetupActivity.this.f19662f));
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void c0() {
            SoftBleSetupActivity.this.setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
            SoftBleSetupActivity.this.finish();
        }

        @Override // sk.k
        public void f() {
            SoftBleSetupActivity.this.Ch(UnableToConnectBleDeviceFragment.ud(SoftBleSetupActivity.this.f19662f));
        }

        @Override // sk.k
        public void h(com.tplink.hellotp.features.onboarding.b bVar) {
            SoftBleSetupActivity.this.f19662f = bVar;
        }

        @Override // sk.k
        public void j(String str) {
            SoftBleSetupActivity.this.Ch(new ConnectingErrorWiringDeviceFragment());
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void p() {
            SoftBleSetupActivity.this.vh();
        }

        @Override // sk.k
        public void d() {
        }

        @Override // sk.k
        public void e() {
        }

        @Override // sk.k
        public void g() {
        }
    }
}
