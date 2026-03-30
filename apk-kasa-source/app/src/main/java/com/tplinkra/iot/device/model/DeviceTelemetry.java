package com.tplinkra.iot.device.model;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceTelemetry {
    private Boolean enable;
    private Long measureInterval;
    private Long postInterval;
    private Integer startPostInterval;
    private Long startPostTimestamp;

    public static final class Builder {
        private Boolean enable;
        private Long measureInterval;
        private Long postInterval;
        private Integer startPostInterval;
        private Long startPostTimestamp;

        public DeviceTelemetry build() {
            DeviceTelemetry deviceTelemetry = new DeviceTelemetry();
            deviceTelemetry.setEnable(this.enable);
            deviceTelemetry.setPostInterval(this.postInterval);
            deviceTelemetry.setMeasureInterval(this.measureInterval);
            deviceTelemetry.setStartPostTimestamp(this.startPostTimestamp);
            deviceTelemetry.setStartPostInterval(this.startPostInterval);
            return deviceTelemetry;
        }

        public Builder enable(Boolean bool) {
            this.enable = bool;
            return this;
        }

        public Builder measureInterval(Long l11) {
            this.measureInterval = l11;
            return this;
        }

        public Builder postInterval(Long l11) {
            this.postInterval = l11;
            return this;
        }

        public Builder startPostInterval(Integer num) {
            this.startPostInterval = num;
            return this;
        }

        public Builder startPostTimestamp(Long l11) {
            this.startPostTimestamp = l11;
            return this;
        }

        private Builder() {
        }
    }

    public DeviceTelemetry() {
    }

    public static Builder builder() {
        return new Builder();
    }

    public Boolean getEnable() {
        return this.enable;
    }

    public Long getMeasureInterval() {
        return this.measureInterval;
    }

    public Long getPostInterval() {
        return this.postInterval;
    }

    public Integer getStartPostInterval() {
        return this.startPostInterval;
    }

    public Long getStartPostTimestamp() {
        return this.startPostTimestamp;
    }

    public void setEnable(Boolean bool) {
        this.enable = bool;
    }

    public void setMeasureInterval(Long l11) {
        this.measureInterval = l11;
    }

    public void setPostInterval(Long l11) {
        this.postInterval = l11;
    }

    public void setStartPostInterval(Integer num) {
        this.startPostInterval = num;
    }

    public void setStartPostTimestamp(Long l11) {
        this.startPostTimestamp = l11;
    }

    public DeviceTelemetry(Boolean bool) {
        this.enable = bool;
    }
}
