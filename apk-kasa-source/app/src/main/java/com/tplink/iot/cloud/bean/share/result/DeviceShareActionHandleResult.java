package com.tplink.iot.cloud.bean.share.result;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class DeviceShareActionHandleResult {
    private Integer code;
    private h data;
    private String message;
    private String shareId;

    public Integer getCode() {
        return this.code;
    }

    public h getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getShareId() {
        return this.shareId;
    }

    public void setCode(Integer num) {
        this.code = num;
    }

    public void setData(h hVar) {
        this.data = hVar;
    }

    public void setMessage(String str) {
        this.message = str;
    }

    public void setShareId(String str) {
        this.shareId = str;
    }
}
