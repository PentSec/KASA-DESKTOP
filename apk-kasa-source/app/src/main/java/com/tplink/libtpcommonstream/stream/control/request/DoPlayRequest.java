package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoPlayRequest extends Request {

    @c("play")
    private DoPlayParams play;

    public DoPlayRequest() {
        super("do");
    }

    public DoPlayParams getPlay() {
        return this.play;
    }

    public void setPlay(DoPlayParams play) {
        this.play = play;
    }
}
