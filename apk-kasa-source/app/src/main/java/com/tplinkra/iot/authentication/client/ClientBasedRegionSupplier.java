package com.tplinkra.iot.authentication.client;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.authentication.RegionSupplier;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoResponse;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.model.Account;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.iotclient.CloudClient;

/* JADX INFO: loaded from: classes7.dex */
public class ClientBasedRegionSupplier implements RegionSupplier {
    private CloudClient authenticationClient;
    private boolean usingSdkClientIdSecret;

    public static final class ClientBasedRegionSupplierBuilder {
        private CloudClient authenticationClient;
        private Boolean usingSdkClientIdSecret;

        public static ClientBasedRegionSupplierBuilder aClientBasedRegionSupplier() {
            return new ClientBasedRegionSupplierBuilder();
        }

        public ClientBasedRegionSupplierBuilder authenticationClient(CloudClient cloudClient) {
            this.authenticationClient = cloudClient;
            return this;
        }

        public ClientBasedRegionSupplier build() {
            ClientBasedRegionSupplier clientBasedRegionSupplier = new ClientBasedRegionSupplier();
            clientBasedRegionSupplier.authenticationClient = this.authenticationClient;
            clientBasedRegionSupplier.usingSdkClientIdSecret = Utils.O(this.usingSdkClientIdSecret, false);
            return clientBasedRegionSupplier;
        }

        public ClientBasedRegionSupplierBuilder usingSdkClientIdSecret(Boolean bool) {
            this.usingSdkClientIdSecret = bool;
            return this;
        }

        private ClientBasedRegionSupplierBuilder() {
        }
    }

    public static ClientBasedRegionSupplierBuilder builder() {
        return new ClientBasedRegionSupplierBuilder();
    }

    private String fromAccountInfo(IOTRequest iOTRequest, Long l11) {
        GetAccountInfoResponse getAccountInfoResponse;
        Account account;
        GetAccountInfoRequest getAccountInfoRequest = new GetAccountInfoRequest();
        getAccountInfoRequest.setId(l11);
        getAccountInfoRequest.setFacets(AuthenticationConstants.ALL_FACETS);
        IOTResponse iOTResponseL = this.usingSdkClientIdSecret ? this.authenticationClient.invoker().g().m(IOTRequest.builder().withRequestId(iOTRequest.getRequestId()).withRequest(getAccountInfoRequest).build()).l() : this.authenticationClient.invoke(iOTRequest.clone(getAccountInfoRequest));
        if (iOTResponseL.getStatus() != IOTResponseStatus.SUCCESS || (getAccountInfoResponse = (GetAccountInfoResponse) iOTResponseL.getData()) == null || (account = getAccountInfoResponse.getAccount()) == null) {
            return null;
        }
        return account.getRegion();
    }

    private String fromAccountSettings(IOTRequest iOTRequest, Long l11) {
        RetrieveAccountSettingResponse retrieveAccountSettingResponse;
        AccountSetting accountSetting;
        RetrieveAccountSettingRequest retrieveAccountSettingRequest = new RetrieveAccountSettingRequest();
        retrieveAccountSettingRequest.setAccountId(l11);
        IOTResponse iOTResponseL = this.usingSdkClientIdSecret ? this.authenticationClient.invoker().g().m(IOTRequest.builder().withRequestId(iOTRequest.getRequestId()).withRequest(retrieveAccountSettingRequest).build()).l() : this.authenticationClient.invoke(iOTRequest.clone(retrieveAccountSettingRequest));
        if (iOTResponseL.getStatus() != IOTResponseStatus.SUCCESS || (retrieveAccountSettingResponse = (RetrieveAccountSettingResponse) iOTResponseL.getData()) == null || (accountSetting = retrieveAccountSettingResponse.getAccountSetting()) == null) {
            return null;
        }
        return accountSetting.getRegion();
    }

    @Override // com.tplinkra.iot.authentication.RegionSupplier
    public String getRegion(IOTRequest iOTRequest, Long l11) {
        String strG = IOTUtils.g(iOTRequest);
        if (!Utils.h0(strG)) {
            return strG;
        }
        String strFromAccountInfo = fromAccountInfo(iOTRequest, l11);
        if (!Utils.h0(strFromAccountInfo)) {
            return strFromAccountInfo;
        }
        String strFromAccountSettings = fromAccountSettings(iOTRequest, l11);
        return !Utils.h0(strFromAccountSettings) ? strFromAccountSettings : IOTUtils.d();
    }
}
