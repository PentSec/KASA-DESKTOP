package com.tplinkra.featureregistry;

import com.tplinkra.featureregistry.impl.CreateFeatureRequest;
import com.tplinkra.featureregistry.impl.CreateFeatureResponse;
import com.tplinkra.featureregistry.impl.DeleteFeatureRequest;
import com.tplinkra.featureregistry.impl.DeleteFeatureResponse;
import com.tplinkra.featureregistry.impl.ListFeaturesRequest;
import com.tplinkra.featureregistry.impl.ListFeaturesResponse;
import com.tplinkra.featureregistry.impl.RetrieveFeatureRequest;
import com.tplinkra.featureregistry.impl.RetrieveFeatureResponse;
import com.tplinkra.featureregistry.impl.UpdateFeatureRequest;
import com.tplinkra.featureregistry.impl.UpdateFeatureResponse;
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractFeatureRegistry extends Base implements FeatureRegistry {
    @Override // com.tplinkra.featureregistry.FeatureRegistry
    public IOTResponse<ListFeaturesResponse> b(IOTRequest<ListFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateFeatureResponse> d(IOTRequest<CreateFeatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteFeatureResponse> e(IOTRequest<DeleteFeatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveFeatureResponse> f(IOTRequest<RetrieveFeatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateFeatureResponse> g(IOTRequest<UpdateFeatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "feature-registry";
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "retrieveFeature":
                return f(iOTRequest);
            case "deleteFeature":
                return e(iOTRequest);
            case "listFeatures":
                return b(iOTRequest);
            case "createFeature":
                return d(iOTRequest);
            case "updateFeature":
                return g(iOTRequest);
            default:
                return null;
        }
    }
}
