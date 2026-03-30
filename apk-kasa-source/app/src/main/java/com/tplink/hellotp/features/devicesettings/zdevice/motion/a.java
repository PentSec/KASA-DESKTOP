package com.tplink.hellotp.features.devicesettings.zdevice.motion;

import android.util.Log;
import androidx.annotation.NonNull;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.AbstractSmartDevice;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.sensor.impl.SensorDeviceState;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityRequest;
import com.tplinkra.iot.devices.sensor.impl.SetSensitivityResponse;
import hh.b;
import td0.c;

/* JADX INFO: compiled from: MotionSensitivitySettingPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<b> implements hh.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f17686d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final AppManager f17687b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f17688c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.zdevice.motion.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: MotionSensitivitySettingPresenter.java */
    class C0299a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f17689c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ MotionSensitivity f17690d;

        C0299a(DeviceContext deviceContext, MotionSensitivity motionSensitivity) {
            this.f17689c = deviceContext;
            this.f17690d = motionSensitivity;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (c.c(iOTResponse, SetSensitivityResponse.class)) {
                a.this.E8(this.f17689c, Integer.valueOf(this.f17690d.getSensitivityLevel()));
                if (a.this.C8()) {
                    a.this.B8().l3(this.f17690d);
                    a.this.B8().L(false);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(a.f17686d, Log.getStackTraceString(iOTResponse.getException()));
            SensorDeviceState sensorDeviceState = (SensorDeviceState) td0.b.e(this.f17689c, SensorDeviceState.class);
            if (sensorDeviceState != null) {
                Integer sensitivity = sensorDeviceState.getSensitivity();
                if (a.this.C8()) {
                    a.this.B8().l3(MotionSensitivity.fromValue(sensitivity));
                    a.this.B8().L(false);
                    a.this.B8().n(iOTResponse);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f17686d, "Could not set sensitivity level");
            SensorDeviceState sensorDeviceState = (SensorDeviceState) td0.b.e(this.f17689c, SensorDeviceState.class);
            if (sensorDeviceState != null) {
                Integer sensitivity = sensorDeviceState.getSensitivity();
                if (a.this.C8()) {
                    a.this.B8().l3(MotionSensitivity.fromValue(sensitivity));
                    a.this.B8().L(false);
                    a.this.B8().n(iOTResponse);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            super.i(iOTResponse);
            a.this.E8(this.f17689c, Integer.valueOf(this.f17690d.getSensitivityLevel()));
            if (a.this.C8()) {
                a.this.B8().l3(this.f17690d);
            }
        }
    }

    a(zd0.a aVar, AppManager appManager) {
        this.f17688c = aVar;
        this.f17687b = appManager;
    }

    protected void E8(DeviceContext deviceContext, Integer num) {
        SensorDeviceState sensorDeviceState = (SensorDeviceState) td0.b.e(deviceContext, SensorDeviceState.class);
        if (sensorDeviceState == null || num == null) {
            return;
        }
        sensorDeviceState.setSensitivity(num);
        this.f17687b.i0(deviceContext);
    }

    @Override // hh.a
    public void t4(DeviceContext deviceContext, @NonNull MotionSensitivity motionSensitivity) {
        SetSensitivityRequest setSensitivityRequest = new SetSensitivityRequest();
        setSensitivityRequest.setSensitivity(Integer.valueOf(motionSensitivity.getSensitivityLevel()));
        try {
            ((AbstractSmartDevice) DeviceFactory.resolve(deviceContext.getDeviceType(), c.t(deviceContext.getModel()))).invoke(IOTRequest.builder().withRequest(setSensitivityRequest).withIotContext(c.i(this.f17688c, deviceContext)).build(), new C0299a(deviceContext, motionSensitivity));
        } catch (Exception e11) {
            r.b(f17686d, Log.getStackTraceString(e11));
        }
    }
}
