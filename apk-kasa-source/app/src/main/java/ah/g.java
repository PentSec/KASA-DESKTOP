package ah;

import androidx.annotation.Nullable;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorTriggerSensitivityRequest;

/* JADX INFO: compiled from: MotionSensorSensitivityPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class g extends com.tplink.hellotp.ui.mvp.a<f> implements e {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f438d = "g";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f439b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f440c;

    /* JADX INFO: compiled from: MotionSensorSensitivityPresenter.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (g.this.C8() && td0.c.c(iOTResponse, GetMotionSensorConfigResponse.class)) {
                GetMotionSensorConfigResponse getMotionSensorConfigResponse = (GetMotionSensorConfigResponse) iOTResponse.getData();
                g.this.B8().Nd(getMotionSensorConfigResponse.getTriggerIndex(), getMotionSensorConfigResponse.getSensitivityArray());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (g.this.C8()) {
                g.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (g.this.C8()) {
                g.this.B8().a(td0.c.k(iOTResponse));
            }
        }
    }

    /* JADX INFO: compiled from: MotionSensorSensitivityPresenter.java */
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
            if (g.this.C8()) {
                g.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (g.this.C8()) {
                g.this.B8().a(td0.c.k(iOTResponse));
            }
        }
    }

    public g(zd0.a aVar, DeviceContext deviceContext) {
        this.f439b = aVar;
        this.f440c = deviceContext;
    }

    @Nullable
    private AbstractSmartDevice D8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f438d, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // ah.e
    public void i8(Integer num, Integer num2) {
        IOTContext iOTContextI = td0.c.i(this.f439b, this.f440c);
        SetMotionSensorTriggerSensitivityRequest setMotionSensorTriggerSensitivityRequest = new SetMotionSensorTriggerSensitivityRequest();
        setMotionSensorTriggerSensitivityRequest.setIndex(num);
        setMotionSensorTriggerSensitivityRequest.setValue(num2);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setMotionSensorTriggerSensitivityRequest).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f440c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f439b)).g(this.f440c).f()));
    }

    @Override // ah.e
    public void p2() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetMotionSensorConfigRequest()).withIotContext(td0.c.i(this.f439b, this.f440c)).build();
        AbstractSmartDevice abstractSmartDeviceD8 = D8(this.f440c);
        if (abstractSmartDeviceD8 == null) {
            return;
        }
        abstractSmartDeviceD8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f439b)).g(this.f440c).f()));
    }
}
