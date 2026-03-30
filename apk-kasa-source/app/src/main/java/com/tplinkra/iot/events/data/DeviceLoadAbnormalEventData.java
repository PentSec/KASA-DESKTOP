package com.tplinkra.iot.events.data;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceLoadAbnormalEventData extends EventData {
    private Integer avgAdc;
    private Integer maxAdc;
    private Integer minAdc;

    public Integer getAvgAdc() {
        return this.avgAdc;
    }

    public Integer getMaxAdc() {
        return this.maxAdc;
    }

    public Integer getMinAdc() {
        return this.minAdc;
    }

    public void setAvgAdc(Integer num) {
        this.avgAdc = num;
    }

    public void setMaxAdc(Integer num) {
        this.maxAdc = num;
    }

    public void setMinAdc(Integer num) {
        this.minAdc = num;
    }
}
