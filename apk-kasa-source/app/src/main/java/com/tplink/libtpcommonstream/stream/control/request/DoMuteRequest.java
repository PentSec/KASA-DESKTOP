package com.tplink.libtpcommonstream.stream.control.request;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoMuteRequest extends Request {

    @c("change_audio")
    private DoMuteParams changeAudio;

    public DoMuteRequest() {
        super("do");
    }

    public DoMuteParams getChangeAudio() {
        return this.changeAudio;
    }

    public void setChangeAudio(DoMuteParams changeAudio) {
        this.changeAudio = changeAudio;
    }
}
