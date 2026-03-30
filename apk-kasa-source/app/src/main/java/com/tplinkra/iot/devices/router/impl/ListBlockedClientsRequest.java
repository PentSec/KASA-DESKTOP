package com.tplinkra.iot.devices.router.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.iot.devices.router.AbstractRouter;

/* JADX INFO: loaded from: classes7.dex */
public class ListBlockedClientsRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractRouter.listBlockedClients;
    }
}
