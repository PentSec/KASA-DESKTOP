package com.tplinkra.common.color;

/* JADX INFO: loaded from: classes7.dex */
public class RGB {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private Integer f72319a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private Integer f72320b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private Integer f72321c;

    public RGB(Integer num, Integer num2, Integer num3) {
        this.f72319a = num;
        this.f72320b = num2;
        this.f72321c = num3;
    }

    public Integer getBlue() {
        return this.f72321c;
    }

    public Integer getGreen() {
        return this.f72320b;
    }

    public Integer getRed() {
        return this.f72319a;
    }

    public void setBlue(Integer num) {
        this.f72321c = num;
    }

    public void setGreen(Integer num) {
        this.f72320b = num;
    }

    public void setRed(Integer num) {
        this.f72319a = num;
    }
}
