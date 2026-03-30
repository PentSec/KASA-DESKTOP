package com.tplinkra.common.geo;

import com.tplinkra.common.pii.PII;
import java.io.Serializable;

/* JADX INFO: loaded from: classes7.dex */
public class Geolocation implements Serializable {

    @PII
    private Double lat;

    @PII
    private Double lng;

    public static final class Builder {
        private Double lat;
        private Double lng;

        public Geolocation build() {
            Geolocation geolocation = new Geolocation();
            geolocation.setLat(this.lat);
            geolocation.setLng(this.lng);
            return geolocation;
        }

        public Builder lat(Double d11) {
            this.lat = d11;
            return this;
        }

        public Builder lng(Double d11) {
            this.lng = d11;
            return this;
        }

        private Builder() {
        }
    }

    public static Builder builder() {
        return new Builder();
    }

    public Double getLat() {
        return this.lat;
    }

    public Double getLng() {
        return this.lng;
    }

    public void setLat(Double d11) {
        this.lat = d11;
    }

    public void setLng(Double d11) {
        this.lng = d11;
    }
}
