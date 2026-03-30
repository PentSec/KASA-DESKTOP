package com.tplinkra.smartactions.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.smartactions.AbstractSmartActions;

/* JADX INFO: loaded from: classes7.dex */
public class ListDeviceModelsRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSmartActions.listDeviceModels;
    }
}
