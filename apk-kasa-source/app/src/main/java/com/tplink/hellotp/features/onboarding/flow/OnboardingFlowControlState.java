package com.tplink.hellotp.features.onboarding.flow;

import android.content.Intent;
import androidx.annotation.Nullable;

/* JADX INFO: loaded from: classes3.dex */
public enum OnboardingFlowControlState {
    RESTART("RESTART"),
    EXIT("EXIT"),
    NAVIGATE_PREV_STEP("NAVIGATE_PREV_STEP"),
    NAVIGATE_END_OF_PREV_STEP("NAVIGATE_END_OF_PREV_STEP"),
    NAVIGATE_END_OF_STEP("NAVIGATE_END_OF_STEP"),
    NAVIGATE_CERTAIN_OF_PREV_STEP("NAVIGATE_CERTAIN_OF_PREV_STEP");

    public static final String EXTRA_FLOW_CONTROL_STATE = "EXTRA_FLOW_CONTROL_STATE";
    public static final String EXTRA_STEP_FLOW_CONTROL_STATE = "EXTRA_STEP_FLOW_CONTROL_STATE";
    private String value;

    OnboardingFlowControlState(String str) {
        this.value = str;
    }

    @Nullable
    public static OnboardingFlowControlState extractFrom(Intent intent) {
        if (intent != null && intent.hasExtra(EXTRA_FLOW_CONTROL_STATE)) {
            return fromValue(intent.getStringExtra(EXTRA_FLOW_CONTROL_STATE));
        }
        return null;
    }

    @Nullable
    public static int extractStepFrom(Intent intent) {
        if (intent != null && intent.hasExtra(EXTRA_FLOW_CONTROL_STATE)) {
            return intent.getIntExtra(EXTRA_STEP_FLOW_CONTROL_STATE, 0);
        }
        return 0;
    }

    public static OnboardingFlowControlState fromValue(String str) {
        for (OnboardingFlowControlState onboardingFlowControlState : values()) {
            if (onboardingFlowControlState.getValue().equalsIgnoreCase(str)) {
                return onboardingFlowControlState;
            }
        }
        return null;
    }

    public static Intent setFor(Intent intent, OnboardingFlowControlState onboardingFlowControlState) {
        intent.putExtra(EXTRA_FLOW_CONTROL_STATE, onboardingFlowControlState.getValue());
        return intent;
    }

    public String getValue() {
        return this.value;
    }

    public static Intent setFor(Intent intent, int i11) {
        intent.putExtra(EXTRA_STEP_FLOW_CONTROL_STATE, i11);
        return intent;
    }
}
