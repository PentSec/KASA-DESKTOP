package com.tplink.tmp.enumerate;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumTMPClientStatus {
    TMPCLIENT_STATUS_IDLE(0, "TMPCLIENT_STATUS_IDLE"),
    TMPCLIENT_STATUS_CONNECTING(1, "TMPCLIENT_STATUS_CONNECTING"),
    TMPCLIENT_STATUS_CONNECTED(2, "TMPCLIENT_STATUS_CONNECTED"),
    TMPCLIENT_STATUS_DISCONNECTED(3, "TMPCLIENT_STATUS_DISCONNECTED");

    private String name;
    private int value;

    EnumTMPClientStatus(int i11, String str) {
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
