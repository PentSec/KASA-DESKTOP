package com.tplink.iot.cloud.exception;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class IoTCloudException extends Exception {
    public static final int NBU_CLOUD_DATA_PARTITION_ISOLATION_REFRESH = 20000;
    private int code;
    private h data;
    private String message;
    private String serverUrl;

    public IoTCloudException() {
    }

    public int getCode() {
        return this.code;
    }

    public h getData() {
        return this.data;
    }

    @Override // java.lang.Throwable
    public String getMessage() {
        return this.message;
    }

    public String getServerUrl() {
        return this.serverUrl;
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

    public void setServerUrl(String str) {
        this.serverUrl = str;
    }

    public IoTCloudException(int i11, String str) {
        super(str);
        this.code = i11;
        this.message = str;
    }

    public IoTCloudException(int i11, String str, h hVar) {
        super(str);
        this.code = i11;
        this.message = str;
        this.data = hVar;
    }
}
