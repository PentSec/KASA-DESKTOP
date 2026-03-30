package com.tplinkra.featureregistry.client;

import com.tplinkra.featureregistry.AbstractFeatureRegistry;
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
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes7.dex */
public class FeatureRegistryProxy extends AbstractFeatureRegistry {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private FeatureRegistryClient f72683a;

    public static final class FeatureRegistryProxyBuilder {
        private FeatureRegistryProxyBuilder() {
        }
    }

    @Override // com.tplinkra.featureregistry.AbstractFeatureRegistry, com.tplinkra.featureregistry.FeatureRegistry
    public IOTResponse<ListFeaturesResponse> b(IOTRequest<ListFeaturesRequest> iOTRequest) {
        return this.f72683a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.featureregistry.AbstractFeatureRegistry
    public IOTResponse<CreateFeatureResponse> d(IOTRequest<CreateFeatureRequest> iOTRequest) {
        return this.f72683a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.featureregistry.AbstractFeatureRegistry
    public IOTResponse<DeleteFeatureResponse> e(IOTRequest<DeleteFeatureRequest> iOTRequest) {
        return this.f72683a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.featureregistry.AbstractFeatureRegistry
    public IOTResponse<RetrieveFeatureResponse> f(IOTRequest<RetrieveFeatureRequest> iOTRequest) {
        return this.f72683a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.featureregistry.AbstractFeatureRegistry
    public IOTResponse<UpdateFeatureResponse> g(IOTRequest<UpdateFeatureRequest> iOTRequest) {
        return this.f72683a.invoke(iOTRequest);
    }
}
