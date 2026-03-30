package com.tplinkra.devicegroups.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class DeleteDeviceGroupRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72606id;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f72606id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "deleteDeviceGroup";
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f72606id = str;
    }
}
