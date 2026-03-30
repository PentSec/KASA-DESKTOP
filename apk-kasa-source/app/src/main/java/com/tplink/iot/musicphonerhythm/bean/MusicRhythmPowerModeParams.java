package com.tplink.iot.musicphonerhythm.bean;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmPowerModeParams {

    @c("sensitivity")
    private int sensitivity;

    @c("start_point")
    private int startPoint;

    public MusicRhythmPowerModeParams(int i11, int i12) {
        this.startPoint = i11;
        this.sensitivity = i12;
    }

    public int getSensitivity() {
        return this.sensitivity;
    }

    public int getStartPoint() {
        return this.startPoint;
    }

    public void setSensitivity(int i11) {
        this.sensitivity = i11;
    }

    public void setStartPoint(int i11) {
        this.startPoint = i11;
    }
}
