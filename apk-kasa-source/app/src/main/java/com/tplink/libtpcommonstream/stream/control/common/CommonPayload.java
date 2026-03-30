package com.tplink.libtpcommonstream.stream.control.common;

import com.google.gson.h;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.HitTask;
import io.netty.handler.codec.rtsp.RtspHeaders;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CommonPayload {

    @c("error_code")
    private int errorCode;

    @c(HitTask.PushType.MESSAGE)
    private String message;

    @c("params")
    private h params;

    @c(RtspHeaders.Values.SEQ)
    private int seq;

    @c("type")
    private String type;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMessage() {
        return this.message;
    }

    public h getParams() {
        return this.params;
    }

    public int getSeq() {
        return this.seq;
    }

    public String getType() {
        return this.type;
    }

    public void setErrorCode(int errorCode) {
        this.errorCode = errorCode;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public void setParams(h params) {
        this.params = params;
    }

    public void setSeq(int seq) {
        this.seq = seq;
    }

    public void setType(String type) {
        this.type = type;
    }
}
