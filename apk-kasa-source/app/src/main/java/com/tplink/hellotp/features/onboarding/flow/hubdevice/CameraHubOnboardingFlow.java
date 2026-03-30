package com.tplink.hellotp.features.onboarding.flow.hubdevice;

import android.app.Activity;
import com.tplink.hellotp.features.device.deviceavailability.AddDeviceViewType;
import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingDeviceActivity;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.hubsetup.CameraHubSetupActivity;
import com.tplink.hellotp.features.onboarding.settingsetup.SettingSetupActivity;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class CameraHubOnboardingFlow extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<OnboardingStep> f18814b = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.hubdevice.CameraHubOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.HUB_SETUP);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.FIRMWARE_UPDATE);
            add(OnboardingStep.HUB_CHILD_SETUP);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18815a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18815a = iArr;
            try {
                iArr[OnboardingStep.HUB_SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18815a[OnboardingStep.SETTING_SETUP.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f18815a[OnboardingStep.HUB_CHILD_SETUP.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    private AddDeviceViewType o(AddDeviceViewType addDeviceViewType) {
        AddDeviceViewType childAddDeviceTypeFrom = AddDeviceViewType.getChildAddDeviceTypeFrom(addDeviceViewType);
        return childAddDeviceTypeFrom != null ? childAddDeviceTypeFrom : AddDeviceViewType.DEVICE_CAMERA_HUB_CHILD;
    }

    private List<DeviceContext> p(Activity activity) {
        return t7.a.e(DeviceRegistry.IOT_HUB);
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a, com.tplink.hellotp.features.onboarding.flow.b
    public boolean c(b bVar) {
        return false;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f18814b;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        int i11 = a.f18815a[onboardingStep.ordinal()];
        if (i11 == 1) {
            CameraHubSetupActivity.Dh(activity, bVar);
            return true;
        }
        if (i11 != 2) {
            if (i11 != 3) {
                return super.k(activity, bVar, onboardingStep, onboardingFlowControlState);
            }
            OnboardingDeviceActivity.zh(activity, new OnboardingCriteria(o(bVar.e0()).getValue(), false, false, null, null));
            return false;
        }
        List<DeviceContext> listP = p(activity);
        if (listP == null || listP.size() <= 1) {
            return false;
        }
        SettingSetupActivity.Mh(activity, bVar, onboardingFlowControlState);
        return true;
    }
}
