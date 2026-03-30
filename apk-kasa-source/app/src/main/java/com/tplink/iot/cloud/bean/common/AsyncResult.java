package com.tplink.iot.cloud.bean.common;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class AsyncResult {
    private int code;
    private h data;
    private String message;
    private String requestId;

    public int getCode() {
        return this.code;
    }

    public h getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setCode(int i11) {
        this.code = i11;
    }

    public void setData(h hVar) {
        this.data = hVar;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }
}
