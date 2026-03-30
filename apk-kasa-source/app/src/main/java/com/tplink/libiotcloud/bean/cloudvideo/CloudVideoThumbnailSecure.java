package com.tplink.libiotcloud.bean.cloudvideo;

/* JADX INFO: loaded from: classes6.dex */
public class CloudVideoThumbnailSecure {
    private DecryptionInfo decryptionInfo;
    private String encryptionMethod;
    private int length;
    private int startOffset;
    private String uri;

    public DecryptionInfo getDecryptionInfo() {
        return this.decryptionInfo;
    }

    public String getEncryptionMethod() {
        return this.encryptionMethod;
    }

    public int getLength() {
        return this.length;
    }

    public int getStartOffset() {
        return this.startOffset;
    }

    public String getUri() {
        return this.uri;
    }

    public void setDecryptionInfo(DecryptionInfo decryptionInfo) {
        this.decryptionInfo = decryptionInfo;
    }

    public void setEncryptionMethod(String str) {
        this.encryptionMethod = str;
    }

    public void setLength(int i11) {
        this.length = i11;
    }

    public void setStartOffset(int i11) {
        this.startOffset = i11;
    }

    public void setUri(String str) {
        this.uri = str;
    }
}
