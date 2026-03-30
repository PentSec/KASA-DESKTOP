package com.tplinkra.accountfeatures;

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
import com.tplinkra.iot.Base;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.network.response.ResponseHandler;

/* JADX INFO: loaded from: classes4.dex */
public abstract class AbstractAccountFeatures extends Base implements AccountFeatures {
    public IOTResponse<AddAccountFeaturesResponse> d(IOTRequest<AddAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateAccountFeaturesResponse> e(IOTRequest<CreateAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAccountFeaturesResponse> f(IOTRequest<DeleteAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<HasFeatureResponse> g(IOTRequest<HasFeatureRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public String getModule() {
        return "account-features";
    }

    public IOTResponse<ListAccountFeaturesResponse> h(IOTRequest<ListAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RemoveAccountFeaturesResponse> i(IOTRequest<RemoveAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<RetrieveAccountFeaturesResponse> j(IOTRequest<RetrieveAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAccountFeaturesResponse> k(IOTRequest<UpdateAccountFeaturesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "listAccountFeatures":
                return h(iOTRequest);
            case "removeAccountFeatures":
                return i(iOTRequest);
            case "retrieveAccountFeatures":
                return j(iOTRequest);
            case "addAccountFeatures":
                return d(iOTRequest);
            case "deleteAccountFeatures":
                return f(iOTRequest);
            case "createAccountFeatures":
                return e(iOTRequest);
            case "hasFeature":
                return g(iOTRequest);
            case "updateAccountFeatures":
                return k(iOTRequest);
            default:
                return null;
        }
    }
}
