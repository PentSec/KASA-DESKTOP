package com.tplink.iot.cloud.bean.aclauth.result;

/* JADX INFO: loaded from: classes4.dex */
public class AclAuthResult {
    private int code;
    private String message;
    private Long timestamp;

    public int getCode() {
        return this.code;
    }

    public String getMessage() {
        return this.message;
    }

    public Long getTimestamp() {
        return this.timestamp;
    }

    public void setCode(int i11) {
        this.code = i11;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setTimestamp(Long l11) {
        this.timestamp = l11;
    }
}
