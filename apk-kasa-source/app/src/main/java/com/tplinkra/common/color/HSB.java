package com.tplinkra.common.color;

/* JADX INFO: loaded from: classes7.dex */
public class HSB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Double f72316a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Double f72317b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Double f72318c;

    public HSB(Double d11, Double d12, Double d13) {
        this.f72316a = d11;
        this.f72317b = d12;
        this.f72318c = d13;
    }

    public Double getBrightness() {
        return this.f72318c;
    }

    public Double getHue() {
        return this.f72316a;
    }

    public Double getSaturation() {
        return this.f72317b;
    }

    public void setBrightness(Double d11) {
        this.f72318c = d11;
    }

    public void setHue(Double d11) {
        this.f72316a = d11;
    }

    public void setSaturation(Double d11) {
        this.f72317b = d11;
    }
}
