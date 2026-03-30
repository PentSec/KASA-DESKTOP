package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.camera.AbstractCamera;

/* JADX INFO: loaded from: classes7.dex */
public class SetCameraHomeAwaySettingsFirstRequest extends Request {
    private boolean motionDetection;
    private boolean motionTrack;
    private boolean personDetection;
    private boolean soundListenEnable;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractCamera.setCameraHomeAwayFirstSettings;
    }

    public boolean isMotionDetection() {
        return this.motionDetection;
    }

    public boolean isMotionTrack() {
        return this.motionTrack;
    }

    public boolean isPersonDetection() {
        return this.personDetection;
    }

    public boolean isSoundListenEnable() {
        return this.soundListenEnable;
    }

    public void setMotionDetection(boolean z11) {
        this.motionDetection = z11;
    }

    public void setMotionTrack(boolean z11) {
        this.motionTrack = z11;
    }

    public void setPersonDetection(boolean z11) {
        this.personDetection = z11;
    }

    public void setSoundListenEnable(boolean z11) {
        this.soundListenEnable = z11;
    }
}
