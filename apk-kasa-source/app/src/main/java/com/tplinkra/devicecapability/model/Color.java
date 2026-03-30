package com.tplinkra.devicecapability.model;

import com.tplinkra.common.color.HSB;
import com.tplinkra.common.color.RGB;

/* JADX INFO: loaded from: classes7.dex */
public class Color {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private String f72555a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private RGB f72556b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private HSB f72557c;

    public static final class Builder {
        private Builder() {
        }
    }

    public String getHex() {
        return this.f72555a;
    }

    public HSB getHsb() {
        return this.f72557c;
    }

    public RGB getRgb() {
        return this.f72556b;
    }

    public void setHex(String str) {
        this.f72555a = str;
    }

    public void setHsb(HSB hsb) {
        this.f72557c = hsb;
    }

    public void setRgb(RGB rgb) {
        this.f72556b = rgb;
    }
}
