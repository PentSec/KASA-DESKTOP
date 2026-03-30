package com.tplinkra.iot.authorization;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.profile.ProfileContext;
import com.tplinkra.iot.profile.ProfileManager;
import com.tplinkra.iot.profile.UserProfile;
import com.tplinkra.iot.util.IOTUtils;

/* JADX INFO: loaded from: classes7.dex */
public class RequestBasedProfileManager extends ProfileManager<ProfileContext, IOTRequest> {
    private UserProfile a(IOTRequest iOTRequest) {
        UserContextImpl userContextImpl = (UserContextImpl) IOTUtils.l(iOTRequest);
        if (userContextImpl == null) {
            return null;
        }
        UserProfile userProfile = new UserProfile();
        userProfile.setEmail(userContextImpl.getEmail());
        userProfile.setUid(userContextImpl.getUid());
        userProfile.setId(userContextImpl.getAccountId());
        userProfile.addRole(userContextImpl.getRole());
        return userProfile;
    }

    private UserProfile b(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String clientId = IOTUtils.getClientId();
        if (Utils.h0(clientId)) {
            return null;
        }
        String strR = IOTUtils.r(iOTRequest);
        if (Utils.h0(strR)) {
            return null;
        }
        UserProfile userProfile = new UserProfile();
        userProfile.setClientId(clientId);
        userProfile.setClientSecret(strR);
        userProfile.setAuthenticated(true);
        return userProfile;
    }

    private UserProfile c(IOTRequest iOTRequest) {
        UserContextImpl userContextImpl = (UserContextImpl) IOTUtils.H(iOTRequest);
        DeviceContext deviceContextT = IOTUtils.t(iOTRequest);
        String deviceId = null;
        if (userContextImpl == null && deviceContextT == null) {
            return null;
        }
        UserProfile userProfile = new UserProfile();
        userProfile.setAuthenticated(true);
        if (userContextImpl != null) {
            userProfile.setEmail(userContextImpl.getEmail());
            userProfile.setId(userContextImpl.getAccountId());
            userProfile.setUid(userContextImpl.getUid());
            userProfile.setRegion(userContextImpl.getRegion());
            userProfile.setCountryCode(userContextImpl.getCountryCode());
            userProfile.setLocale(userContextImpl.getLocale());
            userProfile.addRole(userContextImpl.getRole());
            userProfile.setWhitelistRoles(userContextImpl.getWhitelistRoles());
            userProfile.setWhitelistStatus(userContextImpl.getWhitelistStatus());
            userProfile.setNetwork(userContextImpl.getNetwork());
            userProfile.setDcid(userContextImpl.getDcid());
        }
        if (deviceContextT != null) {
            if (Utils.k0(deviceContextT.getDeviceToken())) {
                deviceId = deviceContextT.getDeviceId();
            } else {
                DeviceContext parentDeviceContext = deviceContextT.getParentDeviceContext();
                if (parentDeviceContext != null && Utils.k0(parentDeviceContext.getDeviceToken())) {
                    deviceId = parentDeviceContext.getDeviceId();
                }
            }
            userProfile.setDeviceId(deviceId);
        }
        return userProfile;
    }

    private ProfileContext d(IOTRequest iOTRequest) {
        UserProfile userProfileC = c(iOTRequest);
        UserProfile userProfileA = a(iOTRequest);
        UserProfile userProfileB = b(iOTRequest);
        if (userProfileC == null && userProfileA == null && userProfileB == null) {
            return null;
        }
        return ProfileContext.a().d(userProfileC).a(userProfileA).c(userProfileB).b();
    }

    private ProfileContext e() {
        UserProfile userProfile = new UserProfile();
        userProfile.setAuthenticated(false);
        return ProfileContext.a().d(userProfile).b();
    }

    @Override // com.tplinkra.iot.profile.ProfileManager
    public ProfileContext get(IOTRequest iOTRequest) {
        ProfileContext profileContextD = d(iOTRequest);
        if (profileContextD == null) {
            return e();
        }
        iOTRequest.setProfile(profileContextD);
        return profileContextD;
    }
}
