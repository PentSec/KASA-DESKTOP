package com.tplink.hellotp.features.onboarding.installguide.smartswitch;

/* JADX INFO: loaded from: classes3.dex */
public class NumberOfSmartSwitchDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final NumberOfSmartSwitchDataModel f19061b = new NumberOfSmartSwitchDataModel();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberOfSwitchUserInstalling f19062a = NumberOfSwitchUserInstalling.UNKNOWN;

    public enum NumberOfSwitchUserInstalling {
        ONE,
        TWO,
        UNKNOWN
    }

    private NumberOfSmartSwitchDataModel() {
    }

    public static NumberOfSmartSwitchDataModel a() {
        return f19061b;
    }

    public NumberOfSwitchUserInstalling b() {
        return this.f19062a;
    }

    public void c() {
        d(NumberOfSwitchUserInstalling.UNKNOWN);
    }

    public void d(NumberOfSwitchUserInstalling numberOfSwitchUserInstalling) {
        this.f19062a = numberOfSwitchUserInstalling;
    }
}
