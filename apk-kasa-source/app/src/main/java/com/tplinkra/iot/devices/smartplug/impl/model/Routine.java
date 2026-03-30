package com.tplinkra.iot.devices.smartplug.impl.model;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class Routine implements Serializable {
    private int color;
    private int endTime;
    private ManualAction manualAction;
    private int offFadeTime;
    private int offTriggerType;
    private int offWaitTime;
    private int onBrightness;
    private int onFadeTime;
    private int onStatus;
    private int onTriggerType;
    private int startTime;

    public int getColor() {
        return this.color;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public ManualAction getManualAction() {
        return this.manualAction;
    }

    public int getOffFadeTime() {
        return this.offFadeTime;
    }

    public int getOffTriggerType() {
        return this.offTriggerType;
    }

    public int getOffWaitTime() {
        return this.offWaitTime;
    }

    public int getOnBrightness() {
        return this.onBrightness;
    }

    public int getOnFadeTime() {
        return this.onFadeTime;
    }

    public int getOnStatus() {
        return this.onStatus;
    }

    public int getOnTriggerType() {
        return this.onTriggerType;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public void setColor(int i11) {
        this.color = i11;
    }

    public void setEndTime(int i11) {
        this.endTime = i11;
    }

    public void setManualAction(ManualAction manualAction) {
        this.manualAction = manualAction;
    }

    public void setOffFadeTime(int i11) {
        this.offFadeTime = i11;
    }

    public void setOffTriggerType(int i11) {
        this.offTriggerType = i11;
    }

    public void setOffWaitTime(int i11) {
        this.offWaitTime = i11;
    }

    public void setOnBrightness(int i11) {
        this.onBrightness = i11;
    }

    public void setOnFadeTime(int i11) {
        this.onFadeTime = i11;
    }

    public void setOnStatus(int i11) {
        this.onStatus = i11;
    }

    public void setOnTriggerType(int i11) {
        this.onTriggerType = i11;
    }

    public void setStartTime(int i11) {
        this.startTime = i11;
    }
}
