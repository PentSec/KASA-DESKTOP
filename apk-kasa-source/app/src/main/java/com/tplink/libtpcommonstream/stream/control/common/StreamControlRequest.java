package com.tplink.libtpcommonstream.stream.control.common;

import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StreamControlRequest<T> {

    @c("params")
    private T params;

    @c(RtspHeaders.Values.SEQ)
    private int seq;

    @c("type")
    private String type = StreamControlType.REQUEST;

    public StreamControlRequest() {
    }

    public T getParams() {
        return this.params;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getType() {
        return this.type;
    }

    public void setParams(T param) {
        this.params = param;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setType(String type) {
        this.type = type;
    }

    public StreamControlRequest(T params) {
        this.params = params;
    }
}
