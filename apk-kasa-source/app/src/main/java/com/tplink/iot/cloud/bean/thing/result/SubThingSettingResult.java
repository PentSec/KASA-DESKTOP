package com.tplink.iot.cloud.bean.thing.result;

import com.google.gson.h;
import z3.c;

/* JADX INFO: loaded from: classes4.dex */
public class SubThingSettingResult {

    @c("error_code")
    private int errorCode;
    private h result;

    public int getErrorCode() {
        return this.errorCode;
    }

    public h getResult() {
        return this.result;
    }

    public void setErrorCode(int i11) {
        this.errorCode = i11;
    }

    public void setResult(h hVar) {
        this.result = hVar;
    }
}
