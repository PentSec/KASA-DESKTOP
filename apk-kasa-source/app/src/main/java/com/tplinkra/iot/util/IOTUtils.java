package com.tplinkra.iot.util;

import com.google.android.gms.common.internal.ImagesContract;
import com.tplink.libtpinappmessaging.cloud.nbu.bean.iam.AppEnvironment;
import com.tplinkra.common.exceptions.AssertionException;
import com.tplinkra.common.exceptions.ExceptionUtils;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.common.logging.SDKLogger;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.iot.ErrorConstants;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.common.Response;
import com.tplinkra.iot.config.AmazonAWSConfig;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.config.DeepLinkConfig;
import com.tplinkra.iot.config.IOT;
import com.tplinkra.iot.config.SDKConfig;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.Message;
import com.tplinkra.iot.exceptions.GeneralException;
import com.tplinkra.iot.exceptions.IOTException;
import com.tplinkra.iot.networks.ExternalNetwork;
import com.tplinkra.qa.TestContext;
import com.tplinkra.security.ClientIdAndSecretCredentials;

/* JADX INFO: loaded from: classes7.dex */
public class IOTUtils {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private static SDKLogger f72975a = SDKLogger.v(IOTUtils.class);

    public static DeviceContext A(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null || iotContext.getDeviceContext() == null || iotContext.getDeviceContext().getParentDeviceContext() == null) {
            return null;
        }
        return iotContext.getDeviceContext().getParentDeviceContext();
    }

    public static DeviceContext B(IOTRequest iOTRequest) {
        DeviceContext deviceContextT = t(iOTRequest);
        if (deviceContextT == null) {
            return null;
        }
        return deviceContextT.getParentDeviceContext();
    }

    public static String C(IOTRequest iOTRequest) {
        DeviceContext deviceContextA = A(iOTRequest);
        if (deviceContextA == null) {
            return null;
        }
        return deviceContextA.getDeviceId();
    }

    public static String D(IOTRequest iOTRequest) {
        DeviceContext deviceContextB = B(iOTRequest);
        if (deviceContextB == null) {
            return null;
        }
        return deviceContextB.getDeviceToken();
    }

    public static String E(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getTerminalId();
    }

    public static TestContext F(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        return iOTRequest.getTestContext();
    }

    public static Integer G(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        return iOTRequest.getTimeout();
    }

    public static UserContext H(IOTRequest iOTRequest) {
        if (iOTRequest == null || iOTRequest.getIotContext() == null) {
            return null;
        }
        return iOTRequest.getIotContext().getUserContext();
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> I(IOTRequest<REQ> iOTRequest, Exception exc) {
        return J(iOTRequest, exc, false, new int[0]);
    }

    public static <REQ extends Request, RES extends Response> IOTResponse<RES> J(IOTRequest<REQ> iOTRequest, Exception exc, boolean z11, int... iArr) {
        if (exc == null || !K(exc, iArr)) {
            if (z11) {
                f72975a.h(Utils.A(exc), 6);
            } else if (f72975a.y()) {
                f72975a.g(iOTRequest.getRequestId(), 6, exc);
            } else {
                f72975a.f(iOTRequest.getRequestId(), 6, Utils.A(exc));
            }
        }
        return iOTRequest.clone(exc);
    }

    public static boolean K(Exception exc, int... iArr) {
        if (iArr == null) {
            return false;
        }
        for (int i11 : iArr) {
            if (L(exc, i11)) {
                return true;
            }
        }
        return false;
    }

    public static boolean L(Exception exc, int i11) {
        if (exc == null) {
            return false;
        }
        Integer errorCode = exc instanceof IOTRuntimeException ? ((IOTRuntimeException) exc).getErrorCode() : exc instanceof IOTException ? ((IOTException) exc).getErrorCode() : null;
        return errorCode != null && errorCode.intValue() == i11;
    }

    public static boolean M() {
        String environment = getEnvironment();
        if (Utils.h0(environment)) {
            return false;
        }
        return "development".equalsIgnoreCase(environment.trim());
    }

    public static boolean N() {
        String environment = getEnvironment();
        if (Utils.h0(environment)) {
            return false;
        }
        return ImagesContract.LOCAL.equalsIgnoreCase(environment.trim());
    }

    public static boolean O() {
        String environment = getEnvironment();
        if (Utils.h0(environment)) {
            return false;
        }
        return "production".equalsIgnoreCase(environment.trim());
    }

    public static boolean P() {
        String environment = getEnvironment();
        if (Utils.h0(environment)) {
            return false;
        }
        return AppEnvironment.STAGING.equalsIgnoreCase(environment.trim());
    }

    public static boolean Q(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getStatus() == null || iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) ? false : true;
    }

    public static boolean R(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        return (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null || iotContext.getDeviceContext() == null || iotContext.getDeviceContext().getParentDeviceContext() == null) ? false : true;
    }

    public static boolean S(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null || iotContext.getDeviceContext() == null) {
            return false;
        }
        return Utils.O(iotContext.getDeviceContext().isParent(), false);
    }

    public static boolean T(Message message) {
        return (message == null || message.getUser() == null || message.getUser().getWhitelistStatus() == null || message.getUser().getWhitelistStatus().intValue() != 1) ? false : true;
    }

    public static boolean U(Message message, String str) {
        if (!T(message)) {
            return false;
        }
        if (Utils.h0(str)) {
            return true;
        }
        if (message.getUser().getWhitelistRoles() == null) {
            return false;
        }
        return message.getUser().getWhitelistRoles().contains(str.toLowerCase());
    }

    public static IOTRuntimeException V(Exception exc) {
        if (exc instanceof IOTException) {
            IOTException iOTException = (IOTException) exc;
            return new IOTRuntimeException(iOTException.getErrorCode(), iOTException.getMessage());
        }
        if (exc instanceof IOTRuntimeException) {
            return (IOTRuntimeException) exc;
        }
        if (!(exc instanceof AssertionException)) {
            return new GeneralException(exc);
        }
        AssertionException assertionException = (AssertionException) exc;
        return new IOTRuntimeException(assertionException.getErrorCode(), assertionException.getMessage());
    }

    public static IOTRuntimeException W(Exception exc, int i11) {
        if (exc instanceof IOTException) {
            IOTException iOTException = (IOTException) exc;
            return new IOTRuntimeException(iOTException.getErrorCode(), iOTException.getMessage());
        }
        if (exc instanceof IOTRuntimeException) {
            return (IOTRuntimeException) exc;
        }
        if (!(exc instanceof AssertionException)) {
            return new IOTRuntimeException(Integer.valueOf(i11), exc.getMessage());
        }
        AssertionException assertionException = (AssertionException) exc;
        return new IOTRuntimeException(assertionException.getErrorCode(), assertionException.getMessage());
    }

    public static void a(IOTResponse iOTResponse) {
        if (iOTResponse == null) {
            throw new GeneralException("Iot response is null");
        }
        if (iOTResponse.getStatus() != IOTResponseStatus.SUCCESS) {
            if (iOTResponse.getErrorCode() != null) {
                throw new IOTRuntimeException(iOTResponse.getErrorCode(), iOTResponse.getMsg());
            }
            if (iOTResponse.getException() == null) {
                throw new GeneralException("Internal Server Error");
            }
            throw new GeneralException(iOTResponse.getException());
        }
    }

    public static <T> void b(T t11, String str) {
        ExceptionUtils.a(t11, str);
    }

    public static String c(String str) {
        return String.format(getDeepLinkPrefix().concat("%s"), str);
    }

    public static String d() {
        IOT iot = Configuration.getConfig().getIot();
        return (iot == null || iot.getIotCloud() == null || Utils.h0(iot.getIotCloud().getRegion())) ? getCurrentAWSRegion() : Configuration.getConfig().getIot().getIotCloud().getRegion();
    }

    public static void e(int i11, String str) {
        throw new IOTRuntimeException(Integer.valueOf(i11), str);
    }

    public static Long f(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getAccountId();
    }

    public static String g(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getRegion();
    }

    public static String getClientId() {
        SDKConfig config = Configuration.getConfig();
        if (config == null || config.getIot() == null || config.getIot().getIotCloud() == null) {
            return null;
        }
        return config.getIot().getIotCloud().getClientId();
    }

    public static String getClientSecret() {
        SDKConfig config = Configuration.getConfig();
        if (config == null || config.getIot() == null || config.getIot().getIotCloud() == null) {
            return null;
        }
        return config.getIot().getIotCloud().getSecretKey();
    }

    public static String getCurrentAWSRegion() {
        AmazonAWSConfig amazonAWS = Configuration.getConfig().getAmazonAWS();
        b(amazonAWS, "SDKConfig.AmazonAWS");
        return amazonAWS.getRegion();
    }

    public static String getCurrentRegion() {
        return d();
    }

    public static String getDeepLinkPrefix() {
        DeepLinkConfig deepLinkConfig = Configuration.getConfig().getDeepLinkConfig();
        if (deepLinkConfig == null) {
            return "kasa://";
        }
        String prefix = deepLinkConfig.getPrefix();
        return Utils.h0(prefix) ? "kasa://" : prefix;
    }

    public static String getEnvironment() {
        return Configuration.getConfig().getEnvironment().getName();
    }

    public static String getMasterRegion() {
        IOT iot = Configuration.getConfig().getIot();
        b(iot, "SDKConfig.IOT");
        b(iot.getIotCloud(), "SDKConfig.IOT.IotCloud");
        String masterRegion = iot.getIotCloud().getMasterRegion();
        return Utils.h0(masterRegion) ? d() : masterRegion;
    }

    public static String getShortEnvironment() {
        String environment;
        environment = getEnvironment();
        environment.hashCode();
        switch (environment) {
            case "staging":
                return "stg";
            case "development":
                return "dev";
            case "local":
                return "loc";
            case "production":
                return AppEnvironment.DIST;
            default:
                throw new GeneralException("Unrecognized Region: " + environment);
        }
    }

    public static String getShortRegion() {
        String currentRegion = getCurrentRegion();
        if (N()) {
            return currentRegion;
        }
        currentRegion.hashCode();
        switch (currentRegion) {
            case "eu-west-1":
                return "euw1";
            case "ap-southeast-1":
                return "aps1";
            case "us-east-1":
                return "use1";
            default:
                throw new GeneralException("Unrecognized Region: " + currentRegion);
        }
    }

    public static String h(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getAccountToken();
    }

    public static String i(IOTRequest iOTRequest) {
        UserContext userContextL = l(iOTRequest);
        if (userContextL == null) {
            return null;
        }
        return userContextL.getClientId();
    }

    public static ClientIdAndSecretCredentials j(IOTRequest iOTRequest) {
        String strI = i(iOTRequest);
        String strK = k(iOTRequest);
        if (Utils.f0(strI, strK)) {
            return null;
        }
        return ClientIdAndSecretCredentials.a().b(strI).c(strK).a();
    }

    public static String k(IOTRequest iOTRequest) {
        UserContext userContextL = l(iOTRequest);
        if (userContextL == null) {
            return null;
        }
        return userContextL.getClientSecret();
    }

    public static UserContext l(IOTRequest iOTRequest) {
        if (iOTRequest == null || iOTRequest.getIotContext() == null) {
            return null;
        }
        return iOTRequest.getIotContext().getAdminContext();
    }

    public static String m(IOTRequest iOTRequest) {
        UserContext userContextL = l(iOTRequest);
        if (userContextL == null) {
            return null;
        }
        return userContextL.getAccountToken();
    }

    public static ClientIdAndSecretCredentials n(IOTRequest iOTRequest) {
        if (iOTRequest == null) {
            return null;
        }
        ClientIdAndSecretCredentials clientIdAndSecretCredentialsQ = q(iOTRequest);
        if (clientIdAndSecretCredentialsQ != null) {
            return clientIdAndSecretCredentialsQ;
        }
        ClientIdAndSecretCredentials clientIdAndSecretCredentialsJ = j(iOTRequest);
        if (clientIdAndSecretCredentialsJ != null) {
            return clientIdAndSecretCredentialsJ;
        }
        return null;
    }

    public static String o(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        String deviceModel = !Utils.h0(deviceContext.getDeviceModel()) ? deviceContext.getDeviceModel() : deviceContext.getModel();
        if (!Utils.h0(deviceModel)) {
            return deviceModel;
        }
        DeviceContext parentDeviceContext = deviceContext.getParentDeviceContext();
        if (parentDeviceContext == null) {
            return null;
        }
        return o(parentDeviceContext);
    }

    public static String p(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getClientId();
    }

    public static ClientIdAndSecretCredentials q(IOTRequest iOTRequest) {
        String strP = p(iOTRequest);
        String strR = r(iOTRequest);
        if (Utils.f0(strP, strR)) {
            return null;
        }
        return ClientIdAndSecretCredentials.a().b(strP).c(strR).a();
    }

    public static String r(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getClientSecret();
    }

    public static String s(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getDcid();
    }

    public static DeviceContext t(IOTRequest iOTRequest) {
        IOTContextImpl iotContext;
        if (iOTRequest == null || (iotContext = iOTRequest.getIotContext()) == null) {
            return null;
        }
        return iotContext.getDeviceContext();
    }

    public static String u(IOTRequest iOTRequest) {
        DeviceContext deviceContextT = t(iOTRequest);
        if (deviceContextT == null) {
            return null;
        }
        return deviceContextT.getDeviceId();
    }

    public static String v(IOTRequest iOTRequest) {
        DeviceContext deviceContextT = t(iOTRequest);
        if (deviceContextT == null) {
            return null;
        }
        return deviceContextT.getDeviceToken();
    }

    public static String w(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        String email = userContextH.getEmail();
        if (Utils.h0(email)) {
            return null;
        }
        return Utils.v0(email);
    }

    public static Object x(String str) {
        try {
            return Class.forName(str).newInstance();
        } catch (ClassNotFoundException e11) {
            f72975a.m("cannot not find Handler class");
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), e11);
        } catch (IllegalAccessException e12) {
            f72975a.m("cannot not access Handler class");
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), e12);
        } catch (InstantiationException e13) {
            f72975a.m("cannot not instantiate Handler class");
            throw new IOTRuntimeException(Integer.valueOf(ErrorConstants.IOT_GENERAL_EXCEPTION), e13);
        }
    }

    public static String y(String str) {
        return (!Utils.h0(str) && str.contains("n-")) ? str.replace("n-", "") : str;
    }

    public static ExternalNetwork z(IOTRequest iOTRequest) {
        UserContext userContextH = H(iOTRequest);
        if (userContextH == null) {
            return null;
        }
        return userContextH.getNetwork();
    }
}
