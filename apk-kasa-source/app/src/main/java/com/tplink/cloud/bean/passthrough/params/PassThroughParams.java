package com.tplink.cloud.bean.passthrough.params;

/* JADX INFO: loaded from: classes3.dex */
public class PassThroughParams<T> {
    private String deviceId;
    private T requestData;

    public PassThroughParams() {
    }

    public String getDeviceId() {
        return this.deviceId;
    }

    public T getRequestData() {
        return this.requestData;
    }

    public void setDeviceId(String str) {
        this.deviceId = str;
    }

    public void setRequestData(T t11) {
        this.requestData = t11;
    }

    public PassThroughParams(String str, T t11) {
        this.deviceId = str;
        this.requestData = t11;
    }
}
