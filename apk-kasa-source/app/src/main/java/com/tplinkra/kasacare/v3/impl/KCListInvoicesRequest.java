package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.ListingRequest;
import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;

/* JADX INFO: loaded from: classes7.dex */
public class KCListInvoicesRequest extends ListingRequest {
    @Override // com.tplinkra.iot.common.Request
    public String getMethod() {
        return AbstractSubscriptionGatewayV3.listInvoices;
    }
}
