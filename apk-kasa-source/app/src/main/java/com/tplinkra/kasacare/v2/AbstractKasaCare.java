package com.tplinkra.kasacare.v2;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.kasacare.v2.impl.ActivateFreeTrialRequest;
import com.tplinkra.kasacare.v2.impl.ActivateFreeTrialResponse;
import com.tplinkra.kasacare.v2.impl.GetApplicableBillingCyclesRequest;
import com.tplinkra.kasacare.v2.impl.GetApplicableBillingCyclesResponse;
import com.tplinkra.kasacare.v2.impl.GetSupportedCountriesRequest;
import com.tplinkra.kasacare.v2.impl.GetSupportedCountriesResponse;
import com.tplinkra.kasacare.v2.impl.IsCountrySupportedRequest;
import com.tplinkra.kasacare.v2.impl.IsCountrySupportedResponse;
import com.tplinkra.kasacare.v2.impl.IsEligibleForCloudStorageRequest;
import com.tplinkra.kasacare.v2.impl.IsEligibleForCloudStorageResponse;
import com.tplinkra.kasacare.v2.impl.IsFreeTrialConsumedRequest;
import com.tplinkra.kasacare.v2.impl.IsFreeTrialConsumedResponse;
import com.tplinkra.kasacare.v2.impl.ListAccountPlansRequest;
import com.tplinkra.kasacare.v2.impl.ListAccountPlansResponse;
import com.tplinkra.kasacare.v2.impl.RetrieveDeviceSubscriptionRequest;
import com.tplinkra.kasacare.v2.impl.RetrieveDeviceSubscriptionResponse;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractKasaCare extends AbstractSubscriptionGateway implements KasaCare {
    public IOTResponse<ActivateFreeTrialResponse> d(IOTRequest<ActivateFreeTrialRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetApplicableBillingCyclesResponse> e(IOTRequest<GetApplicableBillingCyclesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GetSupportedCountriesResponse> f(IOTRequest<GetSupportedCountriesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<IsCountrySupportedResponse> g(IOTRequest<IsCountrySupportedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "kasacare";
    }

    public IOTResponse<IsEligibleForCloudStorageResponse> h(IOTRequest<IsEligibleForCloudStorageRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<IsFreeTrialConsumedResponse> i(IOTRequest<IsFreeTrialConsumedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<ListAccountPlansResponse> j(IOTRequest<ListAccountPlansRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveDeviceSubscriptionResponse> k(IOTRequest<RetrieveDeviceSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway, com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        IOTResponse iOTResponseK;
        String method = iOTRequest.getMethod();
        method.hashCode();
        switch (method) {
            case "retrieveDeviceSubscription":
                iOTResponseK = k(iOTRequest);
                break;
            case "getSupportedCountries":
                iOTResponseK = f(iOTRequest);
                break;
            case "listAccountPlans":
                iOTResponseK = j(iOTRequest);
                break;
            case "isEligibleForCloudStorage":
                iOTResponseK = h(iOTRequest);
                break;
            case "getApplicableBillingCycles":
                iOTResponseK = e(iOTRequest);
                break;
            case "activateFreeTrial":
                iOTResponseK = d(iOTRequest);
                break;
            case "isCountrySupported":
                iOTResponseK = g(iOTRequest);
                break;
            case "isFreeTrialConsumed":
                iOTResponseK = i(iOTRequest);
                break;
            default:
                iOTResponseK = null;
                break;
        }
        return iOTResponseK != null ? iOTResponseK : super.invoke(iOTRequest);
    }
}
