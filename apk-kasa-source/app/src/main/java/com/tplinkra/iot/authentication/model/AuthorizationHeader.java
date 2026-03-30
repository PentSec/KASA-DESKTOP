package com.tplinkra.iot.authentication.model;

import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.iot.authentication.AuthenticationUtils;

/* JADX INFO: loaded from: classes7.dex */
public class AuthorizationHeader {
    private String clientId;
    private String clientSecret;
    private String token;
    private String type;

    public static AuthorizationHeader build(String str) {
        if (Utils.h0(str)) {
            return null;
        }
        String strTrim = str.trim();
        AuthorizationHeader authorizationHeader = new AuthorizationHeader();
        String type = AuthenticationUtils.getType(strTrim);
        if (type == null) {
            return null;
        }
        authorizationHeader.setType(type);
        if (type.equals(AuthenticationConstants.AUTHORIZATION_TYPE_BASIC)) {
            String[] basicAuthorization = AuthenticationUtils.parseBasicAuthorization(strTrim);
            if (basicAuthorization == null) {
                return null;
            }
            String str2 = basicAuthorization[0];
            String str3 = basicAuthorization[1];
            authorizationHeader.setClientId(str2);
            authorizationHeader.setClientSecret(str3);
        } else if (type.equals(AuthenticationConstants.AUTHORIZATION_TYPE_BEARER)) {
            String bearerAuthorization = AuthenticationUtils.parseBearerAuthorization(strTrim);
            if (Utils.h0(bearerAuthorization)) {
                return null;
            }
            authorizationHeader.setToken(bearerAuthorization);
        }
        return authorizationHeader;
    }

    public String getClientId() {
        return this.clientId;
    }

    public String getClientSecret() {
        return this.clientSecret;
    }

    public String getToken() {
        return this.token;
    }

    public String getType() {
        return this.type;
    }

    public void setClientId(String str) {
        this.clientId = str;
    }

    public void setClientSecret(String str) {
        this.clientSecret = str;
    }

    public void setToken(String str) {
        this.token = str;
    }

    public void setType(String str) {
        this.type = str;
    }
}
