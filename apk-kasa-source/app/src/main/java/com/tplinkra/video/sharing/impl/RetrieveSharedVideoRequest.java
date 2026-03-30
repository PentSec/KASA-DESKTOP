package com.tplinkra.video.sharing.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveSharedVideoRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73727id;

    public String getId() {
        return this.f73727id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveSharedVideo";
    }

    public void setId(String str) {
        this.f73727id = str;
    }
}
