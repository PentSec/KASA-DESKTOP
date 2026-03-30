package com.tplinkra.iot.authentication;

import com.tplinkra.iot.ErrorCodeProvider;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class AuthenticationErrors implements ErrorCodeProvider {
    public static int ERR_ACCOUNT_NOT_FOUND = -99101;
    public static int ERR_BACKEND_DATABASE_UNAVAILABLE = -99103;
    public static int ERR_CLOUD_SERVICES_CLIENT_NOT_FOUND = -99102;
    private static Map<Integer, String> errorMessages;

    static {
        HashMap map = new HashMap();
        errorMessages = map;
        map.put(Integer.valueOf(ERR_ACCOUNT_NOT_FOUND), "Account not found");
        errorMessages.put(Integer.valueOf(ERR_CLOUD_SERVICES_CLIENT_NOT_FOUND), "Cloud Services Client not found");
        errorMessages.put(Integer.valueOf(ERR_BACKEND_DATABASE_UNAVAILABLE), "Backend service unavailable");
    }

    public static String getMessage(int i11) {
        return errorMessages.get(Integer.valueOf(i11));
    }
}
