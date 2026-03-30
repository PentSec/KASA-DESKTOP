package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes4.dex */
public class ReindexActivityRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72111id;

    public String getId() {
        return this.f72111id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "reindexActivity";
    }

    public void setId(String str) {
        this.f72111id = str;
    }
}
