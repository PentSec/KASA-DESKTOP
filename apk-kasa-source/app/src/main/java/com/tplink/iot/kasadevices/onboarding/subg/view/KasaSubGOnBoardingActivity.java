package com.tplink.iot.kasadevices.onboarding.subg.view;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProviders;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVKe110DetailActivity;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGDisplaySettingFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareDoneFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.firmware.KasaSubGQsFirmwareTransferFailFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallActivateNewValveFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallBeforeYouStartFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallChooseProperAdapterFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallNewValveFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallPowerOnValveFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.KasaTRVInstallWirelessLEDNotBlinkingFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallEnablePairingModeFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallNotBlinkingHelpFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallPlaceDeviceFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallPowerOnFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallTestDeviceFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110InstallTestDeviceHelpFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.kasatrv.ke110.KasaKE110SubGNoFoundFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGCompleteFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGHubEmptyFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGHubListFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGNoFoundFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSearchingDeviceFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.pairing.KasaSubGSelectInheritInfoFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup.KasaSubGQsAvatarFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup.KasaSubGQsLocationCustomFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup.KasaSubGQsLocationSelectFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.quicksetup.KasaSubGQsNicknameFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaHubLoadMaxFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110BindTrvFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaKE110SetupDoneFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110Fragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindKE110GuideFragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVBindSingleKE110Fragment;
import com.tplink.iot.kasadevices.onboarding.subg.view.roomthermostat.KasaTRVSetupDoneFragment;
import com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.base.j;
import com.tplink.iot.view.quicksetup.sub.SubGQsFirmwareRestartGuideFragment;
import com.tplink.iot.view.quicksetup.sub.common.SubDeviceModel;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import uo.y;

/* JADX INFO: loaded from: classes4.dex */
@Route(path = "/onboarding/SubGOnboarding")
public class KasaSubGOnBoardingActivity extends FragmentPagerBaseActivity {

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private SubGViewModel f44590g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private String f44591i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private String f44592k;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f44593a;

        static {
            int[] iArr = new int[SubGOnboardingEntry.values().length];
            f44593a = iArr;
            try {
                iArr[SubGOnboardingEntry.SELECT_CATEGORY_NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f44593a[SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f44593a[SubGOnboardingEntry.BIND_NEW_TRV_OB.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f44593a[SubGOnboardingEntry.HUB_DETAIL_PAGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f44593a[SubGOnboardingEntry.BIND_NEW_TRV.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private void Ah() {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Bh(View view) {
        Hh();
        vh();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Ch(p20.a aVar) {
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        if (num.intValue() == 20001) {
            Gh();
        } else if (num.intValue() == 20002) {
            onBackPressed();
        }
    }

    public static void Dh(Context context, String str, String str2, SubGOnboardingEntry subGOnboardingEntry, String str3) {
        Intent intent = new Intent(context, (Class<?>) KasaSubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str2);
        bundle.putString("device_id_md5", str);
        bundle.putSerializable("ObdEntryExtra", subGOnboardingEntry);
        bundle.putString("ke110_device_id", str3);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public static void Eh(Context context, String str, String str2, SubGOnboardingEntry subGOnboardingEntry) {
        Intent intent = new Intent(context, (Class<?>) KasaSubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str2);
        bundle.putString("device_id_md5", str);
        bundle.putSerializable("ObdEntryExtra", subGOnboardingEntry);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    public static void Fh(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) KasaSubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str);
        bundle.putSerializable("ObdEntryExtra", SubGOnboardingEntry.SELECT_CATEGORY_NEW);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private void Gh() {
        new TPMaterialDialogV3.Builder(this).i(getString(R.string.onboarding_new_ipc_almost_done_hint)).l(getString(R.string.action_cancel), R.color.common_iot_light_black, null).p(getString(R.string.action_exit), R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: is.b
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                this.f79595a.Bh(view);
            }
        }).show();
    }

    private void Hh() {
        this.f44590g.f2();
    }

    private void Ih() {
        this.f44590g.Z0().observe(this, new Observer() { // from class: is.a
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f79594a.Ch((p20.a) obj);
            }
        });
    }

    private void uh() {
        if (this.f44590g.J0().isCamera()) {
            if (!TextUtils.isEmpty(this.f44591i)) {
                this.f44590g.t2(this.f44591i);
            }
            Od("SubCameraPowerUpFragment.TAG", null);
        } else if (TextUtils.isEmpty(this.f44591i)) {
            fh(KasaSubGHubListFragment.class);
        } else {
            this.f44590g.t2(this.f44591i);
            th();
        }
    }

    private void vh() {
        if (this.f44590g.N0() == SubGOnboardingEntry.HUB_DETAIL_PAGE || this.f44590g.N0() == SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING || this.f44590g.N0() == SubGOnboardingEntry.BIND_NEW_TRV_OB) {
            finish();
        } else if (this.f44590g.N0() == SubGOnboardingEntry.BIND_NEW_TRV) {
            zh();
        } else {
            j.N(this);
        }
    }

    private void wh() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f44590g.s2(extras.getString("device", "T100"), false);
        this.f44591i = extras.getString("device_id_md5");
        this.f44592k = extras.getString("ke110_device_id");
        SubGOnboardingEntry subGOnboardingEntry = (SubGOnboardingEntry) extras.getSerializable("ObdEntryExtra");
        if (subGOnboardingEntry != null) {
            this.f44590g.y2(subGOnboardingEntry);
        }
        String str = this.f44592k;
        if (str != null) {
            this.f44590g.x2(str);
        }
    }

    private void xh() {
        String strH0 = this.f44590g.H0();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH0);
        if (baseALIoTDeviceW0 == null) {
            Ah();
            return;
        }
        if (!baseALIoTDeviceW0.isTapoRemodelKasaHub()) {
            Ah();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaHubDetailActivity.class);
        intent.putExtra("device_id_md5", strH0);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    private void zh() {
        String strH = ac0.a.h(this.f44590g.L0());
        if (TPIoTClientManager.W0(strH) == null) {
            Ah();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaTRVKe110DetailActivity.class);
        intent.putExtra("device_id_md5", strH);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity
    protected void mh() {
        lh(KasaSubGHubEmptyFragment.class);
        lh(KasaSubGHubListFragment.class);
        lh(KasaSubGSearchingDeviceFragment.class);
        lh(KasaSubGNoFoundFragment.class);
        lh(KasaSubGSelectInheritInfoFragment.class);
        lh(KasaSubGCompleteFragment.class);
        lh(KasaSubGQsNicknameFragment.class);
        lh(KasaSubGQsLocationSelectFragment.class);
        lh(KasaSubGQsLocationCustomFragment.class);
        lh(KasaSubGQsAvatarFragment.class);
        lh(KasaSubGQsFirmwareFragment.class);
        lh(KasaSubGQsFirmwareDoneFragment.class);
        lh(KasaSubGQsFirmwareTransferFailFragment.class);
        lh(SubGQsFirmwareRestartGuideFragment.class);
        lh(KasaSubGDisplaySettingFragment.class);
        lh(KasaTRVInstallBeforeYouStartFragment.class);
        lh(KasaTRVInstallNewValveFragment.class);
        lh(KasaTRVInstallChooseProperAdapterFragment.class);
        lh(KasaTRVInstallPowerOnValveFragment.class);
        lh(KasaTRVInstallActivateNewValveFragment.class);
        lh(KasaTRVInstallWirelessLEDNotBlinkingFragment.class);
        lh(KasaKE110InstallPowerOnFragment.class);
        lh(KasaKE110InstallEnablePairingModeFragment.class);
        lh(KasaKE110InstallNotBlinkingHelpFragment.class);
        lh(KasaKE110SubGNoFoundFragment.class);
        lh(KasaKE110InstallTestDeviceFragment.class);
        lh(KasaKE110InstallTestDeviceHelpFragment.class);
        lh(KasaKE110InstallPlaceDeviceFragment.class);
        lh(KasaKE110BindTrvFragment.class);
        lh(KasaKE110SetupDoneFragment.class);
        lh(KasaHubLoadMaxFragment.class);
        lh(KasaTRVBindKE110GuideFragment.class);
        lh(KasaTRVBindKE110Fragment.class);
        lh(KasaTRVBindSingleKE110Fragment.class);
        lh(KasaTRVSetupDoneFragment.class);
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 123 && i12 == -1) {
            yh();
        }
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (getCanBack()) {
            eh();
        } else if (ts.a.a(KasaSubGHubEmptyFragment.class).equals(getStackTopFragmentTag())) {
            finish();
        }
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity, com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f44590g = (SubGViewModel) ViewModelProviders.of(this).get(SubGViewModel.class);
        wh();
        Ih();
        uh();
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity
    protected void ph(@NonNull String str, Bundle bundle, int i11) {
        if (ts.a.a(KasaSubGHubEmptyFragment.class).equals(str)) {
            i11 = 2;
        }
        super.ph(str, bundle, i11);
    }

    @Override // com.tplink.iot.kasadevicescommon.view.FragmentPagerBaseActivity
    protected boolean qh(String str) {
        return "SwitchQuickSetupGuideFragment".equalsIgnoreCase(str) || "SwitchQuickSetupNameFragment".equalsIgnoreCase(str) || "SwitchQuickSetupAvatarFragment".equalsIgnoreCase(str);
    }

    public void th() {
        if (this.f44590g.J0() == SubDeviceModel.TRV_KE110) {
            fh(KasaKE110InstallPowerOnFragment.class);
        } else if (this.f44590g.J0().isSubgTRV()) {
            fh(KasaTRVInstallBeforeYouStartFragment.class);
            y.b(this.f44590g.J0().value());
        }
    }

    public void yh() {
        int i11 = a.f44593a[this.f44590g.N0().ordinal()];
        if (i11 == 1 || i11 == 2 || i11 == 3) {
            Ah();
        } else if (i11 == 4) {
            xh();
        } else {
            if (i11 != 5) {
                return;
            }
            zh();
        }
    }
}
