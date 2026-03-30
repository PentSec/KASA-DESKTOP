package com.tplink.libtapoiotnetwork.bean.common;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class IoTResult<T> {

    @c("error_code")
    private int errCode;
    private String msg;
    private T result;

    public IoTResult() {
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrCode(int i11) {
        this.errCode = i11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t11) {
        this.result = t11;
    }

    public IoTResult(int i11) {
        this.errCode = i11;
    }

    public IoTResult(int i11, T t11) {
        this.errCode = i11;
        this.result = t11;
    }
}
