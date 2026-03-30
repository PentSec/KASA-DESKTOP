package com.tplinkra.iot.events.data;

import com.tplinkra.iot.events.model.common.TemperatureEventData;
import com.tplinkra.iot.events.model.smartplugswitch.BlinkStep;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class SwitchEventData extends EventData {
    private Integer actualRunDuration;
    private Integer brightness;
    private Integer runDuration;
    private List<BlinkStep> steps;
    private List<TemperatureEventData> temp;

    public Integer getActualRunDuration() {
        return this.actualRunDuration;
    }

    public Integer getBrightness() {
        return this.brightness;
    }

    public Integer getRunDuration() {
        return this.runDuration;
    }

    public List<BlinkStep> getSteps() {
        return this.steps;
    }

    public List<TemperatureEventData> getTemp() {
        return this.temp;
    }

    public void setActualRunDuration(Integer num) {
        this.actualRunDuration = num;
    }

    public void setBrightness(Integer num) {
        this.brightness = num;
    }

    public void setRunDuration(Integer num) {
        this.runDuration = num;
    }

    public void setSteps(List<BlinkStep> list) {
        this.steps = list;
    }

    public void setTemp(List<TemperatureEventData> list) {
        this.temp = list;
    }
}
