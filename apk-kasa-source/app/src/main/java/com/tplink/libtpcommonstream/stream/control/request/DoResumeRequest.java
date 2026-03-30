package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoResumeRequest extends Request {

    @c("play")
    private String play;

    public DoResumeRequest() {
        super("do");
        this.play = "null";
    }

    public String getPlay() {
        return this.play;
    }

    public void setPlay(String play) {
        this.play = play;
    }
}
