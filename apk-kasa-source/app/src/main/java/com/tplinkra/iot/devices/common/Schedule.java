package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.devices.lightingeffects.model.DeviceLightingEffect;
import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class Schedule implements Serializable {
    private static final long serialVersionUID = -12312380981232L;
    protected Action action;
    protected Integer day;
    protected Integer duration;
    protected Boolean enabled;
    protected Integer endMin;
    protected TimeOption endTimeOption;
    protected Integer eoffset;
    protected Integer force;
    protected Integer frequency;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    protected String f72853id;
    protected Integer lastFor;
    protected Integer latitude;
    private LightState lightState;
    private transient DeviceLightingEffect lightingEffect;
    protected Integer longitude;
    protected Integer min;
    protected Integer month;
    protected String name;
    private Integer remain;
    protected Boolean repeating;
    protected Integer soffset;
    protected TimeOption timeOption;
    protected List<Integer> wday;
    protected Integer year;

    public enum TimeOption {
        NONE(-1),
        TIME(0),
        SUNRISE(1),
        SUNSET(2);

        private int value;

        TimeOption(int i11) {
            this.value = i11;
        }

        public static TimeOption fromValue(int i11) {
            for (TimeOption timeOption : values()) {
                if (timeOption.getValue() == i11) {
                    return timeOption;
                }
            }
            return null;
        }

        public int getValue() {
            return this.value;
        }

        public void setValue(int i11) {
            this.value = i11;
        }
    }

    public Action getAction() {
        return this.action;
    }

    public Integer getDay() {
        return this.day;
    }

    public Integer getDuration() {
        return this.duration;
    }

    public Boolean getEnabled() {
        return this.enabled;
    }

    public Integer getEndMin() {
        return this.endMin;
    }

    public TimeOption getEndTimeOption() {
        return this.endTimeOption;
    }

    public Integer getEoffset() {
        return this.eoffset;
    }

    public Integer getForce() {
        return this.force;
    }

    public Integer getFrequency() {
        return this.frequency;
    }

    public String getId() {
        return this.f72853id;
    }

    public Integer getLastFor() {
        return this.lastFor;
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public LightState getLightState() {
        return this.lightState;
    }

    public DeviceLightingEffect getLightingEffect() {
        return this.lightingEffect;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public Integer getMin() {
        return this.min;
    }

    public Integer getMonth() {
        return this.month;
    }

    public String getName() {
        return this.name;
    }

    public Integer getRemain() {
        return this.remain;
    }

    public Boolean getRepeating() {
        return this.repeating;
    }

    public Integer getSoffset() {
        return this.soffset;
    }

    public TimeOption getTimeOption() {
        return this.timeOption;
    }

    public List<Integer> getWday() {
        return this.wday;
    }

    public Integer getYear() {
        return this.year;
    }

    public void setAction(Action action) {
        this.action = action;
    }

    public void setDay(Integer num) {
        this.day = num;
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setEnabled(Boolean bool) {
        this.enabled = bool;
    }

    public void setEndMin(Integer num) {
        this.endMin = num;
    }

    public void setEndTimeOption(TimeOption timeOption) {
        this.endTimeOption = timeOption;
    }

    public void setEoffset(Integer num) {
        this.eoffset = num;
    }

    public void setForce(Integer num) {
        this.force = num;
    }

    public void setFrequency(Integer num) {
        this.frequency = num;
    }

    public void setId(String str) {
        this.f72853id = str;
    }

    public void setLastFor(Integer num) {
        this.lastFor = num;
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLightState(LightState lightState) {
        this.lightState = lightState;
    }

    public void setLightingEffect(DeviceLightingEffect deviceLightingEffect) {
        this.lightingEffect = deviceLightingEffect;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setMin(Integer num) {
        this.min = num;
    }

    public void setMonth(Integer num) {
        this.month = num;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRemain(Integer num) {
        this.remain = num;
    }

    public void setRepeating(Boolean bool) {
        this.repeating = bool;
    }

    public void setSoffset(Integer num) {
        this.soffset = num;
    }

    public void setTimeOption(TimeOption timeOption) {
        this.timeOption = timeOption;
    }

    public void setWday(List<Integer> list) {
        this.wday = list;
    }

    public void setYear(Integer num) {
        this.year = num;
    }
}
