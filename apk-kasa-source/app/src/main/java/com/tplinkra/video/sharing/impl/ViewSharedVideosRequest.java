package com.tplinkra.video.sharing.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class ViewSharedVideosRequest extends Request {
    private String token;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "viewSharedVideos";
    }

    public String getToken() {
        return this.token;
    }

    public void setToken(String str) {
        this.token = str;
    }
}
