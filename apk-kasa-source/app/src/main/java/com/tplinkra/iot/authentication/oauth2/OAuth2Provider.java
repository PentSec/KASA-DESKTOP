package com.tplinkra.iot.authentication.oauth2;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.Service;
import com.tplinkra.iot.authentication.model.AccessToken;
import com.tplinkra.iot.authentication.model.AppToAppLinking;
import com.tplinkra.iot.authentication.model.Integration;
import com.tplinkra.iot.profile.UserProfile;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public interface OAuth2Provider {
    AccessToken getAccessToken(IOTRequest iOTRequest, String str, List<Service> list);

    String getAccessTokenUrl(IOTRequest iOTRequest, List<Service> list);

    AppToAppLinking getAppToAppLinkingUrl(IOTRequest iOTRequest, String str);

    String getAuthorizationUrl(IOTRequest iOTRequest, String str, String str2);

    String getClientId(IOTRequest iOTRequest);

    String getClientSecret(IOTRequest iOTRequest);

    List<String> getConfiguredPermissions(IOTRequest iOTRequest);

    String getRedirectUrl(IOTRequest iOTRequest);

    UserProfile getUserProfile(IOTRequest iOTRequest, String str);

    UserProfile getUserProfile(IOTRequest iOTRequest, String str, String str2);

    boolean isAuthorized(IOTRequest iOTRequest, String str, String str2);

    List<String> listAuthorizedPermissions(IOTRequest iOTRequest, String str, String str2);

    AccessToken renewAccessToken(IOTRequest iOTRequest, Integration integration);
}
