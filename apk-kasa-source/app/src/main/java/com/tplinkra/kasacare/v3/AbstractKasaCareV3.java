package com.tplinkra.kasacare.v3;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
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
import com.tplinkra.kasacare.v3.impl.KCCreateRefundRequest;
import com.tplinkra.kasacare.v3.impl.KCCreateRefundResponse;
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
import com.tplinkra.kasacare.v3.impl.KCDeleteRefundRequest;
import com.tplinkra.kasacare.v3.impl.KCDeleteRefundResponse;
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
import com.tplinkra.kasacare.v3.impl.KCListRefundsRequest;
import com.tplinkra.kasacare.v3.impl.KCListRefundsResponse;
import com.tplinkra.kasacare.v3.impl.KCListSessionsRequest;
import com.tplinkra.kasacare.v3.impl.KCListSessionsResponse;
import com.tplinkra.kasacare.v3.impl.KCListSubscriptionsRequest;
import com.tplinkra.kasacare.v3.impl.KCListSubscriptionsResponse;
import com.tplinkra.kasacare.v3.impl.KCListTaxRecordRequest;
import com.tplinkra.kasacare.v3.impl.KCListTaxRecordResponse;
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
import com.tplinkra.kasacare.v3.impl.KCRetrieveRefundRequest;
import com.tplinkra.kasacare.v3.impl.KCRetrieveRefundResponse;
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
import com.tplinkra.kasacare.v3.impl.KCUpdateRefundRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateRefundResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSessionRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSessionResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionNotesRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionNotesResponse;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionRequest;
import com.tplinkra.kasacare.v3.impl.KCUpdateSubscriptionResponse;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.subscriptiongateway.v2.AbstractSubscriptionGateway;
import com.tplinkra.subscriptiongateway.v3.AbstractSubscriptionGatewayV3;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public class AbstractKasaCareV3 extends ComplianceService implements KasaCareV3 {
    public IOTResponse<KCCancelSubscriptionResponse> cancelSubscription(IOTRequest<KCCancelSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCloseAccountResponse> closeAccount(IOTRequest<KCCloseAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCreateAccountResponse> createAccount(IOTRequest<KCCreateAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCreatePlanResponse> createPlan(IOTRequest<KCCreatePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCreateRefundResponse> createRefund(IOTRequest<KCCreateRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCreateSubscriptionResponse> createSubscription(IOTRequest<KCCreateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCAddDeviceToFreeTrialResponse> d(IOTRequest<KCAddDeviceToFreeTrialRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCDeleteBillingInfoResponse> deleteBillingInfo(IOTRequest<KCDeleteBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCDeletePlanResponse> deletePlan(IOTRequest<KCDeletePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCDeleteRefundResponse> deleteRefund(IOTRequest<KCDeleteRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCAddFeaturesToPlanResponse> e(IOTRequest<KCAddFeaturesToPlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCCreateSessionResponse> f(IOTRequest<KCCreateSessionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCDeleteFeaturesFromPlanResponse> g(IOTRequest<KCDeleteFeaturesFromPlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return "kasacare-v3";
    }

    public IOTResponse<KCDeleteSessionResponse> h(IOTRequest<KCDeleteSessionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCIsFreeTrialConsumedResponse> i(IOTRequest<KCIsFreeTrialConsumedRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<KCListAccountSessionsResponse> j(IOTRequest<KCListAccountSessionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListFeaturesForPlanResponse> k(IOTRequest<KCListFeaturesForPlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListSessionsResponse> l(IOTRequest<KCListSessionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListAccountInvoicesResponse> listAccountInvoices(IOTRequest<KCListAccountInvoicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListAccountsResponse> listAccounts(IOTRequest<KCListAccountsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListInvoicesResponse> listInvoices(IOTRequest<KCListInvoicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListPlansResponse> listPlans(IOTRequest<KCListPlansRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListRefundsResponse> listRefunds(IOTRequest<KCListRefundsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListSubscriptionsResponse> listSubscriptions(IOTRequest<KCListSubscriptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCListTaxRecordResponse> m(IOTRequest<KCListTaxRecordRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCPostponeSubscriptionResponse> n(IOTRequest<KCPostponeSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRefundAccountBalanceResponse> o(IOTRequest<KCRefundAccountBalanceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveActiveAccountSubscriptionResponse> p(IOTRequest<KCRetrieveActiveAccountSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCPreviewSubscriptionResponse> previewSubscription(IOTRequest<KCPreviewSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveKasaCareInfoResponse> q(IOTRequest<KCRetrieveKasaCareInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveSessionResponse> r(IOTRequest<KCRetrieveSessionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCReactivateSubscriptionResponse> reactivateSubscription(IOTRequest<KCReactivateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCReopenAccountResponse> reopenAccount(IOTRequest<KCReopenAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCResetFreeTrialResponse> resetFreeTrial(IOTRequest<KCResetFreeTrialRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveAccountResponse> retrieveAccount(IOTRequest<KCRetrieveAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveAccountBalanceResponse> retrieveAccountBalance(IOTRequest<KCRetrieveAccountBalanceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveBillingInfoResponse> retrieveBillingInfo(IOTRequest<KCRetrieveBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrievePlanResponse> retrievePlan(IOTRequest<KCRetrievePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveRefundResponse> retrieveRefund(IOTRequest<KCRetrieveRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCRetrieveSubscriptionResponse> retrieveSubscription(IOTRequest<KCRetrieveSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateSessionResponse> s(IOTRequest<KCUpdateSessionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCTerminateSubscriptionResponse> terminateSubscription(IOTRequest<KCTerminateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateAccountResponse> updateAccount(IOTRequest<KCUpdateAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateBillingInfoResponse> updateBillingInfo(IOTRequest<KCUpdateBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdatePlanResponse> updatePlan(IOTRequest<KCUpdatePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateRefundResponse> updateRefund(IOTRequest<KCUpdateRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateSubscriptionResponse> updateSubscription(IOTRequest<KCUpdateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<KCUpdateSubscriptionNotesResponse> updateSubscriptionNotes(IOTRequest<KCUpdateSubscriptionNotesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public IOTResponse invoke(IOTRequest iOTRequest) {
        String method = iOTRequest.getMethod();
        method.hashCode();
        byte b11 = -1;
        switch (method.hashCode()) {
            case -2082118063:
                if (method.equals("retrieveAccount")) {
                    b11 = 0;
                }
                break;
            case -1961774023:
                if (method.equals("createSubscription")) {
                    b11 = 1;
                }
                break;
            case -1806080165:
                if (method.equals("listSessions")) {
                    b11 = 2;
                }
                break;
            case -1803783303:
                if (method.equals("retrieveSubscription")) {
                    b11 = 3;
                }
                break;
            case -1753743077:
                if (method.equals("deleteFeaturesFromPlan")) {
                    b11 = 4;
                }
                break;
            case -1712464873:
                if (method.equals("listFeaturesForPlan")) {
                    b11 = 5;
                }
                break;
            case -1257181355:
                if (method.equals("listTaxRecords")) {
                    b11 = 6;
                }
                break;
            case -1238176660:
                if (method.equals("listPlans")) {
                    b11 = 7;
                }
                break;
            case -1053338972:
                if (method.equals("listAccounts")) {
                    b11 = 8;
                }
                break;
            case -1047753408:
                if (method.equals("updateBillingInfo")) {
                    b11 = 9;
                }
                break;
            case -983070303:
                if (method.equals("updateRefund")) {
                    b11 = 10;
                }
                break;
            case -934826760:
                if (method.equals("addDeviceToFreeTrial")) {
                    b11 = 11;
                }
                break;
            case -802872061:
                if (method.equals("deleteRefund")) {
                    b11 = 12;
                }
                break;
            case -630325114:
                if (method.equals("updateSubscription")) {
                    b11 = 13;
                }
                break;
            case -392054024:
                if (method.equals("listSubscriptions")) {
                    b11 = 14;
                }
                break;
            case -359357341:
                if (method.equals(AbstractSubscriptionGatewayV3.reactivateSubscription)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -309897104:
                if (method.equals(AbstractSubscriptionGateway.reopenAccount)) {
                    b11 = 16;
                }
                break;
            case -296047726:
                if (method.equals("updatePlan")) {
                    b11 = 17;
                }
                break;
            case -282162251:
                if (method.equals("listAccountInvoices")) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -272320645:
                if (method.equals(AbstractSubscriptionGateway.resetFreeTrial)) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -63461894:
                if (method.equals("createSession")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -17505762:
                if (method.equals("terminateSubscription")) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case 104553954:
                if (method.equals("addFeaturesToPlan")) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case 189972254:
                if (method.equals("deleteBillingInfo")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case 274701311:
                if (method.equals("retrieveKasaCareInfo")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case 456651959:
                if (method.equals("cancelSubscription")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case 486291820:
                if (method.equals("listAccountSessions")) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case 489037197:
                if (method.equals("updateSession")) {
                    b11 = 27;
                }
                break;
            case 630985547:
                if (method.equals(AbstractSubscriptionGatewayV3.retrieveAccountBalance)) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case 744014213:
                if (method.equals("retrievePlan")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case 873457192:
                if (method.equals("retrieveActiveAccountSubscription")) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case 1069198737:
                if (method.equals("createAccount")) {
                    b11 = 31;
                }
                break;
            case 1080188602:
                if (method.equals("retrieveSession")) {
                    b11 = 32;
                }
                break;
            case 1145775365:
                if (method.equals("previewSubscription")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 1229151443:
                if (method.equals("postponeSubscription")) {
                    b11 = 34;
                }
                break;
            case 1369096773:
                if (method.equals("createPlan")) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 1397598589:
                if (method.equals("listRefunds")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 1492959124:
                if (method.equals("createRefund")) {
                    b11 = 37;
                }
                break;
            case 1531533703:
                if (method.equals("refundAccountBalance")) {
                    b11 = 38;
                }
                break;
            case 1621697828:
                if (method.equals("updateAccount")) {
                    b11 = 39;
                }
                break;
            case 1668989403:
                if (method.equals(AbstractSubscriptionGateway.updateSubscriptionNotes)) {
                    b11 = 40;
                }
                break;
            case 1720433060:
                if (method.equals(AbstractSubscriptionGatewayV3.listInvoices)) {
                    b11 = 41;
                }
                break;
            case 1764472692:
                if (method.equals("deletePlan")) {
                    b11 = 42;
                }
                break;
            case 1772559637:
                if (method.equals("closeAccount")) {
                    b11 = 43;
                }
                break;
            case 1780215403:
                if (method.equals("deleteSession")) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 2055230984:
                if (method.equals("isFreeTrialConsumed")) {
                    b11 = 45;
                }
                break;
            case 2084040404:
                if (method.equals("retrieveRefund")) {
                    b11 = 46;
                }
                break;
            case 2100981741:
                if (method.equals("retrieveBillingInfo")) {
                    b11 = 47;
                }
                break;
        }
        switch (b11) {
            case 0:
                return retrieveAccount(iOTRequest);
            case 1:
                return createSubscription(iOTRequest);
            case 2:
                return l(iOTRequest);
            case 3:
                return retrieveSubscription(iOTRequest);
            case 4:
                return g(iOTRequest);
            case 5:
                return k(iOTRequest);
            case 6:
                return m(iOTRequest);
            case 7:
                return listPlans(iOTRequest);
            case 8:
                return listAccounts(iOTRequest);
            case 9:
                return updateBillingInfo(iOTRequest);
            case 10:
                return updateRefund(iOTRequest);
            case 11:
                return d(iOTRequest);
            case 12:
                return deleteRefund(iOTRequest);
            case 13:
                return updateSubscription(iOTRequest);
            case 14:
                return listSubscriptions(iOTRequest);
            case 15:
                return reactivateSubscription(iOTRequest);
            case 16:
                return reopenAccount(iOTRequest);
            case 17:
                return updatePlan(iOTRequest);
            case 18:
                return listAccountInvoices(iOTRequest);
            case 19:
                return resetFreeTrial(iOTRequest);
            case 20:
                return f(iOTRequest);
            case 21:
                return terminateSubscription(iOTRequest);
            case 22:
                return e(iOTRequest);
            case 23:
                return deleteBillingInfo(iOTRequest);
            case 24:
                return q(iOTRequest);
            case 25:
                return cancelSubscription(iOTRequest);
            case 26:
                return j(iOTRequest);
            case 27:
                return s(iOTRequest);
            case 28:
                return retrieveAccountBalance(iOTRequest);
            case 29:
                return retrievePlan(iOTRequest);
            case 30:
                return p(iOTRequest);
            case 31:
                return createAccount(iOTRequest);
            case 32:
                return r(iOTRequest);
            case 33:
                return previewSubscription(iOTRequest);
            case 34:
                return n(iOTRequest);
            case 35:
                return createPlan(iOTRequest);
            case 36:
                return listRefunds(iOTRequest);
            case 37:
                return createRefund(iOTRequest);
            case 38:
                return o(iOTRequest);
            case 39:
                return updateAccount(iOTRequest);
            case 40:
                return updateSubscriptionNotes(iOTRequest);
            case 41:
                return listInvoices(iOTRequest);
            case 42:
                return deletePlan(iOTRequest);
            case 43:
                return closeAccount(iOTRequest);
            case 44:
                return h(iOTRequest);
            case 45:
                return i(iOTRequest);
            case 46:
                return retrieveRefund(iOTRequest);
            case 47:
                return retrieveBillingInfo(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
