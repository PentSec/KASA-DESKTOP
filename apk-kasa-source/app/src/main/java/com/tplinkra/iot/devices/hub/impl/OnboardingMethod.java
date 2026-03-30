package com.tplinkra.iot.devices.hub.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum OnboardingMethod {
    ALL("ALL"),
    DISABLE("DISABLE"),
    WPS("WPS");

    private String value;

    OnboardingMethod(String str) {
        this.value = str;
    }

    public static OnboardingMethod fromValue(String str) {
        for (OnboardingMethod onboardingMethod : values()) {
            if (onboardingMethod.getValue().equalsIgnoreCase(str)) {
                return onboardingMethod;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
