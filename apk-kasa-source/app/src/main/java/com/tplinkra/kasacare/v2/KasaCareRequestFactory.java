package com.tplinkra.kasacare.v2;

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
import com.tplinkra.subscriptiongateway.v2.SubscriptionGatewayRequestFactory;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareRequestFactory extends SubscriptionGatewayRequestFactory {
    public KasaCareRequestFactory() {
        super("kasacare");
    }

    @Override // com.tplinkra.subscriptiongateway.v2.SubscriptionGatewayRequestFactory, com.tplinkra.iot.AbstractRequestFactory
    protected void initialize() {
        super.initialize();
        this.requestClzMap.put("listAccountPlans", ListAccountPlansRequest.class);
        this.responseClzMap.put("listAccountPlans", ListAccountPlansResponse.class);
        this.requestClzMap.put("getApplicableBillingCycles", GetApplicableBillingCyclesRequest.class);
        this.responseClzMap.put("getApplicableBillingCycles", GetApplicableBillingCyclesResponse.class);
        this.requestClzMap.put("isEligibleForCloudStorage", IsEligibleForCloudStorageRequest.class);
        this.responseClzMap.put("isEligibleForCloudStorage", IsEligibleForCloudStorageResponse.class);
        this.requestClzMap.put("retrieveDeviceSubscription", RetrieveDeviceSubscriptionRequest.class);
        this.responseClzMap.put("retrieveDeviceSubscription", RetrieveDeviceSubscriptionResponse.class);
        this.requestClzMap.put("getSupportedCountries", GetSupportedCountriesRequest.class);
        this.responseClzMap.put("getSupportedCountries", GetSupportedCountriesResponse.class);
        this.requestClzMap.put("isCountrySupported", IsCountrySupportedRequest.class);
        this.responseClzMap.put("isCountrySupported", IsCountrySupportedResponse.class);
        this.requestClzMap.put("isFreeTrialConsumed", IsFreeTrialConsumedRequest.class);
        this.responseClzMap.put("isFreeTrialConsumed", IsFreeTrialConsumedResponse.class);
        this.requestClzMap.put("activateFreeTrial", ActivateFreeTrialRequest.class);
        this.responseClzMap.put("activateFreeTrial", ActivateFreeTrialResponse.class);
    }
}
