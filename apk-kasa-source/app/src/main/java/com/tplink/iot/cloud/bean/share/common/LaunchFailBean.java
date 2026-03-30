package com.tplink.iot.cloud.bean.share.common;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class LaunchFailBean {
    private int code;
    private h data;
    private String message;
    private String thingName;

    public int getCode() {
        return this.code;
    }

    public h getData() {
        return this.data;
    }

    public String getMessage() {
        return this.message;
    }

    public String getThingName() {
        return this.thingName;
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

    public void setThingName(String str) {
        this.thingName = str;
    }
}
