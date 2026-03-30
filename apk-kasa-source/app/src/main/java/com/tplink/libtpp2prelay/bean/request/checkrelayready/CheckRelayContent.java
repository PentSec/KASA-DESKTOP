package com.tplink.libtpp2prelay.bean.request.checkrelayready;

import java.util.List;
import z3.c;

/* JADX INFO: loaded from: classes6.dex */
public class CheckRelayContent {

    @c("deviceId")
    private String deviceId;

    @c("requestData")
    private CheckRelayParams requestData;

    @c("shareList")
    private List<String> shareList;

    public String getDeviceId() {
        return this.deviceId;
    }

    public CheckRelayParams getRequestData() {
        return this.requestData;
    }

    public List<String> getShareList() {
        return this.shareList;
    }

    public void setDeviceId(String deviceId) {
        this.deviceId = deviceId;
    }

    public void setRequestData(CheckRelayParams requestData) {
        this.requestData = requestData;
    }

    public void setShareList(List<String> shareList) {
        this.shareList = shareList;
    }
}
