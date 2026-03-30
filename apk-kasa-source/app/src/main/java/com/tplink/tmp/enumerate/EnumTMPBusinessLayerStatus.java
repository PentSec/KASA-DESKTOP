package com.tplink.tmp.enumerate;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumTMPBusinessLayerStatus {
    TMP_BUSINESS_LAYER_STATUS_IDLE(0, "TMP_BUSINESS_LAYER_STATUS_IDLE"),
    TMP_BUSINESS_LAYER_STATUS_CONNECTING(1, "TMP_BUSINESS_LAYER_STATUS_CONNECTING"),
    TMP_BUSINESS_LAYER_STATUS_CONNECTED(2, "TMP_BUSINESS_LAYER_STATUS_CONNECTED"),
    TMP_BUSINESS_LAYER_STATUS_DISCONNECTED(3, "TMP_BUSINESS_LAYER_STATUS_DISCONNECTED");

    private String name;
    private int value;

    EnumTMPBusinessLayerStatus(int i11, String str) {
        this.value = i11;
        this.name = str;
    }

    public String getName() {
        return this.name;
    }

    public int getValue() {
        return this.value;
    }
}
