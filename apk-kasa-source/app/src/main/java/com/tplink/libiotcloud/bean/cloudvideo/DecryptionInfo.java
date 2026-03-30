package com.tplink.libiotcloud.bean.cloudvideo;

/* JADX INFO: loaded from: classes6.dex */
public class DecryptionInfo {

    /* JADX INFO: renamed from: iv, reason: collision with root package name */
    private String f65602iv;
    private String key;
    private String keyUri;

    public String getIv() {
        return this.f65602iv;
    }

    public String getKey() {
        return this.key;
    }

    public String getKeyUri() {
        return this.keyUri;
    }

    public void setIv(String str) {
        this.f65602iv = str;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setKeyUri(String str) {
        this.keyUri = str;
    }
}
