package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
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

/* JADX INFO: loaded from: classes7.dex */
public interface SubscriptionGateway {
    IOTResponse<CancelSubscriptionResponse> cancelSubscription(IOTRequest<CancelSubscriptionRequest> iOTRequest);

    IOTResponse<ClearAccountsBillingInfoResponse> clearAccountsBillingInfo(IOTRequest<ClearAccountsBillingInfoRequest> iOTRequest);

    IOTResponse<CloseAccountResponse> closeAccount(IOTRequest<CloseAccountRequest> iOTRequest);

    IOTResponse<CreateAccountResponse> createAccount(IOTRequest<CreateAccountRequest> iOTRequest);

    IOTResponse<CreateAccountVersionResponse> createAccountVersion(IOTRequest<CreateAccountVersionRequest> iOTRequest);

    IOTResponse<CreateCouponResponse> createCoupon(IOTRequest<CreateCouponRequest> iOTRequest);

    IOTResponse<CreateOrderResponse> createOrder(IOTRequest<CreateOrderRequest> iOTRequest);

    IOTResponse<CreatePlanResponse> createPlan(IOTRequest<CreatePlanRequest> iOTRequest);

    IOTResponse<CreateRefundResponse> createRefund(IOTRequest<CreateRefundRequest> iOTRequest);

    IOTResponse<CreateSubscriptionResponse> createSubscription(IOTRequest<CreateSubscriptionRequest> iOTRequest);

    IOTResponse<CreateSubscriptionWithAddOnsResponse> createSubscriptionWithAddOns(IOTRequest<CreateSubscriptionWithAddOnsRequest> iOTRequest);

    IOTResponse<DeleteAccountResponse> deleteAccount(IOTRequest<DeleteAccountRequest> iOTRequest);

    IOTResponse<DeleteAccountVersionResponse> deleteAccountVersion(IOTRequest<DeleteAccountVersionRequest> iOTRequest);

    IOTResponse<DeleteBillingInfoResponse> deleteBillingInfo(IOTRequest<DeleteBillingInfoRequest> iOTRequest);

    IOTResponse<DeleteOrderResponse> deleteOrder(IOTRequest<DeleteOrderRequest> iOTRequest);

    IOTResponse<DeletePlanResponse> deletePlan(IOTRequest<DeletePlanRequest> iOTRequest);

    IOTResponse<DeleteRefundResponse> deleteRefund(IOTRequest<DeleteRefundRequest> iOTRequest);

    IOTResponse<DeleteSubscriptionResponse> deleteSubscription(IOTRequest<DeleteSubscriptionRequest> iOTRequest);

    IOTResponse<EditCouponResponse> editCoupon(IOTRequest<EditCouponRequest> iOTRequest);

    IOTResponse<ExpireCouponResponse> expireCoupon(IOTRequest<ExpireCouponRequest> iOTRequest);

    IOTResponse<GenerateUniqueCouponCodesResponse> generateUniqueCouponCodes(IOTRequest<GenerateUniqueCouponCodesRequest> iOTRequest);

    IOTResponse<IsTaxEnabledResponse> isTaxEnabled(IOTRequest<IsTaxEnabledRequest> iOTRequest);

    IOTResponse<ListAccountCouponRedemptionsResponse> listAccountCouponRedemptions(IOTRequest<ListAccountCouponRedemptionsRequest> iOTRequest);

    IOTResponse<ListAccountInvoicesResponse> listAccountInvoices(IOTRequest<ListAccountInvoicesRequest> iOTRequest);

    IOTResponse<ListAccountNotesResponse> listAccountNotes(IOTRequest<ListAccountNotesRequest> iOTRequest);

    IOTResponse<ListAccountSubscriptionsResponse> listAccountSubscriptions(IOTRequest<ListAccountSubscriptionsRequest> iOTRequest);

    IOTResponse<ListAccountVersionsResponse> listAccountVersions(IOTRequest<ListAccountVersionRequest> iOTRequest);

    IOTResponse<ListAccountsResponse> listAccounts(IOTRequest<ListAccountsRequest> iOTRequest);

    IOTResponse<ListBillingInfoesResponse> listBillingInfoes(IOTRequest<ListBillingInfoesRequest> iOTRequest);

    IOTResponse<ListInvoiceCouponRedemptionsResponse> listInvoiceCouponRedemptions(IOTRequest<ListInvoiceCouponRedemptionsRequest> iOTRequest);

    IOTResponse<ListOrdersResponse> listOrders(IOTRequest<ListOrdersRequest> iOTRequest);

    IOTResponse<ListPlansResponse> listPlans(IOTRequest<ListPlansRequest> iOTRequest);

    IOTResponse<ListRefundsResponse> listRefunds(IOTRequest<ListRefundsRequest> iOTRequest);

    IOTResponse<ListSubscriptionCouponRedemptionsResponse> listSubscriptionCouponRedemptions(IOTRequest<ListSubscriptionCouponRedemptionsRequest> iOTRequest);

    IOTResponse<ListSubscriptionsResponse> listSubscriptions(IOTRequest<ListSubscriptionsRequest> iOTRequest);

    IOTResponse<ListUniqueCouponCodesResponse> listUniqueCouponCodes(IOTRequest<ListUniqueCouponCodesRequest> iOTRequest);

    IOTResponse<LookupAccountBalanceResponse> lookupAccountBalance(IOTRequest<LookupAccountBalanceRequest> iOTRequest);

    IOTResponse<PostponeSubscriptionOrExtendTrialResponse> postponeSubscriptionOrExtendTrial(IOTRequest<PostponeSubscriptionOrExtendTrialRequest> iOTRequest);

    IOTResponse<PreviewSubscriptionResponse> previewSubscription(IOTRequest<PreviewSubscriptionRequest> iOTRequest);

    IOTResponse<PreviewSubscriptionChangeResponse> previewSubscriptionChange(IOTRequest<PreviewSubscriptionChangeRequest> iOTRequest);

    IOTResponse<RatesForLocationResponse> ratesForLocation(IOTRequest<RatesForLocationRequest> iOTRequest);

    IOTResponse<ReactivateCanceledSubscriptionResponse> reactivateCanceledSubscription(IOTRequest<ReactivateCanceledSubscriptionRequest> iOTRequest);

    IOTResponse<RedeemCouponOnAccountResponse> redeemCouponOnAccount(IOTRequest<RedeemCouponOnAccountRequest> iOTRequest);

    IOTResponse<RemoveCouponRedemptionFromAccountResponse> removeCouponRedemptionFromAccount(IOTRequest<RemoveCouponRedemptionFromAccountRequest> iOTRequest);

    IOTResponse<ReopenAccountResponse> reopenAccount(IOTRequest<ReopenAccountRequest> iOTRequest);

    IOTResponse<ResetFreeTrialResponse> resetFreeTrial(IOTRequest<ResetFreeTrialRequest> iOTRequest);

    IOTResponse<RestoreCouponResponse> restoreCoupon(IOTRequest<RestoreCouponRequest> iOTRequest);

    IOTResponse<RetrieveAccountResponse> retrieveAccount(IOTRequest<RetrieveAccountRequest> iOTRequest);

    IOTResponse<RetrieveAccountVersionResponse> retrieveAccountVersion(IOTRequest<RetrieveAccountVersionRequest> iOTRequest);

    IOTResponse<RetrieveBillingInfoResponse> retrieveBillingInfo(IOTRequest<RetrieveBillingInfoRequest> iOTRequest);

    IOTResponse<RetrieveCouponResponse> retrieveCoupon(IOTRequest<RetrieveCouponRequest> iOTRequest);

    IOTResponse<RetrieveOrderResponse> retrieveOrder(IOTRequest<RetrieveOrderRequest> iOTRequest);

    IOTResponse<RetrievePlanResponse> retrievePlan(IOTRequest<RetrievePlanRequest> iOTRequest);

    IOTResponse<RetrieveRefundResponse> retrieveRefund(IOTRequest<RetrieveRefundRequest> iOTRequest);

    IOTResponse<RetrieveSubscriptionResponse> retrieveSubscription(IOTRequest<RetrieveSubscriptionRequest> iOTRequest);

    IOTResponse<TaxForOrderResponse> taxForOrder(IOTRequest<TaxForOrderRequest> iOTRequest);

    IOTResponse<TerminateSubscriptionResponse> terminateSubscription(IOTRequest<TerminateSubscriptionRequest> iOTRequest);

    IOTResponse<UpdateAccountResponse> updateAccount(IOTRequest<UpdateAccountRequest> iOTRequest);

    IOTResponse<UpdateAccountVersionResponse> updateAccountVersion(IOTRequest<UpdateAccountVersionRequest> iOTRequest);

    IOTResponse<UpdateBillingInfoResponse> updateBillingInfo(IOTRequest<UpdateBillingInfoRequest> iOTRequest);

    IOTResponse<UpdateOrderResponse> updateOrder(IOTRequest<UpdateOrderRequest> iOTRequest);

    IOTResponse<UpdatePlanResponse> updatePlan(IOTRequest<UpdatePlanRequest> iOTRequest);

    IOTResponse<UpdateRefundResponse> updateRefund(IOTRequest<UpdateRefundRequest> iOTRequest);

    IOTResponse<UpdateSubscriptionResponse> updateSubscription(IOTRequest<UpdateSubscriptionRequest> iOTRequest);

    IOTResponse<UpdateSubscriptionNotesResponse> updateSubscriptionNotes(IOTRequest<UpdateSubscriptionNotesRequest> iOTRequest);

    IOTResponse<UpdateSubscriptionWithAddOnsResponse> updateSubscriptionWithAddOns(IOTRequest<UpdateSubscriptionWithAddOnsRequest> iOTRequest);
}
