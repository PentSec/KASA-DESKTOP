package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class CloseIOTNetworkEnrollmentRequest extends Request {
    private Integer networkType;

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.closeIOTNetworkEnrollment;
    }

    public Integer getNetworkType() {
        return this.networkType;
    }

    public void setNetworkType(Integer num) {
        this.networkType = num;
    }
}
