package com.tplinkra.activitycenter.impl;

import com.tplinkra.iot.common.ListingRequest;

/* JADX INFO: loaded from: classes4.dex */
public class HasCloudVideoDateRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return "listTimestamps";
    }
}
