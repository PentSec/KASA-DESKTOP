package com.tplink.iot.musicphonerhythm.bean;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmGlobalConfigBean {

    @c("base_brightness")
    private int baseBrightness;

    @c("hue")
    private int hue;

    @c("saturation")
    private int saturation;

    @c("single_color_enable")
    private boolean singleColorEnable;

    public MusicRhythmGlobalConfigBean(boolean z11, int i11, int i12, int i13) {
        this.singleColorEnable = z11;
        this.hue = i11;
        this.saturation = i12;
        this.baseBrightness = i13;
    }

    public int getBaseBrightness() {
        return this.baseBrightness;
    }

    public int getHue() {
        return this.hue;
    }

    public int getSaturation() {
        return this.saturation;
    }

    public boolean isSingleColorEnable() {
        return this.singleColorEnable;
    }

    public void setBaseBrightness(int i11) {
        this.baseBrightness = i11;
    }

    public void setHue(int i11) {
        this.hue = i11;
    }

    public void setSaturation(int i11) {
        this.saturation = i11;
    }

    public void setSingleColorEnable(boolean z11) {
        this.singleColorEnable = z11;
    }
}
