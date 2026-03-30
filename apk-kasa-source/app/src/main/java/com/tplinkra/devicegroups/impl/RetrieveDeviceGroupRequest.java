package com.tplinkra.devicegroups.impl;

import com.tplinkra.iot.common.Request;

/* JADX INFO: loaded from: classes7.dex */
public class RetrieveDeviceGroupRequest extends Request {
    private Long accountId;

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    private String f72609id;
    private Boolean resolveActions;
    private Boolean resolveDevices;

    public Long getAccountId() {
        return this.accountId;
    }

    public String getId() {
        return this.f72609id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "retrieveDeviceGroup";
    }

    public Boolean getResolveActions() {
        return this.resolveActions;
    }

    public Boolean getResolveDevices() {
        return this.resolveDevices;
    }

    public void setAccountId(Long l11) {
        this.accountId = l11;
    }

    public void setId(String str) {
        this.f72609id = str;
    }

    public void setResolveActions(Boolean bool) {
        this.resolveActions = bool;
    }

    public void setResolveDevices(Boolean bool) {
        this.resolveDevices = bool;
    }
}
