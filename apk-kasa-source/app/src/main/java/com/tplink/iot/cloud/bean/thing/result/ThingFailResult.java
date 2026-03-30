package com.tplink.iot.cloud.bean.thing.result;

import com.google.gson.h;

/* JADX INFO: loaded from: classes4.dex */
public class ThingFailResult {
    private String code;
    private h data;
    private String message;
    private String thingName;

    public String getCode() {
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

    public void setCode(String str) {
        this.code = str;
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
