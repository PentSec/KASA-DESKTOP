package com.tplink.libtpcommonstream.stream.control.response;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class GetPlaybackResponse extends Response {

    @c("session_id")
    private String sessionId;

    @c("speed")
    private String speed;

    public String getSessionId() {
        return this.sessionId;
    }

    public String getSpeed() {
        return this.speed;
    }

    public void setSessionId(String sessionId) {
        this.sessionId = sessionId;
    }

    public void setSpeed(String speed) {
        this.speed = speed;
    }
}
