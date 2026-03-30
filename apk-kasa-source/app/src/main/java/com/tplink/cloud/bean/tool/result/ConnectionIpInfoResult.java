package com.tplink.cloud.bean.tool.result;

/* JADX INFO: loaded from: classes3.dex */
public class ConnectionIpInfoResult {
    private String city;

    /* JADX INFO: renamed from: ip, reason: collision with root package name */
    private String f10516ip;
    private Double latitude;
    private Double longitude;
    private String region;
    private String telecomCarrier;

    public String getCity() {
        return this.city;
    }

    public String getIp() {
        return this.f10516ip;
    }

    public Double getLatitude() {
        return this.latitude;
    }

    public Double getLongitude() {
        return this.longitude;
    }

    public String getRegion() {
        return this.region;
    }

    public String getTelecomCarrier() {
        return this.telecomCarrier;
    }

    public void setCity(String str) {
        this.city = str;
    }

    public void setIp(String str) {
        this.f10516ip = str;
    }

    public void setLatitude(Double d11) {
        this.latitude = d11;
    }

    public void setLongitude(Double d11) {
        this.longitude = d11;
    }

    public void setRegion(String str) {
        this.region = str;
    }

    public void setTelecomCarrier(String str) {
        this.telecomCarrier = str;
    }
}
