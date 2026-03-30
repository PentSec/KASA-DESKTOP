package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class SmartLocation {
    private Integer latitude;
    private Integer longitude;
    private String region;
    private Integer timeDiff;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        SmartLocation smartLocation = (SmartLocation) obj;
        return Objects.equals(this.region, smartLocation.region) && Objects.equals(this.timeDiff, smartLocation.timeDiff) && Objects.equals(this.longitude, smartLocation.longitude) && Objects.equals(this.latitude, smartLocation.latitude);
    }

    public Integer getLatitude() {
        return this.latitude;
    }

    public Integer getLongitude() {
        return this.longitude;
    }

    public String getRegion() {
        return this.region;
    }

    public Integer getTimeDiff() {
        return this.timeDiff;
    }

    public int hashCode() {
        return Objects.hash(this.region, this.timeDiff, this.longitude, this.latitude);
    }

    public void setLatitude(Integer num) {
        this.latitude = num;
    }

    public void setLongitude(Integer num) {
        this.longitude = num;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setTimeDiff(Integer num) {
        this.timeDiff = num;
    }
}
