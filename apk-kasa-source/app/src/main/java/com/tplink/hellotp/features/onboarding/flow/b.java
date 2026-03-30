package com.tplink.hellotp.features.onboarding.flow;

import android.app.Activity;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.onboarding.OnboardingStep;
import java.util.List;

/* JADX INFO: compiled from: OnboardingFlow.java */
/* JADX INFO: loaded from: classes3.dex */
public interface b {
    com.tplink.hellotp.features.onboarding.b a(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);

    com.tplink.hellotp.features.onboarding.b b(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);

    boolean c(com.tplink.hellotp.features.onboarding.b bVar);

    com.tplink.hellotp.features.onboarding.b d(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState);

    OnboardingStep e();

    com.tplink.hellotp.features.onboarding.b f(Activity activity, com.tplink.hellotp.features.onboarding.b bVar, @Nullable OnboardingFlowControlState onboardingFlowControlState, int i11);

    List<OnboardingStep> g();
}
