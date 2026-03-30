package com.tplinkra.featureregistry;

import com.tplinkra.featureregistry.impl.ListFeaturesRequest;
import com.tplinkra.featureregistry.impl.ListFeaturesResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface FeatureRegistry {
    IOTResponse<ListFeaturesResponse> b(IOTRequest<ListFeaturesRequest> iOTRequest);
}
