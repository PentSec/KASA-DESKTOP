package com.tplinkra.tplink.appserver.internal;

import z3.c;

/* JADX INFO: loaded from: classes7.dex */
class AppServerRes<T> {

    @c("error_code")
    private Integer errorCode;
    private String msg;
    private T result;

    AppServerRes() {
    }

    public Integer getErrorCode() {
        return this.errorCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public T getResult() {
        return this.result;
    }

    public void setErrorCode(Integer num) {
        this.errorCode = num;
    }

    public void setMsg(String str) {
        this.msg = str;
    }

    public void setResult(T t11) {
        this.result = t11;
    }
}
