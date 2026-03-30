package com.tplink.hellotp.features.onboarding.settingsetup;

import androidx.annotation.NonNull;
import com.tplink.hellotp.features.device.customizeicon.CustomizeIconFragment;
import com.tplink.hellotp.features.device.setdevicename.SetDeviceNameFragment;
import com.tplink.hellotp.features.onboarding.installguide.smartswitch.NumberOfSmartSwitchDataModel;
import com.tplink.hellotp.features.onboarding.settingsetup.activitynotification.ActivityNotificationFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.AbstractMultiOutletSettingOverviewFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.MultiOutletSetDeviceNameFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.nightvisionmode.SelectNightVisionModeFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.powersavemode.CameraPowerSaveModeFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.CheckWifiLightFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.PairSecondSwitchFragment;
import com.tplink.hellotp.features.onboarding.settingsetup.threewayswitch.SecondSwitchSetupFragment;
import com.tplink.hellotp.features.onboarding.wireinguide.smartswitch.threeway.ThreeWaySwitchCountSelectionFragment;
import com.tplink.hellotp.model.DeviceType;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;
import td0.b;

/* JADX INFO: loaded from: classes3.dex */
public class SettingSetupFlowOrderResolver {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final List<String> f19381a = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.1
        {
            add(SetDeviceNameFragment.A);
            add(CustomizeIconFragment.I);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final List<String> f19382b = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.2
        {
            add(SetDeviceNameFragment.A);
            add(ActivityNotificationFragment.f19388v);
        }
    };

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final List<String> f19383c = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.3
        {
            add(SetDeviceNameFragment.A);
            add(SelectNightVisionModeFragment.A);
            add(ActivityNotificationFragment.f19388v);
        }
    };

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final List<String> f19384d = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.4
        {
            add(SetDeviceNameFragment.A);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final List<String> f19385e = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.5
        {
            add(AbstractMultiOutletSettingOverviewFragment.f19413p);
            add(MultiOutletSetDeviceNameFragment.L);
            add(CustomizeIconFragment.I);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final List<String> f19386f = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.6
        {
            add(SetDeviceNameFragment.A);
            add(CameraPowerSaveModeFragment.f19471r);
            add(ActivityNotificationFragment.f19388v);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f19387a;

        static {
            int[] iArr = new int[DeviceType.values().length];
            f19387a = iArr;
            try {
                iArr[DeviceType.IP_CAMERA.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f19387a[DeviceType.HUB.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f19387a[DeviceType.SMART_SWITCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private List<String> b() {
        NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling numberOfSwitchUserInstallingB = NumberOfSmartSwitchDataModel.a().b();
        ArrayList<String> arrayList = new ArrayList<String>() { // from class: com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupFlowOrderResolver.7
            {
                add(SetDeviceNameFragment.A);
                add(CustomizeIconFragment.I);
                add(SecondSwitchSetupFragment.f19515o);
                add(CheckWifiLightFragment.f19481r);
                add(PairSecondSwitchFragment.f19501o);
            }
        };
        if (numberOfSwitchUserInstallingB == NumberOfSmartSwitchDataModel.NumberOfSwitchUserInstalling.UNKNOWN) {
            arrayList.add(2, ThreeWaySwitchCountSelectionFragment.f20044r);
        }
        return arrayList;
    }

    public List<String> a(@NonNull DeviceContext deviceContext) {
        int i11 = a.f19387a[DeviceType.getDeviceTypeFrom(deviceContext).ordinal()];
        return i11 != 1 ? i11 != 2 ? i11 != 3 ? b.y(deviceContext) ? this.f19385e : this.f19381a : DeviceRegistry.SmartPlug.HS210.equals(deviceContext.getModel()) ? b() : this.f19381a : this.f19384d : b.Z(deviceContext) ? this.f19383c : b.z(deviceContext) ? this.f19386f : this.f19382b;
    }
}
