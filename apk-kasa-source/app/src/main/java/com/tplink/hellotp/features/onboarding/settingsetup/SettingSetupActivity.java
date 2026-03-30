package com.tplink.hellotp.features.onboarding.settingsetup;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tplink.hellotp.activity.TPActivity;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.setdevicename.SetDeviceNameFragment;
import com.tplink.hellotp.features.onboarding.c;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.installguide.smartswitch.NumberOfSmartSwitchDataModel;
import com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.ActivityNotificationFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.SelectNightVisionModeFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.powersavemode.CameraPowerSaveModeFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.CheckWifiLightFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.PairSecondSwitchFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.SecondSwitchSetupFragment;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.b;
import com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.d;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchCountSelectionFragment;
import com.tplink.hellotp.util.r;
import com.tplink.smarthome.model.TimeZoneInfo;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.List;
import u7.j;
import vm.f;
import x7.i;

/* JADX INFO: loaded from: classes3.dex */
public class SettingSetupActivity extends TPActivity implements on.a {

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public static final int f19371p = pn.a.a();

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private static final String f19372q = SettingSetupActivity.class.getSimpleName();

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.b f19373f;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private SettingSetupFlowOrderResolver f19375i;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f19374g = 0;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private FragmentManager.OnBackStackChangedListener f19376k = new a();

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.onboarding.settingsetup.a f19377o = new b();

    class a implements FragmentManager.OnBackStackChangedListener {
        a() {
        }

        @Override // androidx.fragment.app.FragmentManager.OnBackStackChangedListener
        public void onBackStackChanged() {
            int backStackEntryCount = SettingSetupActivity.this.getSupportFragmentManager().getBackStackEntryCount();
            int unused = SettingSetupActivity.this.f19374g;
            r.a(SettingSetupActivity.f19372q, "BackStack count lastKnown = " + SettingSetupActivity.this.f19374g + " latest = " + backStackEntryCount);
            SettingSetupActivity.this.f19374g = backStackEntryCount;
            SettingSetupActivity.this.Bh();
        }
    }

    class b implements com.tplink.hellotp.features.onboarding.settingsetup.a {
        b() {
        }

        @Override // com.tplink.hellotp.features.onboarding.settingsetup.a
        public void a(DeviceContext deviceContext) {
            if (deviceContext != null) {
                SettingSetupActivity settingSetupActivity = SettingSetupActivity.this;
                settingSetupActivity.f19373f = new c.b(settingSetupActivity.f19373f).p(deviceContext).k();
            }
            SettingSetupActivity.this.Jh();
        }
    }

    class c implements ThreeWaySwitchCountSelectionFragment.d {
        c() {
        }

        @Override // com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchCountSelectionFragment.d
        public void a() {
            SettingSetupActivity.this.vh();
        }

        @Override // com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchCountSelectionFragment.d
        public void b() {
            SettingSetupActivity.this.Jh();
        }
    }

    private List<String> Ah() {
        return this.f19375i.a((DeviceContext) this.f19373f.getData());
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public Fragment Bh() {
        if (getSupportFragmentManager().getBackStackEntryCount() == 1) {
            return getSupportFragmentManager().findFragmentByTag(yh());
        }
        return null;
    }

    private com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a Ch() {
        zd0.a aVarT = zd0.a.t(this.f10589a);
        TimeZoneInfo timeZoneInfo = new TimeZoneInfo(i.e());
        f fVarA = this.f10589a.i().a();
        return new com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a(new b.C0329b().o(aVarT).z(timeZoneInfo).t(fVarA).q(new vm.a(this.f10589a.i().b())).y(this.f10589a.p()).u(this.f10589a.i().b()).x((d) this.f10589a.h().get(d.class)).n());
    }

    private void Dh() {
        if (getWindow() == null) {
            return;
        }
        getWindow().setSoftInputMode(2);
    }

    private void Eh() {
        getSupportFragmentManager().addOnBackStackChangedListener(this.f19376k);
        if (OnboardingFlowControlState.NAVIGATE_END_OF_STEP.equals(zh())) {
            Ih();
            return;
        }
        String strYh = yh();
        Fragment fragmentLh = Lh(strYh);
        if (fragmentLh == null) {
            return;
        }
        L2(fragmentLh, strYh);
    }

    private boolean Fh(int i11) {
        return i11 + 1 >= Ah().size();
    }

    private boolean Gh() {
        return getSupportFragmentManager().getBackStackEntryCount() > 1;
    }

    private void Ih() {
        for (String str : Ah()) {
            Fragment fragmentLh = Lh(str);
            if (fragmentLh == null) {
                return;
            } else {
                L2(fragmentLh, str);
            }
        }
        Dh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Jh() {
        int iXh = xh();
        if (Fh(iXh)) {
            Kh();
            finish();
            return;
        }
        String str = Ah().get(iXh + 1);
        Fragment fragmentLh = Lh(str);
        if (fragmentLh == null) {
            return;
        }
        L2(fragmentLh, str);
    }

    private void Kh() {
        Intent intent = new Intent();
        com.tplink.hellotp.features.onboarding.d.c(intent, this.f19373f);
        setResult(-1, intent);
    }

    @Nullable
    private Fragment Lh(String str) {
        DeviceContext deviceContext = (DeviceContext) this.f19373f.getData();
        if (SetDeviceNameFragment.A.equals(str)) {
            com.tplink.hellotp.features.onboarding.wifisetup.backgroundtasks.a aVarCh = Ch();
            aVarCh.r(deviceContext);
            aVarCh.o(deviceContext);
            if (td0.b.a0(deviceContext)) {
                aVarCh.l(io.b.d(io.b.c()));
                aVarCh.q(deviceContext);
            }
            SetDeviceNameFragment setDeviceNameFragmentLe = SetDeviceNameFragment.Le(deviceContext, true);
            setDeviceNameFragmentLe.re(this.f19377o);
            return setDeviceNameFragmentLe;
        }
        if (CustomizeIconFragment.I.equals(str)) {
            CustomizeIconFragment customizeIconFragmentVe = CustomizeIconFragment.Ve(deviceContext);
            customizeIconFragmentVe.qf(this.f19377o);
            return customizeIconFragmentVe;
        }
        if (ActivityNotificationFragment.f19388v.equals(str)) {
            ActivityNotificationFragment activityNotificationFragmentWd = ActivityNotificationFragment.Wd(deviceContext);
            activityNotificationFragmentWd.ce(this.f19377o);
            return activityNotificationFragmentWd;
        }
        if (SecondSwitchSetupFragment.f19515o.equals(str)) {
            SecondSwitchSetupFragment secondSwitchSetupFragmentUd = SecondSwitchSetupFragment.ud();
            secondSwitchSetupFragmentUd.yd(this.f19377o);
            NumberOfSmartSwitchDataModel.a().c();
            return secondSwitchSetupFragmentUd;
        }
        if (ThreeWaySwitchCountSelectionFragment.f20044r.equals(str)) {
            return Hh(deviceContext, NumberOfSmartSwitchDataModel.a().b());
        }
        if (PairSecondSwitchFragment.f19501o.equals(str)) {
            PairSecondSwitchFragment pairSecondSwitchFragmentUd = PairSecondSwitchFragment.ud();
            pairSecondSwitchFragmentUd.yd(this.f19377o);
            return pairSecondSwitchFragmentUd;
        }
        if (CheckWifiLightFragment.f19481r.equals(str)) {
            CheckWifiLightFragment checkWifiLightFragmentAd = CheckWifiLightFragment.Ad();
            checkWifiLightFragmentAd.Cd(this.f19377o);
            return checkWifiLightFragmentAd;
        }
        if (CameraPowerSaveModeFragment.f19471r.equals(str)) {
            CameraPowerSaveModeFragment cameraPowerSaveModeFragmentOd = CameraPowerSaveModeFragment.Od(deviceContext);
            cameraPowerSaveModeFragmentOd.Wd(this.f19377o);
            return cameraPowerSaveModeFragmentOd;
        }
        if (!SelectNightVisionModeFragment.A.equals(str)) {
            return null;
        }
        SelectNightVisionModeFragment selectNightVisionModeFragmentDe = SelectNightVisionModeFragment.de(deviceContext);
        selectNightVisionModeFragmentDe.je(this.f19377o);
        return selectNightVisionModeFragmentDe;
    }

    public static void Mh(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, OnboardingFlowControlState onboardingFlowControlState) {
        Intent intent = new Intent(activity, (Class<?>) SettingSetupActivity.class);
        com.tplink.hellotp.features.onboarding.d.c(intent, bVar);
        if (onboardingFlowControlState != null) {
            OnboardingFlowControlState.setFor(intent, onboardingFlowControlState);
        }
        activity.startActivityForResult(intent, f19371p);
    }

    private com.tplink.hellotp.features.onboarding.b wh() {
        if (getIntent() == null) {
            return null;
        }
        return com.tplink.hellotp.features.onboarding.d.a(getIntent());
    }

    private int xh() {
        Fragment fragmentFindFragmentById = getSupportFragmentManager().findFragmentById(u7.i.content);
        if (fragmentFindFragmentById == null) {
            return -1;
        }
        try {
            int iIndexOf = Ah().indexOf(fragmentFindFragmentById.getTag());
            if (iIndexOf < 0) {
                return -1;
            }
            return iIndexOf;
        } catch (IndexOutOfBoundsException e11) {
            r.b(f19372q, r.d(e11));
            return -1;
        }
    }

    private String yh() {
        return Ah().get(0);
    }

    @Nullable
    private OnboardingFlowControlState zh() {
        return OnboardingFlowControlState.extractFrom(getIntent());
    }

    public Fragment Hh(DeviceContext deviceContext, NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling numberOfSwitchUserInstalling) {
        if (numberOfSwitchUserInstalling == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.UNKNOWN) {
            return ThreeWaySwitchCountSelectionFragment.le(new c());
        }
        if (numberOfSwitchUserInstalling == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.TWO) {
            Jh();
            return null;
        }
        vh();
        return null;
    }

    @Override // on.a
    public void L2(Fragment fragment, String str) {
        try {
            FragmentManager supportFragmentManager = getSupportFragmentManager();
            if (fragment.isAdded()) {
                supportFragmentManager.beginTransaction().show(fragment).commit();
            } else {
                supportFragmentManager.beginTransaction().add(u7.i.content, fragment, str).addToBackStack(str).commit();
            }
        } catch (IllegalStateException e11) {
            r.b(f19372q, r.d(e11));
        }
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (Gh()) {
            getSupportFragmentManager().popBackStackImmediate();
        }
    }

    @Override // com.tplink.hellotp.activity.TPActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(j.activity_base_layout);
        this.f19373f = wh();
        this.f19375i = new SettingSetupFlowOrderResolver();
        Eh();
    }

    public void vh() {
        NumberOfSmartSwitchDataModel.a().c();
        Kh();
        finish();
    }
}
