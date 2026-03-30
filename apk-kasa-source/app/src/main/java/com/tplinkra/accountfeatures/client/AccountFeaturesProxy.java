package com.tplinkra.accountfeatures.client;

import com.tplinkra.accountfeatures.AbstractAccountFeatures;
import com.tplinkra.accountfeatures.impl.AddAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.AddAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.CreateAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.CreateAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.DeleteAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.DeleteAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.HasFeatureRequest;
import com.tplinkra.accountfeatures.impl.HasFeatureResponse;
import com.tplinkra.accountfeatures.impl.ListAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.ListAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.RemoveAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.RemoveAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.RetrieveAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.RetrieveAccountFeaturesResponse;
import com.tplinkra.accountfeatures.impl.UpdateAccountFeaturesRequest;
import com.tplinkra.accountfeatures.impl.UpdateAccountFeaturesResponse;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;

/* JADX INFO: loaded from: classes4.dex */
public class AccountFeaturesProxy extends AbstractAccountFeatures {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private AccountFeaturesClient f72063a;

    public static final class AccountFeaturesProxyBuilder {
        private AccountFeaturesProxyBuilder() {
        }
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<AddAccountFeaturesResponse> d(IOTRequest<AddAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<CreateAccountFeaturesResponse> e(IOTRequest<CreateAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<DeleteAccountFeaturesResponse> f(IOTRequest<DeleteAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<HasFeatureResponse> g(IOTRequest<HasFeatureRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<ListAccountFeaturesResponse> h(IOTRequest<ListAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<RemoveAccountFeaturesResponse> i(IOTRequest<RemoveAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<RetrieveAccountFeaturesResponse> j(IOTRequest<RetrieveAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.accountfeatures.AbstractAccountFeatures
    public IOTResponse<UpdateAccountFeaturesResponse> k(IOTRequest<UpdateAccountFeaturesRequest> iOTRequest) {
        return this.f72063a.invoke(iOTRequest);
    }
}
