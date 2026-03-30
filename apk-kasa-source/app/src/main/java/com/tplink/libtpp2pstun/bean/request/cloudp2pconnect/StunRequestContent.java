package com.tplink.libtpp2pstun.bean.request.cloudp2pconnect;

import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class StunRequestContent {

    @c("deviceId")
    private String deviceId;

    @c("requestData")
    private StunRequestParams requestData;

    @c("shareList")
    private String shareList;

    public String getDeviceId() {
        return this.deviceId;
    }

    public StunRequestParams getRequestData() {
        return this.requestData;
    }

    public String getShareList() {
        return this.shareList;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setRequestData(StunRequestParams requestData) {
        this.requestData = requestData;
    }

    public void setShareList(String shareList) {
        this.shareList = shareList;
    }
}
