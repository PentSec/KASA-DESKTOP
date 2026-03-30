package com.tplink.hellotp.features.onboarding.dimmercalibration.testcalibration;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.TestDimmerCalibrationRequest;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: TestCalibrationPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class b extends com.tplink.hellotp.ui.mvp.a<Object> implements com.tplink.hellotp.features.onboarding.dimmercalibration.testcalibration.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f18786c = "b";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContext f18787b;

    /* JADX INFO: compiled from: TestCalibrationPresenter.java */
    class a extends c {
        a(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(b.f18786c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(b.f18786c, "test calibration failed");
        }
    }

    public b(UserContext userContext) {
        this.f18787b = userContext;
    }

    @Override // com.tplink.hellotp.features.onboarding.dimmercalibration.testcalibration.a
    public void n0(DeviceContext deviceContext, int i11, int i12) {
        TestDimmerCalibrationRequest testDimmerCalibrationRequest = new TestDimmerCalibrationRequest();
        testDimmerCalibrationRequest.setDuration(Integer.valueOf(i11));
        testDimmerCalibrationRequest.setDelay(Integer.valueOf(i12));
        DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(ContextFactory.b(this.f18787b, deviceContext)).withRequest(testDimmerCalibrationRequest).build(), new a(new b.C0358b().g(deviceContext).i(Boolean.FALSE).f()));
    }
}
