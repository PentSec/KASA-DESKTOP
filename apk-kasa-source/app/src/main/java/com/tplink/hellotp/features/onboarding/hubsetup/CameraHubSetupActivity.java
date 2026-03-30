package com.tplink.hellotp.features.onboarding.hubsetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.lifecycle.LifecycleOwner;
import com.tplink.hellotp.data.kasacare.d;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.hubsetup.selecthub.SelectHubFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.ui.mvp.AbstractMvpActivity;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import u7.i;
import u7.j;
import vm.f;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubSetupActivity extends AbstractMvpActivity<b, com.tplink.hellotp.features.onboarding.hubsetup.a> implements b, on.a, fj.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private static final String f18837p = "CameraHubSetupActivity";

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public static final int f18838q = pn.a.a();

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f18839k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private DeviceContext f18840o;

    class a implements com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f18841a;

        a(DeviceContext deviceContext) {
            this.f18841a = deviceContext;
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void a() {
            CameraHubSetupActivity cameraHubSetupActivity = CameraHubSetupActivity.this;
            cameraHubSetupActivity.f18839k = new c.b(cameraHubSetupActivity.f18839k).p(this.f18841a).q(Boolean.TRUE).k();
            CameraHubSetupActivity.this.zh(this.f18841a);
        }

        @Override // com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.b
        public void b() {
            CameraHubSetupActivity cameraHubSetupActivity = CameraHubSetupActivity.this;
            cameraHubSetupActivity.f18839k = new c.b(cameraHubSetupActivity.f18839k).p(this.f18841a).q(Boolean.FALSE).k();
            CameraHubSetupActivity.this.zh(this.f18841a);
        }
    }

    private fj.b Ah() {
        try {
            LifecycleOwner lifecycleOwnerFindFragmentById = getSupportFragmentManager().findFragmentById(i.content);
            if (lifecycleOwnerFindFragmentById instanceof fj.b) {
                return (fj.b) lifecycleOwnerFindFragmentById;
            }
            return null;
        } catch (ClassCastException e11) {
            r.b(f18837p, r.d(e11));
            return null;
        }
    }

    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a Bh() {
        zd0.a aVarT = zd0.a.t(this.f10589a);
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(x7.i.e());
        f fVarA = this.f10589a.i().a();
        vm.a aVar = new vm.a(this.f10589a.i().b());
        return new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a(new b.C0329b().o(aVarT).z(timeZoneInfo).t(fVarA).q(aVar).y(this.f10589a.p()).u(this.f10589a.i().b()).p(this.f10589a.c()).w((u8.a) this.f10589a.h().get(u8.a.class)).r((d) this.f10589a.h().get(d.class)).n());
    }

    private void Ch() {
        Bundle bundle = new Bundle();
        bundle.putString(SearchCameraHubFragment.f18859o, this.f18839k.e0().getValue());
        SearchCameraHubFragment searchCameraHubFragmentYd = SearchCameraHubFragment.yd(bundle);
        searchCameraHubFragmentYd.Ic(this);
        L2(searchCameraHubFragmentYd, SearchCameraHubFragment.f18858k);
        ((com.tplink.hellotp.features.onboarding.hubsetup.a) getPresenter()).o6();
    }

    public static void Dh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar) {
        Intent intent = new Intent(activity, (Class<?>) CameraHubSetupActivity.class);
        com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
        activity.startActivityForResult(intent, f18838q);
    }

    private void Eh(String str) {
        AnalyticsUtil.k(this.f18840o, this.f18839k.e0(), str);
    }

    private void wh(DeviceContext deviceContext) {
        new com.tplink.hellotp.features.onboarding.postsetupfirmwareupdate.c(zd0.a.t(this.f10589a)).g(deviceContext, new a(deviceContext));
    }

    private com.tplink.hellotp.features.onboarding.b yh() {
        if (getIntent() == null) {
            return null;
        }
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void zh(DeviceContext deviceContext) {
        Intent intent = new Intent();
        com.tplink.hellotp.features.onboarding.c cVarK = new c.b(this.f18839k).p(deviceContext).k();
        this.f18839k = cVarK;
        com.tplink.hellotp.features.onboarding.d.c(intent, cVarK);
        setResult(-1, intent);
        finish();
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.b
    public void D6() {
        Eh("device_discovery_failed");
        NoHubFoundFragment noHubFoundFragmentUd = NoHubFoundFragment.ud(new Bundle());
        noHubFoundFragmentUd.Ic(this);
        L2(noHubFoundFragmentUd, noHubFoundFragmentUd.f());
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
            r.b(f18837p, r.d(e11));
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.b
    public void Ta(DeviceContext deviceContext) {
        this.f18840o = deviceContext;
        Bundle bundle = new Bundle();
        bundle.putString(ConfigCameraHubFragment.f18850i, this.f18839k.e0().getValue());
        L2(ConfigCameraHubFragment.ud(bundle), ConfigCameraHubFragment.f18849g);
        getPresenter().A3(deviceContext);
        getPresenter().y4(deviceContext);
    }

    @Override // fj.a
    public void a0() {
        Ch();
    }

    @Override // fj.a
    public void ab() {
        Ta(this.f18840o);
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.b
    public void d8() {
        Eh("device_discovery_failed");
        CameraHubSetupFailureFragment cameraHubSetupFailureFragmentUd = CameraHubSetupFailureFragment.ud();
        cameraHubSetupFailureFragmentUd.Ic(this);
        L2(cameraHubSetupFailureFragmentUd, cameraHubSetupFailureFragmentUd.f());
    }

    @Override // fj.a
    public void e1(DeviceContext deviceContext) {
        Ta(deviceContext);
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        fj.b bVarAh = Ah();
        if (bVarAh == null || !bVarAh.onBackPressed()) {
            super.onBackPressed();
            return;
        }
        r.a(f18837p, "block backPress on page" + bVarAh.f());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity, com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f18839k = yh();
        Ch();
    }

    @Override // fj.a
    public void p() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.EXIT));
        finish();
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.b
    public void q0(DeviceContext deviceContext) {
        if (deviceContext != null) {
            wh(deviceContext);
        } else {
            zh(deviceContext);
        }
    }

    @Override // fj.a
    public void rc() {
        setResult(-1, OnboardingFlowControlState.setFor(new Intent(), OnboardingFlowControlState.NAVIGATE_END_OF_PREV_STEP));
        finish();
    }

    @Override // com.tplink.hellotp.features.onboarding.hubsetup.b
    public void t8(ArrayList<DeviceContext> arrayList) {
        SelectHubFragment selectHubFragmentCd = SelectHubFragment.Cd(arrayList);
        selectHubFragmentCd.Ic(this);
        L2(selectHubFragmentCd, selectHubFragmentCd.f());
    }

    @Override // com.tplink.hellotp.ui.mvp.AbstractMvpActivity
    @NonNull
    /* JADX INFO: renamed from: xh, reason: merged with bridge method [inline-methods] and merged with bridge method [inline-methods] */
    public com.tplink.hellotp.features.onboarding.hubsetup.a i1() {
        UserContext userContextO = td0.c.o(zd0.a.t(this.f10589a));
        com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a aVarBh = Bh();
        return new c(zd0.a.s(this), userContextO, this.f10589a.c().getDiscoveryManager(), new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.c(zd0.a.s(x7.i.e())), aVarBh);
    }
}
