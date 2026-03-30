package com.tplink.hellotp.ui;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
public class ZoomSettings implements Serializable {
    private float scale;
    private float translateXRatio;
    private float translateYRatio;

    public ZoomSettings(float f11, float f12, float f13) {
        this.scale = f11;
        this.translateXRatio = f12;
        this.translateYRatio = f13;
    }

    public float getScale() {
        return this.scale;
    }

    public float getTranslateXRatio() {
        return this.translateXRatio;
    }

    public float getTranslateYRatio() {
        return this.translateYRatio;
    }
}
