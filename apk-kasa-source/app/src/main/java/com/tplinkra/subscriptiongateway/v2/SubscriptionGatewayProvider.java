package com.tplinkra.subscriptiongateway.v2;

import com.tplinkra.subscriptiongateway.v2.impl.CancelSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CancelSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ClearAccountsBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ClearAccountsBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CloseAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CloseAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreatePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreatePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionWithAddOnsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.CreateSubscriptionWithAddOnsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeletePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeletePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.DeleteSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.EditCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.EditCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ExpireCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ExpireCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.GenerateUniqueCouponCodesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.GenerateUniqueCouponCodesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountCouponRedemptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountCouponRedemptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountInvoicesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountInvoicesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountNotesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountNotesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountSubscriptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountSubscriptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListAccountsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListBillingInfoesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListBillingInfoesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListInvoiceCouponRedemptionsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListInvoiceCouponRedemptionsResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ListPlansRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ListPlansResponse;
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
import com.tplinkra.subscriptiongateway.v2.impl.ReactivateCanceledSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ReactivateCanceledSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RedeemCouponOnAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RedeemCouponOnAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RemoveCouponRedemptionFromAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RemoveCouponRedemptionFromAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.ReopenAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.ReopenAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RestoreCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RestoreCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveCouponRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveCouponResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrievePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrievePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.RetrieveSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.TerminateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.TerminateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateAccountResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateBillingInfoRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateBillingInfoResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdatePlanRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdatePlanResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionNotesRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionNotesResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionResponse;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionWithAddOnsRequest;
import com.tplinkra.subscriptiongateway.v2.impl.UpdateSubscriptionWithAddOnsResponse;

/* JADX INFO: loaded from: classes7.dex */
public interface SubscriptionGatewayProvider {
    CancelSubscriptionResponse cancelSubscription(CancelSubscriptionRequest cancelSubscriptionRequest) throws Exception;

    ClearAccountsBillingInfoResponse clearAccountsBillingInfo(ClearAccountsBillingInfoRequest clearAccountsBillingInfoRequest) throws Exception;

    CloseAccountResponse closeAccount(CloseAccountRequest closeAccountRequest) throws Exception;

    CreateAccountResponse createAccount(CreateAccountRequest createAccountRequest) throws Exception;

    CreateCouponResponse createCoupon(CreateCouponRequest createCouponRequest) throws Exception;

    CreatePlanResponse createPlan(CreatePlanRequest createPlanRequest) throws Exception;

    CreateSubscriptionResponse createSubscription(CreateSubscriptionRequest createSubscriptionRequest) throws Exception;

    CreateSubscriptionWithAddOnsResponse createSubscriptionWithAddOns(CreateSubscriptionWithAddOnsRequest createSubscriptionWithAddOnsRequest) throws Exception;

    DeleteAccountResponse deleteAccount(DeleteAccountRequest deleteAccountRequest) throws Exception;

    DeleteBillingInfoResponse deleteBillingInfo(DeleteBillingInfoRequest deleteBillingInfoRequest) throws Exception;

    DeletePlanResponse deletePlan(DeletePlanRequest deletePlanRequest) throws Exception;

    DeleteSubscriptionResponse deleteSubscription(DeleteSubscriptionRequest deleteSubscriptionRequest) throws Exception;

    EditCouponResponse editCoupon(EditCouponRequest editCouponRequest) throws Exception;

    ExpireCouponResponse expireCoupon(ExpireCouponRequest expireCouponRequest) throws Exception;

    GenerateUniqueCouponCodesResponse generateUniqueCouponCodes(GenerateUniqueCouponCodesRequest generateUniqueCouponCodesRequest) throws Exception;

    ListAccountCouponRedemptionsResponse listAccountCouponRedemptions(ListAccountCouponRedemptionsRequest listAccountCouponRedemptionsRequest) throws Exception;

    ListAccountInvoicesResponse listAccountInvoices(ListAccountInvoicesRequest listAccountInvoicesRequest) throws Exception;

    ListAccountNotesResponse listAccountNotes(ListAccountNotesRequest listAccountNotesRequest) throws Exception;

    ListAccountsResponse listAccounts(ListAccountsRequest listAccountsRequest) throws Exception;

    ListAccountSubscriptionsResponse listAccountsSubscriptions(ListAccountSubscriptionsRequest listAccountSubscriptionsRequest) throws Exception;

    ListBillingInfoesResponse listBillingInfoes(ListBillingInfoesRequest listBillingInfoesRequest) throws Exception;

    ListInvoiceCouponRedemptionsResponse listInvoiceCouponRedemptions(ListInvoiceCouponRedemptionsRequest listInvoiceCouponRedemptionsRequest) throws Exception;

    ListPlansResponse listPlans(ListPlansRequest listPlansRequest) throws Exception;

    ListSubscriptionCouponRedemptionsResponse listSubscriptionCouponRedemptions(ListSubscriptionCouponRedemptionsRequest listSubscriptionCouponRedemptionsRequest) throws Exception;

    ListSubscriptionsResponse listSubscriptions(ListSubscriptionsRequest listSubscriptionsRequest) throws Exception;

    ListUniqueCouponCodesResponse listUniqueCouponCodes(ListUniqueCouponCodesRequest listUniqueCouponCodesRequest) throws Exception;

    LookupAccountBalanceResponse lookupAccountBalance(LookupAccountBalanceRequest lookupAccountBalanceRequest) throws Exception;

    PostponeSubscriptionOrExtendTrialResponse postponeSubscriptionOrExtendTrial(PostponeSubscriptionOrExtendTrialRequest postponeSubscriptionOrExtendTrialRequest) throws Exception;

    PreviewSubscriptionResponse previewSubscription(PreviewSubscriptionRequest previewSubscriptionRequest) throws Exception;

    PreviewSubscriptionChangeResponse previewSubscriptionChange(PreviewSubscriptionChangeRequest previewSubscriptionChangeRequest) throws Exception;

    ReactivateCanceledSubscriptionResponse reactivateCanceledSubscription(ReactivateCanceledSubscriptionRequest reactivateCanceledSubscriptionRequest) throws Exception;

    RedeemCouponOnAccountResponse redeemCouponOnAccount(RedeemCouponOnAccountRequest redeemCouponOnAccountRequest) throws Exception;

    RemoveCouponRedemptionFromAccountResponse removeCouponRedemptionFromAccount(RemoveCouponRedemptionFromAccountRequest removeCouponRedemptionFromAccountRequest) throws Exception;

    ReopenAccountResponse reopenAccount(ReopenAccountRequest reopenAccountRequest) throws Exception;

    RestoreCouponResponse restoreCoupon(RestoreCouponRequest restoreCouponRequest) throws Exception;

    RetrieveAccountResponse retrieveAccount(RetrieveAccountRequest retrieveAccountRequest) throws Exception;

    RetrieveBillingInfoResponse retrieveBillingInfo(RetrieveBillingInfoRequest retrieveBillingInfoRequest) throws Exception;

    RetrieveCouponResponse retrieveCoupon(RetrieveCouponRequest retrieveCouponRequest) throws Exception;

    RetrievePlanResponse retrievePlan(RetrievePlanRequest retrievePlanRequest) throws Exception;

    RetrieveSubscriptionResponse retrieveSubscription(RetrieveSubscriptionRequest retrieveSubscriptionRequest) throws Exception;

    TerminateSubscriptionResponse terminateSubscription(TerminateSubscriptionRequest terminateSubscriptionRequest) throws Exception;

    UpdateAccountResponse updateAccount(UpdateAccountRequest updateAccountRequest) throws Exception;

    UpdateBillingInfoResponse updateBillingInfo(UpdateBillingInfoRequest updateBillingInfoRequest) throws Exception;

    UpdatePlanResponse updatePlan(UpdatePlanRequest updatePlanRequest) throws Exception;

    UpdateSubscriptionResponse updateSubscription(UpdateSubscriptionRequest updateSubscriptionRequest) throws Exception;

    UpdateSubscriptionNotesResponse updateSubscriptionNotes(UpdateSubscriptionNotesRequest updateSubscriptionNotesRequest) throws Exception;

    UpdateSubscriptionWithAddOnsResponse updateSubscriptionWithAddOns(UpdateSubscriptionWithAddOnsRequest updateSubscriptionWithAddOnsRequest) throws Exception;
}
