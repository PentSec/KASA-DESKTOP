package com.tplinkra.devicegroups.impl;

import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes7.dex */
public class ListDeviceGroupsRequest extends ListingRequest {

    /* JADX INFO: renamed from: id, reason: collision with root package name */
    Long f72608id;

    public Long getId() {
        return this.f72608id;
    }

    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listDeviceGroups";
    }

    public void setId(Long l11) {
        this.f72608id = l11;
    }
}
