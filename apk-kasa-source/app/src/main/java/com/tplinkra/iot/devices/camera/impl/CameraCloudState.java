package com.tplinkra.iot.devices.camera.impl;

/* JADX INFO: loaded from: classes7.dex */
public class CameraCloudState {
    private boolean CVREnable;
    private boolean buttonLEDEnable;
    private boolean cameraClipAudioEnable;
    private boolean cloudServiceEnable;
    private boolean motionTrackEnable;
    private boolean notifyEnable;
    private boolean statusLEDEnable;

    public boolean isButtonLEDEnable() {
        return this.buttonLEDEnable;
    }

    public boolean isCVREnable() {
        return this.CVREnable;
    }

    public boolean isCameraClipAudioEnable() {
        return this.cameraClipAudioEnable;
    }

    public boolean isCloudServiceEnable() {
        return this.cloudServiceEnable;
    }

    public boolean isMotionTrackEnable() {
        return this.motionTrackEnable;
    }

    public boolean isNotifyEnable() {
        return this.notifyEnable;
    }

    public boolean isStatusLEDEnable() {
        return this.statusLEDEnable;
    }

    public void setButtonLEDEnable(boolean z11) {
        this.buttonLEDEnable = z11;
    }

    public void setCVREnable(boolean z11) {
        this.CVREnable = z11;
    }

    public void setCameraClipAudioEnable(boolean z11) {
        this.cameraClipAudioEnable = z11;
    }

    public void setCloudServiceEnable(boolean z11) {
        this.cloudServiceEnable = z11;
    }

    public void setMotionTrackEnable(boolean z11) {
        this.motionTrackEnable = z11;
    }

    public void setNotifyEnable(boolean z11) {
        this.notifyEnable = z11;
    }

    public void setStatusLEDEnable(boolean z11) {
        this.statusLEDEnable = z11;
    }
}
