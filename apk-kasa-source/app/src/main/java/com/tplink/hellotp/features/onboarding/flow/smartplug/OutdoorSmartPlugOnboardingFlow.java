package com.tplink.hellotp.features.onboarding.flow.smartplug;

import android.app.Activity;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.b;
import com.tplink.hellotp.features.onboarding.flow.OnboardingFlowControlState;
import com.tplink.hellotp.features.onboarding.settingsetup.multioutletplug.MultiOutletSettingSetupActivity;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class OutdoorSmartPlugOnboardingFlow extends com.tplink.hellotp.features.onboarding.flow.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final List<OnboardingStep> f18820b = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.smartplug.OutdoorSmartPlugOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.SOFT_AP_SETUP);
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.FIRMWARE_UPDATE);
            add(OnboardingStep.FIRST_TIME_TUTORIAL);
        }
    };

    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        static final /* synthetic */ int[] f18821a;

        static {
            int[] iArr = new int[OnboardingStep.values().length];
            f18821a = iArr;
            try {
                iArr[OnboardingStep.SETTING_SETUP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
        }
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return f18820b;
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.a
    protected boolean k(Activity activity, b bVar, OnboardingStep onboardingStep, OnboardingFlowControlState onboardingFlowControlState) {
        if (a.f18821a[onboardingStep.ordinal()] != 1) {
            return super.k(activity, bVar, onboardingStep, onboardingFlowControlState);
        }
        MultiOutletSettingSetupActivity.Uh(activity, bVar);
        return true;
    }
}
