package com.tplink.iot.cloud.bean.smart.common;

import androidx.annotation.Nullable;
import java.io.Serializable;
import java.util.Objects;

/* JADX INFO: loaded from: classes4.dex */
public class Place implements Serializable {
    private int latitude;
    private int longitude;
    private String name;
    private String placeId;
    private int radix;
    private String version;

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        Place place = (Place) obj;
        return Objects.equals(this.placeId, place.placeId) && Objects.equals(this.name, place.name) && Objects.equals(Integer.valueOf(this.longitude), Integer.valueOf(place.longitude)) && Objects.equals(Integer.valueOf(this.latitude), Integer.valueOf(place.latitude)) && Objects.equals(this.version, place.version) && Objects.equals(Integer.valueOf(this.radix), Integer.valueOf(place.radix));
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

    public String getPlaceId() {
        return this.placeId;
    }

    public int getRadix() {
        return this.radix;
    }

    public String getVersion() {
        return this.version;
    }

    public int hashCode() {
        return Objects.hash(this.placeId, this.name, Integer.valueOf(this.longitude), Integer.valueOf(this.latitude), this.version, Integer.valueOf(this.radix));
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

    public void setPlaceId(String str) {
        this.placeId = str;
    }

    public void setRadix(int i11) {
        this.radix = i11;
    }

    public void setVersion(String str) {
        this.version = str;
    }
}
