package com.tplink.iot.cloud.bean.common;

/* JADX INFO: loaded from: classes4.dex */
public class IoTRequestBody<T> {
    private String method;
    private T params;

    public IoTRequestBody() {
    }

    public String getMethod() {
        return this.method;
    }

    public T getParams() {
        return this.params;
    }

    public void setMethod(String str) {
        this.method = str;
    }

    public void setParams(T t11) {
        this.params = t11;
    }

    public IoTRequestBody(String str, T t11) {
        this.method = str;
        this.params = t11;
    }
}
