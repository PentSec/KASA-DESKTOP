package com.tplink.libtpcommonstream.stream.control.response;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPanoramaResponse extends Response {

    @c("session_id")
    private String sessionId;

    public String getSessionId() {
        return this.sessionId;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }
}
