package com.tplink.hellotp.features.onboarding.flow.smartplug;

import com.tplink.hellotp.features.onboarding.OnboardingCriteria;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import com.tplink.hellotp.features.onboarding.flow.a;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes3.dex */
public class SmartPlugOnboardingFlow extends a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final List<OnboardingStep> f18822d = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPlugOnboardingFlow.1
        {
            add(OnboardingStep.INSTALL_GUIDE);
            add(OnboardingStep.SOFT_AP_SETUP);
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.FIRMWARE_UPDATE);
        }
    };

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final List<OnboardingStep> f18823e = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPlugOnboardingFlow.2
        {
            add(OnboardingStep.WSS_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
            add(OnboardingStep.SUCCESSFUL_SETUP);
            add(OnboardingStep.FIRMWARE_UPDATE);
        }
    };

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final List<OnboardingStep> f18824f = new ArrayList<OnboardingStep>() { // from class: com.tplink.hellotp.features.onboarding.flow.smartplug.SmartPlugOnboardingFlow.3
        {
            add(OnboardingStep.WI_FI_SETUP);
            add(OnboardingStep.SETTING_SETUP);
            add(OnboardingStep.ROOM_SETUP);
        }
    };

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private boolean f18825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private boolean f18826c;

    public SmartPlugOnboardingFlow(OnboardingCriteria onboardingCriteria) {
        this.f18825b = onboardingCriteria.getSupportWSSFlow();
        this.f18826c = onboardingCriteria.getSupportGSSFlow();
    }

    @Override // com.tplink.hellotp.features.onboarding.flow.b
    public List<OnboardingStep> g() {
        return this.f18826c ? f18824f : f18822d;
    }
}
