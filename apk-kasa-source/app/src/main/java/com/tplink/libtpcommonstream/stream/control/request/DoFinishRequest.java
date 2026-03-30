package com.tplink.libtpcommonstream.stream.control.request;

import com.tplink.libtpcommonstream.stream.control.notification.StreamFinish;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class DoFinishRequest extends Request {

    @c(StreamFinish.StreamFinishReason.FINISH)
    private String finish;

    public DoFinishRequest() {
        super("do");
        this.finish = "null";
    }

    public String getFinish() {
        return this.finish;
    }

    public void setFinish(String finish) {
        this.finish = finish;
    }
}
