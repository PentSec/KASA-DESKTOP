package com.tplinkra.iot.factory;

import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.UserDevice;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: loaded from: classes7.dex */
public class ContextFactory {
    public static IOTContext a(IOTContext iOTContext, boolean z11) {
        return b(iOTContext.getUserContext(), ((DeviceContextImpl) iOTContext.getDeviceContext().m129clone()).setIsLocal(Boolean.valueOf(z11)));
    }

    public static IOTContext b(UserContext userContext, DeviceContext deviceContext) {
        return new IOTContextImpl(userContext, deviceContext);
    }

    public static UserContext c(String str, String str2, UserDevice userDevice) {
        return new UserContextImpl(str, str2, userDevice);
    }
}
