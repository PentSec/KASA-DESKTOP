package com.tplinkra.iot.authentication;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.impl.RegisterRequest;
import com.tplinkra.iot.authentication.model.Client;
import com.tplinkra.iot.authentication.model.DeviceRefreshToken;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.profile.UserProfile;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes7.dex */
public class AuthenticationServiceUtils {
    public static Long getAccountId(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        GetAccountInfoRequest getAccountInfoRequest = (GetAccountInfoRequest) iOTRequest.getData();
        Long id2 = getAccountInfoRequest != null ? getAccountInfoRequest.getId() : null;
        if (id2 != null) {
            return id2;
        }
        Long lF = IOTUtils.f(iOTRequest);
        if (lF != null) {
            return lF;
        }
        return null;
    }

    public static String getEmail(IOTRequest<GetAccountInfoRequest> iOTRequest) {
        GetAccountInfoRequest getAccountInfoRequest = (GetAccountInfoRequest) iOTRequest.getData();
        String email = getAccountInfoRequest != null ? getAccountInfoRequest.getEmail() : null;
        if (!Utils.h0(email)) {
            return email;
        }
        String strW = IOTUtils.w(iOTRequest);
        if (Utils.h0(strW)) {
            return null;
        }
        return strW;
    }

    public static IOTRequest<RegisterRequest> getRegisterRequest(String str) {
        IOTRequest<RegisterRequest> iOTRequest = new IOTRequest<>();
        RegisterRequest registerRequest = new RegisterRequest();
        Client client = new Client();
        client.setClientId(str);
        registerRequest.setClient(client);
        iOTRequest.setData(registerRequest);
        return iOTRequest;
    }

    public static boolean isValidRequest(UserProfile userProfile, IOTRequest<GetAccountInfoRequest> iOTRequest) {
        if (userProfile == null || !userProfile.isAuthenticated()) {
            return false;
        }
        GetAccountInfoRequest getAccountInfoRequest = (GetAccountInfoRequest) iOTRequest.getData();
        if (getAccountInfoRequest != null) {
            if (getAccountInfoRequest.getId() != null && !Utils.x(userProfile.getId(), getAccountInfoRequest.getId())) {
                return false;
            }
            if (!Utils.h0(getAccountInfoRequest.getEmail()) && !Utils.z(userProfile.getEmail(), getAccountInfoRequest.getEmail())) {
                return false;
            }
            if (!Utils.h0(getAccountInfoRequest.getDeviceId()) && !Utils.z(userProfile.getDeviceId(), getAccountInfoRequest.getDeviceId())) {
                return false;
            }
        }
        UserContextImpl userContextImpl = (UserContextImpl) IOTUtils.H(iOTRequest);
        if (userContextImpl != null) {
            if (userContextImpl.getAccountId() != null && !Utils.x(userProfile.getId(), userContextImpl.getAccountId())) {
                return false;
            }
            if (!Utils.h0(userContextImpl.getEmail()) && !Utils.z(userProfile.getEmail(), userContextImpl.getEmail())) {
                return false;
            }
            if (!Utils.h0(userContextImpl.getClientSecret()) && !Utils.z(userProfile.getClientSecret(), userContextImpl.getClientSecret())) {
                return false;
            }
        }
        if (IOTUtils.t(iOTRequest) == null) {
            return true;
        }
        String strU = IOTUtils.u(iOTRequest);
        String strC = IOTUtils.C(iOTRequest);
        if (Utils.h0(strU) || Utils.h0(userProfile.getDeviceId()) || Utils.z(userProfile.getDeviceId(), strU)) {
            return true;
        }
        return !Utils.h0(strC) && Utils.z(userProfile.getDeviceId(), strC);
    }

    public static boolean shouldCreateNewRefreshToken(DeviceRefreshToken deviceRefreshToken, String str, Long l11) {
        return (deviceRefreshToken != null && Utils.b(l11, deviceRefreshToken.getAccountId()) && Utils.c(str, deviceRefreshToken.getRegion())) ? false : true;
    }
}
