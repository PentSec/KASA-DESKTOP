package com.tplink.iot.dailysummary.network.bean.common;

import com.tplink.libiotcloud.bean.cloudvideo.DecryptionInfo;

/* JADX INFO: loaded from: classes4.dex */
public class SummaryImage {
    private DecryptionInfo decryptionInfo;
    private String encryptionMethod;
    private long length;
    private long startOffset;
    private String uri;
    private long uriExpiresAt;

    public DecryptionInfo getDecryptionInfo() {
        return this.decryptionInfo;
    }

    public String getEncryptionMethod() {
        return this.encryptionMethod;
    }

    public long getLength() {
        return this.length;
    }

    public long getStartOffset() {
        return this.startOffset;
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

    public void setEncryptionMethod(String str) {
        this.encryptionMethod = str;
    }

    public void setLength(long j11) {
        this.length = j11;
    }

    public void setStartOffset(long j11) {
        this.startOffset = j11;
    }

    public void setUri(String str) {
        this.uri = str;
    }

    public void setUriExpiresAt(long j11) {
        this.uriExpiresAt = j11;
    }

    public String toString() {
        return "SummaryImage{uri='" + this.uri + "', startOffset=" + this.startOffset + ", length=" + this.length + ", uriExpiresAt=" + this.uriExpiresAt + ", encryptionMethod='" + this.encryptionMethod + "', decryptionInfo=" + this.decryptionInfo + '}';
    }
}
