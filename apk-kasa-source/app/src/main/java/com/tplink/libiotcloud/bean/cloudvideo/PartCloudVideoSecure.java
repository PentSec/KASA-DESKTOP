package com.tplink.libiotcloud.bean.cloudvideo;

/* JADX INFO: loaded from: classes6.dex */
public class PartCloudVideoSecure {
    private DecryptionInfo decryptionInfo;
    private long duration;
    private String encryptionMethod;
    private String m3u8;
    private String resolution;
    private long startTimestamp;
    private String uri;
    private long uriExpiresAt;

    public DecryptionInfo getDecryptionInfo() {
        return this.decryptionInfo;
    }

    public long getDuration() {
        return this.duration;
    }

    public String getEncryptionMethod() {
        return this.encryptionMethod;
    }

    public String getM3u8() {
        return this.m3u8;
    }

    public String getResolution() {
        return this.resolution;
    }

    public long getStartTimestamp() {
        return this.startTimestamp;
    }

    public String getUri() {
        return this.uri;
    }

    public long getUriExpiresAt() {
        return this.uriExpiresAt;
    }

    public void setDecryptionInfo(DecryptionInfo decryptionInfo) {
        this.decryptionInfo = decryptionInfo;
    }

    public void setDuration(long j11) {
        this.duration = j11;
    }

    public void setEncryptionMethod(String str) {
        this.encryptionMethod = str;
    }

    public void setM3u8(String str) {
        this.m3u8 = str;
    }

    public void setResolution(String str) {
        this.resolution = str;
    }

    public void setStartTimestamp(long j11) {
        this.startTimestamp = j11;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUriExpiresAt(long j11) {
        this.uriExpiresAt = j11;
    }
}
