package com.tplink.iot.view.quicksetup.sub;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import androidx.databinding.DataBindingUtil;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentTransaction;
import androidx.lifecycle.Observer;
import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelProviders;
import com.alibaba.android.arouter.facade.annotation.Route;
import com.tplink.iot.databinding.ActivitySubGOnBoardingBinding;
import com.tplink.iot.devices.camerahub.view.CameraHubDetailActivity;
import com.tplink.iot.devices.sensor.view.ButtonInstallGuideObFragment;
import com.tplink.iot.devices.sensor.view.ButtonS200DInstallGuideObFragment;
import com.tplink.iot.kasadevices.kasahub.view.KasaHubDetailActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectAlterSensorActivity;
import com.tplink.iot.kasadevices.kasatrv.view.KasaTRVSelectDetectSensorActivity;
import com.tplink.iot.view.ipcamera.onboardingv2.h2;
import com.tplink.iot.view.main.MainActivity;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraChargeBatteryFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraCheckLedStatusFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraCompleteFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraEnablePairingModeFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraLedStillOffFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraPairingDeviceListFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraPowerUpFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraResetDeviceFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraSdCardHintFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraTapoCareIntroduceFragment;
import com.tplink.iot.view.quicksetup.sub.camera.SubCameraWPSQuickPairGuideFragment;
import com.tplink.iot.view.quicksetup.sub.camerainstallguide.SubCameraInstallGuideActivity;
import com.tplink.iot.view.quicksetup.sub.kasa.SubGSearchingDeviceKasaFragment;
import com.tplink.iot.view.quicksetup.sub.sensor.SubGSensorInstallGuideFragment;
import com.tplink.iot.view.quicksetup.sub.switches.SubGSwitchInstallGuideFragment;
import com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupAvatarFragment;
import com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupGuideFragment;
import com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupLocationCustomFragment;
import com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupLocationSelectFragment;
import com.tplink.iot.view.quicksetup.switches.quicksetup.SwitchQuickSetupNameFragment;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGOnboardingEntry;
import com.tplink.iot.viewmodel.quicksetup.subg.SubGViewModel;
import com.tplink.iot.viewmodel.quicksetup.subg.camera.SubCameraCheckHubViewModel;
import com.tplink.kasa_android.R;
import com.tplink.libbasenetwork.base.BaseALIoTDevice;
import com.tplink.libbaseui.base.core.BaseActivity;
import com.tplink.libbaseui.base.utils.TPMaterialDialogV3;
import com.tplink.libtpnetwork.IoTNetwork.TPIoTClientManager;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;
import java.io.Serializable;
import java.util.Iterator;
import java.util.Stack;

/* JADX INFO: loaded from: classes5.dex */
@Route(path = "/onboarding/SubGOnboarding")
public class SubGOnBoardingActivity extends BaseActivity implements h2 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f56536a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Stack<com.tplink.libbaseui.base.utils.o> f56537b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f56538c = true;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private ActivitySubGOnBoardingBinding f56539d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private SubGViewModel f56540e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private String f56541f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private String f56542g;

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f56543a;

        static {
            int[] iArr = new int[SubGOnboardingEntry.values().length];
            f56543a = iArr;
            try {
                iArr[SubGOnboardingEntry.SELECT_CATEGORY_NEW.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f56543a[SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f56543a[SubGOnboardingEntry.HUB_DETAIL_PAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f56543a[SubGOnboardingEntry.TEMPERATURE_CORRECTION.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f56543a[SubGOnboardingEntry.WINDOW_OPEN_DETECTION.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    private SubGAddNewHubFragment Ah() {
        vi(false);
        SubGAddNewHubFragment subGAddNewHubFragment = (SubGAddNewHubFragment) getSupportFragmentManager().findFragmentByTag("SubGAddNewHubFragment.TAG");
        return subGAddNewHubFragment == null ? new SubGAddNewHubFragment() : subGAddNewHubFragment;
    }

    private SubGEnablePairingModeFragment Bh() {
        vi(false);
        SubGEnablePairingModeFragment subGEnablePairingModeFragment = (SubGEnablePairingModeFragment) getSupportFragmentManager().findFragmentByTag("SubGCheckStatusFragment.TAG");
        return subGEnablePairingModeFragment == null ? new SubGEnablePairingModeFragment() : subGEnablePairingModeFragment;
    }

    private SubGCompleteFragment Ch() {
        vi(false);
        SubGCompleteFragment subGCompleteFragment = (SubGCompleteFragment) getSupportFragmentManager().findFragmentByTag("SubGCompleteFragment.TAG");
        return subGCompleteFragment == null ? new SubGCompleteFragment() : subGCompleteFragment;
    }

    private SubGPowerUpDeviceFragment Dh() {
        vi(false);
        SubGPowerUpDeviceFragment subGPowerUpDeviceFragment = (SubGPowerUpDeviceFragment) getSupportFragmentManager().findFragmentByTag("SubGGuideFirstFragment.TAG");
        return subGPowerUpDeviceFragment == null ? new SubGPowerUpDeviceFragment() : subGPowerUpDeviceFragment;
    }

    private SubGHubEmptyFragment Eh() {
        vi(false);
        SubGHubEmptyFragment subGHubEmptyFragment = (SubGHubEmptyFragment) getSupportFragmentManager().findFragmentByTag("SubGHubEmptyFragment.TAG");
        return subGHubEmptyFragment == null ? new SubGHubEmptyFragment() : subGHubEmptyFragment;
    }

    private SubGHubFirmwareUpdateFragment Fh() {
        vi(false);
        SubGHubFirmwareUpdateFragment subGHubFirmwareUpdateFragment = (SubGHubFirmwareUpdateFragment) getSupportFragmentManager().findFragmentByTag("SubGHubFirmwareUpdateFragment.TAG");
        return subGHubFirmwareUpdateFragment == null ? new SubGHubFirmwareUpdateFragment() : subGHubFirmwareUpdateFragment;
    }

    private SubGHubListFragment Gh() {
        vi(false);
        SubGHubListFragment subGHubListFragment = (SubGHubListFragment) getSupportFragmentManager().findFragmentByTag("SubGHubListFragment.TAG");
        return subGHubListFragment == null ? new SubGHubListFragment() : subGHubListFragment;
    }

    private SubGMoreHelpFragment Hh() {
        vi(false);
        SubGMoreHelpFragment subGMoreHelpFragment = (SubGMoreHelpFragment) getSupportFragmentManager().findFragmentByTag("SubGMoreHelpFragment.TAG");
        return subGMoreHelpFragment == null ? new SubGMoreHelpFragment() : subGMoreHelpFragment;
    }

    private SubGNoFoundFragment Ih() {
        vi(false);
        SubGNoFoundFragment subGNoFoundFragment = (SubGNoFoundFragment) getSupportFragmentManager().findFragmentByTag("SubGNoFoundFragment.TAG");
        return subGNoFoundFragment == null ? new SubGNoFoundFragment() : subGNoFoundFragment;
    }

    private SubGNotBlinkingHelpFragmentV2 Jh() {
        vi(false);
        SubGNotBlinkingHelpFragmentV2 subGNotBlinkingHelpFragmentV2 = (SubGNotBlinkingHelpFragmentV2) getSupportFragmentManager().findFragmentByTag("SubGNotBlinkingHelpFragmentV2.TAG");
        return subGNotBlinkingHelpFragmentV2 == null ? new SubGNotBlinkingHelpFragmentV2() : subGNotBlinkingHelpFragmentV2;
    }

    private SubCameraPairingDeviceListFragment Kh() {
        vi(false);
        SubCameraPairingDeviceListFragment subCameraPairingDeviceListFragment = (SubCameraPairingDeviceListFragment) getSupportFragmentManager().findFragmentByTag("SubGPairingDeviceListFragment.TAG");
        return subCameraPairingDeviceListFragment == null ? new SubCameraPairingDeviceListFragment() : subCameraPairingDeviceListFragment;
    }

    private SubGPairingModeFirstGuideFragment Lh() {
        vi(false);
        SubGPairingModeFirstGuideFragment subGPairingModeFirstGuideFragment = (SubGPairingModeFirstGuideFragment) getSupportFragmentManager().findFragmentByTag("SubGPairingModeFirstGuideFragment.TAG");
        return subGPairingModeFirstGuideFragment == null ? new SubGPairingModeFirstGuideFragment() : subGPairingModeFirstGuideFragment;
    }

    private SubGPairingModeSecondGuideFragment Mh() {
        vi(false);
        SubGPairingModeSecondGuideFragment subGPairingModeSecondGuideFragment = (SubGPairingModeSecondGuideFragment) getSupportFragmentManager().findFragmentByTag("SubGPairingModeSecondGuideFragment.TAG");
        return subGPairingModeSecondGuideFragment == null ? new SubGPairingModeSecondGuideFragment() : subGPairingModeSecondGuideFragment;
    }

    private SubGQsFirmwareDoneFragment Nh() {
        vi(false);
        SubGQsFirmwareDoneFragment subGQsFirmwareDoneFragment = (SubGQsFirmwareDoneFragment) getSupportFragmentManager().findFragmentByTag("SubGQsFirmwareDoneFragment.TAG");
        return subGQsFirmwareDoneFragment == null ? new SubGQsFirmwareDoneFragment() : subGQsFirmwareDoneFragment;
    }

    private SubGQsFirmwareFragment Oh() {
        vi(false);
        SubGQsFirmwareFragment subGQsFirmwareFragment = (SubGQsFirmwareFragment) getSupportFragmentManager().findFragmentByTag("SubGQsFirmwareFragment.TAG");
        return subGQsFirmwareFragment == null ? new SubGQsFirmwareFragment() : subGQsFirmwareFragment;
    }

    private SubGQsFirmwareRestartGuideFragment Ph() {
        vi(false);
        SubGQsFirmwareRestartGuideFragment subGQsFirmwareRestartGuideFragment = (SubGQsFirmwareRestartGuideFragment) getSupportFragmentManager().findFragmentByTag("SubGQsFirmwareRestartGuideFragment.TAG");
        return subGQsFirmwareRestartGuideFragment == null ? new SubGQsFirmwareRestartGuideFragment() : subGQsFirmwareRestartGuideFragment;
    }

    private SubGQsFirmwareTransferFailFragment Qh() {
        vi(false);
        SubGQsFirmwareTransferFailFragment subGQsFirmwareTransferFailFragment = (SubGQsFirmwareTransferFailFragment) getSupportFragmentManager().findFragmentByTag("SubGQsFirmwareTransferFailFragment.TAG");
        return subGQsFirmwareTransferFailFragment == null ? new SubGQsFirmwareTransferFailFragment() : subGQsFirmwareTransferFailFragment;
    }

    private SubGRemoveBatteryInsulationTabFragment Rh() {
        vi(false);
        SubGRemoveBatteryInsulationTabFragment subGRemoveBatteryInsulationTabFragment = (SubGRemoveBatteryInsulationTabFragment) getSupportFragmentManager().findFragmentByTag("SubGRemoveBatteryInsulationTabFragment.TAG");
        return subGRemoveBatteryInsulationTabFragment == null ? new SubGRemoveBatteryInsulationTabFragment() : subGRemoveBatteryInsulationTabFragment;
    }

    private SubGRemoveCoverFragment Sh() {
        vi(false);
        SubGRemoveCoverFragment subGRemoveCoverFragment = (SubGRemoveCoverFragment) getSupportFragmentManager().findFragmentByTag("SubGRemoveCoverFragment.TAG");
        return subGRemoveCoverFragment == null ? new SubGRemoveCoverFragment() : subGRemoveCoverFragment;
    }

    private SubGSaveSettingFragment Th() {
        vi(true);
        SubGSaveSettingFragment subGSaveSettingFragment = (SubGSaveSettingFragment) getSupportFragmentManager().findFragmentByTag("SubGSaveSettingFragment.TAG");
        return subGSaveSettingFragment == null ? new SubGSaveSettingFragment() : subGSaveSettingFragment;
    }

    private SubGSearchingDeviceFragment Uh() {
        vi(true);
        SubGSearchingDeviceFragment subGSearchingDeviceFragment = (SubGSearchingDeviceFragment) getSupportFragmentManager().findFragmentByTag("SubGSearchingDeviceFragment.TAG");
        return subGSearchingDeviceFragment == null ? new SubGSearchingDeviceFragment() : subGSearchingDeviceFragment;
    }

    private SubGSearchingDeviceKasaFragment Vh() {
        vi(false);
        SubGSearchingDeviceKasaFragment subGSearchingDeviceKasaFragment = (SubGSearchingDeviceKasaFragment) getSupportFragmentManager().findFragmentByTag("SubGSearchingDeviceKasaFragment.TAG");
        return subGSearchingDeviceKasaFragment == null ? new SubGSearchingDeviceKasaFragment() : subGSearchingDeviceKasaFragment;
    }

    private SubGSelectInheritInfoFragment Wh() {
        vi(false);
        SubGSelectInheritInfoFragment subGSelectInheritInfoFragment = (SubGSelectInheritInfoFragment) getSupportFragmentManager().findFragmentByTag("SubGSelectInheritInfoFragment.TAG");
        return subGSelectInheritInfoFragment == null ? new SubGSelectInheritInfoFragment() : subGSelectInheritInfoFragment;
    }

    private SubGSensorInstallGuideFragment Xh() {
        vi(false);
        SubGSensorInstallGuideFragment subGSensorInstallGuideFragment = (SubGSensorInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("SubGSensorInstallGuideFragment");
        return subGSensorInstallGuideFragment == null ? new SubGSensorInstallGuideFragment() : subGSensorInstallGuideFragment;
    }

    private SubGSetupAvatarFragment Yh() {
        vi(false);
        SubGSetupAvatarFragment subGSetupAvatarFragment = (SubGSetupAvatarFragment) getSupportFragmentManager().findFragmentByTag("SubGSetupAvatarFragment.TAG");
        return subGSetupAvatarFragment == null ? new SubGSetupAvatarFragment() : subGSetupAvatarFragment;
    }

    private SubGSetupLocationCustomFragment Zh() {
        vi(false);
        SubGSetupLocationCustomFragment subGSetupLocationCustomFragment = (SubGSetupLocationCustomFragment) getSupportFragmentManager().findFragmentByTag("SubGSetupLocationCustomFragment.TAG");
        return subGSetupLocationCustomFragment == null ? new SubGSetupLocationCustomFragment() : subGSetupLocationCustomFragment;
    }

    private SubGSetupLocationSelectFragment ai() {
        vi(false);
        SubGSetupLocationSelectFragment subGSetupLocationSelectFragment = (SubGSetupLocationSelectFragment) getSupportFragmentManager().findFragmentByTag("SubGSetupLocationSelectFragment.TAG");
        return subGSetupLocationSelectFragment == null ? new SubGSetupLocationSelectFragment() : subGSetupLocationSelectFragment;
    }

    private SubGSetupNameFragment bi() {
        vi(false);
        SubGSetupNameFragment subGSetupNameFragment = (SubGSetupNameFragment) getSupportFragmentManager().findFragmentByTag("SubGSetupNameFragment.TAG");
        return subGSetupNameFragment == null ? new SubGSetupNameFragment() : subGSetupNameFragment;
    }

    private SubGSwitchInstallGuideFragment ci() {
        vi(false);
        SubGSwitchInstallGuideFragment subGSwitchInstallGuideFragment = (SubGSwitchInstallGuideFragment) getSupportFragmentManager().findFragmentByTag("SubGSwitchInstallGuideFragment");
        return subGSwitchInstallGuideFragment == null ? new SubGSwitchInstallGuideFragment() : subGSwitchInstallGuideFragment;
    }

    private SubGCheckLEDStatusFragment di() {
        vi(false);
        SubGCheckLEDStatusFragment subGCheckLEDStatusFragment = (SubGCheckLEDStatusFragment) getSupportFragmentManager().findFragmentByTag("SubGT100CheckLEDFragment.TAG");
        return subGCheckLEDStatusFragment == null ? new SubGCheckLEDStatusFragment() : subGCheckLEDStatusFragment;
    }

    private SwitchQuickSetupAvatarFragment ei() {
        vi(false);
        SwitchQuickSetupAvatarFragment switchQuickSetupAvatarFragment = (SwitchQuickSetupAvatarFragment) getSupportFragmentManager().findFragmentByTag("SwitchQuickSetupAvatarFragment");
        return switchQuickSetupAvatarFragment == null ? new SwitchQuickSetupAvatarFragment() : switchQuickSetupAvatarFragment;
    }

    private SwitchQuickSetupGuideFragment fi() {
        vi(false);
        SwitchQuickSetupGuideFragment switchQuickSetupGuideFragment = (SwitchQuickSetupGuideFragment) getSupportFragmentManager().findFragmentByTag("SwitchQuickSetupGuideFragment");
        return switchQuickSetupGuideFragment == null ? new SwitchQuickSetupGuideFragment() : switchQuickSetupGuideFragment;
    }

    private void gh() {
        if (this.f56537b.size() <= 1) {
            finish();
            return;
        }
        this.f56537b.pop();
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f56537b.peek();
        wi(oVarPeek.b(), oVarPeek.a(), 4);
    }

    private SwitchQuickSetupLocationCustomFragment gi() {
        vi(false);
        SwitchQuickSetupLocationCustomFragment switchQuickSetupLocationCustomFragment = (SwitchQuickSetupLocationCustomFragment) getSupportFragmentManager().findFragmentByTag("SwitchQuickSetupLocationCustomFragment");
        return switchQuickSetupLocationCustomFragment == null ? new SwitchQuickSetupLocationCustomFragment() : switchQuickSetupLocationCustomFragment;
    }

    private void hh() {
        SubCameraCheckHubViewModel subCameraCheckHubViewModel = (SubCameraCheckHubViewModel) new ViewModelProvider(this).get(SubCameraCheckHubViewModel.class);
        subCameraCheckHubViewModel.o();
        if (!subCameraCheckHubViewModel.p()) {
            Od("SubGHubEmptyFragment.TAG", null);
        } else if (subCameraCheckHubViewModel.q()) {
            ih();
        } else {
            Od("SubGHubListFragment.TAG", null);
        }
    }

    private SwitchQuickSetupLocationSelectFragment hi() {
        vi(false);
        SwitchQuickSetupLocationSelectFragment switchQuickSetupLocationSelectFragment = (SwitchQuickSetupLocationSelectFragment) getSupportFragmentManager().findFragmentByTag("SwitchQuickSetupLocationSelectFragment");
        return switchQuickSetupLocationSelectFragment == null ? new SwitchQuickSetupLocationSelectFragment() : switchQuickSetupLocationSelectFragment;
    }

    private SwitchQuickSetupNameFragment ii() {
        vi(false);
        SwitchQuickSetupNameFragment switchQuickSetupNameFragment = (SwitchQuickSetupNameFragment) getSupportFragmentManager().findFragmentByTag("SwitchQuickSetupNameFragment");
        return switchQuickSetupNameFragment == null ? new SwitchQuickSetupNameFragment() : switchQuickSetupNameFragment;
    }

    private void ji() {
        String strH0 = this.f56540e.H0();
        BaseALIoTDevice baseALIoTDeviceW0 = TPIoTClientManager.W0(strH0);
        if (baseALIoTDeviceW0 == null) {
            ni();
            return;
        }
        if (baseALIoTDeviceW0.isCameraHub()) {
            Intent intent = new Intent(this, (Class<?>) CameraHubDetailActivity.class);
            intent.putExtra("device_id_md5", strH0);
            intent.addFlags(67108864);
            startActivity(intent);
            return;
        }
        if (!baseALIoTDeviceW0.isHub()) {
            ni();
            return;
        }
        Intent intent2 = new Intent(this, (Class<?>) KasaHubDetailActivity.class);
        intent2.putExtra("device_id_md5", strH0);
        intent2.addFlags(67108864);
        startActivity(intent2);
    }

    private void lh() {
        if (this.f56540e.J0().isCamera()) {
            if (TextUtils.isEmpty(this.f56541f)) {
                hh();
                return;
            } else {
                this.f56540e.t2(this.f56541f);
                ih();
                return;
            }
        }
        if (TextUtils.isEmpty(this.f56541f)) {
            Od("SubGHubListFragment.TAG", null);
        } else {
            this.f56540e.t2(this.f56541f);
            kh();
        }
    }

    private void li() {
        String strA1 = this.f56540e.a1();
        if (TPIoTClientManager.W0(strA1) == null) {
            ni();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaTRVSelectAlterSensorActivity.class);
        intent.putExtra("device_id_md5", strA1);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    private void mh() {
        if (this.f56540e.N0() == SubGOnboardingEntry.HUB_DETAIL_PAGE || this.f56540e.N0() == SubGOnboardingEntry.FOLLOW_HUB_ONBOARDING || this.f56540e.N0() == SubGOnboardingEntry.TEMPERATURE_CORRECTION || this.f56540e.N0() == SubGOnboardingEntry.WINDOW_OPEN_DETECTION) {
            ki();
        } else {
            com.tplink.iot.view.quicksetup.base.j.N(this);
        }
    }

    private void mi() {
        String strA1 = this.f56540e.a1();
        if (TPIoTClientManager.W0(strA1) == null) {
            ni();
            return;
        }
        Intent intent = new Intent(this, (Class<?>) KasaTRVSelectDetectSensorActivity.class);
        intent.putExtra("device_id_md5", strA1);
        intent.addFlags(67108864);
        startActivity(intent);
    }

    private ButtonS200DInstallGuideObFragment nh() {
        vi(false);
        ButtonS200DInstallGuideObFragment buttonS200DInstallGuideObFragment = (ButtonS200DInstallGuideObFragment) getSupportFragmentManager().findFragmentByTag("ButtonS200DInstallGuideObFragment");
        return buttonS200DInstallGuideObFragment == null ? new ButtonS200DInstallGuideObFragment() : buttonS200DInstallGuideObFragment;
    }

    private void ni() {
        Intent intent = new Intent(this, (Class<?>) MainActivity.class);
        intent.addFlags(67108864);
        startActivity(intent);
        overridePendingTransition(R.anim.translate_between_interface_bottom_in, R.anim.translate_between_interface_bottom_out);
    }

    private ButtonInstallGuideObFragment oh() {
        vi(false);
        ButtonInstallGuideObFragment buttonInstallGuideObFragment = (ButtonInstallGuideObFragment) getSupportFragmentManager().findFragmentByTag("ButtonInstallGuideObFragment");
        return buttonInstallGuideObFragment == null ? new ButtonInstallGuideObFragment() : buttonInstallGuideObFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void oi(View view) {
        yi();
        mh();
    }

    private void ph() {
        Bundle extras;
        Intent intent = getIntent();
        if (intent == null || (extras = intent.getExtras()) == null) {
            return;
        }
        this.f56540e.s2(extras.getString("device", "T100"), false);
        this.f56541f = extras.getString("device_id_md5");
        SubGOnboardingEntry subGOnboardingEntry = (SubGOnboardingEntry) extras.getSerializable("ObdEntryExtra");
        this.f56536a = extras.getString("trv_device_id_md5");
        if (subGOnboardingEntry != null) {
            this.f56540e.y2(subGOnboardingEntry);
        }
        String str = this.f56536a;
        if (str != null) {
            this.f56540e.A2(str);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void pi(p20.a aVar) {
        Integer num = (Integer) aVar.a();
        if (num == null) {
            return;
        }
        if (num.intValue() == 20001) {
            ti();
        } else if (num.intValue() == 20002) {
            onBackPressed();
        }
    }

    private SubCameraChargeBatteryFragment qh() {
        vi(false);
        SubCameraChargeBatteryFragment subCameraChargeBatteryFragment = (SubCameraChargeBatteryFragment) getSupportFragmentManager().findFragmentByTag("SubCameraChargeBatteryFragment.TAG");
        return subCameraChargeBatteryFragment == null ? new SubCameraChargeBatteryFragment() : subCameraChargeBatteryFragment;
    }

    public static void qi(Context context, String str, String str2, SubGOnboardingEntry subGOnboardingEntry) {
        Intent intent = new Intent(context, (Class<?>) SubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str2);
        bundle.putString("device_id_md5", str);
        bundle.putSerializable("ObdEntryExtra", subGOnboardingEntry);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private SubCameraCheckLedStatusFragment rh() {
        vi(false);
        SubCameraCheckLedStatusFragment subCameraCheckLedStatusFragment = (SubCameraCheckLedStatusFragment) getSupportFragmentManager().findFragmentByTag("SubCameraCheckLedStatusFragment.TAG");
        return subCameraCheckLedStatusFragment == null ? new SubCameraCheckLedStatusFragment() : subCameraCheckLedStatusFragment;
    }

    public static void ri(Context context, String str, String str2, SubGOnboardingEntry subGOnboardingEntry, String str3) {
        Intent intent = new Intent(context, (Class<?>) SubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str2);
        bundle.putString("device_id_md5", str);
        bundle.putSerializable("ObdEntryExtra", subGOnboardingEntry);
        bundle.putString("trv_device_id_md5", str3);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private SubCameraCompleteFragment sh() {
        vi(false);
        SubCameraCompleteFragment subCameraCompleteFragment = (SubCameraCompleteFragment) getSupportFragmentManager().findFragmentByTag("SubCameraCompleteFragment.TAG");
        return subCameraCompleteFragment == null ? new SubCameraCompleteFragment() : subCameraCompleteFragment;
    }

    public static void si(Context context, String str) {
        Intent intent = new Intent(context, (Class<?>) SubGOnBoardingActivity.class);
        Bundle bundle = new Bundle();
        bundle.putString("device", str);
        bundle.putSerializable("ObdEntryExtra", SubGOnboardingEntry.SELECT_CATEGORY_NEW);
        intent.putExtras(bundle);
        context.startActivity(intent);
    }

    private SubCameraEnablePairingModeFragment th() {
        vi(false);
        SubCameraEnablePairingModeFragment subCameraEnablePairingModeFragment = (SubCameraEnablePairingModeFragment) getSupportFragmentManager().findFragmentByTag("SubCameraEnablePairingModeFragment.TAG");
        return subCameraEnablePairingModeFragment == null ? new SubCameraEnablePairingModeFragment() : subCameraEnablePairingModeFragment;
    }

    private void ti() {
        new TPMaterialDialogV3.Builder(this).setMessage(R.string.onboarding_new_ipc_almost_done_hint).k(R.string.action_cancel, R.color.common_iot_light_black, null).n(R.string.action_exit, R.color.common_iot_main_blue, new TPMaterialDialogV3.d() { // from class: com.tplink.iot.view.quicksetup.sub.z
            @Override // com.tplink.libbaseui.base.utils.TPMaterialDialogV3.d
            public final void onClick(View view) {
                this.f56759a.oi(view);
            }
        }).show();
    }

    private SubCameraLedStillOffFragment uh() {
        vi(false);
        SubCameraLedStillOffFragment subCameraLedStillOffFragment = (SubCameraLedStillOffFragment) getSupportFragmentManager().findFragmentByTag("SubCameraLedStillOffFragment.TAG");
        return subCameraLedStillOffFragment == null ? new SubCameraLedStillOffFragment() : subCameraLedStillOffFragment;
    }

    private SubCameraPowerUpFragment vh() {
        vi(false);
        SubCameraPowerUpFragment subCameraPowerUpFragment = (SubCameraPowerUpFragment) getSupportFragmentManager().findFragmentByTag("SubCameraPowerUpFragment.TAG");
        return subCameraPowerUpFragment == null ? new SubCameraPowerUpFragment() : subCameraPowerUpFragment;
    }

    private SubCameraResetDeviceFragment wh() {
        vi(false);
        SubCameraResetDeviceFragment subCameraResetDeviceFragment = (SubCameraResetDeviceFragment) getSupportFragmentManager().findFragmentByTag("SubCameraResetDeviceFragment.TAG");
        return subCameraResetDeviceFragment == null ? new SubCameraResetDeviceFragment() : subCameraResetDeviceFragment;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    private void wi(String str, Bundle bundle, int i11) {
        Fragment fragmentEh;
        int i12;
        Fragment subGHubListFragment = new SubGHubListFragment();
        this.f56542g = str;
        str.hashCode();
        byte b11 = -1;
        switch (str.hashCode()) {
            case -2091011585:
                if (str.equals("SubGRemoveBatteryInsulationTabFragment.TAG")) {
                    b11 = 0;
                }
                break;
            case -1962718278:
                if (str.equals("SubCameraCompleteFragment.TAG")) {
                    b11 = 1;
                }
                break;
            case -1922939831:
                if (str.equals("SubGSearchingDeviceKasaFragment.TAG")) {
                    b11 = 2;
                }
                break;
            case -1873082429:
                if (str.equals("SubGSetupLocationSelectFragment.TAG")) {
                    b11 = 3;
                }
                break;
            case -1800965012:
                if (str.equals("SubGSwitchInstallGuideFragment")) {
                    b11 = 4;
                }
                break;
            case -1772015343:
                if (str.equals("SubGPairingDeviceListFragment.TAG")) {
                    b11 = 5;
                }
                break;
            case -1768688993:
                if (str.equals("SubCameraEnablePairingModeFragment.TAG")) {
                    b11 = 6;
                }
                break;
            case -1623535285:
                if (str.equals("SubGAddNewHubFragment.TAG")) {
                    b11 = 7;
                }
                break;
            case -1573373106:
                if (str.equals("SubGHubFirmwareUpdateFragment.TAG")) {
                    b11 = 8;
                }
                break;
            case -1559829225:
                if (str.equals("SubGGuideFirstFragment.TAG")) {
                    b11 = 9;
                }
                break;
            case -1476370149:
                if (str.equals("SubGHubEmptyFragment.TAG")) {
                    b11 = 10;
                }
                break;
            case -1235719101:
                if (str.equals("SubGT100CheckLEDFragment.TAG")) {
                    b11 = 11;
                }
                break;
            case -1219063310:
                if (str.equals("SubGSensorInstallGuideFragment")) {
                    b11 = 12;
                }
                break;
            case -1136306761:
                if (str.equals("ButtonS200DInstallGuideObFragment")) {
                    b11 = 13;
                }
                break;
            case -944814904:
                if (str.equals("SwitchQuickSetupGuideFragment")) {
                    b11 = 14;
                }
                break;
            case -839048231:
                if (str.equals("SubCameraTapoCareIntroduceFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -779921736:
                if (str.equals("SubGSetupLocationCustomFragment.TAG")) {
                    b11 = 16;
                }
                break;
            case -763822343:
                if (str.equals("SubGMoreHelpFragment.TAG")) {
                    b11 = 17;
                }
                break;
            case -757728017:
                if (str.equals("SubGCheckStatusFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -725224759:
                if (str.equals("SubGQsFirmwareTransferFailFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -528936634:
                if (str.equals("SubCameraWPSQuickPairGuideFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -521701770:
                if (str.equals("SubCameraCheckLedStatusFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -511760727:
                if (str.equals("SubCameraLedStillOffFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -445782907:
                if (str.equals("SubGSearchingDeviceFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -391075774:
                if (str.equals("SubGSelectInheritInfoFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -328723328:
                if (str.equals("SubGQsFirmwareFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -295045252:
                if (str.equals("SubGCompleteFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -269959209:
                if (str.equals("SubCameraPowerUpFragment.TAG")) {
                    b11 = 27;
                }
                break;
            case -181742103:
                if (str.equals("SubCameraSdCardHintFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -86324144:
                if (str.equals("SubCameraChargeBatteryFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 20574216:
                if (str.equals("SubGHubListFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 233599464:
                if (str.equals("SubGRemoveCoverFragment.TAG")) {
                    b11 = 31;
                }
                break;
            case 276144573:
                if (str.equals("SubGSetupNameFragment.TAG")) {
                    b11 = 32;
                }
                break;
            case 552443414:
                if (str.equals("SubGNoFoundFragment.TAG")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 675597835:
                if (str.equals("SubGSetupAvatarFragment.TAG")) {
                    b11 = 34;
                }
                break;
            case 720177901:
                if (str.equals("SwitchQuickSetupAvatarFragment")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 907219621:
                if (str.equals("SwitchQuickSetupLocationSelectFragment")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 993519394:
                if (str.equals("SubGQsFirmwareDoneFragment.TAG")) {
                    b11 = 37;
                }
                break;
            case 1114001760:
                if (str.equals("SubGPairingModeSecondGuideFragment.TAG")) {
                    b11 = 38;
                }
                break;
            case 1429939226:
                if (str.equals("SwitchQuickSetupLocationCustomFragment")) {
                    b11 = 39;
                }
                break;
            case 1442261791:
                if (str.equals("SwitchQuickSetupNameFragment")) {
                    b11 = 40;
                }
                break;
            case 1534409782:
                if (str.equals("ButtonInstallGuideObFragment")) {
                    b11 = 41;
                }
                break;
            case 1654725676:
                if (str.equals("SubGPairingModeFirstGuideFragment.TAG")) {
                    b11 = 42;
                }
                break;
            case 1663337692:
                if (str.equals("SubCameraResetDeviceFragment.TAG")) {
                    b11 = 43;
                }
                break;
            case 1906299659:
                if (str.equals("SubGNotBlinkingHelpFragmentV2.TAG")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 1972589901:
                if (str.equals("SubGQsFirmwareRestartGuideFragment.TAG")) {
                    b11 = 45;
                }
                break;
            case 2116895336:
                if (str.equals("SubGSaveSettingFragment.TAG")) {
                    b11 = 46;
                }
                break;
        }
        switch (b11) {
            case 0:
                subGHubListFragment = Rh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 1:
                subGHubListFragment = sh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 2:
                subGHubListFragment = Vh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 3:
                subGHubListFragment = ai();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 4:
                subGHubListFragment = ci();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 5:
                subGHubListFragment = Kh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 6:
                subGHubListFragment = th();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 7:
                subGHubListFragment = Ah();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 8:
                subGHubListFragment = Fh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 9:
                subGHubListFragment = Dh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 10:
                fragmentEh = Eh();
                i12 = 2;
                break;
            case 11:
                subGHubListFragment = di();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 12:
                subGHubListFragment = Xh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 13:
                subGHubListFragment = nh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 14:
                subGHubListFragment = fi();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 15:
                subGHubListFragment = yh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 16:
                subGHubListFragment = Zh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 17:
                subGHubListFragment = Hh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 18:
                subGHubListFragment = Bh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 19:
                subGHubListFragment = Qh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 20:
                subGHubListFragment = zh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 21:
                subGHubListFragment = rh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 22:
                subGHubListFragment = uh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 23:
                subGHubListFragment = Uh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 24:
                subGHubListFragment = Wh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 25:
                subGHubListFragment = Oh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 26:
                subGHubListFragment = Ch();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 27:
                subGHubListFragment = vh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 28:
                subGHubListFragment = xh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 29:
                subGHubListFragment = qh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 30:
                subGHubListFragment = Gh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 31:
                subGHubListFragment = Sh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 32:
                subGHubListFragment = bi();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 33:
                subGHubListFragment = Ih();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 34:
                subGHubListFragment = Yh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 35:
                subGHubListFragment = ei();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 36:
                subGHubListFragment = hi();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 37:
                subGHubListFragment = Nh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 38:
                subGHubListFragment = Mh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 39:
                subGHubListFragment = gi();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 40:
                subGHubListFragment = ii();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 41:
                subGHubListFragment = oh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 42:
                subGHubListFragment = Lh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 43:
                subGHubListFragment = wh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 44:
                subGHubListFragment = Jh();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 45:
                subGHubListFragment = Ph();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            case 46:
                subGHubListFragment = Th();
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
            default:
                i12 = i11;
                fragmentEh = subGHubListFragment;
                break;
        }
        this.f56538c = true;
        ui(fragmentEh, str, bundle, i12, R.id.content);
    }

    private SubCameraSdCardHintFragment xh() {
        vi(false);
        SubCameraSdCardHintFragment subCameraSdCardHintFragment = (SubCameraSdCardHintFragment) getSupportFragmentManager().findFragmentByTag("SubCameraSdCardHintFragment.TAG");
        return subCameraSdCardHintFragment == null ? new SubCameraSdCardHintFragment() : subCameraSdCardHintFragment;
    }

    private boolean xi(String str) {
        return "SwitchQuickSetupGuideFragment".equalsIgnoreCase(str) || "SwitchQuickSetupNameFragment".equalsIgnoreCase(str) || "SwitchQuickSetupAvatarFragment".equalsIgnoreCase(str);
    }

    private SubCameraTapoCareIntroduceFragment yh() {
        vi(false);
        SubCameraTapoCareIntroduceFragment subCameraTapoCareIntroduceFragment = (SubCameraTapoCareIntroduceFragment) getSupportFragmentManager().findFragmentByTag("SubCameraTapoCareIntroduceFragment.TAG");
        return subCameraTapoCareIntroduceFragment == null ? new SubCameraTapoCareIntroduceFragment() : subCameraTapoCareIntroduceFragment;
    }

    private void yi() {
        this.f56540e.f2();
    }

    private SubCameraWPSQuickPairGuideFragment zh() {
        vi(false);
        SubCameraWPSQuickPairGuideFragment subCameraWPSQuickPairGuideFragment = (SubCameraWPSQuickPairGuideFragment) getSupportFragmentManager().findFragmentByTag("SubCameraWPSQuickPairGuideFragment.TAG");
        return subCameraWPSQuickPairGuideFragment == null ? new SubCameraWPSQuickPairGuideFragment() : subCameraWPSQuickPairGuideFragment;
    }

    private void zi() {
        this.f56540e.Z0().observe(this, new Observer() { // from class: com.tplink.iot.view.quicksetup.sub.y
            @Override // androidx.lifecycle.Observer
            public final void onChanged(Object obj) {
                this.f56758a.pi((p20.a) obj);
            }
        });
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Le() {
        this.f56538c = false;
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void Od(String str, Bundle bundle) {
        boolean z11;
        com.tplink.libbaseui.base.utils.o oVar = new com.tplink.libbaseui.base.utils.o();
        oVar.d(str);
        oVar.c(bundle);
        if (this.f56537b.size() <= 0 || !TextUtils.equals(str, this.f56537b.peek().b())) {
            Iterator<com.tplink.libbaseui.base.utils.o> it = this.f56537b.iterator();
            while (it.hasNext() && !xi(str)) {
                if (it.next().b().equalsIgnoreCase(str)) {
                    z11 = true;
                    break;
                }
            }
            z11 = false;
            if (z11) {
                while (!this.f56537b.pop().b().equalsIgnoreCase(str) && this.f56537b.size() > 0) {
                }
            }
            this.f56537b.push(oVar);
            if (z11) {
                wi(str, bundle, 4);
            } else {
                wi(str, bundle, 3);
            }
        }
    }

    @Override // com.tplink.iot.view.ipcamera.onboardingv2.h2
    public void f8(String str) {
        Stack<com.tplink.libbaseui.base.utils.o> stack = this.f56537b;
        if (stack == null) {
            this.f56537b = new Stack<>();
            return;
        }
        if (stack.size() < 0) {
            return;
        }
        com.tplink.libbaseui.base.utils.o oVarPeek = this.f56537b.peek();
        while (!this.f56537b.peek().b().equalsIgnoreCase(str)) {
            this.f56537b.pop();
            if (this.f56537b.size() <= 0) {
                break;
            }
        }
        if (oVarPeek != null) {
            this.f56537b.push(oVarPeek);
        }
    }

    public void ih() {
        Od("SubCameraPowerUpFragment.TAG", null);
    }

    public void jh() {
        String strF0 = this.f56540e.F0();
        if (strF0 == null) {
            strF0 = "";
        }
        startActivityForResult(SubCameraInstallGuideActivity.vh(this, strF0, true), 123);
    }

    public void kh() {
        Bundle bundle = new Bundle();
        bundle.putBoolean("isCheckLedDirectly", true);
        if (sx.f.k(this.f56540e.J0())) {
            Od("SubGRemoveBatteryInsulationTabFragment.TAG", bundle);
            return;
        }
        if (sx.f.m(this.f56540e.J0())) {
            Od("SubGGuideFirstFragment.TAG", null);
        } else if (sx.f.l(this.f56540e.J0())) {
            Od("SubGRemoveBatteryInsulationTabFragment.TAG", null);
        } else {
            Od("SubGRemoveCoverFragment.TAG", null);
        }
    }

    public void ki() {
        int i11 = a.f56543a[this.f56540e.N0().ordinal()];
        if (i11 == 1 || i11 == 2) {
            ni();
            return;
        }
        if (i11 == 3) {
            ji();
        } else if (i11 == 4) {
            li();
        } else {
            if (i11 != 5) {
                return;
            }
            mi();
        }
    }

    @Override // androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, android.app.Activity
    protected void onActivityResult(int i11, int i12, @Nullable Intent intent) {
        super.onActivityResult(i11, i12, intent);
        if (i11 == 123 && i12 == -1) {
            ki();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.view.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        if (this.f56538c) {
            gh();
        } else if ("SubGHubEmptyFragment.TAG".equals(this.f56542g)) {
            finish();
        }
    }

    @Override // com.tplink.libbaseui.base.core.BaseActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    protected void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f56539d = (ActivitySubGOnBoardingBinding) DataBindingUtil.setContentView(this, R.layout.activity_sub_g_on_boarding);
        SubGViewModel subGViewModel = (SubGViewModel) ViewModelProviders.of(this).get(SubGViewModel.class);
        this.f56540e = subGViewModel;
        this.f56539d.d(subGViewModel);
        this.f56537b = new Stack<>();
        ph();
        zi();
        lh();
    }

    protected void ui(Fragment fragment, String str, Bundle bundle, int i11, int i12) {
        int i13;
        FragmentTransaction fragmentTransactionBeginTransaction = getSupportFragmentManager().beginTransaction();
        if (bundle != null && bundle.size() > 0) {
            if (fragment.isAdded() || fragment.isVisible() || fragment.getArguments() != null) {
                if (fragment.getArguments() == null) {
                    fragment.setArguments(new Bundle());
                }
                for (String str2 : bundle.keySet()) {
                    if (bundle.get(str2) instanceof String) {
                        fragment.getArguments().putString(str2, bundle.getString(str2));
                    } else if (bundle.get(str2) instanceof Boolean) {
                        fragment.getArguments().putBoolean(str2, bundle.getBoolean(str2));
                    } else if (bundle.get(str2) instanceof Long) {
                        fragment.getArguments().putLong(str2, bundle.getLong(str2));
                    } else if (bundle.get(str2) instanceof Serializable) {
                        fragment.getArguments().putSerializable(str2, bundle.getSerializable(str2));
                    } else if (bundle.get(str2) instanceof Parcelable) {
                        fragment.getArguments().putParcelable(str2, bundle.getParcelable(str2));
                    }
                }
            } else {
                fragment.setArguments(bundle);
            }
        }
        int[] iArrA = com.tplink.libbaseui.base.utils.g.a(i11);
        int i14 = iArrA[0];
        if (i14 != 0 && (i13 = iArrA[1]) != 0) {
            fragmentTransactionBeginTransaction.setCustomAnimations(i14, i13);
        }
        fragmentTransactionBeginTransaction.replace(i12, fragment, str).commitAllowingStateLoss();
    }

    public void vi(boolean z11) {
        com.tplink.iot.view.quicksetup.base.j.l0(this, z11 ? R.color.common_colorAccent : R.color.white);
    }
}
