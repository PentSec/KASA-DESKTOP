package com.tplinkra.video.sharing.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteSharedVideoRequest extends Request {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f73726id;

    public String getId() {
        return this.f73726id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteSharedVideo";
    }

    public void setId(String str) {
        this.f73726id = str;
    }
}
