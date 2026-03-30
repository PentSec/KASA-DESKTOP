package com.tplink.hellotp.features.device.devicelist.item.dimmer;

import ae.f;
import android.content.Context;
import android.util.Log;
import androidx.annotation.Nullable;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.DeviceState;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.SetBrightnessRequest;
import com.tplinkra.iot.devices.common.SetRelayStateRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SmartDimmerDeviceState;
import com.tplinkra.iot.factory.ContextFactory;
import x7.i;

/* JADX INFO: compiled from: SmartDimmerListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<com.tplink.hellotp.features.device.devicelist.item.dimmer.b> implements com.tplink.hellotp.features.device.devicelist.item.dimmer.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f15029d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f15030b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final Context f15031c;

    /* JADX INFO: compiled from: SmartDimmerListItemPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15032d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15033e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15034f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, boolean z11, DeviceContext deviceContext, DeviceListItemViewModel deviceListItemViewModel) {
            super(bVar);
            this.f15032d = z11;
            this.f15033e = deviceContext;
            this.f15034f = deviceListItemViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            c.this.N8(this.f15032d);
            LightState lightStateJ8 = c.this.J8(this.f15033e);
            if (lightStateJ8 == null) {
                return;
            }
            lightStateJ8.setRelayState(Integer.valueOf(this.f15032d ? 1 : 0));
            c.this.M8(this.f15034f, lightStateJ8);
            c.this.O8(this.f15034f, lightStateJ8);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            c.this.N8(!this.f15032d);
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
                c.this.K8(this.f15033e, this.f15032d, this.f15034f);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            c.this.N8(!this.f15032d);
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
                c.this.K8(this.f15033e, this.f15032d, this.f15034f);
            }
        }
    }

    /* JADX INFO: compiled from: SmartDimmerListItemPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ LightState f15036d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15037e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, LightState lightState, DeviceListItemViewModel deviceListItemViewModel) {
            super(bVar);
            this.f15036d = lightState;
            this.f15037e = deviceListItemViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            LightState lightState = new LightState();
            lightState.setBrightness(Integer.valueOf(Utils.J(this.f15036d.getBrightness(), 100)));
            lightState.setRelayState(Integer.valueOf(Utils.J(this.f15036d.getBrightness(), 0) > 0 ? 1 : 0));
            c.this.M8(this.f15037e, lightState);
            c.this.O8(this.f15037e, lightState);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                c.this.B8().q(iOTResponse);
            }
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelist.item.dimmer.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: SmartDimmerListItemPresenter.java */
    class C0275c extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f15039d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0275c(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f15039d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetSystemInfoResponse.class)) {
                i.u().c().i0((DeviceContextImpl) ((GetSystemInfoResponse) iOTResponse.getData()).getDeviceContext());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            ie.b.c(c.this.f15031c).e(this.f15039d.getDeviceId(), false);
            if (c.this.C8()) {
                c.this.B8().Uf();
            }
        }
    }

    public c(Context context, zd0.a aVar) {
        this.f15031c = context;
        this.f15030b = aVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public LightState J8(DeviceContext deviceContext) {
        SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) td0.b.e(deviceContext, SmartDimmerDeviceState.class);
        if (smartDimmerDeviceState == null) {
            return null;
        }
        return ae.b.d(smartDimmerDeviceState);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void K8(DeviceContext deviceContext, boolean z11, DeviceListItemViewModel deviceListItemViewModel) {
        LightState lightStateJ8 = J8(deviceContext);
        if (lightStateJ8 == null) {
            return;
        }
        lightStateJ8.setRelayState(Integer.valueOf(!z11 ? 1 : 0));
        M8(deviceListItemViewModel, lightStateJ8);
        O8(deviceListItemViewModel, lightStateJ8);
    }

    @Nullable
    private SmartDevice L8(DeviceContext deviceContext) {
        try {
            return DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.b(f15029d, Log.getStackTraceString(e11));
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void M8(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceListItemViewModel.c();
        DeviceState deviceState = deviceContextImpl.getDeviceState();
        if (deviceState == null) {
            deviceState = new SmartDimmerDeviceState();
            deviceContextImpl.setDeviceState(deviceState);
        }
        if (deviceState instanceof SmartDimmerDeviceState) {
            SmartDimmerDeviceState smartDimmerDeviceState = (SmartDimmerDeviceState) deviceState;
            smartDimmerDeviceState.setBrightness(Integer.valueOf(Utils.J(lightState.getBrightness(), 0)));
            smartDimmerDeviceState.setRelayState(Integer.valueOf(Utils.J(lightState.getRelayState(), 0)));
        }
        deviceListItemViewModel.k(deviceContextImpl);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(boolean z11) {
        if (C8()) {
            B8().setPowerButtonView(z11, false, true);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void O8(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        if (C8()) {
            B8().K4(deviceListItemViewModel, lightState);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void G7(DeviceListItemViewModel deviceListItemViewModel, LightState lightState) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null || lightState == null) {
            return;
        }
        UserContext userContextO = td0.c.o(this.f15030b);
        IOTContext iOTContextB = ContextFactory.b(userContextO, deviceContextC);
        SmartDevice smartDeviceL8 = L8(deviceContextC);
        if (smartDeviceL8 == null) {
            return;
        }
        SetBrightnessRequest setBrightnessRequest = new SetBrightnessRequest();
        setBrightnessRequest.setBrightness(Integer.valueOf(Utils.J(lightState.getBrightness(), 100)));
        setBrightnessRequest.setTransitionPeriod(1000);
        smartDeviceL8.invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(setBrightnessRequest).build(), new b(new b.C0358b().g(deviceContextC).j(userContextO).f(), lightState, deviceListItemViewModel));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.dimmer.a
    public void X4(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null) {
            return;
        }
        UserContext userContextO = td0.c.o(this.f15030b);
        IOTContext iOTContextB = ContextFactory.b(userContextO, deviceContextC);
        SmartDevice smartDeviceL8 = L8(deviceContextC);
        if (smartDeviceL8 == null) {
            return;
        }
        ie.b.c(this.f15031c).e(deviceListItemViewModel.getId(), true);
        smartDeviceL8.invoke(IOTRequest.builder().iotContext(iOTContextB).request(new GetSystemInfoRequest()).build(), new C0275c(new b.C0358b().g(deviceContextC).j(userContextO).f(), deviceContextC));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        if (deviceContextC == null) {
            N8(!z11);
            return;
        }
        UserContext userContextO = td0.c.o(this.f15030b);
        IOTContext iOTContextB = ContextFactory.b(userContextO, deviceContextC);
        SmartDevice smartDeviceL8 = L8(deviceContextC);
        if (smartDeviceL8 == null) {
            N8(!z11);
            return;
        }
        SetRelayStateRequest setRelayStateRequest = new SetRelayStateRequest();
        setRelayStateRequest.setState(Integer.valueOf(z11 ? 1 : 0));
        smartDeviceL8.invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(setRelayStateRequest).build(), new a(new b.C0358b().g(deviceContextC).j(userContextO).f(), z11, deviceContextC, deviceListItemViewModel));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void f3(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        LightState lightStateS = deviceContextC != null ? f.s(deviceContextC) : null;
        if (C8()) {
            B8().setLightStatusView(deviceListItemViewModel, lightStateS);
        }
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.light.common.a
    public void r6(DeviceListItemViewModel deviceListItemViewModel) {
        if (C8()) {
            B8().setPreferredStateView(deviceListItemViewModel, f.r(deviceListItemViewModel.c()));
        }
    }
}
