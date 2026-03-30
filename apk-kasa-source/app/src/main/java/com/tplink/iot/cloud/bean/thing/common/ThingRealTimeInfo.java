package com.tplink.iot.cloud.bean.thing.common;

/* JADX INFO: loaded from: classes4.dex */
public class ThingRealTimeInfo {
    private Integer curLoadNum;
    private Integer jammingRssi;
    private Integer jammingSignalLevel;
    private String loadLevel;
    private Integer maxLoadNum;
    private Integer rssi;
    private int signalLevel;
    private Integer totalMemory;
    private Integer usedMemory;

    public Integer getCurLoadNum() {
        return this.curLoadNum;
    }

    public Integer getJammingRssi() {
        return this.jammingRssi;
    }

    public Integer getJammingSignalLevel() {
        return this.jammingSignalLevel;
    }

    public String getLoadLevel() {
        return this.loadLevel;
    }

    public Integer getMaxLoadNum() {
        return this.maxLoadNum;
    }

    public Integer getRssi() {
        return this.rssi;
    }

    public int getSignalLevel() {
        return this.signalLevel;
    }

    public Integer getTotalMemory() {
        return this.totalMemory;
    }

    public Integer getUsedMemory() {
        return this.usedMemory;
    }

    public void setCurLoadNum(Integer num) {
        this.curLoadNum = num;
    }

    public void setJammingRssi(Integer num) {
        this.jammingRssi = num;
    }

    public void setJammingSignalLevel(Integer num) {
        this.jammingSignalLevel = num;
    }

    public void setLoadLevel(String str) {
        this.loadLevel = str;
    }

    public void setMaxLoadNum(Integer num) {
        this.maxLoadNum = num;
    }

    public void setRssi(Integer num) {
        this.rssi = num;
    }

    public void setSignalLevel(int i11) {
        this.signalLevel = i11;
    }

    public void setTotalMemory(Integer num) {
        this.totalMemory = num;
    }

    public void setUsedMemory(Integer num) {
        this.usedMemory = num;
    }
}
