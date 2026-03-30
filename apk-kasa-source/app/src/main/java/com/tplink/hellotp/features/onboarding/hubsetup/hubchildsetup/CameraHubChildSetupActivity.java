package com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.d;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.selecthub.ChildSelectHubFragment;
import com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.fragment.PostSetupFirmwareUpdateFragment;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.i;
import u7.j;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubChildSetupActivity extends AbstractMvpActivity<b, com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a> implements b, on.a, gj.b {

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f18894q = "CameraHubChildSetupActivity";

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public static final int f18895r = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f18896k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f18897o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private DeviceContext f18898p;

    class a implements com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f18899a;

        a(DeviceContext deviceContext) {
            this.f18899a = deviceContext;
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void a() {
            CameraHubChildSetupActivity.this.p();
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void b() {
            CameraHubChildSetupActivity.this.Bh();
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.a
        public void c() {
            CameraHubChildSetupActivity.this.Hh(this.f18899a);
        }
    }

    private boolean Ah(DeviceContext deviceContext) {
        List<DeviceContext> listX = this.f10589a.c().x(deviceContext);
        return listX != null && listX.size() >= 16;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Bh() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_PREV_STEP));
        finish();
    }

    private boolean Ch() {
        return getSupportFragmentManager().getBackStackEntryCount() == 2;
    }

    private void Dh() {
        AdditionalHubNeededFragment additionalHubNeededFragmentUd = AdditionalHubNeededFragment.ud();
        additionalHubNeededFragmentUd.P6(this);
        L2(additionalHubNeededFragmentUd, additionalHubNeededFragmentUd.f());
    }

    private void Eh(DeviceContext deviceContext) {
        L2(PostSetupFirmwareUpdateFragment.Wd(deviceContext, this.f18896k.e0(), new a(deviceContext), Boolean.TRUE), PostSetupFirmwareUpdateFragment.A);
    }

    private void Fh() {
        Lh("parent_device_unreachable");
        HubOfflineFragment hubOfflineFragmentAd = HubOfflineFragment.Ad(this.f18896k.e0());
        hubOfflineFragmentAd.P6(this);
        L2(hubOfflineFragmentAd, hubOfflineFragmentAd.f());
    }

    private void Gh() {
        RefreshHubsStatusFragment refreshHubsStatusFragmentUd = RefreshHubsStatusFragment.ud(this.f18896k.e0());
        refreshHubsStatusFragmentUd.P6(this);
        L2(refreshHubsStatusFragmentUd, refreshHubsStatusFragmentUd.f());
        ((com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a) getPresenter()).x0();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Hh(DeviceContext deviceContext) {
        L2(SearchCameraHubChildFragment.ud(this.f18896k.e0()), SearchCameraHubChildFragment.f18920i);
        getPresenter().B7(deviceContext);
    }

    private void Ih() {
        ChildSelectHubFragment childSelectHubFragmentDd = ChildSelectHubFragment.Dd();
        childSelectHubFragmentDd.P6(this);
        L2(childSelectHubFragmentDd, childSelectHubFragmentDd.f());
    }

    public static void Jh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Intent intent = new Intent(activity, (Class<?>) CameraHubChildSetupActivity.class);
        d.c(intent, bVar);
        activity.startActivityForResult(intent, f18895r);
    }

    private void Kh() {
        AnalyticsUtil.b(null, false);
    }

    private void Lh(String str) {
        AnalyticsUtil.k(null, this.f18896k.e0(), str);
    }

    private void vh(DeviceContext deviceContext) {
        if (gj.a.a(deviceContext)) {
            Fh();
        } else if (Ah(deviceContext)) {
            Dh();
        } else {
            this.f18897o = deviceContext;
            Eh(deviceContext);
        }
    }

    private com.tplink.hellotp.features.onboarding.b xh() {
        if (getIntent() == null) {
            return null;
        }
        return d.a(getIntent());
    }

    private gj.c yh() {
        try {
            LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
            if (lifecycleOwnerFindFragmentById instanceof gj.c) {
                return (gj.c) lifecycleOwnerFindFragmentById;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f18894q, r.d(e11));
            return null;
        }
    }

    private void zh() {
        Gh();
    }

    @Override // gj.b
    public void Gd() {
        Intent intent = new Intent();
        if (this.f18898p != null) {
            this.f18896k = new c.b(this.f18896k).p(this.f18898p).k();
        }
        d.c(intent, this.f18896k);
        setResult(-1, intent);
        finish();
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().replace(i.content, fragment, str).addToBackStack(null).commitAllowingStateLoss();
            }
        } catch (IllegalStateException e11) {
            r.b(f18894q, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b
    public void Rd(List<DeviceContext> list) {
        if (list == null || list.isEmpty()) {
            finish();
        } else if (list.size() > 1) {
            Ih();
        } else {
            vh(list.get(0));
        }
    }

    @Override // gj.b
    public void a0() {
        DeviceContext deviceContext = this.f18897o;
        if (deviceContext != null) {
            Hh(deviceContext);
        } else {
            zh();
        }
    }

    @Override // gj.b
    public void e1(DeviceContext deviceContext) {
        vh(deviceContext);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        gj.c cVarYh = yh();
        if (cVarYh == null || !cVarYh.onBackPressed()) {
            if (Ch()) {
                Bh();
                return;
            } else {
                super.onBackPressed();
                return;
            }
        }
        r.a(f18894q, "block backPress on page" + cVarYh.f());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f18896k = xh();
        zh();
    }

    @Override // gj.b
    public void p() {
        Kh();
        w00.a.i(this);
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b
    public void q0(DeviceContext deviceContext) {
        this.f18898p = deviceContext;
        CameraHubChildConnectedFragment cameraHubChildConnectedFragmentYd = CameraHubChildConnectedFragment.yd(this.f18896k.e0());
        cameraHubChildConnectedFragmentYd.P6(this);
        L2(cameraHubChildConnectedFragmentYd, cameraHubChildConnectedFragmentYd.f());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: wh, reason: merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.a i1() {
        return new c(zd0.a.s(this), this.f10589a.c(), this.f10589a.p(), (com.tplink.hellotp.data.kasacare.d) this.f10589a.h().get(com.tplink.hellotp.data.kasacare.d.class));
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.hubchildsetup.b
    public void xg() {
        Lh("device_discovery_failed");
        L2(NoHubChildFoundFragment.ud(new Bundle()), NoHubChildFoundFragment.f18910k);
    }
}
