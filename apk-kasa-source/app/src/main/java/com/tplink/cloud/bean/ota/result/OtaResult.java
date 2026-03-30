package com.tplink.cloud.bean.ota.result;

import z3.c;

/* JADX INFO: loaded from: classes3.dex */
public class OtaResult<T> {

    @c("error_code")
    private String errorCode;
    private String msg;
    private T result;

    public String getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(String str) {
        this.errorCode = str;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t11) {
        this.result = t11;
    }
}
