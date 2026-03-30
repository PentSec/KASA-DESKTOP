package com.tplink.iot.dailysummary.network.bean.common;

import android.text.TextUtils;
import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryClipVideo {
    private DecryptionInfo decryptionInfo;
    private Long duration;
    private String encryptionMethod;
    private String m3u8;
    private Long startTimestamp;
    private String uri;
    private Long uriExpiresAt;

    public DecryptionInfo getDecryptionInfo() {
        return this.decryptionInfo;
    }

    public Long getDuration() {
        return this.duration;
    }

    public String getEncryptionMethod() {
        return this.encryptionMethod;
    }

    public String getM3u8() {
        return this.m3u8;
    }

    public Long getStartTimestamp() {
        return this.startTimestamp;
    }

    public String getUri() {
        return this.uri;
    }

    public Long getUriExpiresAt() {
        return this.uriExpiresAt;
    }

    public boolean isEncrypt() {
        return (TextUtils.isEmpty(this.encryptionMethod) || "NONE".equalsIgnoreCase(this.encryptionMethod)) ? false : true;
    }

    public void setDecryptionInfo(DecryptionInfo decryptionInfo) {
        this.decryptionInfo = decryptionInfo;
    }

    public void setDuration(Long l11) {
        this.duration = l11;
    }

    public void setEncryptionMethod(String str) {
        this.encryptionMethod = str;
    }

    public void setM3u8(String str) {
        this.m3u8 = str;
    }

    public void setStartTimestamp(Long l11) {
        this.startTimestamp = l11;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUriExpiresAt(Long l11) {
        this.uriExpiresAt = l11;
    }

    public String toString() {
        return "SummaryClipVideo{uri='" + this.uri + "', duration=" + this.duration + ", m3u8='" + this.m3u8 + "', startTimestamp=" + this.startTimestamp + ", uriExpiresAt=" + this.uriExpiresAt + "', encryptionMethod='" + this.encryptionMethod + "', decryptionInfo=" + this.decryptionInfo + '}';
    }
}
