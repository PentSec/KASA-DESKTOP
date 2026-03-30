package com.tplink.hellotp.ui.shadow;

import java.io.Serializable;

/* JADX INFO: loaded from: classes3.dex */
class ShadowProperty implements Serializable {
    public static final int ALL = 4369;
    public static final int BOTTOM = 4096;
    public static final int LEFT = 1;
    public static final int RIGHT = 256;
    public static final int TOP = 16;
    private int shadowColor;
    private int shadowDx;
    private int shadowDy;
    private int shadowRadius;
    private int shadowSide = ALL;

    ShadowProperty() {
    }

    public int getShadowColor() {
        return this.shadowColor;
    }

    public int getShadowDx() {
        return this.shadowDx;
    }

    public int getShadowDy() {
        return this.shadowDy;
    }

    public int getShadowOffset() {
        return getShadowOffsetHalf() * 2;
    }

    public int getShadowOffsetHalf() {
        if (this.shadowRadius <= 0) {
            return 0;
        }
        return Math.max(this.shadowDx, this.shadowDy) + this.shadowRadius;
    }

    public int getShadowRadius() {
        return this.shadowRadius;
    }

    public int getShadowSide() {
        return this.shadowSide;
    }

    public ShadowProperty setShadowColor(int i11) {
        this.shadowColor = i11;
        return this;
    }

    public ShadowProperty setShadowDx(int i11) {
        this.shadowDx = i11;
        return this;
    }

    public ShadowProperty setShadowDy(int i11) {
        this.shadowDy = i11;
        return this;
    }

    public ShadowProperty setShadowRadius(int i11) {
        this.shadowRadius = i11;
        return this;
    }

    public ShadowProperty setShadowSide(int i11) {
        this.shadowSide = i11;
        return this;
    }
}
