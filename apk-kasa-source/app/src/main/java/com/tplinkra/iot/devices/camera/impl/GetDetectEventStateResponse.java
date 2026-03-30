package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class GetDetectEventStateResponse extends Response {
    private Boolean isEventFinish;
    private Boolean isMoving;
    private Boolean isVideoReady;

    public Boolean getEventFinish() {
        return this.isEventFinish;
    }

    public Boolean getMoving() {
        return this.isMoving;
    }

    public Boolean getVideoReady() {
        return this.isVideoReady;
    }

    public void setEventFinish(Boolean bool) {
        this.isEventFinish = bool;
    }

    public void setMoving(Boolean bool) {
        this.isMoving = bool;
    }

    public void setVideoReady(Boolean bool) {
        this.isVideoReady = bool;
    }
}
