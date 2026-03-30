package com.tplinkra.featureregistry.impl;

import com.tplinkra.featureregistry.model.Feature;
import com.tplinkra.iot.common.Response;

/* JADX INFO: loaded from: classes7.dex */
public class CreateFeatureResponse extends Response {
    private Feature feature;

    public Feature getFeature() {
        return this.feature;
    }

    public void setFeature(Feature feature) {
        this.feature = feature;
    }
}
