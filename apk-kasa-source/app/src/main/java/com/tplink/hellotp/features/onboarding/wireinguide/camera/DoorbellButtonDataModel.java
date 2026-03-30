package com.tplink.hellotp.features.onboarding.wireinguide.camera;

/* JADX INFO: loaded from: classes3.dex */
public class DoorbellButtonDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final DoorbellButtonDataModel f19987b = new DoorbellButtonDataModel();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private ButtonMode f19988a = ButtonMode.NONE;

    public enum ButtonMode {
        NONE,
        ONE_OR_MORE,
        INTEGRATE
    }

    private DoorbellButtonDataModel() {
    }

    public static DoorbellButtonDataModel b() {
        return f19987b;
    }

    public ButtonMode a() {
        return this.f19988a;
    }

    public void c(ButtonMode buttonMode) {
        this.f19988a = buttonMode;
    }
}
