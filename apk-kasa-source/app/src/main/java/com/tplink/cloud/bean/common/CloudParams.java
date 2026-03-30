package com.tplink.cloud.bean.common;

/* JADX INFO: loaded from: classes3.dex */
public class CloudParams<T> {
    private String method;
    private T params;

    public CloudParams() {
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

    public CloudParams(String str, T t11) {
        this.method = str;
        this.params = t11;
    }
}
