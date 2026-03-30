package com.tplink.libiotcloud.exception;

/* JADX INFO: loaded from: classes6.dex */
public class IoTException extends Exception {
    private int errCode;
    private String msg;

    public IoTException(int i11, String str) {
        this.errCode = i11;
        this.msg = str;
    }

    public int getErrCode() {
        return this.errCode;
    }

    public String getMsg() {
        return this.msg;
    }

    public void setErrCode(int i11) {
        this.errCode = i11;
    }

    public void setMsg(String str) {
        this.msg = str;
    }
}
