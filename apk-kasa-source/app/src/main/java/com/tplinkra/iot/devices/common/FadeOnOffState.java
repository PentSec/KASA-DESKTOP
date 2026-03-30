package com.tplinkra.iot.devices.common;

import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class FadeOnOffState implements Serializable {
    public Integer duration;
    public Boolean enable;
    public Integer max_duration;

    public static final class Builder {
        private Integer duration;
        private Boolean enable;
        private Integer max_duration;

        public FadeOnOffState build() {
            return new FadeOnOffState(this);
        }

        public Builder duration(Integer num) {
            this.duration = num;
            return this;
        }

        public Builder enable(Boolean bool) {
            this.enable = bool;
            return this;
        }

        public Builder maxDuration(Integer num) {
            this.max_duration = num;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Integer getDuration() {
        return this.duration;
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Integer getMaxDuration() {
        return this.max_duration;
    }

    public void merge(FadeOnOffState fadeOnOffState) {
        if (fadeOnOffState.getEnable() != null) {
            setEnable(fadeOnOffState.getEnable());
        }
        if (fadeOnOffState.getDuration() != null) {
            setDuration(fadeOnOffState.getDuration());
        }
        if (fadeOnOffState.getMaxDuration() != null) {
            setMaxDuration(fadeOnOffState.getMaxDuration());
        }
    }

    public void setDuration(Integer num) {
        this.duration = num;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMaxDuration(Integer num) {
        this.max_duration = num;
    }

    public String toString() {
        return "FadeOnOffState{enable=" + this.enable + ", duration=" + this.duration + ", max_duration=" + this.max_duration + '}';
    }

    public FadeOnOffState() {
    }

    private FadeOnOffState(Builder builder) {
        setEnable(builder.enable);
        setDuration(builder.duration);
        setMaxDuration(builder.max_duration);
    }
}
