package com.tplinkra.iot.devices.common;

import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import java.util.Collections;
import java.util.List;

/* JADX INFO: loaded from: classes7.dex */
public class DeviceCipherHelper {
    private static final SDKLogger logger = SDKLogger.v(DeviceCipherHelper.class);

    /* JADX INFO: renamed from: com.tplinkra.iot.devices.common.DeviceCipherHelper$1, reason: invalid class name */
    static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$tplinkra$iot$devices$common$DeviceCipherType;

        static {
            int[] iArr = new int[DeviceCipherType.values().length];
            $SwitchMap$com$tplinkra$iot$devices$common$DeviceCipherType = iArr;
            try {
                iArr[DeviceCipherType.BASE64.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$tplinkra$iot$devices$common$DeviceCipherType[DeviceCipherType.MD5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    private String encodeBase64AuthorizationHeaderCredentials(String str, String str2) {
        return Utils.m(str + SSLClient.COLON + str2);
    }

    public String getBasicAuthorizationHeaderCredentials(String str, String str2, DeviceCipher deviceCipher, boolean z11) {
        DeviceCipherType deviceCipherTypeResolveCipherType = resolveCipherType(deviceCipher);
        if (deviceCipherTypeResolveCipherType != DeviceCipherType.BASE64 || z11) {
            str2 = secureContent(str2, deviceCipherTypeResolveCipherType);
        }
        String strEncodeBase64AuthorizationHeaderCredentials = encodeBase64AuthorizationHeaderCredentials(str, str2);
        logger.k("AHeader: " + strEncodeBase64AuthorizationHeaderCredentials);
        return strEncodeBase64AuthorizationHeaderCredentials;
    }

    public boolean isDeviceCipherTypeDefined(DeviceCipher deviceCipher) {
        List<DeviceCipherType> supportedCipherTypes;
        if (deviceCipher == null || (supportedCipherTypes = deviceCipher.getSupportedCipherTypes()) == null) {
            return false;
        }
        return !supportedCipherTypes.isEmpty();
    }

    public DeviceCipherType resolveCipherType(DeviceCipher deviceCipher) {
        if (deviceCipher == null) {
            return DeviceCipherType.BASE64;
        }
        List<DeviceCipherType> supportedCipherTypes = deviceCipher.getSupportedCipherTypes();
        if (supportedCipherTypes == null) {
            return DeviceCipherType.BASE64;
        }
        if (supportedCipherTypes.isEmpty()) {
            return DeviceCipherType.BASE64;
        }
        Collections.sort(supportedCipherTypes, Collections.reverseOrder());
        return supportedCipherTypes.get(0);
    }

    public String secureContent(String str, DeviceCipherType deviceCipherType) {
        int i11 = AnonymousClass1.$SwitchMap$com$tplinkra$iot$devices$common$DeviceCipherType[deviceCipherType.ordinal()];
        return i11 != 1 ? i11 != 2 ? Utils.m(str) : Utils.Y(str) : Utils.m(str);
    }

    public String secureContent(String str, DeviceCipher deviceCipher) {
        return secureContent(str, resolveCipherType(deviceCipher));
    }

    public String getBasicAuthorizationHeaderCredentials(String str, String str2, DeviceCipher deviceCipher) {
        return getBasicAuthorizationHeaderCredentials(str, str2, deviceCipher, false);
    }
}
