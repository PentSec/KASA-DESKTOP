package com.tplinkra.kasacare.v3.client;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.kasacare.v3.AbstractKasaCareV3;
import com.tplinkra.kasacare.v3.impl.KCAddDeviceToFreeTrialRequest;
import com.tplinkra.kasacare.v3.impl.KCAddDeviceToFreeTrialResponse;
import com.tplinkra.kasacare.v3.impl.KCAddFeaturesToPlanRequest;
import com.tplinkra.kasacare.v3.impl.KCAddFeaturesToPlanResponse;
import com.tplinkra.kasacare.v3.impl.KCCancelSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCCancelSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCCloseAccountRequest;
import com.tplinkra.kasacare.v3.impl.KCCloseAccountResponse;
import com.tplinkra.kasacare.v3.impl.KCCreateAccountRequest;
import com.tplinkra.kasacare.v3.impl.KCCreateAccountResponse;
import com.tplinkra.kasacare.v3.impl.KCCreatePlanRequest;
import com.tplinkra.kasacare.v3.impl.KCCreatePlanResponse;
import com.tplinkra.kasacare.v3.impl.KCCreateSessionRequest;
import com.tplinkra.kasacare.v3.impl.KCCreateSessionResponse;
import com.tplinkra.kasacare.v3.impl.KCCreateSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCCreateSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCDeleteBillingInfoRequest;
import com.tplinkra.kasacare.v3.impl.KCDeleteBillingInfoResponse;
import com.tplinkra.kasacare.v3.impl.KCDeleteFeaturesFromPlanRequest;
import com.tplinkra.kasacare.v3.impl.KCDeleteFeaturesFromPlanResponse;
import com.tplinkra.kasacare.v3.impl.KCDeletePlanRequest;
import com.tplinkra.kasacare.v3.impl.KCDeletePlanResponse;
import com.tplinkra.kasacare.v3.impl.KCDeleteSessionRequest;
import com.tplinkra.kasacare.v3.impl.KCDeleteSessionResponse;
import com.tplinkra.kasacare.v3.impl.KCIsFreeTrialConsumedRequest;
import com.tplinkra.kasacare.v3.impl.KCIsFreeTrialConsumedResponse;
import com.tplinkra.kasacare.v3.impl.KCListAccountInvoicesRequest;
import com.tplinkra.kasacare.v3.impl.KCListAccountInvoicesResponse;
import com.tplinkra.kasacare.v3.impl.KCListAccountSessionsRequest;
import com.tplinkra.kasacare.v3.impl.KCListAccountSessionsResponse;
import com.tplinkra.kasacare.v3.impl.KCListAccountsRequest;
import com.tplinkra.kasacare.v3.impl.KCListAccountsResponse;
import com.tplinkra.kasacare.v3.impl.KCListFeaturesForPlanRequest;
import com.tplinkra.kasacare.v3.impl.KCListFeaturesForPlanResponse;
import com.tplinkra.kasacare.v3.impl.KCListInvoicesRequest;
import com.tplinkra.kasacare.v3.impl.KCListInvoicesResponse;
import com.tplinkra.kasacare.v3.impl.KCListPlansRequest;
import com.tplinkra.kasacare.v3.impl.KCListPlansResponse;
import com.tplinkra.kasacare.v3.impl.KCListSessionsRequest;
import com.tplinkra.kasacare.v3.impl.KCListSessionsResponse;
import com.tplinkra.kasacare.v3.impl.KCListSubscriptionsRequest;
import com.tplinkra.kasacare.v3.impl.KCListSubscriptionsResponse;
import com.tplinkra.kasacare.v3.impl.KCPostponeSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCPostponeSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCPreviewSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCPreviewSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCReactivateSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCReactivateSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCRefundAccountBalanceRequest;
import com.tplinkra.kasacare.v3.impl.KCRefundAccountBalanceResponse;
import com.tplinkra.kasacare.v3.impl.KCReopenAccountRequest;
import com.tplinkra.kasacare.v3.impl.KCReopenAccountResponse;
import com.tplinkra.kasacare.v3.impl.KCResetFreeTrialRequest;
import com.tplinkra.kasacare.v3.impl.KCResetFreeTrialResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveAccountBalanceRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveAccountBalanceResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveAccountRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveAccountResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveActiveAccountSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveActiveAccountSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveBillingInfoRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveBillingInfoResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveKasaCareInfoResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrievePlanRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrievePlanResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveSessionRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveSessionResponse;
import com.tplinkra.kasacare.v3.impl.KCRetrieveSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCTerminateSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCTerminateSubscriptionResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateAccountRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateAccountResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateBillingInfoRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateBillingInfoResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdatePlanRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdatePlanResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSessionRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSessionResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionNotesRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionNotesResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionResponse;

/* JADX INFO: loaded from: classes7.dex */
public class KasaCareV3Proxy extends AbstractKasaCareV3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private KasaCareV3Client f73106a;

    public static final class Builder {
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCancelSubscriptionResponse> cancelSubscription(IOTRequest<KCCancelSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCloseAccountResponse> closeAccount(IOTRequest<KCCloseAccountRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCreateAccountResponse> createAccount(IOTRequest<KCCreateAccountRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCreatePlanResponse> createPlan(IOTRequest<KCCreatePlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCreateSubscriptionResponse> createSubscription(IOTRequest<KCCreateSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCAddDeviceToFreeTrialResponse> d(IOTRequest<KCAddDeviceToFreeTrialRequest> iOTRequest) {
        return super.d(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCDeleteBillingInfoResponse> deleteBillingInfo(IOTRequest<KCDeleteBillingInfoRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCDeletePlanResponse> deletePlan(IOTRequest<KCDeletePlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCAddFeaturesToPlanResponse> e(IOTRequest<KCAddFeaturesToPlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCCreateSessionResponse> f(IOTRequest<KCCreateSessionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCDeleteFeaturesFromPlanResponse> g(IOTRequest<KCDeleteFeaturesFromPlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCDeleteSessionResponse> h(IOTRequest<KCDeleteSessionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCIsFreeTrialConsumedResponse> i(IOTRequest<KCIsFreeTrialConsumedRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListAccountSessionsResponse> j(IOTRequest<KCListAccountSessionsRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListFeaturesForPlanResponse> k(IOTRequest<KCListFeaturesForPlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListSessionsResponse> l(IOTRequest<KCListSessionsRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListAccountInvoicesResponse> listAccountInvoices(IOTRequest<KCListAccountInvoicesRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListAccountsResponse> listAccounts(IOTRequest<KCListAccountsRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListInvoicesResponse> listInvoices(IOTRequest<KCListInvoicesRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListPlansResponse> listPlans(IOTRequest<KCListPlansRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCListSubscriptionsResponse> listSubscriptions(IOTRequest<KCListSubscriptionsRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCPostponeSubscriptionResponse> n(IOTRequest<KCPostponeSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRefundAccountBalanceResponse> o(IOTRequest<KCRefundAccountBalanceRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveActiveAccountSubscriptionResponse> p(IOTRequest<KCRetrieveActiveAccountSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCPreviewSubscriptionResponse> previewSubscription(IOTRequest<KCPreviewSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveKasaCareInfoResponse> q(IOTRequest<KCRetrieveKasaCareInfoRequest> iOTRequest) {
        return super.q(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveSessionResponse> r(IOTRequest<KCRetrieveSessionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCReactivateSubscriptionResponse> reactivateSubscription(IOTRequest<KCReactivateSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCReopenAccountResponse> reopenAccount(IOTRequest<KCReopenAccountRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCResetFreeTrialResponse> resetFreeTrial(IOTRequest<KCResetFreeTrialRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveAccountResponse> retrieveAccount(IOTRequest<KCRetrieveAccountRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveAccountBalanceResponse> retrieveAccountBalance(IOTRequest<KCRetrieveAccountBalanceRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveBillingInfoResponse> retrieveBillingInfo(IOTRequest<KCRetrieveBillingInfoRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrievePlanResponse> retrievePlan(IOTRequest<KCRetrievePlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCRetrieveSubscriptionResponse> retrieveSubscription(IOTRequest<KCRetrieveSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdateSessionResponse> s(IOTRequest<KCUpdateSessionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCTerminateSubscriptionResponse> terminateSubscription(IOTRequest<KCTerminateSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdateAccountResponse> updateAccount(IOTRequest<KCUpdateAccountRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdateBillingInfoResponse> updateBillingInfo(IOTRequest<KCUpdateBillingInfoRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdatePlanResponse> updatePlan(IOTRequest<KCUpdatePlanRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdateSubscriptionResponse> updateSubscription(IOTRequest<KCUpdateSubscriptionRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }

    @Override // com.tplinkra.kasacare.v3.AbstractKasaCareV3
    public IOTResponse<KCUpdateSubscriptionNotesResponse> updateSubscriptionNotes(IOTRequest<KCUpdateSubscriptionNotesRequest> iOTRequest) {
        return this.f73106a.invoke(iOTRequest);
    }
}
