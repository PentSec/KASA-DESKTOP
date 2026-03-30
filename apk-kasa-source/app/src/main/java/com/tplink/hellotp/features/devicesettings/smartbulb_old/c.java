package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.util.Log;
import com.tplink.hellotp.model.LightPreferredState;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.helpers.AsyncHelper;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetPreferredStateRequest;
import com.tplinkra.iot.devices.common.GetPreferredStateResponse;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.light.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: SBDefaultStatePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.devicesettings.smartbulb_old.b> implements com.tplink.hellotp.features.devicesettings.smartbulb_old.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17159d = "com.tplink.hellotp.features.devicesettings.smartbulb_old.c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7.i f17160b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartBulb f17161c = (SmartBulb) zd0.c.i().b();

    /* JADX INFO: compiled from: SBDefaultStatePresenter.java */
    class a implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f17162a;

        a(AsyncHelper asyncHelper) {
            this.f17162a = asyncHelper;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.f17162a.await();
            if (c.this.f17161c.getLightDefaultBehaviorApp() == null || c.this.f17161c.getLightPreferredState() == null || !c.this.C8()) {
                return;
            }
            c.this.B8().Zf(c.this.f17161c.getLightDefaultBehaviorApp(), c.this.f17161c.getLightDefaultBehaviorPower());
        }
    }

    /* JADX INFO: compiled from: SBDefaultStatePresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f17164c;

        b(AsyncHelper asyncHelper) {
            this.f17164c = asyncHelper;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.b(c.f17159d, "Get default behavior success.");
            GetDefaultBehaviorResponse getDefaultBehaviorResponse = (GetDefaultBehaviorResponse) iOTResponse.getData();
            LightState lightState = LightState.getLightState(getDefaultBehaviorResponse.getSoftOn());
            LightState lightState2 = LightState.getLightState(getDefaultBehaviorResponse.getHardOn());
            c.this.f17161c.setLightDefaultBehaviorApp(lightState);
            c.this.f17161c.setLightDefaultBehaviorPower(lightState2);
            this.f17164c.countDown();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f17159d, "Get default behavior exception: " + iOTResponse.getMsg());
            this.f17164c.countDown();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f17159d, "Get default behavior failed: " + iOTResponse.getMsg());
            this.f17164c.countDown();
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.smartbulb_old.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SBDefaultStatePresenter.java */
    class C0294c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AsyncHelper f17166c;

        C0294c(AsyncHelper asyncHelper) {
            this.f17166c = asyncHelper;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (iOTResponse != null && iOTResponse.getData() != null && (iOTResponse.getData() instanceof GetPreferredStateResponse)) {
                List<com.tplinkra.iot.devices.common.LightState> preferredStates = ((GetPreferredStateResponse) iOTResponse.getData()).getPreferredStates();
                ArrayList<LightPreferredState> arrayList = new ArrayList<>();
                if (preferredStates != null) {
                    for (com.tplinkra.iot.devices.common.LightState lightState : preferredStates) {
                        LightPreferredState lightPreferredState = new LightPreferredState(lightState.getIndex().intValue(), lightState.getHue().intValue(), lightState.getSaturation().intValue(), lightState.getBrightness().intValue(), lightState.getColorTemperature().intValue());
                        if (c.this.f17161c.getColorCapacity() == SmartBulb.ColorCapacity.DIMMABLE) {
                            lightPreferredState.colorTemp = cn.f.f2111v.intValue();
                        }
                        arrayList.add(lightPreferredState);
                    }
                    c.this.f17161c.setLightPreferredState(arrayList);
                }
            }
            this.f17166c.countDown();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            this.f17166c.countDown();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            this.f17166c.countDown();
        }
    }

    public c(x7.i iVar) {
        this.f17160b = iVar;
    }

    private void G8(AsyncHelper asyncHelper) {
        com.tplinkra.light.lball.SmartBulb smartBulb;
        DeviceContext deviceContext = this.f17161c.getDeviceContext();
        UserContext userContextO = td0.c.o(zd0.a.t(this.f17160b));
        IOTRequest iOTRequestL = td0.c.l(ContextFactory.b(userContextO, deviceContext), new GetPreferredStateRequest());
        try {
            smartBulb = (com.tplinkra.light.lball.SmartBulb) DeviceFactory.resolve("IOT.SMARTBULB", deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.b(f17159d, Log.getStackTraceString(e11));
            smartBulb = null;
        }
        if (smartBulb == null) {
            asyncHelper.countDown();
        } else {
            smartBulb.invoke(iOTRequestL, new C0294c(asyncHelper));
        }
    }

    public void D8(AsyncHelper asyncHelper) {
        com.tplinkra.light.lball.SmartBulb smartBulb;
        DeviceContext deviceContext = this.f17161c.getDeviceContext();
        IOTRequest iOTRequest = new IOTRequest(ContextFactory.b(td0.c.o(zd0.a.r()), deviceContext), new GetDefaultBehaviorRequest());
        try {
            smartBulb = (com.tplinkra.light.lball.SmartBulb) DeviceFactory.resolve("IOT.SMARTBULB", deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.b(f17159d, Log.getStackTraceString(e11));
            smartBulb = null;
        }
        if (smartBulb == null) {
            asyncHelper.countDown();
        } else {
            smartBulb.invoke(iOTRequest, new b(asyncHelper));
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.a
    public void H0() {
        AsyncHelper asyncHelper = new AsyncHelper(2);
        G8(asyncHelper);
        D8(asyncHelper);
        new Thread(new a(asyncHelper)).start();
    }
}
