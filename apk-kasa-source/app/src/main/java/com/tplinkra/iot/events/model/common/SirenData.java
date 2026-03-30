package com.tplinkra.iot.events.model.common;

import com.tplinkra.iot.events.model.camera.CameraSirenVolume;

/* JADX INFO: loaded from: classes7.dex */
public class SirenData {
    private Integer duration;
    private CameraSirenVolume volume;

    public Integer getDuration() {
        return this.duration;
    }

    public CameraSirenVolume getVolume() {
        return this.volume;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setVolume(CameraSirenVolume cameraSirenVolume) {
        this.volume = cameraSirenVolume;
    }
}
