package com.tplinkra.iot.authentication;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.authentication.impl.AccessTokenRequest;
import com.tplinkra.iot.authentication.impl.AuthRequest;
import com.tplinkra.iot.authentication.impl.GetAccountInfoRequest;
import com.tplinkra.iot.authentication.model.Account;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.device.impl.RefreshDeviceTokenRequest;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.security.TokenType;

/* JADX INFO: loaded from: classes7.dex */
public class AuthenticationUtils {

    /* JADX INFO: renamed from: com.tplinkra.iot.authentication.AuthenticationUtils$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$security$TokenType;

        static {
            int[] iArr = new int[TokenType.values().length];
            $SwitchMap$com$tplinkra$security$TokenType = iArr;
            try {
                iArr[TokenType.AppServerToken.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.DeviceIotToken.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.DeviceRefreshIotToken.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.DeviceJwtToken.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.DeviceRefreshJwtToken.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.ClientIdAndSecret.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.AdminIotToken.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.AdminJwtToken.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.VideoSharingJwtToken.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                $SwitchMap$com$tplinkra$security$TokenType[TokenType.NewsletterSubscriberJwtToken.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    public static UserContextImpl buildAdminCredentialsFromConfig() {
        String clientId = Configuration.getConfig().getIot().getIotCloud().getClientId();
        String secretKey = Configuration.getConfig().getIot().getIotCloud().getSecretKey();
        if (Utils.f0(clientId, secretKey)) {
            return null;
        }
        return UserContextImpl.builder().clientId(clientId).clientSecret(secretKey).role("admin").build();
    }

    public static Account convert(UserContext userContext) {
        if (userContext == null) {
            return null;
        }
        Account account = new Account();
        account.setId(userContext.getAccountId());
        account.setUid(userContext.getUid());
        account.setEmail(userContext.getEmail());
        account.setRegion(userContext.getRegion());
        account.setLocale(userContext.getLocale());
        account.setCountry(userContext.getCountryCode());
        account.setWhitelistStatus(userContext.getWhitelistStatus());
        account.setWhitelistRoles(userContext.getWhitelistRoles());
        account.setToken(userContext.getAccountToken());
        account.setDcid(userContext.getDcid());
        return account;
    }

    public static String generateDeviceAccessToken() {
        return Utils.H("dtk");
    }

    public static String generateDeviceRefreshToken() {
        return Utils.H("drtk");
    }

    public static Long getAccountId(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        Long accountIdFromAccountInfoRequest = getAccountIdFromAccountInfoRequest(iOTRequest);
        return accountIdFromAccountInfoRequest != null ? accountIdFromAccountInfoRequest : IOTUtils.f(iOTRequest);
    }

    private static Long getAccountIdFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getId();
        }
        return null;
    }

    public static String getAccountOrDeviceToken(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String strH = IOTUtils.h(iOTRequest);
        if (!Utils.h0(strH)) {
            return strH;
        }
        String strV = IOTUtils.v(iOTRequest);
        if (!Utils.h0(strV)) {
            return strV;
        }
        String strD = IOTUtils.D(iOTRequest);
        if (Utils.h0(strD)) {
            return null;
        }
        return strD;
    }

    public static String getAnyToken(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String tokenFromAccountInfoRequest = getTokenFromAccountInfoRequest(iOTRequest);
        if (!Utils.h0(tokenFromAccountInfoRequest)) {
            return tokenFromAccountInfoRequest;
        }
        String tokenFromAuthRequest = getTokenFromAuthRequest(iOTRequest);
        if (!Utils.h0(tokenFromAuthRequest)) {
            return tokenFromAuthRequest;
        }
        String accountOrDeviceToken = getAccountOrDeviceToken(iOTRequest);
        if (!Utils.h0(accountOrDeviceToken)) {
            return accountOrDeviceToken;
        }
        String strM = IOTUtils.m(iOTRequest);
        if (Utils.h0(strM)) {
            return null;
        }
        return strM;
    }

    public static String getAppType(Short sh2, String str) {
        String appType = Configuration.getConfig().getTplinkAppServer().getAppType();
        if (sh2 == null || sh2.shortValue() < 1) {
            return appType;
        }
        return appType + "-" + str;
    }

    public static String getDcid(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String dcidFromAccountInfoRequest = getDcidFromAccountInfoRequest(iOTRequest);
        return dcidFromAccountInfoRequest != null ? dcidFromAccountInfoRequest : IOTUtils.s(iOTRequest);
    }

    private static String getDcidFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getDcid();
        }
        return null;
    }

    public static String getDeviceId(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String deviceIdFromAccountInfoRequest = getDeviceIdFromAccountInfoRequest(iOTRequest);
        return !Utils.h0(deviceIdFromAccountInfoRequest) ? deviceIdFromAccountInfoRequest : IOTUtils.u(iOTRequest);
    }

    private static String getDeviceIdFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getDeviceId();
        }
        return null;
    }

    public static String getEmail(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        String emailFromAccountInfoRequest = getEmailFromAccountInfoRequest(iOTRequest);
        return !Utils.h0(emailFromAccountInfoRequest) ? emailFromAccountInfoRequest : IOTUtils.w(iOTRequest);
    }

    private static String getEmailFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getEmail();
        }
        return null;
    }

    public static ExternalNetwork getNetwork(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        ExternalNetwork networkFromAccountInfoRequest = getNetworkFromAccountInfoRequest(iOTRequest);
        return networkFromAccountInfoRequest != null ? networkFromAccountInfoRequest : IOTUtils.z(iOTRequest);
    }

    private static ExternalNetwork getNetworkFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getNetwork();
        }
        return null;
    }

    public static String getTerminalUUID(String str) {
        return Configuration.getConfig().getTplinkAppServer().getTerminalUUID() + "-" + str;
    }

    private static String getTokenFromAccountInfoRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            return ((GetAccountInfoRequest) iOTRequest.getData()).getToken();
        }
        return null;
    }

    private static String getTokenFromAuthRequest(IOTRequest iOTRequest) {
        if (iOTRequest.getData() instanceof AuthRequest) {
            return ((AuthRequest) iOTRequest.getData()).getToken();
        }
        return null;
    }

    public static String getType(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        if (str.toLowerCase().startsWith("bearer")) {
            return AuthenticationConstants.AUTHORIZATION_TYPE_BEARER;
        }
        if (str.toLowerCase().startsWith("basic")) {
            return AuthenticationConstants.AUTHORIZATION_TYPE_BASIC;
        }
        return null;
    }

    public static boolean isAdminIotToken(String str) {
        return Utils.k0(str) && (str.startsWith("TTK_") || str.startsWith("TRTK_") || str.startsWith("ttk.") || str.startsWith("trtk."));
    }

    public static boolean isAdminIotTokenInRightPlace(IOTRequest iOTRequest) {
        return !Utils.h0(IOTUtils.m(iOTRequest));
    }

    public static boolean isAdminJwtToken(String str) {
        return Utils.k0(str) && str.startsWith("admin.jwt:");
    }

    public static boolean isAdminJwtTokenInRightPlace(IOTRequest iOTRequest) {
        return isAdminIotTokenInRightPlace(iOTRequest);
    }

    public static boolean isAdminToken(String str) {
        return isAdminIotToken(str) || isAdminJwtToken(str);
    }

    public static boolean isAppServerToken(String str) {
        return (Utils.h0(str) || isIotDeviceToken(str) || isAdminIotToken(str) || isJwtToken(str) || isAdminJwtToken(str) || str.length() > 64) ? false : true;
    }

    public static boolean isAppServerTokenInRightPlace(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return false;
        }
        String strH = IOTUtils.h(iOTRequest);
        if (!Utils.h0(strH)) {
            return true;
        }
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            strH = ((GetAccountInfoRequest) iOTRequest.getData()).getToken();
        }
        if (iOTRequest.getData() instanceof AuthRequest) {
            strH = ((AuthRequest) iOTRequest.getData()).getToken();
        }
        return !Utils.h0(strH);
    }

    public static boolean isClientIdAndSecretInRightPlace(IOTRequest iOTRequest) {
        return IOTUtils.n(iOTRequest) != null;
    }

    public static boolean isDeviceIotTokenInRightPlace(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return false;
        }
        if (!Utils.h0(IOTUtils.v(iOTRequest))) {
            return true;
        }
        String strD = IOTUtils.D(iOTRequest);
        if (!Utils.h0(strD)) {
            return true;
        }
        if (iOTRequest.getData() instanceof GetAccountInfoRequest) {
            strD = ((GetAccountInfoRequest) iOTRequest.getData()).getToken();
        }
        return !Utils.h0(strD);
    }

    public static boolean isDeviceJwtTokenInRightPlace(IOTRequest iOTRequest) {
        return isDeviceIotTokenInRightPlace(iOTRequest);
    }

    public static boolean isDeviceRefreshIotTokenInRightPlace(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return false;
        }
        if (iOTRequest.getData() instanceof RefreshDeviceTokenRequest) {
            return !Utils.h0(((RefreshDeviceTokenRequest) iOTRequest.getData()).getRefreshToken());
        }
        if (iOTRequest.getData() instanceof AccessTokenRequest) {
            return !Utils.h0(((AccessTokenRequest) iOTRequest.getData()).getRefreshToken());
        }
        return false;
    }

    public static boolean isDeviceRefreshJwtTokenInRightPlace(IOTRequest iOTRequest) {
        return isDeviceRefreshIotTokenInRightPlace(iOTRequest);
    }

    public static boolean isIotDeviceAccessToken(String str) {
        return isIotDeviceToken(str) && (str.startsWith("dtk.") || str.startsWith("DTK_"));
    }

    public static boolean isIotDeviceRefreshToken(String str) {
        return isIotDeviceToken(str) && (str.startsWith("drtk.") || str.startsWith("DRTK_"));
    }

    public static boolean isIotDeviceToken(String str) {
        return Utils.k0(str) && (str.startsWith("DTK_") || str.startsWith("DRTK_") || str.startsWith("dtk.") || str.startsWith("drtk."));
    }

    public static boolean isJwtToken(String str) {
        return Utils.k0(str) && str.startsWith("jwt:");
    }

    public static boolean isNewsletterSubscriberJwtJwtTokenInRightPlace(IOTRequest iOTRequest) {
        return isAppServerTokenInRightPlace(iOTRequest);
    }

    public static boolean isTokenInTheRightPlace(IOTRequest iOTRequest, TokenType tokenType) {
        if (tokenType == null) {
            return true;
        }
        switch (AnonymousClass1.$SwitchMap$com$tplinkra$security$TokenType[tokenType.ordinal()]) {
            case 1:
                return isAppServerTokenInRightPlace(iOTRequest);
            case 2:
                return isDeviceIotTokenInRightPlace(iOTRequest);
            case 3:
                return isDeviceRefreshIotTokenInRightPlace(iOTRequest);
            case 4:
                return isDeviceJwtTokenInRightPlace(iOTRequest);
            case 5:
                return isDeviceRefreshJwtTokenInRightPlace(iOTRequest);
            case 6:
                return isClientIdAndSecretInRightPlace(iOTRequest);
            case 7:
                return isAdminIotTokenInRightPlace(iOTRequest);
            case 8:
                return isAdminJwtTokenInRightPlace(iOTRequest);
            case 9:
                return isVideoSharingJwtTokenInRightPlace(iOTRequest);
            case 10:
                return isNewsletterSubscriberJwtJwtTokenInRightPlace(iOTRequest);
            default:
                return false;
        }
    }

    public static boolean isVideoSharingJwtTokenInRightPlace(IOTRequest iOTRequest) {
        return isAppServerTokenInRightPlace(iOTRequest);
    }

    public static void merge(UserContextImpl userContextImpl, Account account) {
        if (account == null) {
            return;
        }
        if (userContextImpl == null) {
            userContextImpl = new UserContextImpl();
        }
        userContextImpl.setEmail(account.getEmail());
        userContextImpl.setCountryCode(account.getCountry());
        userContextImpl.setLocale(account.getLocale());
        userContextImpl.setRegion(account.getRegion());
        userContextImpl.setAccountId(account.getId());
        userContextImpl.setAccountToken(account.getToken());
        userContextImpl.setUid(account.getUid());
        userContextImpl.setWhitelistStatus(account.getWhitelistStatus());
        userContextImpl.setWhitelistRoles(account.getWhitelistRoles());
        userContextImpl.setDcid(account.getDcid());
    }

    public static String[] parseBasicAuthorization(String str) {
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        if (strArrSplit.length < 2) {
            return null;
        }
        String strL = Utils.l(strArrSplit[1]);
        if (Utils.h0(strL)) {
            return null;
        }
        String[] strArrSplit2 = strL.split(SSLClient.COLON);
        if (strArrSplit2.length < 2) {
            return null;
        }
        return strArrSplit2;
    }

    public static String parseBearerAuthorization(String str) {
        String[] strArrSplit = str.split(SSLClient.WHITE_SPACE);
        if (strArrSplit.length < 2) {
            return null;
        }
        String str2 = strArrSplit[1];
        if (Utils.h0(str2)) {
            return null;
        }
        return str2;
    }

    public static String sanitizeAdminJwtToken(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return isAdminJwtToken(str) ? str.replaceFirst("admin\\.jwt:", "") : str;
    }

    public static String sanitizeJwtToken(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        return isJwtToken(str) ? str.replaceFirst("jwt:", "") : str;
    }

    public static UserContextImpl convert(Account account) {
        if (account == null) {
            return null;
        }
        UserContextImpl userContextImpl = new UserContextImpl();
        merge(userContextImpl, account);
        return userContextImpl;
    }
}
