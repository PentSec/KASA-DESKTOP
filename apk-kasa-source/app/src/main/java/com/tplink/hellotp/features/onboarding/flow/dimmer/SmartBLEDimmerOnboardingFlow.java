package com.tplink.hellotp.features.onboarding.flow.dimmer;

import android.app.Activity;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.dimmercalibration.DimmerCalibrationActivity;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.DeviceRegistry;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SmartBLEDimmerOnboardingFlow extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<OnboardingStep> f18808b = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.dimmer.SmartBLEDimmerOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.SOFT_BLE_SETUP);
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.DIMMING_CALIBRATION);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.FIRMWARE_UPDATE);
            add(OnboardingStep.FIRST_TIME_TUTORIAL);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18809a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18809a = iArr;
            try {
                iArr[OnboardingStep.DIMMING_CALIBRATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f18808b;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        if (a.f18809a[onboardingStep.ordinal()] != 1) {
            return super.k(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        DeviceContext deviceContext = (DeviceContext) bVar.getData();
        if (deviceContext != null && DeviceRegistry.SmartPlug.KP401.equals(deviceContext.getModel())) {
            return false;
        }
        DimmerCalibrationActivity.sh(activity, deviceContext, true);
        return true;
    }
}
