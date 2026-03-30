package com.tplink.libiotcloud.bean.common.result;

import androidx.annotation.Nullable;
import com.google.gson.h;

/* JADX INFO: loaded from: classes6.dex */
public class ThingServiceExecResult {

    @Nullable
    private h data;
    private String requestId;

    public ThingServiceExecResult(String str) {
        this.requestId = str;
    }

    @Nullable
    public h getData() {
        return this.data;
    }

    public String getRequestId() {
        return this.requestId;
    }

    public void setData(@Nullable h hVar) {
        this.data = hVar;
    }

    public void setRequestId(String str) {
        this.requestId = str;
    }

    public ThingServiceExecResult(String str, @Nullable h hVar) {
        this.requestId = str;
        this.data = hVar;
    }
}
