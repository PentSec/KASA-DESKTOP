package com.tplink.hellotp.features.onboarding.wireinguide.camera;

/* JADX INFO: loaded from: classes3.dex */
public class NumberOfChimeWireDataModel {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private static final NumberOfChimeWireDataModel f20010b = new NumberOfChimeWireDataModel();

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private NumberOfChimeWireHas f20011a = NumberOfChimeWireHas.NONE;

    public enum NumberOfChimeWireHas {
        TWO,
        THREE,
        NONE
    }

    private NumberOfChimeWireDataModel() {
    }

    public static NumberOfChimeWireDataModel a() {
        return f20010b;
    }

    public NumberOfChimeWireHas b() {
        return this.f20011a;
    }

    public void c(NumberOfChimeWireHas numberOfChimeWireHas) {
        this.f20011a = numberOfChimeWireHas;
    }
}
