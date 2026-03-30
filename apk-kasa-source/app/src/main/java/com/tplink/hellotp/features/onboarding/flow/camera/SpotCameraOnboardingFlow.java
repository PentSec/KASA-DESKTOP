package com.tplink.hellotp.features.onboarding.flow.camera;

import android.app.Activity;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.persondetection.PersonDetectionOnboardingSetupActivity;
import com.tplink.hellotp.features.onboarding.physicalinstallation.PhysicalInstallationActivity;
import com.tplinkra.iot.devices.DeviceContext;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SpotCameraOnboardingFlow extends CameraOnboardingFlow {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final List<OnboardingStep> f18806c = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.camera.SpotCameraOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.SOFT_AP_SETUP);
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.CVR_SETTING_SETUP);
            add(OnboardingStep.PHYSICAL_INSTALLATION);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.KASA_CARE_FREE_OFFERING_INFO);
            add(OnboardingStep.KASA_CARE_FREE_TRIAL_OPT_IN);
            add(OnboardingStep.KASA_CARE_PREMINUM_OPT_IN);
            add(OnboardingStep.FIRMWARE_UPDATE);
            add(OnboardingStep.FIRST_TIME_TUTORIAL);
            add(OnboardingStep.ENABLE_PERSON_DETECTION);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18807a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18807a = iArr;
            try {
                iArr[OnboardingStep.PHYSICAL_INSTALLATION.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f18807a[OnboardingStep.ENABLE_PERSON_DETECTION.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.camera.CameraOnboardingFlow, com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f18806c;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.camera.CameraOnboardingFlow, com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        int i11 = a.f18807a[onboardingStep.ordinal()];
        if (i11 == 1) {
            PhysicalInstallationActivity.uh(activity, ((DeviceContext) bVar.getData()).getDeviceId(), true);
            return true;
        }
        if (i11 != 2) {
            return super.k(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        if (!(bVar.getData() instanceof DeviceContext)) {
            return false;
        }
        if (!t8.a.INSTANCE.c((DeviceContext) bVar.getData())) {
            return false;
        }
        PersonDetectionOnboardingSetupActivity.INSTANCE.b(activity, bVar);
        return true;
    }
}
