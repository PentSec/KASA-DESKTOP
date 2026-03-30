package com.tplink.cloud.bean.common;

import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class CloudResult<T> {

    @c("error_code")
    private int errorCode;
    private String msg;
    private T result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t11) {
        this.result = t11;
    }
}
