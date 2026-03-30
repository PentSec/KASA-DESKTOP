package com.tplink.hellotp.features.device.devicelist.item.smartre;

import android.util.Log;
import com.tplink.hellotp.discovery.d;
import com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: SmartREListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.devicelist.item.smartre.b> implements com.tplink.hellotp.features.device.devicelist.item.smartre.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15131d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15132b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final d f15133c;

    /* JADX INFO: compiled from: SmartREListItemPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15134c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15135d;

        a(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
            this.f15134c = deviceListItemViewModel;
            this.f15135d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a(c.f15131d, "successfully completed on/off control");
            c.this.K8(this.f15134c, this.f15135d);
            c.this.I8(this.f15134c);
            if (c.this.C8()) {
                c.this.B8().setPowerButtonView(this.f15135d, this.f15134c.a());
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0063  */
        @Override // com.tplinkra.android.AndroidResponseHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void f(com.tplinkra.iot.IOTResponse r5) {
            /*
                r4 = this;
                java.lang.String r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.D8()
                java.lang.Exception r1 = r5.getException()
                java.lang.String r1 = android.util.Log.getStackTraceString(r1)
                com.tplink.hellotp.util.r.b(r0, r1)
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                boolean r0 = r0.C8()
                if (r0 == 0) goto L6f
                boolean r0 = wa.a.a(r5)
                if (r0 == 0) goto L34
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r5 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r5 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r5
                com.tplink.hellotp.features.device.devicelist.item.smartre.c$c r0 = new com.tplink.hellotp.features.device.devicelist.item.smartre.c$c
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r1 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r2 = r4.f15134c
                boolean r3 = r4.f15135d
                r0.<init>(r2, r3)
                r5.rb(r0)
                goto L3f
            L34:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r0 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r0
                r0.q(r5)
            L3f:
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r5 = r4.f15134c
                boolean r5 = r5.a()
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r0 = r4.f15134c
                com.tplinkra.iot.devices.DeviceContext r0 = r0.c()
                java.lang.Class<com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState> r1 = com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState.class
                java.lang.String r2 = "IOT.SMARTPLUGSWITCH"
                com.tplinkra.iot.devices.common.DeviceState r0 = td0.b.k(r0, r1, r2)
                com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState r0 = (com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState) r0
                if (r0 == 0) goto L63
                java.lang.Integer r0 = r0.getRelayState()
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L63
                goto L64
            L63:
                r1 = 0
            L64:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r0 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r0
                r0.setPowerButtonView(r1, r5)
            L6f:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r5 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.features.device.devicelist.item.smartre.c.G8(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicelist.item.smartre.c.a.f(com.tplinkra.iot.IOTResponse):void");
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x005d  */
        @Override // com.tplinkra.android.AndroidResponseHandler
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct code enable 'Show inconsistent code' option in preferences
        */
        public void g(com.tplinkra.iot.IOTResponse r5) {
            /*
                r4 = this;
                java.lang.String r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.D8()
                java.lang.String r1 = "failed to control on/off"
                com.tplink.hellotp.util.r.b(r0, r1)
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                boolean r0 = r0.C8()
                if (r0 == 0) goto L69
                boolean r0 = wa.a.a(r5)
                if (r0 == 0) goto L2e
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r5 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r5 = r5.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r5 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r5
                com.tplink.hellotp.features.device.devicelist.item.smartre.c$c r0 = new com.tplink.hellotp.features.device.devicelist.item.smartre.c$c
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r1 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r2 = r4.f15134c
                boolean r3 = r4.f15135d
                r0.<init>(r2, r3)
                r5.rb(r0)
                goto L39
            L2e:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r0 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r0
                r0.q(r5)
            L39:
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r5 = r4.f15134c
                boolean r5 = r5.a()
                com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel r0 = r4.f15134c
                com.tplinkra.iot.devices.DeviceContext r0 = r0.c()
                java.lang.Class<com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState> r1 = com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState.class
                java.lang.String r2 = "IOT.SMARTPLUGSWITCH"
                com.tplinkra.iot.devices.common.DeviceState r0 = td0.b.k(r0, r1, r2)
                com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState r0 = (com.tplinkra.iot.devices.smartplug.impl.SmartPlugDeviceState) r0
                if (r0 == 0) goto L5d
                java.lang.Integer r0 = r0.getRelayState()
                int r0 = r0.intValue()
                r1 = 1
                if (r0 != r1) goto L5d
                goto L5e
            L5d:
                r1 = 0
            L5e:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r0 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.ui.mvp.c r0 = r0.B8()
                com.tplink.hellotp.features.device.devicelist.item.smartre.b r0 = (com.tplink.hellotp.features.device.devicelist.item.smartre.b) r0
                r0.setPowerButtonView(r1, r5)
            L69:
                com.tplink.hellotp.features.device.devicelist.item.smartre.c r5 = com.tplink.hellotp.features.device.devicelist.item.smartre.c.this
                com.tplink.hellotp.features.device.devicelist.item.smartre.c.G8(r5)
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.tplink.hellotp.features.device.devicelist.item.smartre.c.a.g(com.tplinkra.iot.IOTResponse):void");
        }
    }

    /* JADX INFO: compiled from: SmartREListItemPresenter.java */
    class b implements Runnable {
        b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f15133c.o();
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelist.item.smartre.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartREListItemPresenter.java */
    private class C0277c implements SmartREAuthenticationDialogFragment.d {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        private DeviceListItemViewModel f15138a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        private boolean f15139b;

        C0277c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
            this.f15138a = deviceListItemViewModel;
            this.f15139b = z11;
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void a() {
            r.g(c.f15131d, "Cancel authenticate with device - ");
        }

        @Override // com.tplink.hellotp.features.device.authentication.smartre.SmartREAuthenticationDialogFragment.d
        public void b(String str) {
            DeviceListItemViewModel deviceListItemViewModel = this.f15138a;
            if (deviceListItemViewModel != null) {
                c.this.c(deviceListItemViewModel, this.f15139b);
            }
        }
    }

    c(zd0.a aVar, d dVar) {
        this.f15132b = aVar;
        this.f15133c = dVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(DeviceListItemViewModel deviceListItemViewModel) {
        com.tplink.hellotp.features.device.devicelist.b bVarE = deviceListItemViewModel.e();
        if (bVarE == null || !bVarE.h()) {
            return;
        }
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        ((SmartPlugDeviceState) td0.b.k(deviceContextC, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH")).setNextAction(null);
        deviceListItemViewModel.k(deviceContextC);
        if (C8()) {
            B8().setNextActionView(null);
            B8().X1();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void J8() {
        new Thread(new b()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        SmartPlugDeviceState smartPlugDeviceState = (SmartPlugDeviceState) td0.b.k(deviceContextC, SmartPlugDeviceState.class, "IOT.SMARTPLUGSWITCH");
        if (smartPlugDeviceState != null) {
            smartPlugDeviceState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
            deviceListItemViewModel.k(deviceContextC);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.smartre.a
    public void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        AbstractSmartDevice abstractSmartDevice;
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        UserContext userContextO = td0.c.o(this.f15132b);
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTRequest iOTRequest = new IOTRequest(ContextFactory.b(userContextO, deviceContextC), setRelayStateRequest);
        try {
            abstractSmartDevice = (AbstractSmartDevice) DeviceFactory.resolve("IOT.SMARTPLUGSWITCH", DiscoveryUtils.a(deviceContextC.getModel(), deviceContextC.getHardwareVersion()));
        } catch (UnknownDeviceException | ClassCastException e11) {
            r.b(f15131d, Log.getStackTraceString(e11));
            abstractSmartDevice = null;
        }
        if (abstractSmartDevice != null) {
            abstractSmartDevice.invoke(iOTRequest, new a(deviceListItemViewModel, z11));
        }
    }
}
