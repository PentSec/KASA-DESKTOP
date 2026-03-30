package com.tplink.libtpcommonstream.stream.control.notification;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StreamStatus {
    public static final String FINISHED = "finished";
    public static final String GRABBED = "grabbed";

    @c("status")
    private String status;

    public String getStatus() {
        return this.status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
