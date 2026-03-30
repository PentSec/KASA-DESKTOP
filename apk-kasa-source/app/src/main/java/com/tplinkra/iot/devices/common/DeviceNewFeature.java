package com.tplinkra.iot.devices.common;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceNewFeature implements Serializable {
    private Boolean isSupportDetectionActivityZone;
    private Boolean isSupportFullDuplexAudio;
    private Boolean isSupportGetWIFIConnectStatus;
    private Boolean isSupportMicrophoneAdjustment;
    private Boolean isSupportMotorRectify;
    private Boolean isSupportOSD;
    private Boolean isSupportP2p;
    private Boolean isSupportSDCardEncryption;
    private Boolean isSupportUpnp;

    public DeviceNewFeature() {
        Boolean bool = Boolean.FALSE;
        this.isSupportSDCardEncryption = bool;
        this.isSupportFullDuplexAudio = bool;
        this.isSupportOSD = bool;
        this.isSupportMicrophoneAdjustment = bool;
        this.isSupportP2p = bool;
        this.isSupportGetWIFIConnectStatus = bool;
        this.isSupportUpnp = bool;
        this.isSupportDetectionActivityZone = bool;
        this.isSupportMotorRectify = bool;
    }

    public Boolean getSupportDetectionActivityZone() {
        return this.isSupportDetectionActivityZone;
    }

    public Boolean getSupportFullDuplexAudio() {
        return this.isSupportFullDuplexAudio;
    }

    public Boolean getSupportGetWIFIConnectStatus() {
        return this.isSupportGetWIFIConnectStatus;
    }

    public Boolean getSupportMicrophoneAdjustment() {
        return this.isSupportMicrophoneAdjustment;
    }

    public Boolean getSupportMotorRectify() {
        return this.isSupportMotorRectify;
    }

    public Boolean getSupportOSD() {
        return this.isSupportOSD;
    }

    public Boolean getSupportP2p() {
        return this.isSupportP2p;
    }

    public Boolean getSupportSDCardEncryption() {
        return this.isSupportSDCardEncryption;
    }

    public Boolean getSupportUpnp() {
        return this.isSupportUpnp;
    }

    public void setSupportDetectionActivityZone(Boolean bool) {
        this.isSupportDetectionActivityZone = bool;
    }

    public void setSupportFullDuplexAudio(Boolean bool) {
        this.isSupportFullDuplexAudio = bool;
    }

    public void setSupportGetWIFIConnectStatus(Boolean bool) {
        this.isSupportGetWIFIConnectStatus = bool;
    }

    public void setSupportMicrophoneAdjustment(Boolean bool) {
        this.isSupportMicrophoneAdjustment = bool;
    }

    public void setSupportMotorRectify(Boolean bool) {
        this.isSupportMotorRectify = bool;
    }

    public void setSupportOSD(Boolean bool) {
        this.isSupportOSD = bool;
    }

    public void setSupportP2p(Boolean bool) {
        this.isSupportP2p = bool;
    }

    public void setSupportSDCardEncryption(Boolean bool) {
        this.isSupportSDCardEncryption = bool;
    }

    public void setSupportUpnp(Boolean bool) {
        this.isSupportUpnp = bool;
    }
}
