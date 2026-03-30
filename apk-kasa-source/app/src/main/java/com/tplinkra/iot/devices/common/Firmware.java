package com.tplinkra.iot.devices.common;

/* JADX INFO: loaded from: classes7.dex */
public class Firmware {
    private Integer fwLocation;
    private String fwReleaseDate;
    private String fwReleaseLog;
    private String fwReleaseLogUrl;
    private String fwSecureUrl;
    private String fwTitle;
    private Integer fwType;
    private String fwVersion;

    public Integer getFwLocation() {
        return this.fwLocation;
    }

    public String getFwReleaseDate() {
        return this.fwReleaseDate;
    }

    public String getFwReleaseLog() {
        return this.fwReleaseLog;
    }

    public String getFwReleaseLogUrl() {
        return this.fwReleaseLogUrl;
    }

    public String getFwTitle() {
        return this.fwTitle;
    }

    public Integer getFwType() {
        return this.fwType;
    }

    public String getFwUrl() {
        return this.fwSecureUrl;
    }

    public String getFwVersion() {
        return this.fwVersion;
    }

    public void setFwLocation(Integer num) {
        this.fwLocation = num;
    }

    public void setFwReleaseDate(String str) {
        this.fwReleaseDate = str;
    }

    public void setFwReleaseLog(String str) {
        this.fwReleaseLog = str;
    }

    public void setFwReleaseLogUrl(String str) {
        this.fwReleaseLogUrl = str;
    }

    public void setFwTitle(String str) {
        this.fwTitle = str;
    }

    public void setFwType(Integer num) {
        this.fwType = num;
    }

    public void setFwUrl(String str) {
        this.fwSecureUrl = str;
    }

    public void setFwVersion(String str) {
        this.fwVersion = str;
    }
}
