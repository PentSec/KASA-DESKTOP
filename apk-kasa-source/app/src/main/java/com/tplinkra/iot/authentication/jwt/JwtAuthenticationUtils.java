package com.tplinkra.iot.authentication.jwt;

import com.google.gson.j;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.authentication.AuthenticationConstants;
import com.tplinkra.security.Credentials;

/* JADX INFO: loaded from: classes7.dex */
public class JwtAuthenticationUtils {
    public static String getRegion(Credentials credentials) {
        j json;
        if (credentials == null || credentials.getJwtToken() == null || credentials.getJwtToken().getPayload() == null || (json = credentials.getJwtToken().getPayload().getJson()) == null) {
            return null;
        }
        String strW = Utils.W(json, AuthenticationConstants.FACET_REGION);
        if (!Utils.h0(strW)) {
            return strW;
        }
        String strW2 = Utils.W(json, "rgn");
        if (Utils.h0(strW2)) {
            return null;
        }
        return strW2;
    }
}
