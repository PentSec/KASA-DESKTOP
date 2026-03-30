package com.tplink.iot.dailysummary.network.bean.common;

import android.text.TextUtils;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryVideo {
    private DecryptionInfo decryptionInfo;
    private long duration;
    private String encryptionMethod;
    private String m3u8;
    private String resolution;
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

    public String getUri() {
        return this.uri;
    }

    public long getUriExpiresAt() {
        return this.uriExpiresAt;
    }

    public boolean isEncrypt() {
        return (TextUtils.isEmpty(this.encryptionMethod) || "NONE".equalsIgnoreCase(this.encryptionMethod)) ? false : true;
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

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUriExpiresAt(long j11) {
        this.uriExpiresAt = j11;
    }

    public String toString() {
        return "SummaryVideo{uri='" + this.uri + "', m3u8='" + this.m3u8 + "', duration=" + this.duration + ", resolution='" + this.resolution + "', uriExpiresAt=" + this.uriExpiresAt + ", encryptionMethod=" + this.encryptionMethod + ", decryptionInfo=" + this.decryptionInfo + '}';
    }
}
