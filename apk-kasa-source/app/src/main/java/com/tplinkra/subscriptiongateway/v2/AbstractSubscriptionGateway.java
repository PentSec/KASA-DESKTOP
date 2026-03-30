package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.compliance.ComplianceService;
import com.tplinkra.iot.factory.RequestFactory;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.network.response.ResponseHandler;
import com.tplinkra.subscriptiongateway.v2.impl.CancelSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CancelSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ClearAccountsBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ClearAccountsBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CloseAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CloseAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountVersionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreatePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreatePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionWithAddOnsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionWithAddOnsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountVersionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeletePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeletePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.EditCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.EditCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ExpireCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ExpireCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.GenerateUniqueCouponCodesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.GenerateUniqueCouponCodesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.IsTaxEnabledRequest;
import com.tplinkra.subscriptiongateway.v2.impl.IsTaxEnabledResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountCouponRedemptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountCouponRedemptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountInvoicesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountInvoicesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountNotesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountNotesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountSubscriptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountSubscriptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountVersionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListBillingInfoesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListBillingInfoesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListInvoiceCouponRedemptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListInvoiceCouponRedemptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListOrdersRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListOrdersResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListPlansRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListPlansResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListRefundsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListRefundsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListSubscriptionCouponRedemptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListSubscriptionCouponRedemptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListSubscriptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListSubscriptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListUniqueCouponCodesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListUniqueCouponCodesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.LookupAccountBalanceRequest;
import com.tplinkra.subscriptiongateway.v2.impl.LookupAccountBalanceResponse;
import com.tplinkra.subscriptiongateway.v2.impl.PostponeSubscriptionOrExtendTrialRequest;
import com.tplinkra.subscriptiongateway.v2.impl.PostponeSubscriptionOrExtendTrialResponse;
import com.tplinkra.subscriptiongateway.v2.impl.PreviewSubscriptionChangeRequest;
import com.tplinkra.subscriptiongateway.v2.impl.PreviewSubscriptionChangeResponse;
import com.tplinkra.subscriptiongateway.v2.impl.PreviewSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.PreviewSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RatesForLocationRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RatesForLocationResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ReactivateCanceledSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ReactivateCanceledSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RedeemCouponOnAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RedeemCouponOnAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RemoveCouponRedemptionFromAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RemoveCouponRedemptionFromAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ReopenAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ReopenAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ResetFreeTrialRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ResetFreeTrialResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RestoreCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RestoreCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountVersionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrievePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrievePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.TaxForOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.TaxForOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.TerminateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.TerminateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountVersionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountVersionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateOrderRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateOrderResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdatePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdatePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateRefundRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateRefundResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionNotesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionNotesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionWithAddOnsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionWithAddOnsResponse;
import io.netty.handler.codec.http.HttpConstants;
import io.netty.handler.codec.memcache.binary.BinaryMemcacheOpcodes;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractSubscriptionGateway extends ComplianceService implements SubscriptionGateway {
    public static final String MODULE = "subscription-gateway";
    public static final String cancelSubscription = "cancelSubscription";
    public static final String clearAccountsBillingInfo = "clearAccountsBillingInfo";
    public static final String closeAccount = "closeAccount";
    public static final String createAccount = "createAccount";
    public static final String createAccountVersion = "createAccountVersion";
    public static final String createCoupon = "createCoupon";
    public static final String createOrder = "createOrder";
    public static final String createPlan = "createPlan";
    public static final String createRefund = "createRefund";
    public static final String createSubscription = "createSubscription";
    public static final String createSubscriptionWithAddOns = "createSubscriptionWithAddOns";
    public static final String deleteAccount = "deleteAccount";
    public static final String deleteAccountVersion = "deleteAccountVersion";
    public static final String deleteBillingInfo = "deleteBillingInfo";
    public static final String deleteOrder = "deleteOrder";
    public static final String deletePlan = "deletePlan";
    public static final String deleteRefund = "deleteRefund";
    public static final String deleteSubscription = "deleteSubscription";
    public static final String editCoupon = "editCoupon";
    public static final String expireCoupon = "expireCoupon";
    public static final String generateUniqueCouponCodes = "generateUniqueCouponCodes";
    public static final String isTaxEnabled = "isTaxEnabled";
    public static final String listAccountCouponRedemptions = "listAccountCouponRedemptions";
    public static final String listAccountInvoices = "listAccountInvoices";
    public static final String listAccountNotes = "listAccountNotes";
    public static final String listAccountSubscriptions = "listAccountSubscriptions";
    public static final String listAccountVersions = "listAccountVersions";
    public static final String listAccounts = "listAccounts";
    public static final String listBillingInfoes = "listBillingInfoes";
    public static final String listInvoiceCouponRedemptions = "listInvoiceCouponRedemptions";
    public static final String listOrders = "listOrders";
    public static final String listPlans = "listPlans";
    public static final String listRefunds = "listRefunds";
    public static final String listSubscriptionCouponRedemptions = "listSubscriptionCouponRedemptions";
    public static final String listSubscriptions = "listSubscriptions";
    public static final String listUniqueCouponCodes = "listUniqueCouponCodes";
    public static final String lookupAccountBalance = "lookupAccountBalance";
    public static final String postponeSubscriptionOrExtendTrial = "postponeSubscriptionOrExtendTrial";
    public static final String previewSubscription = "previewSubscription";
    public static final String previewSubscriptionChange = "previewSubscriptionChange";
    public static final String ratesForLocation = "ratesForLocation";
    public static final String reactivateCanceledSubscription = "reactivateCanceledSubscription";
    public static final String redeemCouponOnAccount = "redeemCouponOnAccount";
    public static final String removeCouponRedemptionFromAccount = "removeCouponRedemptionFromAccount";
    public static final String reopenAccount = "reopenAccount";
    public static final String resetFreeTrial = "resetFreeTrial";
    public static final String restoreCoupon = "restoreCoupon";
    public static final String retrieveAccount = "retrieveAccount";
    public static final String retrieveAccountVersion = "retrieveAccountVersion";
    public static final String retrieveBillingInfo = "retrieveBillingInfo";
    public static final String retrieveCoupon = "retrieveCoupon";
    public static final String retrieveOrder = "retrieveOrder";
    public static final String retrievePlan = "retrievePlan";
    public static final String retrieveRefund = "retrieveRefund";
    public static final String retrieveSubscription = "retrieveSubscription";
    public static final String taxForOrder = "taxForOrder";
    public static final String terminateSubscription = "terminateSubscription";
    public static final String updateAccount = "updateAccount";
    public static final String updateAccountVersion = "updateAccountVersion";
    public static final String updateBillingInfo = "updateBillingInfo";
    public static final String updateOrder = "updateOrder";
    public static final String updatePlan = "updatePlan";
    public static final String updateRefund = "updateRefund";
    public static final String updateSubscription = "updateSubscription";
    public static final String updateSubscriptionNotes = "updateSubscriptionNotes";
    public static final String updateSubscriptionWithAddOns = "updateSubscriptionWithAddOns";

    public AbstractSubscriptionGateway(MessageBroker messageBroker) {
        super(messageBroker);
        RequestFactory.d(new SubscriptionGatewayRequestFactory());
    }

    public IOTResponse<CancelSubscriptionResponse> cancelSubscription(IOTRequest<CancelSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ClearAccountsBillingInfoResponse> clearAccountsBillingInfo(IOTRequest<ClearAccountsBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CloseAccountResponse> closeAccount(IOTRequest<CloseAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateAccountResponse> createAccount(IOTRequest<CreateAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateAccountVersionResponse> createAccountVersion(IOTRequest<CreateAccountVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateCouponResponse> createCoupon(IOTRequest<CreateCouponRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateOrderResponse> createOrder(IOTRequest<CreateOrderRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreatePlanResponse> createPlan(IOTRequest<CreatePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateRefundResponse> createRefund(IOTRequest<CreateRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateSubscriptionResponse> createSubscription(IOTRequest<CreateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<CreateSubscriptionWithAddOnsResponse> createSubscriptionWithAddOns(IOTRequest<CreateSubscriptionWithAddOnsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAccountResponse> deleteAccount(IOTRequest<DeleteAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteAccountVersionResponse> deleteAccountVersion(IOTRequest<DeleteAccountVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteBillingInfoResponse> deleteBillingInfo(IOTRequest<DeleteBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteOrderResponse> deleteOrder(IOTRequest<DeleteOrderRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeletePlanResponse> deletePlan(IOTRequest<DeletePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteRefundResponse> deleteRefund(IOTRequest<DeleteRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<DeleteSubscriptionResponse> deleteSubscription(IOTRequest<DeleteSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<EditCouponResponse> editCoupon(IOTRequest<EditCouponRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ExpireCouponResponse> expireCoupon(IOTRequest<ExpireCouponRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<GenerateUniqueCouponCodesResponse> generateUniqueCouponCodes(IOTRequest<GenerateUniqueCouponCodesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public String getModule() {
        return MODULE;
    }

    @Override // com.tplinkra.iot.compliance.AbstractCompliance, com.tplinkra.iot.Base
    public void invoke(IOTRequest iOTRequest, ResponseHandler responseHandler) {
        notSupported(iOTRequest, responseHandler);
    }

    public IOTResponse<IsTaxEnabledResponse> isTaxEnabled(IOTRequest<IsTaxEnabledRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountCouponRedemptionsResponse> listAccountCouponRedemptions(IOTRequest<ListAccountCouponRedemptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountInvoicesResponse> listAccountInvoices(IOTRequest<ListAccountInvoicesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountNotesResponse> listAccountNotes(IOTRequest<ListAccountNotesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountSubscriptionsResponse> listAccountSubscriptions(IOTRequest<ListAccountSubscriptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountVersionsResponse> listAccountVersions(IOTRequest<ListAccountVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListAccountsResponse> listAccounts(IOTRequest<ListAccountsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListBillingInfoesResponse> listBillingInfoes(IOTRequest<ListBillingInfoesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListInvoiceCouponRedemptionsResponse> listInvoiceCouponRedemptions(IOTRequest<ListInvoiceCouponRedemptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListOrdersResponse> listOrders(IOTRequest<ListOrdersRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListPlansResponse> listPlans(IOTRequest<ListPlansRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListRefundsResponse> listRefunds(IOTRequest<ListRefundsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListSubscriptionCouponRedemptionsResponse> listSubscriptionCouponRedemptions(IOTRequest<ListSubscriptionCouponRedemptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListSubscriptionsResponse> listSubscriptions(IOTRequest<ListSubscriptionsRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ListUniqueCouponCodesResponse> listUniqueCouponCodes(IOTRequest<ListUniqueCouponCodesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<LookupAccountBalanceResponse> lookupAccountBalance(IOTRequest<LookupAccountBalanceRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PostponeSubscriptionOrExtendTrialResponse> postponeSubscriptionOrExtendTrial(IOTRequest<PostponeSubscriptionOrExtendTrialRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PreviewSubscriptionResponse> previewSubscription(IOTRequest<PreviewSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<PreviewSubscriptionChangeResponse> previewSubscriptionChange(IOTRequest<PreviewSubscriptionChangeRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RatesForLocationResponse> ratesForLocation(IOTRequest<RatesForLocationRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ReactivateCanceledSubscriptionResponse> reactivateCanceledSubscription(IOTRequest<ReactivateCanceledSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RedeemCouponOnAccountResponse> redeemCouponOnAccount(IOTRequest<RedeemCouponOnAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RemoveCouponRedemptionFromAccountResponse> removeCouponRedemptionFromAccount(IOTRequest<RemoveCouponRedemptionFromAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ReopenAccountResponse> reopenAccount(IOTRequest<ReopenAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<ResetFreeTrialResponse> resetFreeTrial(IOTRequest<ResetFreeTrialRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RestoreCouponResponse> restoreCoupon(IOTRequest<RestoreCouponRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveAccountResponse> retrieveAccount(IOTRequest<RetrieveAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveAccountVersionResponse> retrieveAccountVersion(IOTRequest<RetrieveAccountVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveBillingInfoResponse> retrieveBillingInfo(IOTRequest<RetrieveBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveCouponResponse> retrieveCoupon(IOTRequest<RetrieveCouponRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveOrderResponse> retrieveOrder(IOTRequest<RetrieveOrderRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrievePlanResponse> retrievePlan(IOTRequest<RetrievePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveRefundResponse> retrieveRefund(IOTRequest<RetrieveRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<RetrieveSubscriptionResponse> retrieveSubscription(IOTRequest<RetrieveSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<TaxForOrderResponse> taxForOrder(IOTRequest<TaxForOrderRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<TerminateSubscriptionResponse> terminateSubscription(IOTRequest<TerminateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAccountResponse> updateAccount(IOTRequest<UpdateAccountRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateAccountVersionResponse> updateAccountVersion(IOTRequest<UpdateAccountVersionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateBillingInfoResponse> updateBillingInfo(IOTRequest<UpdateBillingInfoRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateOrderResponse> updateOrder(IOTRequest<UpdateOrderRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdatePlanResponse> updatePlan(IOTRequest<UpdatePlanRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateRefundResponse> updateRefund(IOTRequest<UpdateRefundRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateSubscriptionResponse> updateSubscription(IOTRequest<UpdateSubscriptionRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateSubscriptionNotesResponse> updateSubscriptionNotes(IOTRequest<UpdateSubscriptionNotesRequest> iOTRequest) {
        return notSupported(iOTRequest);
    }

    public IOTResponse<UpdateSubscriptionWithAddOnsResponse> updateSubscriptionWithAddOns(IOTRequest<UpdateSubscriptionWithAddOnsRequest> iOTRequest) {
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
            case -2078628341:
                if (method.equals("ratesForLocation")) {
                    b11 = 1;
                }
                break;
            case -1961774023:
                if (method.equals("createSubscription")) {
                    b11 = 2;
                }
                break;
            case -1803783303:
                if (method.equals("retrieveSubscription")) {
                    b11 = 3;
                }
                break;
            case -1677152116:
                if (method.equals(redeemCouponOnAccount)) {
                    b11 = 4;
                }
                break;
            case -1528952825:
                if (method.equals(listSubscriptionCouponRedemptions)) {
                    b11 = 5;
                }
                break;
            case -1509562160:
                if (method.equals("taxForOrder")) {
                    b11 = 6;
                }
                break;
            case -1382091262:
                if (method.equals(deleteAccount)) {
                    b11 = 7;
                }
                break;
            case -1238176660:
                if (method.equals("listPlans")) {
                    b11 = 8;
                }
                break;
            case -1226705836:
                if (method.equals(restoreCoupon)) {
                    b11 = 9;
                }
                break;
            case -1136663453:
                if (method.equals("deleteOrder")) {
                    b11 = 10;
                }
                break;
            case -1053338972:
                if (method.equals("listAccounts")) {
                    b11 = 11;
                }
                break;
            case -1047753408:
                if (method.equals("updateBillingInfo")) {
                    b11 = 12;
                }
                break;
            case -983070303:
                if (method.equals("updateRefund")) {
                    b11 = 13;
                }
                break;
            case -974341732:
                if (method.equals(reactivateCanceledSubscription)) {
                    b11 = 14;
                }
                break;
            case -970206694:
                if (method.equals(generateUniqueCouponCodes)) {
                    b11 = BinaryMemcacheOpcodes.PREPEND;
                }
                break;
            case -915535256:
                if (method.equals(deleteSubscription)) {
                    b11 = 16;
                }
                break;
            case -802872061:
                if (method.equals("deleteRefund")) {
                    b11 = 17;
                }
                break;
            case -663736238:
                if (method.equals(listAccountNotes)) {
                    b11 = BinaryMemcacheOpcodes.ADDQ;
                }
                break;
            case -630325114:
                if (method.equals("updateSubscription")) {
                    b11 = BinaryMemcacheOpcodes.REPLACEQ;
                }
                break;
            case -588286971:
                if (method.equals("updateOrder")) {
                    b11 = BinaryMemcacheOpcodes.DELETEQ;
                }
                break;
            case -563622383:
                if (method.equals(listUniqueCouponCodes)) {
                    b11 = BinaryMemcacheOpcodes.INCREMENTQ;
                }
                break;
            case -561299692:
                if (method.equals(updateAccountVersion)) {
                    b11 = BinaryMemcacheOpcodes.DECREMENTQ;
                }
                break;
            case -508415054:
                if (method.equals("createOrder")) {
                    b11 = BinaryMemcacheOpcodes.QUITQ;
                }
                break;
            case -392054024:
                if (method.equals("listSubscriptions")) {
                    b11 = BinaryMemcacheOpcodes.FLUSHQ;
                }
                break;
            case -336295033:
                if (method.equals("listAccountSubscriptions")) {
                    b11 = BinaryMemcacheOpcodes.APPENDQ;
                }
                break;
            case -315806029:
                if (method.equals(listInvoiceCouponRedemptions)) {
                    b11 = BinaryMemcacheOpcodes.PREPENDQ;
                }
                break;
            case -309897104:
                if (method.equals(reopenAccount)) {
                    b11 = 27;
                }
                break;
            case -296047726:
                if (method.equals("updatePlan")) {
                    b11 = BinaryMemcacheOpcodes.TOUCH;
                }
                break;
            case -282162251:
                if (method.equals("listAccountInvoices")) {
                    b11 = BinaryMemcacheOpcodes.GAT;
                }
                break;
            case -272320645:
                if (method.equals(resetFreeTrial)) {
                    b11 = BinaryMemcacheOpcodes.GATQ;
                }
                break;
            case -237646945:
                if (method.equals(updateSubscriptionWithAddOns)) {
                    b11 = 31;
                }
                break;
            case -183447033:
                if (method.equals(createAccountVersion)) {
                    b11 = 32;
                }
                break;
            case -17505762:
                if (method.equals("terminateSubscription")) {
                    b11 = BinaryMemcacheOpcodes.SASL_AUTH;
                }
                break;
            case 50668622:
                if (method.equals(removeCouponRedemptionFromAccount)) {
                    b11 = 34;
                }
                break;
            case 99480633:
                if (method.equals(listBillingInfoes)) {
                    b11 = BinaryMemcacheOpcodes.GATK;
                }
                break;
            case 189972254:
                if (method.equals("deleteBillingInfo")) {
                    b11 = BinaryMemcacheOpcodes.GATKQ;
                }
                break;
            case 210940534:
                if (method.equals(clearAccountsBillingInfo)) {
                    b11 = 37;
                }
                break;
            case 229660790:
                if (method.equals(deleteAccountVersion)) {
                    b11 = 38;
                }
                break;
            case 248221987:
                if (method.equals("listOrders")) {
                    b11 = 39;
                }
                break;
            case 360020448:
                if (method.equals(isTaxEnabled)) {
                    b11 = 40;
                }
                break;
            case 394708915:
                if (method.equals(listAccountCouponRedemptions)) {
                    b11 = 41;
                }
                break;
            case 434796553:
                if (method.equals(lookupAccountBalance)) {
                    b11 = 42;
                }
                break;
            case 456651959:
                if (method.equals("cancelSubscription")) {
                    b11 = 43;
                }
                break;
            case 507522597:
                if (method.equals(expireCoupon)) {
                    b11 = HttpConstants.COMMA;
                }
                break;
            case 744014213:
                if (method.equals("retrievePlan")) {
                    b11 = 45;
                }
                break;
            case 985358374:
                if (method.equals(postponeSubscriptionOrExtendTrial)) {
                    b11 = 46;
                }
                break;
            case 1069198737:
                if (method.equals("createAccount")) {
                    b11 = 47;
                }
                break;
            case 1073199170:
                if (method.equals(createCoupon)) {
                    b11 = 48;
                }
                break;
            case 1145775365:
                if (method.equals("previewSubscription")) {
                    b11 = 49;
                }
                break;
            case 1321779527:
                if (method.equals(retrieveAccountVersion)) {
                    b11 = 50;
                }
                break;
            case 1369096773:
                if (method.equals("createPlan")) {
                    b11 = 51;
                }
                break;
            case 1391126378:
                if (method.equals(listAccountVersions)) {
                    b11 = 52;
                }
                break;
            case 1397598589:
                if (method.equals("listRefunds")) {
                    b11 = 53;
                }
                break;
            case 1477116624:
                if (method.equals(editCoupon)) {
                    b11 = 54;
                }
                break;
            case 1492959124:
                if (method.equals("createRefund")) {
                    b11 = 55;
                }
                break;
            case 1588862066:
                if (method.equals("retrieveOrder")) {
                    b11 = 56;
                }
                break;
            case 1621697828:
                if (method.equals("updateAccount")) {
                    b11 = 57;
                }
                break;
            case 1664280450:
                if (method.equals(retrieveCoupon)) {
                    b11 = HttpConstants.COLON;
                }
                break;
            case 1668989403:
                if (method.equals(updateSubscriptionNotes)) {
                    b11 = HttpConstants.SEMICOLON;
                }
                break;
            case 1733725461:
                if (method.equals(previewSubscriptionChange)) {
                    b11 = 60;
                }
                break;
            case 1764472692:
                if (method.equals("deletePlan")) {
                    b11 = HttpConstants.EQUALS;
                }
                break;
            case 1772559637:
                if (method.equals("closeAccount")) {
                    b11 = 62;
                }
                break;
            case 2006891410:
                if (method.equals(createSubscriptionWithAddOns)) {
                    b11 = 63;
                }
                break;
            case 2084040404:
                if (method.equals("retrieveRefund")) {
                    b11 = 64;
                }
                break;
            case 2100981741:
                if (method.equals("retrieveBillingInfo")) {
                    b11 = 65;
                }
                break;
        }
        switch (b11) {
            case 0:
                return retrieveAccount(iOTRequest);
            case 1:
                return ratesForLocation(iOTRequest);
            case 2:
                return createSubscription(iOTRequest);
            case 3:
                return retrieveSubscription(iOTRequest);
            case 4:
                return redeemCouponOnAccount(iOTRequest);
            case 5:
                return listSubscriptionCouponRedemptions(iOTRequest);
            case 6:
                return taxForOrder(iOTRequest);
            case 7:
                return deleteAccount(iOTRequest);
            case 8:
                return listPlans(iOTRequest);
            case 9:
                return restoreCoupon(iOTRequest);
            case 10:
                return deleteOrder(iOTRequest);
            case 11:
                return listAccounts(iOTRequest);
            case 12:
                return updateBillingInfo(iOTRequest);
            case 13:
                return updateRefund(iOTRequest);
            case 14:
                return reactivateCanceledSubscription(iOTRequest);
            case 15:
                return generateUniqueCouponCodes(iOTRequest);
            case 16:
                return deleteSubscription(iOTRequest);
            case 17:
                return deleteRefund(iOTRequest);
            case 18:
                return listAccountNotes(iOTRequest);
            case 19:
                return updateSubscription(iOTRequest);
            case 20:
                return updateOrder(iOTRequest);
            case 21:
                return listUniqueCouponCodes(iOTRequest);
            case 22:
                return updateAccountVersion(iOTRequest);
            case 23:
                return createOrder(iOTRequest);
            case 24:
                return listSubscriptions(iOTRequest);
            case 25:
                return listAccountSubscriptions(iOTRequest);
            case 26:
                return listInvoiceCouponRedemptions(iOTRequest);
            case 27:
                return reopenAccount(iOTRequest);
            case 28:
                return updatePlan(iOTRequest);
            case 29:
                return listAccountInvoices(iOTRequest);
            case 30:
                return resetFreeTrial(iOTRequest);
            case 31:
                return updateSubscriptionWithAddOns(iOTRequest);
            case 32:
                return createAccountVersion(iOTRequest);
            case 33:
                return terminateSubscription(iOTRequest);
            case 34:
                return removeCouponRedemptionFromAccount(iOTRequest);
            case 35:
                return listBillingInfoes(iOTRequest);
            case 36:
                return deleteBillingInfo(iOTRequest);
            case 37:
                return clearAccountsBillingInfo(iOTRequest);
            case 38:
                return deleteAccountVersion(iOTRequest);
            case 39:
                return listOrders(iOTRequest);
            case 40:
                return isTaxEnabled(iOTRequest);
            case 41:
                return listAccountCouponRedemptions(iOTRequest);
            case 42:
                return lookupAccountBalance(iOTRequest);
            case 43:
                return cancelSubscription(iOTRequest);
            case 44:
                return expireCoupon(iOTRequest);
            case 45:
                return retrievePlan(iOTRequest);
            case 46:
                return postponeSubscriptionOrExtendTrial(iOTRequest);
            case 47:
                return createAccount(iOTRequest);
            case 48:
                return createCoupon(iOTRequest);
            case 49:
                return previewSubscription(iOTRequest);
            case 50:
                return retrieveAccountVersion(iOTRequest);
            case 51:
                return createPlan(iOTRequest);
            case 52:
                return listAccountVersions(iOTRequest);
            case 53:
                return listRefunds(iOTRequest);
            case 54:
                return editCoupon(iOTRequest);
            case 55:
                return createRefund(iOTRequest);
            case 56:
                return retrieveOrder(iOTRequest);
            case 57:
                return updateAccount(iOTRequest);
            case 58:
                return retrieveCoupon(iOTRequest);
            case 59:
                return updateSubscriptionNotes(iOTRequest);
            case 60:
                return previewSubscriptionChange(iOTRequest);
            case 61:
                return deletePlan(iOTRequest);
            case 62:
                return closeAccount(iOTRequest);
            case 63:
                return createSubscriptionWithAddOns(iOTRequest);
            case 64:
                return retrieveRefund(iOTRequest);
            case 65:
                return retrieveBillingInfo(iOTRequest);
            default:
                return super.invoke(iOTRequest);
        }
    }
}
