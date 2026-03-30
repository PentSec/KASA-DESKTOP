package td0;

import android.os.Build;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplink.libtpmediastatistics.SSLClient;
import com.tplinkra.common.exceptions.IOTRuntimeException;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.App;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.UserDevice;
import com.tplinkra.iot.common.Request;
import com.tplinkra.iot.config.Configuration;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.util.IOTUtils;
import com.tplinkra.network.response.ResponseHandler;
import java.util.List;

/* JADX INFO: compiled from: IOTUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class c {
    @Nullable
    public static String a(@Nullable IOTResponse iOTResponse) {
        try {
            b(iOTResponse);
            return null;
        } catch (Exception e11) {
            if (!(e11 instanceof IOTRuntimeException)) {
                return r.d(e11);
            }
            return "errorCode: " + ((IOTRuntimeException) e11).getErrorCode() + "\n" + r.d(e11);
        }
    }

    public static void b(IOTResponse iOTResponse) {
        IOTUtils.a(iOTResponse);
    }

    public static boolean c(IOTResponse iOTResponse, Class cls) {
        return (iOTResponse == null || iOTResponse.getData() == null || !cls.isInstance(iOTResponse.getData())) ? false : true;
    }

    public static String d(String str) {
        if (str == null) {
            return null;
        }
        return str.matches(".*\\(.*\\)$") ? str.substring(0, str.indexOf("(")) : str;
    }

    public static String e(String str) {
        return TextUtils.isEmpty(str) ? str : str.replace(SSLClient.COLON, "").replace("-", "").toLowerCase().trim();
    }

    public static void f(IOTResponse iOTResponse, ResponseHandler responseHandler) {
        if (responseHandler == null || iOTResponse == null) {
            return;
        }
        responseHandler.handle(iOTResponse);
    }

    public static App g(zd0.c cVar) {
        com.tplink.common.b bVarA = qd0.a.a();
        App app = new App();
        app.setAppName("Kasa_Android");
        app.setAppType(bVarA.a());
        app.setAppVersion(cVar.f());
        app.setAppClientId(Configuration.getConfig().getDatabase().getReadWriteConnection().getLocation());
        return app;
    }

    public static DeviceContext h(AppManager appManager, String str) {
        if (TextUtils.isEmpty(str)) {
            return new DeviceContextImpl();
        }
        List<DeviceContext> savedDevices = appManager.getSavedDevices();
        if (savedDevices == null) {
            return new DeviceContextImpl();
        }
        for (DeviceContext deviceContext : savedDevices) {
            if (str.equals(deviceContext.getDeviceId())) {
                return deviceContext;
            }
        }
        return new DeviceContextImpl();
    }

    public static IOTContext i(zd0.a aVar, DeviceContext deviceContext) {
        return ContextFactory.b(o(aVar), deviceContext);
    }

    public static String j(IOTResponse iOTResponse) {
        return (iOTResponse == null || TextUtils.isEmpty(iOTResponse.getMsg())) ? "" : iOTResponse.getMsg();
    }

    public static String k(IOTResponse iOTResponse) {
        return (iOTResponse == null || iOTResponse.getException() == null || TextUtils.isEmpty(iOTResponse.getException().getMessage())) ? "" : iOTResponse.getException().getMessage();
    }

    public static IOTRequest l(IOTContext iOTContext, Request request) {
        return new IOTRequest(iOTContext, request);
    }

    @Nullable
    public static SmartDevice m(IOTRequest iOTRequest, DeviceContext deviceContext) {
        return r(deviceContext, iOTRequest);
    }

    @Deprecated
    public static SmartDevice n(String str, String str2) {
        try {
            return DeviceFactory.resolve(str, str2);
        } catch (UnknownDeviceException e11) {
            r.b("IOTUtils", e11.getMessage());
            return null;
        }
    }

    public static UserContext o(zd0.a aVar) {
        UserContextImpl userContextImpl = new UserContextImpl(aVar.E(), aVar.Y(), null);
        userContextImpl.setAppServerUrl(aVar.u());
        String strI = aVar.I();
        if (!TextUtils.isEmpty(strI)) {
            userContextImpl.setTerminalId(strI);
            App app = new App();
            app.setAppType(qd0.a.a().a());
            app.setAppClientId(Configuration.getConfig().getIot().getIotCloud().getClientId());
            userContextImpl.setApp(app);
        }
        return userContextImpl;
    }

    public static UserDevice p() {
        UserDevice userDevice = new UserDevice();
        userDevice.setManufacturer(Build.MANUFACTURER);
        userDevice.setModel(Build.MODEL);
        userDevice.setOsVersion("Android " + Build.VERSION.RELEASE);
        return userDevice;
    }

    public static boolean q(IOTResponse iOTResponse) {
        return iOTResponse != null && iOTResponse.getStatus() == IOTResponseStatus.SUCCESS;
    }

    @Nullable
    public static SmartDevice r(DeviceContext deviceContext, IOTRequest iOTRequest) {
        try {
            return DeviceFactory.resolve(iOTRequest, deviceContext);
        } catch (Exception e11) {
            r.c("IOTUtils", "Failed to resolve device", e11);
            return null;
        }
    }

    public static String s(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strReplaceAll = str.replace(SSLClient.COLON, "").replace("-", "").replaceAll("(.{2})", "$0:");
        if (strReplaceAll.endsWith(SSLClient.COLON)) {
            strReplaceAll = strReplaceAll.substring(0, strReplaceAll.length() - 1);
        }
        return strReplaceAll.toUpperCase().trim();
    }

    public static String t(String str) {
        if (str == null) {
            return null;
        }
        return str.contains("(") ? str.substring(0, str.indexOf("(")).trim() : str;
    }

    @Nullable
    public static String u(String str) {
        int iIndexOf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        String strD = d(str.trim().toUpperCase());
        return (!strD.matches(".*\\.V.*") || (iIndexOf = str.indexOf(".")) == -1) ? strD : str.substring(0, iIndexOf);
    }
}
