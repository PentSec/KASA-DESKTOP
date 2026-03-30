package com.tplink.libtapoiotnetwork;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class TPIoTResponse {

    @c("error_code")
    private int errorCode;

    @c("error_msg")
    private String errorMsg;
    private long responseTimeMils;
    private String result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getErrorMsg() {
        return this.errorMsg;
    }

    public long getResponseTimeMils() {
        return this.responseTimeMils;
    }

    public String getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setErrorMsg(String str) {
        this.errorMsg = str;
    }

    public void setResponseTimeMils(long j11) {
        this.responseTimeMils = j11;
    }

    public void setResult(String str) {
        this.result = str;
    }
}
