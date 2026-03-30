package com.tplinkra.subscriptiongateway.v3.impl;

import com.tplinkra.featureregistry.model.Features;
import com.tplinkra.iot.common.ListingResponse;
import com.tplinkra.subscriptiongateway.v3.model.SGWAddOn;

/* JADX INFO: loaded from: classes7.dex */
public class SGWListPlanAddOnsResponse extends ListingResponse<SGWAddOn> {
    private Features features;

    public Features getFeatures() {
        return this.features;
    }

    public void setFeatures(Features features) {
        this.features = features;
    }
}
