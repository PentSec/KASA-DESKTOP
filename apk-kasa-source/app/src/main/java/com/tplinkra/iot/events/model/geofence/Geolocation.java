package com.tplinkra.iot.events.model.geofence;

/* JADX INFO: loaded from: classes7.dex */
public class Geolocation {
    private Double lat;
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
