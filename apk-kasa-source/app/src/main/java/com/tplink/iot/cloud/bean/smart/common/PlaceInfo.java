package com.tplink.iot.cloud.bean.smart.common;

import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class PlaceInfo {
    private int latitude;
    private int longitude;
    private String name;
    private int radix;
    private String version;

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        PlaceInfo placeInfo = (PlaceInfo) obj;
        return Objects.equals(this.name, placeInfo.name) && Objects.equals(Integer.valueOf(this.longitude), Integer.valueOf(placeInfo.longitude)) && Objects.equals(Integer.valueOf(this.latitude), Integer.valueOf(placeInfo.latitude)) && Objects.equals(this.version, placeInfo.version) && Objects.equals(Integer.valueOf(this.radix), Integer.valueOf(placeInfo.radix));
    }

    public int getLatitude() {
        return this.latitude;
    }

    public int getLongitude() {
        return this.longitude;
    }

    public String getName() {
        return this.name;
    }

    public int getRadix() {
        return this.radix;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.name, Integer.valueOf(this.longitude), Integer.valueOf(this.latitude), this.version, Integer.valueOf(this.radix));
    }

    public void setLatitude(int i11) {
        this.latitude = i11;
    }

    public void setLongitude(int i11) {
        this.longitude = i11;
    }

    public void setName(String str) {
        this.name = str;
    }

    public void setRadix(int i11) {
        this.radix = i11;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
