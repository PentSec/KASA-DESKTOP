package com.tplink.iot.cloud.bean.thing.result;

/* JADX INFO: loaded from: classes4.dex */
public class ThingBatchUnbindResult {
    private int errorCode;
    private String thingName;

    public int getErrorCode() {
        return this.errorCode;
    }

    public String getThingName() {
        return this.thingName;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setThingName(String str) {
        this.thingName = str;
    }
}
