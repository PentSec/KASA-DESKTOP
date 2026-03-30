package com.tplink.libtpcommonstream.stream.control.response;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetDownloadResponse extends Response {

    @c("range")
    private String range;

    @c("session_id")
    private String sessionId;

    public String getRange() {
        return this.range;
    }

    public String getSessionId() {
        return this.sessionId;
    }

    public void setRange(String range) {
        this.range = range;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
