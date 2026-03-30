package com.tplink.cloud.bean.device.result;

/* JADX INFO: loaded from: classes3.dex */
public class TSSDeviceCryptoResult {
    private String key;
    private String ssid;

    public TSSDeviceCryptoResult(String str, String str2) {
        this.ssid = str;
        this.key = str2;
    }

    public String getKey() {
        return this.key;
    }

    public String getSsid() {
        return this.ssid;
    }

    public void setKey(String str) {
        this.key = str;
    }

    public void setSsid(String str) {
        this.ssid = str;
    }
}
