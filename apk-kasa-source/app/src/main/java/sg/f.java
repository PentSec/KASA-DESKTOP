package sg;

import androidx.annotation.Nullable;
import com.tplink.hellotp.features.devicesettings.smartdimmer.customaction.CustomAction;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDefaultBehaviorResponse;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetDoubleClickActionRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.SetLongPressActionRequest;

/* JADX INFO: compiled from: CustomActionSettingsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class f extends com.tplink.hellotp.ui.mvp.a<sg.b> implements sg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f88931d = "f";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f88932b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f88933c;

    /* JADX INFO: compiled from: CustomActionSettingsPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ CustomAction f88934d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, CustomAction customAction) {
            super(bVar);
            this.f88934d = customAction;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (f.this.C8() && td0.c.c(iOTResponse, GetDefaultBehaviorResponse.class)) {
                GetDefaultBehaviorResponse getDefaultBehaviorResponse = (GetDefaultBehaviorResponse) iOTResponse.getData();
                LightState doubleClick = this.f88934d == CustomAction.DOUBLE_TAP ? getDefaultBehaviorResponse.getDoubleClick() : getDefaultBehaviorResponse.getLongPress();
                f.this.B8().ea(doubleClick.getMode(), doubleClick.getIndex());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (f.this.C8()) {
                f.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: CustomActionSettingsPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (f.this.C8()) {
                f.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (f.this.C8()) {
                f.this.B8().a(td0.c.j(iOTResponse));
            }
        }
    }

    public f(zd0.a aVar, DeviceContext deviceContext) {
        this.f88932b = aVar;
        this.f88933c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f88931d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // sg.a
    public void V4(CustomAction customAction) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetDefaultBehaviorRequest()).withIotContext(td0.c.i(this.f88932b, this.f88933c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f88933c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f88932b)).g(this.f88933c).f(), customAction));
    }

    @Override // sg.a
    public void z4(CustomAction customAction, LightMode lightMode, @Nullable Integer num) {
        Object obj;
        IOTContext iOTContextI = td0.c.i(this.f88932b, this.f88933c);
        if (customAction == CustomAction.DOUBLE_TAP) {
            SetDoubleClickActionRequest setDoubleClickActionRequest = new SetDoubleClickActionRequest();
            setDoubleClickActionRequest.setMode(lightMode.getValue());
            setDoubleClickActionRequest.setPresetIndex(num);
            obj = setDoubleClickActionRequest;
        } else {
            SetLongPressActionRequest setLongPressActionRequest = new SetLongPressActionRequest();
            setLongPressActionRequest.setMode(lightMode.getValue());
            setLongPressActionRequest.setPresetIndex(num);
            obj = setLongPressActionRequest;
        }
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(obj).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f88933c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f88932b)).g(this.f88933c).f()));
    }
}
