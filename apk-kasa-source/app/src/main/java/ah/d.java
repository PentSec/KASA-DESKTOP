package ah;

import android.content.Context;
import androidx.annotation.Nullable;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetMotionSensorConfigResponse;
import com.tplinkra.iot.devices.smartplug.impl.SetMotionSensorEnableRequest;

/* JADX INFO: compiled from: MotionSensorPresent.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<c> implements ah.b {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f431e = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f432b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f433c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private Context f434d;

    /* JADX INFO: compiled from: MotionSensorPresent.java */
    class a extends com.tplink.hellotp.util.c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8() && td0.c.c(iOTResponse, GetMotionSensorConfigResponse.class)) {
                GetMotionSensorConfigResponse getMotionSensorConfigResponse = (GetMotionSensorConfigResponse) iOTResponse.getData();
                r.a(d.f431e, JsonUtils.p(getMotionSensorConfigResponse));
                d.this.B8().Je(ah.a.a(getMotionSensorConfigResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                String strK = td0.c.k(iOTResponse);
                r.a(d.f431e, strK);
                d.this.B8().a(strK);
                d.this.B8().Je(null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (d.this.C8()) {
                String strJ = td0.c.j(iOTResponse);
                r.a(d.f431e, strJ);
                d.this.B8().a(strJ);
                d.this.B8().Je(null);
            }
        }
    }

    /* JADX INFO: compiled from: MotionSensorPresent.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f436d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, boolean z11) {
            super(bVar);
            this.f436d = z11;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().s7(false);
                d.this.B8().g0(this.f436d);
            }
            if (this.f436d) {
                return;
            }
            ie.b.c(d.this.f434d).d("TAG_SMART_MODE_SENSOR_NEED_DETAIL_INDICATOR" + d.this.f433c.getDeviceId(), false);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().g0(!this.f436d);
                d.this.B8().a(td0.c.k(iOTResponse));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            if (d.this.C8()) {
                d.this.B8().g0(!this.f436d);
                d.this.B8().a(td0.c.k(iOTResponse));
            }
        }
    }

    public d(zd0.a aVar, DeviceContext deviceContext, Context context) {
        this.f432b = aVar;
        this.f433c = deviceContext;
        this.f434d = context;
    }

    @Nullable
    private AbstractSmartDevice G8(DeviceContext deviceContext) {
        if (deviceContext == null) {
            return null;
        }
        try {
            return (AbstractSmartDevice) DeviceFactory.resolve(deviceContext);
        } catch (Exception e11) {
            r.c(f431e, "Failed to resolve device", e11);
            return null;
        }
    }

    @Override // ah.b
    public void o8(boolean z11) {
        IOTContext iOTContextI = td0.c.i(this.f432b, this.f433c);
        SetMotionSensorEnableRequest setMotionSensorEnableRequest = new SetMotionSensorEnableRequest();
        setMotionSensorEnableRequest.setEnable(Integer.valueOf(z11 ? 1 : 0));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setMotionSensorEnableRequest).withIotContext(iOTContextI).build();
        AbstractSmartDevice abstractSmartDeviceG8 = G8(this.f433c);
        if (abstractSmartDeviceG8 == null) {
            return;
        }
        B8().s7(true);
        abstractSmartDeviceG8.invoke(iOTRequestBuild, new b(new b.C0358b().j(td0.c.o(this.f432b)).g(this.f433c).f(), z11));
    }

    @Override // ah.b
    public void y8() {
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(new GetMotionSensorConfigRequest()).withIotContext(td0.c.i(this.f432b, this.f433c)).build();
        AbstractSmartDevice abstractSmartDeviceG8 = G8(this.f433c);
        if (abstractSmartDeviceG8 == null) {
            return;
        }
        abstractSmartDeviceG8.invoke(iOTRequestBuild, new a(new b.C0358b().j(td0.c.o(this.f432b)).g(this.f433c).f()));
    }
}
