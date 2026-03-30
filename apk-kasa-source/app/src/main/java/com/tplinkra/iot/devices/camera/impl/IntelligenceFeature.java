package com.tplinkra.iot.devices.camera.impl;

import java.io.Serializable;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class IntelligenceFeature implements Serializable {
    private List<IntelligenceFeatureType> supportedIntelligenceFeatureTypes;

    public List<IntelligenceFeatureType> getSupportedIntelligenceFeatureTypes() {
        return this.supportedIntelligenceFeatureTypes;
    }

    public void setSupportedIntelligenceFeatureTypes(List<IntelligenceFeatureType> list) {
        this.supportedIntelligenceFeatureTypes = list;
    }
}
