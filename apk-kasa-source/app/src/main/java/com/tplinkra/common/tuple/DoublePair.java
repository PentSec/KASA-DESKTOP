package com.tplinkra.common.tuple;

/* JADX INFO: loaded from: classes7.dex */
public class DoublePair {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f72506a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f72507b;

    public boolean a(Double d11) {
        return this.f72506a.doubleValue() <= d11.doubleValue() && d11.doubleValue() <= this.f72507b.doubleValue();
    }

    public boolean b(Double d11) {
        return !a(d11);
    }

    public Double getP1() {
        return this.f72506a;
    }

    public Double getP2() {
        return this.f72507b;
    }

    public void setP1(Double d11) {
        this.f72506a = d11;
    }

    public void setP2(Double d11) {
        this.f72507b = d11;
    }
}
