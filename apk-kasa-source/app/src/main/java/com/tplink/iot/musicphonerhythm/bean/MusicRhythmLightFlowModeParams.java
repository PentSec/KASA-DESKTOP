package com.tplink.iot.musicphonerhythm.bean;

import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class MusicRhythmLightFlowModeParams {

    @c("interval")
    private int interval;

    @c("off_time")
    private int offTime;

    @c("start_point")
    private int startPoint;

    public MusicRhythmLightFlowModeParams(int i11, int i12, int i13) {
        this.startPoint = i11;
        this.interval = i12;
        this.offTime = i13;
    }

    public int getInterval() {
        return this.interval;
    }

    public int getOffTime() {
        return this.offTime;
    }

    public int getStartPoint() {
        return this.startPoint;
    }

    public void setInterval(int i11) {
        this.interval = i11;
    }

    public void setOffTime(int i11) {
        this.offTime = i11;
    }

    public void setStartPoint(int i11) {
        this.startPoint = i11;
    }
}
