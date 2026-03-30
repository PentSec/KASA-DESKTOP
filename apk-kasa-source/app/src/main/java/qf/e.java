package qf;

import com.tplink.hellotp.util.b;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetOSDLogoEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetOSDLogoEnableResponse;
import com.tplinkra.iot.devices.camera.impl.GetOSDTimeEnableRequest;
import com.tplinkra.iot.devices.camera.impl.GetOSDTimeEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDLogoEnableResponse;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableRequest;
import com.tplinkra.iot.devices.camera.impl.SetOSDTimeEnableResponse;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraOSDPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u000f\u0010\u0010J\b\u0010\u0005\u001a\u00020\u0004H\u0016J\b\u0010\u0006\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0011"}, d2 = {"Lqf/e;", "Lcom/tplink/hellotp/ui/mvp/a;", "Lqf/d;", "Lqf/c;", "Lpf0/j;", "O1", "Z2", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "g4", "a6", "Lcom/tplinkra/iot/devices/DeviceContext;", "b", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "<init>", "(Lcom/tplinkra/iot/devices/DeviceContext;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends com.tplink.hellotp.ui.mvp.a<qf.d> implements qf.c {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final DeviceContext deviceContext;

    /* JADX INFO: compiled from: CameraOSDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"qf/e$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (td0.c.c(iOTResponse, GetOSDLogoEnableResponse.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetOSDLogoEnableResponse");
                GetOSDLogoEnableResponse getOSDLogoEnableResponse = (GetOSDLogoEnableResponse) data;
                if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                    return;
                }
                dVarB8.Gc(false, getOSDLogoEnableResponse.isEnabled());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.S8(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.S8(false);
        }
    }

    /* JADX INFO: compiled from: CameraOSDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"qf/e$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b(Object[] objArr) {
            super(objArr);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (td0.c.c(iOTResponse, GetOSDTimeEnableResponse.class)) {
                Object data = iOTResponse != null ? iOTResponse.getData() : null;
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetOSDTimeEnableResponse");
                GetOSDTimeEnableResponse getOSDTimeEnableResponse = (GetOSDTimeEnableResponse) data;
                if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                    return;
                }
                dVarB8.Gc(true, getOSDTimeEnableResponse.isEnabled());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.S8(true);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.S8(true);
        }
    }

    /* JADX INFO: compiled from: CameraOSDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"qf/e$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (td0.c.c(iOTResponse, SetOSDLogoEnableResponse.class) && e.this.C8() && (dVarB8 = e.this.B8()) != null) {
                dVarB8.Te(false);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.k5(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.k5(false);
        }
    }

    /* JADX INFO: compiled from: CameraOSDPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"qf/e$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (td0.c.c(iOTResponse, SetOSDTimeEnableResponse.class) && e.this.C8() && (dVarB8 = e.this.B8()) != null) {
                dVarB8.Te(true);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.k5(true);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            qf.d dVarB8;
            if (!e.this.C8() || (dVarB8 = e.this.B8()) == null) {
                return;
            }
            dVarB8.k5(true);
        }
    }

    public e(DeviceContext deviceContext) {
        this.deviceContext = deviceContext;
    }

    @Override // qf.c
    public void O1() {
        qf.d dVarB8;
        DeviceContext deviceContext = this.deviceContext;
        String deviceType = deviceContext != null ? deviceContext.getDeviceType() : null;
        DeviceContext deviceContext2 = this.deviceContext;
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceContext2 != null ? deviceContext2.getModel() : null);
        if (smartDeviceResolve == null && C8() && (dVarB8 = B8()) != null) {
            dVarB8.S8(true);
        }
        GetOSDTimeEnableRequest getOSDTimeEnableRequest = new GetOSDTimeEnableRequest();
        IOTContext iOTContextI = td0.c.i(zd0.a.r(), this.deviceContext);
        smartDeviceResolve.invoke(IOTRequest.builder().iotContext(iOTContextI).request(getOSDTimeEnableRequest).build(), new b(new Object[]{new b.C0358b().g(this.deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f()}));
    }

    @Override // qf.c
    public void Z2() {
        qf.d dVarB8;
        DeviceContext deviceContext = this.deviceContext;
        String deviceType = deviceContext != null ? deviceContext.getDeviceType() : null;
        DeviceContext deviceContext2 = this.deviceContext;
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceContext2 != null ? deviceContext2.getModel() : null);
        if (smartDeviceResolve == null && C8() && (dVarB8 = B8()) != null) {
            dVarB8.S8(false);
        }
        smartDeviceResolve.invoke(IOTRequest.builder().iotContext(td0.c.i(zd0.a.r(), this.deviceContext)).request(new GetOSDLogoEnableRequest()).build(), new a());
    }

    @Override // qf.c
    public void a6(boolean z11) {
        qf.d dVarB8;
        DeviceContext deviceContext = this.deviceContext;
        String deviceType = deviceContext != null ? deviceContext.getDeviceType() : null;
        DeviceContext deviceContext2 = this.deviceContext;
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceContext2 != null ? deviceContext2.getModel() : null);
        if (smartDeviceResolve == null && C8() && (dVarB8 = B8()) != null) {
            dVarB8.k5(true);
        }
        SetOSDLogoEnableRequest setOSDLogoEnableRequest = new SetOSDLogoEnableRequest();
        setOSDLogoEnableRequest.setEnabled(z11);
        smartDeviceResolve.invoke(IOTRequest.builder().iotContext(td0.c.i(zd0.a.r(), this.deviceContext)).request(setOSDLogoEnableRequest).build(), new c());
    }

    @Override // qf.c
    public void g4(boolean z11) {
        qf.d dVarB8;
        DeviceContext deviceContext = this.deviceContext;
        String deviceType = deviceContext != null ? deviceContext.getDeviceType() : null;
        DeviceContext deviceContext2 = this.deviceContext;
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceType, deviceContext2 != null ? deviceContext2.getModel() : null);
        if (smartDeviceResolve == null && C8() && (dVarB8 = B8()) != null) {
            dVarB8.k5(true);
        }
        SetOSDTimeEnableRequest setOSDTimeEnableRequest = new SetOSDTimeEnableRequest();
        setOSDTimeEnableRequest.setEnabled(z11);
        smartDeviceResolve.invoke(IOTRequest.builder().iotContext(td0.c.i(zd0.a.r(), this.deviceContext)).request(setOSDTimeEnableRequest).build(), new d());
    }
}
