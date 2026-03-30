package com.tplinkra.common.tuple;

/* JADX INFO: loaded from: classes7.dex */
public class FloatPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Float f72508a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Float f72509b;

    public boolean a(Float f11) {
        return this.f72508a.floatValue() <= f11.floatValue() && f11.floatValue() <= this.f72509b.floatValue();
    }

    public boolean b(Float f11) {
        return !a(f11);
    }

    public Float getP1() {
        return this.f72508a;
    }

    public Float getP2() {
        return this.f72509b;
    }

    public void setP1(Float f11) {
        this.f72508a = f11;
    }

    public void setP2(Float f11) {
        this.f72509b = f11;
    }
}
