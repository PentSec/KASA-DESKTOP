package com.tplinkra.common.tuple;

/* JADX INFO: loaded from: classes7.dex */
public class IntegerPair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f72510a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f72511b;

    public boolean a(Integer num) {
        return this.f72510a.intValue() <= num.intValue() && num.intValue() <= this.f72511b.intValue();
    }

    public boolean b(Integer num) {
        return !a(num);
    }

    public Integer getP1() {
        return this.f72510a;
    }

    public Integer getP2() {
        return this.f72511b;
    }

    public void setP1(Integer num) {
        this.f72510a = num;
    }

    public void setP2(Integer num) {
        this.f72511b = num;
    }
}
