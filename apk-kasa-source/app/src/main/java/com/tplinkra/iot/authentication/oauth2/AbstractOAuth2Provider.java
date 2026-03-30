package com.tplinkra.iot.authentication.oauth2;

import com.google.gson.j;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.Service;
import com.tplinkra.iot.authentication.exceptions.AuthenticationException;
import com.tplinkra.iot.authentication.model.AccessToken;
import com.tplinkra.iot.authentication.model.AppToAppLinking;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.config.IntegrationClient;
import com.tplinkra.iot.messagebroker.MessageBroker;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.common.FormBuilder;
import com.tplinkra.network.common.URLBuilder;
import com.tplinkra.network.transport.http.HttpClient;
import io.netty.handler.codec.http.HttpHeaders;
import java.util.Calendar;
import java.util.Iterator;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public abstract class AbstractOAuth2Provider implements OAuth2Provider {
    private static final SDKLogger logger = SDKLogger.v(AbstractOAuth2Provider.class);
    protected IntegrationClient integrationClientConfig;
    private MessageBroker messageBroker;

    public AbstractOAuth2Provider(MessageBroker messageBroker) {
        this.messageBroker = messageBroker;
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public AccessToken getAccessToken(IOTRequest iOTRequest, String str, List<Service> list) {
        HttpClient httpClient = new HttpClient(iOTRequest.getRequestId(), getAccessTokenUrl(iOTRequest, list));
        httpClient.setTestContext(IOTUtils.F(iOTRequest));
        httpClient.setContentType(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
        FormBuilder formBuilder = new FormBuilder();
        formBuilder.a("code", str);
        formBuilder.a("client_id", getClientId(iOTRequest));
        formBuilder.a("client_secret", getClientSecret(iOTRequest));
        formBuilder.a("redirect_uri", getRedirectUrl(iOTRequest));
        formBuilder.a("grant_type", "authorization_code");
        httpClient.setRequest(formBuilder.b());
        j jVarS0 = Utils.s0(httpClient.i().getData());
        if (!Utils.h0(Utils.W(jVarS0, "error"))) {
            throw new AuthenticationException(Integer.valueOf(ErrorConstants.AUTH_EXTERNAL_NETWORK_ACCESS_TOKEN_ERROR), Utils.W(jVarS0, "error_description"));
        }
        AccessToken accessToken = new AccessToken();
        accessToken.setAccessToken(Utils.W(jVarS0, "access_token"));
        accessToken.setRefreshToken(Utils.W(jVarS0, "refresh_token"));
        Integer numU = Utils.U(jVarS0, "expires_in");
        if (numU != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, numU.intValue());
            accessToken.setExpiresOn(calendar.getTime());
        }
        return accessToken;
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public String getAccessTokenUrl(IOTRequest iOTRequest, List<Service> list) {
        return this.integrationClientConfig.getAccessTokenUrl();
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public AppToAppLinking getAppToAppLinkingUrl(IOTRequest iOTRequest, String str) {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public String getAuthorizationUrl(IOTRequest iOTRequest, String str, String str2) {
        URLBuilder uRLBuilder = new URLBuilder(this.integrationClientConfig.getAuthorizationUrl());
        uRLBuilder.a("response_type", "code");
        uRLBuilder.a("client_id", getClientId(iOTRequest));
        uRLBuilder.a("redirect_uri", getRedirectUrl(iOTRequest));
        List<String> configuredPermissions = getConfiguredPermissions(iOTRequest);
        if (configuredPermissions != null && configuredPermissions.size() > 0) {
            StringBuilder sb2 = new StringBuilder();
            Iterator<String> it = configuredPermissions.iterator();
            while (it.hasNext()) {
                sb2.append(it.next());
                sb2.append(SSLClient.WHITE_SPACE);
            }
            uRLBuilder.a("scope", sb2.toString());
        }
        uRLBuilder.a("access_type", "offline");
        if (!Utils.h0(str)) {
            uRLBuilder.a(DefaultStatesBean.KEY_STATE, str);
        }
        if (!Utils.h0(str2)) {
            uRLBuilder.a("login_hint", Utils.v0(str2));
        }
        uRLBuilder.a("prompt", "consent");
        uRLBuilder.a("include_granted_scopes", "true");
        return uRLBuilder.toString();
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public String getClientId(IOTRequest iOTRequest) {
        return this.integrationClientConfig.getPublicKey();
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public String getClientSecret(IOTRequest iOTRequest) {
        return this.integrationClientConfig.getSecretKey();
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public List<String> getConfiguredPermissions(IOTRequest iOTRequest) {
        if (this.integrationClientConfig.getPermissions() == null) {
            return null;
        }
        return this.integrationClientConfig.getPermissions().getPermission();
    }

    public abstract String getNetwork();

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public String getRedirectUrl(IOTRequest iOTRequest) {
        return this.integrationClientConfig.getRedirectUrl();
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public boolean isAuthorized(IOTRequest iOTRequest, String str, String str2) {
        return false;
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public List<String> listAuthorizedPermissions(IOTRequest iOTRequest, String str, String str2) {
        return null;
    }

    @Override // com.tplinkra.iot.authentication.oauth2.OAuth2Provider
    public AccessToken renewAccessToken(IOTRequest iOTRequest, Integration integration) {
        String refreshToken = integration.getRefreshToken();
        HttpClient httpClient = new HttpClient(iOTRequest.getRequestId(), getAccessTokenUrl(iOTRequest, integration.getServices()));
        httpClient.setTestContext(IOTUtils.F(iOTRequest));
        httpClient.setContentType(HttpHeaders.Values.APPLICATION_X_WWW_FORM_URLENCODED);
        FormBuilder formBuilder = new FormBuilder();
        formBuilder.a("refresh_token", refreshToken);
        formBuilder.a("client_id", getClientId(iOTRequest));
        formBuilder.a("client_secret", getClientSecret(iOTRequest));
        formBuilder.a("grant_type", "refresh_token");
        httpClient.setRequest(formBuilder.b());
        j jVarS0 = Utils.s0(httpClient.i().getData());
        String strW = Utils.W(jVarS0, "error");
        String strW2 = Utils.W(jVarS0, "error_description");
        if (!Utils.h0(strW)) {
            throw new AuthenticationException(Integer.valueOf(ErrorConstants.AUTH_EXTERNAL_NETWORK_ACCESS_TOKEN_ERROR), strW2);
        }
        AccessToken accessToken = new AccessToken();
        accessToken.setAccessToken(Utils.W(jVarS0, "access_token"));
        Integer numU = Utils.U(jVarS0, "expires_in");
        if (numU != null) {
            Calendar calendar = Calendar.getInstance();
            calendar.add(13, numU.intValue());
            accessToken.setExpiresOn(calendar.getTime());
        }
        return accessToken;
    }
}
