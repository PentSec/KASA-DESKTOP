package com.tplink.hellotp.features.device.devicelist.item.light;

import android.text.TextUtils;
import android.util.Log;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.light.impl.LightDeviceState;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateRequest;
import com.tplinkra.iot.devices.light.impl.TransitionLightStateResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import com.tplinkra.iot.util.IOTUtils;
import java.util.List;
import vm.i;

/* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class d extends com.tplink.hellotp.ui.mvp.e<com.tplink.hellotp.features.device.devicelist.item.light.b> implements com.tplink.hellotp.features.device.devicelist.item.light.a {

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private static final String f15084k = "d";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f15085c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.hellotp.discovery.d f15086d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final vm.f f15087e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.light.preset.b f15088f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.light.b f15089g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.light.preset.a f15090i;

    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    class a extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15091f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ boolean f15092g;

        /* JADX INFO: renamed from: h, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15093h;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(DeviceListItemViewModel deviceListItemViewModel, com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, boolean z11, DeviceListItemViewModel deviceListItemViewModel2) {
            super(d.this, deviceListItemViewModel, bVar, null);
            this.f15091f = deviceContext;
            this.f15092g = z11;
            this.f15093h = deviceListItemViewModel2;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.item.light.d.f, com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            d.this.Q8(this.f15091f, null, iOTResponse, "device_list");
            if (this.f15092g) {
                d.this.E8(this.f15093h, false);
            }
        }
    }

    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    class b extends f {

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15095f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(DeviceListItemViewModel deviceListItemViewModel, com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(d.this, deviceListItemViewModel, bVar, null);
            this.f15095f = deviceContext;
        }

        @Override // com.tplink.hellotp.features.device.devicelist.item.light.d.f, com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            d.this.Q8(this.f15095f, null, iOTResponse, "device_list_preset");
        }
    }

    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    class c implements p000do.c<List<LightState>> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15097a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15098b;

        c(DeviceListItemViewModel deviceListItemViewModel, DeviceContext deviceContext) {
            this.f15097a = deviceListItemViewModel;
            this.f15098b = deviceContext;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            if (d.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).setPreferredStateView(this.f15097a, ae.f.r(this.f15098b));
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(List<LightState> list) {
            if (d.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).setPreferredStateView(this.f15097a, list);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelist.item.light.d$d, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    class C0276d implements p000do.c<LightState> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15100a;

        C0276d(DeviceListItemViewModel deviceListItemViewModel) {
            this.f15100a = deviceListItemViewModel;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            r.b(d.f15084k, r.d(th2));
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(LightState lightState) {
            if (!d.this.C8() || lightState == null) {
                return;
            }
            ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).setLightStatusView(this.f15100a, lightState);
        }
    }

    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    class e implements Runnable {
        e() {
        }

        @Override // java.lang.Runnable
        public void run() {
            d.this.f15086d.o();
        }
    }

    /* JADX INFO: compiled from: SmartBulbListItemPresenter.java */
    private class f extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        private final DeviceListItemViewModel f15103d;

        /* synthetic */ f(d dVar, DeviceListItemViewModel deviceListItemViewModel, com.tplink.hellotp.util.b bVar, a aVar) {
            this(deviceListItemViewModel, bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(d.f15084k, "transitionLightState success");
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData();
            if (transitionLightStateResponse != null) {
                LightState lightState = transitionLightStateResponse.getLightState();
                d.this.R8(this.f15103d, lightState);
                if (d.this.C8()) {
                    ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).K4(this.f15103d, lightState);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(d.f15084k, Log.getStackTraceString(iOTResponse.getException()));
            if (d.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).q(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(d.f15084k, "transitionLightState failed");
            if (d.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).q(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            DeviceState deviceState;
            super.h(iOTResponse);
            if (td0.c.q(iOTResponse)) {
                return;
            }
            if (d.this.C8() && (deviceState = this.f15103d.c().getDeviceState()) != null && (deviceState instanceof LightDeviceState)) {
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).setPowerButtonView(((LightDeviceState) deviceState).isPoweredOn(), false, d.this.N8(this.f15103d));
            }
            d.this.M8();
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            r.a(d.f15084k, "transitionLightState onProgress");
            super.i(iOTResponse);
            TransitionLightStateResponse transitionLightStateResponse = (TransitionLightStateResponse) iOTResponse.getData();
            d.this.R8(this.f15103d, transitionLightStateResponse.getLightState());
            if (d.this.C8()) {
                boolean z11 = Utils.J(transitionLightStateResponse.getLightState().getRelayState(), 0) > 0;
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).K4(this.f15103d, transitionLightStateResponse.getLightState());
                ((com.tplink.hellotp.features.device.devicelist.item.light.b) d.this.B8()).setPowerButtonView(z11, true, true);
            }
        }

        private f(DeviceListItemViewModel deviceListItemViewModel, com.tplink.hellotp.util.b bVar) {
            super(bVar);
            this.f15103d = deviceListItemViewModel;
        }
    }

    d(zd0.a aVar, com.tplink.hellotp.discovery.d dVar, vm.f fVar, com.tplink.hellotp.domain.device.light.preset.b bVar, com.tplink.hellotp.domain.device.light.b bVar2, com.tplink.hellotp.domain.device.light.preset.a aVar2) {
        this.f15085c = aVar;
        this.f15086d = dVar;
        this.f15087e = fVar;
        this.f15088f = bVar;
        bVar.c(this);
        this.f15089g = bVar2;
        bVar2.c(this);
        this.f15090i = aVar2;
        aVar2.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        this.f15089g.b(deviceListItemViewModel.c(), z11).c(new C0276d(deviceListItemViewModel));
    }

    private boolean L8(DeviceContext deviceContext) {
        return !("KL130(JP)".equals(deviceContext.getDeviceModel()) || "KL110(JP)".equals(deviceContext.getDeviceModel())) || TextUtils.isEmpty(deviceContext.getTerminalId()) || deviceContext.getTerminalId().equals(this.f15085c.I());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8() {
        new Thread(new e()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void O8(DeviceContext deviceContext, DeviceListItemViewModel deviceListItemViewModel, LightState lightState, IOTResponse iOTResponse) {
        f fVar = new f(this, deviceListItemViewModel, new b.C0358b().g(deviceContext).j(ContextFactory.b(td0.c.o(this.f15085c), deviceContext).getUserContext()).i(Boolean.TRUE).f(), null);
        if (!ae.d.e(lightState) || !IOTUtils.Q(iOTResponse)) {
            td0.c.f(iOTResponse, fVar);
            return;
        }
        lightState.setRelayState(1);
        R8(deviceListItemViewModel, lightState);
        if (C8()) {
            ((com.tplink.hellotp.features.device.devicelist.item.light.b) B8()).K4(deviceListItemViewModel, lightState);
        }
        fVar.h(iOTResponse);
    }

    private SmartDevice P8(DeviceContext deviceContext) {
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f15084k, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Q8(DeviceContext deviceContext, LightState lightState, IOTResponse iOTResponse, String str) {
        AnalyticsUtil.m(deviceContext, lightState, iOTResponse, str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void R8(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceListItemViewModel.c();
        DeviceState deviceState = deviceContextImpl.getDeviceState();
        if (deviceState == null) {
            deviceState = new LightDeviceState();
            deviceContextImpl.setDeviceState(deviceState);
        }
        if (deviceState instanceof LightDeviceState) {
            ((LightDeviceState) deviceState).setLightState(lightState);
        }
        deviceListItemViewModel.k(deviceContextImpl);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void G7(final DeviceListItemViewModel deviceListItemViewModel, final LightState lightState) {
        final DeviceContext deviceContextC = deviceListItemViewModel.c();
        this.f15090i.d0(deviceContextC, lightState, "device_list_preset").f(new p000do.f() { // from class: com.tplink.hellotp.features.device.devicelist.item.light.c
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                this.f15066a.O8(deviceContextC, deviceListItemViewModel, lightState, (IOTResponse) obj);
            }
        });
    }

    public boolean N8(DeviceListItemViewModel deviceListItemViewModel) {
        return deviceListItemViewModel.a() && L8(deviceListItemViewModel.c());
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.a
    public void S7(DeviceListItemViewModel deviceListItemViewModel, LightMode lightMode) {
        if (lightMode == LightMode.CIRCADIAN && !i.c(this.f15087e.g()) && C8()) {
            ((com.tplink.hellotp.features.device.devicelist.item.light.b) B8()).za();
            return;
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setTransitionPeriod(0);
        transitionLightStateRequest.setMode(lightMode);
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f15085c), deviceContextC);
        SmartDevice smartDeviceP8 = P8(deviceContextC);
        if (smartDeviceP8 != null) {
            smartDeviceP8.invoke(new IOTRequest(iOTContextB, transitionLightStateRequest), new b(deviceListItemViewModel, new b.C0358b().g(deviceContextC).j(iOTContextB.getUserContext()).i(Boolean.TRUE).f(), deviceContextC));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceListItemViewModel.c();
        DeviceState deviceState = deviceContextImpl.getDeviceState();
        if (deviceState == null) {
            deviceState = new LightDeviceState();
            deviceContextImpl.setDeviceState(deviceState);
        }
        if (deviceState instanceof LightDeviceState) {
            LightState lightState = ((LightDeviceState) deviceState).getLightState();
            if (lightState == null) {
                lightState = new LightState();
            }
            lightState.setRelayState(Integer.valueOf(z11 ? 1 : 0));
            deviceListItemViewModel.k(deviceContextImpl);
        }
        TransitionLightStateRequest transitionLightStateRequest = new TransitionLightStateRequest();
        transitionLightStateRequest.setTransitionPeriod(0);
        transitionLightStateRequest.setRelayState(Integer.valueOf(z11 ? 1 : 0));
        transitionLightStateRequest.setMode(LightMode.NORMAL);
        transitionLightStateRequest.setIgnoreDefault(0);
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f15085c), deviceContextC);
        SmartDevice smartDeviceP8 = P8(deviceContextC);
        if (smartDeviceP8 != null) {
            smartDeviceP8.invoke(new IOTRequest(iOTContextB, transitionLightStateRequest), new a(deviceListItemViewModel, new b.C0358b().g(deviceContextC).j(iOTContextB.getUserContext()).i(Boolean.TRUE).f(), deviceContextC, z11, deviceListItemViewModel));
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void f3(DeviceListItemViewModel deviceListItemViewModel) {
        E8(deviceListItemViewModel, true);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void r6(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        this.f15088f.b(deviceContextC, true).c(new c(deviceListItemViewModel, deviceContextC));
    }
}
