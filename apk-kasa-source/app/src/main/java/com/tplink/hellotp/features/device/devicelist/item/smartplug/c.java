package com.tplink.hellotp.features.device.devicelist.item.smartplug;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.discovery.d;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: SmartPlugListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.devicelist.item.smartplug.b> implements com.tplink.hellotp.features.device.devicelist.item.smartplug.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15119d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15120b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f15121c;

    /* JADX INFO: compiled from: SmartPlugListItemPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15122d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f15123e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15124f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceListItemViewModel deviceListItemViewModel, boolean z11, DeviceContext deviceContext) {
            super(bVar);
            this.f15122d = deviceListItemViewModel;
            this.f15123e = z11;
            this.f15124f = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f15119d, "successfully completed on/off control");
            c.this.R8(this.f15122d, this.f15123e);
            c.this.K8(this.f15122d);
            if (c.this.C8()) {
                c.this.B8().setPowerButtonView(this.f15123e, c.this.N8(this.f15122d));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f15119d, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15119d, "failed to control on/off");
            if (c.this.C8()) {
                if (!he.a.e(iOTResponse)) {
                    c.this.B8().q(iOTResponse);
                } else {
                    c.this.O8(this.f15122d);
                    c.this.B8().X5();
                }
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:11:0x003b  */
        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void h(com.tplinkra.iot.IOTResponse r4) {
            /*
                r3 = this;
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartplug.c.this
                com.tplinkra.iot.devices.DeviceContext r1 = r3.f15124f
                boolean r2 = r3.f15123e
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c.H8(r0, r1, r2, r4)
                boolean r4 = td0.c.q(r4)
                if (r4 != 0) goto L4c
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c r4 = com.tplink.hellotp.features.device.devicelist.item.smartplug.c.this
                boolean r4 = r4.C8()
                if (r4 == 0) goto L47
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c r4 = com.tplink.hellotp.features.device.devicelist.item.smartplug.c.this
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r0 = r3.f15122d
                boolean r4 = r4.N8(r0)
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r0 = r3.f15122d
                com.tplinkra.iot.devices.DeviceContext r0 = r0.c()
                java.lang.Class<com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState> r1 = com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState.class
                com.tplinkra.iot.devices.common.DeviceState r0 = td0.b.e(r0, r1)
                com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState r0 = (com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState) r0
                if (r0 == 0) goto L3b
                java.lang.Integer r0 = r0.getRelayState()
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L3b
                goto L3c
            L3b:
                r1 = 0
            L3c:
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartplug.c.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartplug.b r0 = (com.tplink.hellotp.features.device.devicelist.item.smartplug.b) r0
                r0.setPowerButtonView(r1, r4)
            L47:
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c r4 = com.tplink.hellotp.features.device.devicelist.item.smartplug.c.this
                com.tplink.hellotp.features.device.devicelist.item.smartplug.c.I8(r4)
            L4c:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicelist.item.smartplug.c.a.h(com.tplinkra.iot.IOTResponse):void");
        }
    }

    /* JADX INFO: compiled from: SmartPlugListItemPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f15121c.o();
        }
    }

    c(zd0.a aVar, d dVar) {
        this.f15120b = aVar;
        this.f15121c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceListItemViewModel deviceListItemViewModel) {
        com.tplink.hellotp.features.device.devicelist.b bVarE = deviceListItemViewModel.e();
        if (bVarE == null || !bVarE.h()) {
            return;
        }
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        deviceContextC.getDeviceState().setNextAction(null);
        deviceListItemViewModel.k(deviceContextC);
        if (C8()) {
            B8().setNextActionView(null);
            B8().X1();
        }
    }

    private boolean L8(DeviceContext deviceContext) {
        return !"HS105(JP)".equals(deviceContext.getDeviceModel()) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(this.f15120b.I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8() {
        new Thread(new b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O8(DeviceListItemViewModel deviceListItemViewModel) {
        if (deviceListItemViewModel.c() == null) {
            return;
        }
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContextC, SmartPlugDeviceState.class);
        if (smartPlugDeviceState != null) {
            smartPlugDeviceState.setOverheatState(1);
        }
        deviceListItemViewModel.k(deviceContextC);
    }

    private void P8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        AbstractSmartPlug abstractSmartPlug;
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f15120b), deviceContextC);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, setRelayStateRequest);
        try {
            abstractSmartPlug = (AbstractSmartPlug) DeviceFactory.resolve(deviceContextC.getDeviceType(), DiscoveryUtils.a(deviceContextC.getModel(), deviceContextC.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f15119d, Log.getStackTraceString(e11));
            abstractSmartPlug = null;
        }
        if (abstractSmartPlug != null) {
            abstractSmartPlug.invoke(iOTRequest, new a(new b.C0358b().g(deviceContextC).j(iOTContextB.getUserContext()).i(Boolean.TRUE).f(), deviceListItemViewModel, z11, deviceContextC));
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8(DeviceContext deviceContext, boolean z11, IOTResponse iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(com.tplink.hellotp.tpanalytics.b.c().i("device_control").e(FirebaseAnalytics.Param.METHOD, "setRelayState").c("value", z11 ? 1 : 0).c("error_code", AnalyticsUtil.e(iOTResponse)).e("context", "device_list").g(AnalyticsUtil.a(deviceContext)).h());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.e(deviceContextC, SmartPlugDeviceState.class);
        if (smartPlugDeviceState == null) {
            return;
        }
        smartPlugDeviceState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        deviceListItemViewModel.k(deviceContextC);
    }

    public boolean N8(DeviceListItemViewModel deviceListItemViewModel) {
        return deviceListItemViewModel.a() && L8(deviceListItemViewModel.c());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartplug.a
    public void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        R8(deviceListItemViewModel, z11);
        P8(deviceListItemViewModel, z11);
    }
}
