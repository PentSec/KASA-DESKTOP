package com.tplinkra.kasacare.v3.impl;

import com.tplinkra.iot.common.Response;
import com.tplinkra.kasacare.v3.model.KCBillingInfo;

/* JADX INFO: loaded from: classes7.dex */
public class KCRetrieveBillingInfoResponse extends Response {
    private KCBillingInfo billingInfo;

    public KCBillingInfo getBillingInfo() {
        return this.billingInfo;
    }

    public void setBillingInfo(KCBillingInfo kCBillingInfo) {
        this.billingInfo = kCBillingInfo;
    }
}
