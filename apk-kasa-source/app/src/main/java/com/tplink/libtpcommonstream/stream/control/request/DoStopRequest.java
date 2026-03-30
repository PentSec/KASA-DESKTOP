package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoStopRequest extends Request {

    @c("stop")
    private String stop;

    public DoStopRequest() {
        super("do");
        this.stop = "null";
    }

    public String getStop() {
        return this.stop;
    }

    public void setStop(String stop) {
        this.stop = stop;
    }
}
