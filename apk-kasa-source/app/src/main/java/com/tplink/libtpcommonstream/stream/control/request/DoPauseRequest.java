package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoPauseRequest extends Request {

    @c("pause")
    private String pause;

    public DoPauseRequest() {
        super("do");
        this.pause = "null";
    }

    public String getPause() {
        return this.pause;
    }

    public void setPause(String pause) {
        this.pause = pause;
    }
}
