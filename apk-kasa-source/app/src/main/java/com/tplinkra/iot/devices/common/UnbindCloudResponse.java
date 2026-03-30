package com.tplinkra.iot.devices.common;

import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class UnbindCloudResponse extends Response {
    private Integer cloudStatus;

    public Integer getCloudStatus() {
        return this.cloudStatus;
    }

    public void setCloudStatus(Integer num) {
        this.cloudStatus = num;
    }
}
