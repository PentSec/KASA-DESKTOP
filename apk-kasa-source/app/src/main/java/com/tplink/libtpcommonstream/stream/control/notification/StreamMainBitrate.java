package com.tplink.libtpcommonstream.stream.control.notification;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StreamMainBitrate {

    @c("reason")
    private int reason;

    @c("value")
    private int value;

    public int getReason() {
        return this.reason;
    }

    public int getValue() {
        return this.value;
    }

    public void setReason(int reason) {
        this.reason = reason;
    }

    public void setValue(int value) {
        this.value = value;
    }
}
