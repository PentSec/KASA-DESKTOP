package com.tplinkra.iot.authentication;

import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.authentication.client.AuthenticationClient;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoResponse;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingRequest;
import com.tplinkra.iot.authentication.impl.RetrieveAccountSettingResponse;
import com.tplinkra.iot.authentication.model.Account;
import com.tplinkra.iot.authentication.model.AccountSetting;
import com.tplinkra.iot.profile.ProfileContext;
import com.tplinkra.iot.profile.ProfileManager;
import com.tplinkra.iot.profile.UserProfile;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes7.dex */
public class TokenBasedProfileManagerProxy extends ProfileManager<ProfileContext, IOTRequest> {
    private static final SDKLogger logger = SDKLogger.v(TokenBasedProfileManagerProxy.class);
    private AuthenticationClient authenticationClient;

    public TokenBasedProfileManagerProxy(AuthenticationClient authenticationClient) {
        this.authenticationClient = authenticationClient;
    }

    @Override // com.tplinkra.iot.profile.ProfileManager
    public ProfileContext get(IOTRequest iOTRequest) {
        GetAccountInfoRequest getAccountInfoRequest;
        RetrieveAccountSettingResponse retrieveAccountSettingResponse;
        UserProfile userProfile = new UserProfile();
        boolean z11 = false;
        userProfile.setAuthenticated(false);
        ProfileContext profileContextB = ProfileContext.a().d(userProfile).b();
        iOTRequest.setProfile(profileContextB);
        if (iOTRequest.getIotContext() == null) {
            return profileContextB;
        }
        String accountOrDeviceToken = AuthenticationUtils.getAccountOrDeviceToken(iOTRequest);
        Long accountId = AuthenticationUtils.getAccountId(iOTRequest);
        AccountSetting accountSetting = null;
        if (!Utils.h0(accountOrDeviceToken)) {
            getAccountInfoRequest = new GetAccountInfoRequest();
            getAccountInfoRequest.setToken(accountOrDeviceToken);
            getAccountInfoRequest.setFacets(AuthenticationConstants.ALL_FACETS);
        } else if (accountId != null) {
            GetAccountInfoRequest getAccountInfoRequest2 = new GetAccountInfoRequest();
            getAccountInfoRequest2.setId(accountId);
            getAccountInfoRequest2.setFacets(AuthenticationConstants.ALL_FACETS);
            getAccountInfoRequest = getAccountInfoRequest2;
        } else {
            getAccountInfoRequest = null;
        }
        IOTUtils.b(getAccountInfoRequest, "getAccountInfoRequest");
        IOTResponse iOTResponseInvoke = this.authenticationClient.invoke(iOTRequest.clone(getAccountInfoRequest));
        IOTUtils.a(iOTResponseInvoke);
        GetAccountInfoResponse getAccountInfoResponse = (GetAccountInfoResponse) iOTResponseInvoke.getData();
        if (iOTResponseInvoke.getStatus() == IOTResponseStatus.SUCCESS && getAccountInfoResponse != null) {
            z11 = true;
        }
        userProfile.setAuthenticated(z11);
        if (userProfile.isAuthenticated() && getAccountInfoResponse != null) {
            Account account = getAccountInfoResponse.getAccount();
            userProfile.setEmail(account.getEmail());
            userProfile.setId(account.getId());
            userProfile.setUid(account.getUid());
            userProfile.setDeviceId(account.getDeviceId());
            userProfile.addRoles(getAccountInfoResponse.getRoles());
            userProfile.setWhitelistStatus(account.getWhitelistStatus());
            userProfile.setWhitelistRoles(account.getWhitelistRoles());
            String country = account.getCountry();
            String region = account.getRegion();
            String locale = account.getLocale();
            if (Utils.h0(region) && account.getId() != null) {
                RetrieveAccountSettingRequest retrieveAccountSettingRequest = new RetrieveAccountSettingRequest();
                retrieveAccountSettingRequest.setAccountId(account.getId());
                IOTResponse iOTResponseInvoke2 = this.authenticationClient.invoke(iOTRequest.clone(retrieveAccountSettingRequest));
                if (IOTUtils.Q(iOTResponseInvoke2) && (retrieveAccountSettingResponse = (RetrieveAccountSettingResponse) iOTResponseInvoke2.getData()) != null) {
                    accountSetting = retrieveAccountSettingResponse.getAccountSetting();
                }
                if (accountSetting != null) {
                    country = accountSetting.getCountryCode();
                    region = accountSetting.getRegion();
                    locale = accountSetting.getLocale();
                }
            }
            if (Utils.h0(region)) {
                region = IOTUtils.d();
            }
            userProfile.setRegion(region);
            userProfile.setCountryCode(country);
            userProfile.setLocale(locale);
        }
        SDKLogger sDKLogger = logger;
        if (sDKLogger.y()) {
            sDKLogger.a(iOTRequest.getRequestId(), "UserProfile: " + JsonUtils.r(userProfile));
        }
        return profileContextB;
    }
}
