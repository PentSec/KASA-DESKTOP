package com.tplinkra.iot.events.data;

/* JADX INFO: loaded from: classes7.dex */
public interface BatteryEventData {
    Integer getBattery();

    Boolean getLowBattery();

    void setBattery(Integer num);

    void setLowBattery(Boolean bool);
}
