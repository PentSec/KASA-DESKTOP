package com.tplinkra.tplink.appserver.internal;

import com.tplink.libtpmediastatistics.SSLClient;

/* JADX INFO: renamed from: com.tplinkra.tplink.appserver.internal.$Firmware, reason: invalid class name */
/* JADX INFO: loaded from: classes7.dex */
class C$Firmware {
    Integer fwLocation;
    String fwReleaseDate;
    String fwReleaseLog;
    String fwReleaseLogUrl;
    String fwSecureUrl;
    String fwTitle;
    Integer fwType;
    String fwVer;

    C$Firmware() {
    }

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
        return this.fwSecureUrl.replace(SSLClient.HTTPS_PREFIX, SSLClient.HTTP_PREFIX);
    }

    public String getFwVer() {
        return this.fwVer;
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

    public void setFwVer(String str) {
        this.fwVer = str;
    }
}
