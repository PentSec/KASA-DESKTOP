package com.tplink.hellotp.features.onboarding.wifisetup;

import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.UserContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: WifiSetupPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<Object> implements a<Object> {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f19753f = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    protected SmartDevice f19754b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected DeviceContext f19755c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected UserContext f19756d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected IOTContext f19757e;

    public b(DeviceContext deviceContext, UserContext userContext) {
        this.f19755c = deviceContext;
        this.f19756d = userContext;
        if (deviceContext != null) {
            try {
                this.f19754b = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
                this.f19757e = ContextFactory.b(userContext, deviceContext);
                if (td0.b.J(deviceContext)) {
                    ((UserContextImpl) this.f19757e.getUserContext()).setEmail("kasa@tp-link.net");
                }
            } catch (UnknownDeviceException unused) {
                r.b(f19753f, " UnknownDeviceException");
            }
        }
    }
}
