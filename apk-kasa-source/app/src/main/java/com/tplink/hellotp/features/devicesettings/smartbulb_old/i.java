package com.tplink.hellotp.features.devicesettings.smartbulb_old;

import android.text.TextUtils;
import com.tplink.hellotp.model.LightState;
import com.tplink.hellotp.model.SmartBulb;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.IOTResponseStatus;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.light.impl.SetDefaultBehaviorRequest;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.messagebroker.MessageBrokerFactory;

/* JADX INFO: compiled from: SBSelectDefaultStatePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class i extends com.tplink.hellotp.ui.mvp.a<h> implements g {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f17173c = "com.tplink.hellotp.features.devicesettings.smartbulb_old.i";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private x7.i f17174b;

    /* JADX INFO: compiled from: SBSelectDefaultStatePresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ boolean f17175c;

        a(boolean z11) {
            this.f17175c = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(i.f17173c, "Set default behavior success.");
            if (iOTResponse != null && iOTResponse.getStatus() != null && iOTResponse.getStatus() == IOTResponseStatus.SUCCESS && i.this.C8()) {
                i.this.B8().Z0();
                i.this.B8().cc(this.f17175c);
            } else if (i.this.C8()) {
                i.this.B8().Z0();
                i.this.B8().K6();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(i.f17173c, "Set default behavior exception: " + iOTResponse.getMsg());
            if (i.this.C8()) {
                i.this.B8().Z0();
                i.this.B8().K6();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(i.f17173c, "Set default behavior failed: " + iOTResponse.getMsg());
            if (i.this.C8()) {
                i.this.B8().Z0();
                i.this.B8().K6();
            }
        }
    }

    public i(x7.i iVar) {
        this.f17174b = iVar;
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.g
    public void K1(boolean z11, LightState lightState) {
        SmartBulb smartBulb = (SmartBulb) zd0.c.i().b();
        if (z11) {
            smartBulb.setLightDefaultBehaviorPower(lightState);
        } else {
            smartBulb.setLightDefaultBehaviorApp(lightState);
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.smartbulb_old.g
    public void Q3(boolean z11, String str, Integer num) {
        if (C8()) {
            B8().t();
        }
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(zd0.a.r()), zd0.c.i().b().getDeviceContext());
        SetDefaultBehaviorRequest setDefaultBehaviorRequest = new SetDefaultBehaviorRequest();
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, setDefaultBehaviorRequest);
        com.tplinkra.iot.devices.common.LightState lightState = new com.tplinkra.iot.devices.common.LightState();
        if (!TextUtils.isEmpty(str)) {
            lightState.setMode(LightMode.fromValue(str));
        }
        if (num != null) {
            lightState.setIndex(num);
        }
        if (z11) {
            setDefaultBehaviorRequest.setHardOn(lightState);
        } else {
            setDefaultBehaviorRequest.setSoftOn(lightState);
        }
        new com.tplinkra.light.lball.SmartBulb(MessageBrokerFactory.getDefaultMessageBroker()).invoke(iOTRequest, new a(z11));
    }
}
