package com.tplink.hellotp.features.onboarding.softap;

import an.i;
import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.softap.connecting.ConnectingToDeviceFragment;
import com.tplink.hellotp.features.onboarding.softap.selectdevice.SelectDeviceFragment;
import com.tplink.hellotp.features.setup.OnboardingNetworkChecker;
import com.tplink.hellotp.util.r;
import sk.k;
import sk.l;
import u7.j;
import vm.h;

/* JADX INFO: loaded from: classes3.dex */
public class SoftAPSetupActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private static final String f19577o = "SoftAPSetupActivity";

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f19578p = pn.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f19579q = pn.a.a();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private h f19580f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19581g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private Handler f19582i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private k f19583k = new b();

    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ Fragment f19584a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ l f19585b;

        a(Fragment fragment, l lVar) {
            this.f19584a = fragment;
            this.f19585b = lVar;
        }

        @Override // java.lang.Runnable
        public void run() {
            SoftAPSetupActivity.this.L2(this.f19584a, this.f19585b.getTAG());
        }
    }

    class b implements k {
        b() {
        }

        @Override // sk.k
        public void a(int i11) {
            SoftAPSetupActivity.this.setResult(-1, OnboardingFlowControlState.setFor(OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_CERTAIN_OF_PREV_STEP), i11));
            SoftAPSetupActivity.this.finish();
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void a0() {
            SoftAPSetupActivity.this.Eh();
            SoftAPSetupActivity.this.Ch();
        }

        @Override // sk.k
        public void b() {
            SoftAPSetupActivity.this.Hh();
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void b0() {
            SoftAPSetupActivity.this.Gh();
            SoftAPSetupActivity.this.finish();
        }

        @Override // sk.k
        public void c() {
            SoftAPSetupActivity.this.Ih(SelectDeviceFragment.Dd(SoftAPSetupActivity.this.f19581g));
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void c0() {
            SoftAPSetupActivity.this.setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
            SoftAPSetupActivity.this.finish();
        }

        @Override // sk.k
        public void d() {
            SoftAPSetupActivity.this.Ih(DeviceWiFiNotFindFragment.INSTANCE.a(SoftAPSetupActivity.this.f19581g));
        }

        @Override // sk.k
        public void e() {
            SoftAPSetupActivity softAPSetupActivity = SoftAPSetupActivity.this;
            softAPSetupActivity.f19580f = ((TPActivity) softAPSetupActivity).f10589a.i().b();
            boolean zK = SoftAPSetupActivity.this.f19580f.k();
            boolean zG = SoftAPSetupActivity.this.f19580f.g();
            boolean zQ = i.q(SoftAPSetupActivity.this, "android.permission.ACCESS_FINE_LOCATION");
            if (zK && zG) {
                b();
                return;
            }
            if ((!zK && zQ) || zd0.a.r().o0()) {
                g();
            } else {
                SoftAPSetupActivity.this.Ih(EnableLocationFragment.Od());
            }
        }

        @Override // sk.k
        public void f() {
            SoftAPSetupActivity.this.Ih(UnableToConnectDeviceFragment.Ad(SoftAPSetupActivity.this.f19581g));
        }

        @Override // sk.k
        public void g() {
            SoftAPSetupActivity.this.Ih(ManualJoinDeviceFragment.Ld(SoftAPSetupActivity.this.f19581g));
        }

        @Override // sk.k
        public void h(com.tplink.hellotp.features.onboarding.b bVar) {
            SoftAPSetupActivity.this.f19581g = bVar;
        }

        @Override // sk.k
        public void j(String str) {
            if (str == null || str.startsWith("1.")) {
                SoftAPSetupActivity.this.Ih(new ConnectingErrorWiringDeviceFragment());
            } else {
                SoftAPSetupActivity.this.Ih(new ConnectingErrorWiringDeviceV2Fragment());
            }
        }

        @Override // com.tplink.hellotp.features.onboarding.e
        public void p() {
            SoftAPSetupActivity.this.zh();
        }
    }

    private com.tplink.hellotp.features.onboarding.b Ah() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    @Nullable
    private l Bh() {
        try {
            return (l) getSupportFragmentManager().findFragmentById(u7.i.content);
        } catch (ClassCastException e11) {
            r.b(f19577o, r.d(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Ch() {
        h hVarB = this.f10589a.i().b();
        this.f19580f = hVarB;
        Ih(Fh(hVarB.k(), this.f19580f.g(), i.q(this, "android.permission.ACCESS_FINE_LOCATION"), an.h.b(this)));
    }

    private void Dh() {
        if (new OnboardingNetworkChecker().d(this)) {
            return;
        }
        new com.tplink.hellotp.features.onboarding.wifisetup.networklist.d(this).h(x7.l.x().w(this));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Eh() {
        this.f19581g = new c.b(this.f19581g).l(null).p(null).k();
    }

    private Fragment Fh(boolean z11, boolean z12, boolean z13, boolean z14) {
        return (z14 || zd0.a.r().p0()) ? (z11 && z12) ? (AddDeviceViewType.DEVICE_SMART_SWITCH == this.f19581g.e0() || AddDeviceViewType.DEVICE_SMART_DIMMER_HS220 == this.f19581g.e0()) ? w00.a.a(this, null, this.f19581g.e0().getValue(), this.f19581g.getType(), this.f19581g.getModel()) : ConnectingToDeviceFragment.Dd(this.f19581g) : ((z11 || !z13) && !zd0.a.r().o0() && (z14 || !zd0.a.r().p0())) ? EnableLocationFragment.Od() : ManualJoinDeviceFragment.Ld(this.f19581g) : EnableNearbyDeviceFragment.INSTANCE.a();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Gh() {
        Intent intent = new Intent();
        d.c(intent, this.f19581g);
        setResult(-1, intent);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh() {
        Ih((AddDeviceViewType.DEVICE_SMART_SWITCH == this.f19581g.e0() || AddDeviceViewType.DEVICE_SMART_DIMMER_HS220 == this.f19581g.e0()) ? w00.a.a(this, this.f19581g.i0(), this.f19581g.e0().getValue(), this.f19581g.getType(), this.f19581g.getModel()) : ConnectingToDeviceFragment.Dd(this.f19581g));
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Multi-variable type inference failed */
    public void Ih(Fragment fragment) {
        l lVar = (l) fragment;
        lVar.ma(this.f19583k);
        this.f19582i.post(new a(fragment, lVar));
    }

    public static void Jh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Intent intent = new Intent(activity, (Class<?>) SoftAPSetupActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, f19578p);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT));
        finish();
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(u7.i.content, fragment, str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f19577o, r.d(e11));
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, Intent intent) {
        super.onActivityResult(i11, i12, intent);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (fragmentFindFragmentById != null) {
            fragmentFindFragmentById.onActivityResult(i11, i12, intent);
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        l lVarBh = Bh();
        if (lVarBh == null || !lVarBh.onBackPressed()) {
            super.onBackPressed();
            return;
        }
        r.a(f19577o, "onBackPressed handled by " + lVarBh.getTAG());
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f19582i = new Handler();
        this.f19581g = Ah();
        Dh();
        Ch();
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onRequestPermissionsResult(int i11, @NonNull String[] strArr, @NonNull int[] iArr) {
        super.onRequestPermissionsResult(i11, strArr, iArr);
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (fragmentFindFragmentById != null) {
            fragmentFindFragmentById.onRequestPermissionsResult(i11, strArr, iArr);
        }
    }
}
