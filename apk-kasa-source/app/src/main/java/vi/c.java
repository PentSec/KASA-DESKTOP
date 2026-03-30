package vi;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.CalibrateBrightnessRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterRequest;
import com.tplinkra.iot.devices.dimmablesmartswitch.impl.GetDimmerParameterResponse;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: SetThresholdPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<vi.b> implements vi.a {

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private static final String f91537c = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private UserContext f91538b;

    /* JADX INFO: compiled from: SetThresholdPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f91539d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f91539d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetDimmerParameterResponse getDimmerParameterResponse;
            super.d(iOTResponse);
            if (iOTResponse == null || (getDimmerParameterResponse = (GetDimmerParameterResponse) iOTResponse.getData()) == null) {
                return;
            }
            int iIntValue = getDimmerParameterResponse.getMinimumThreshold().intValue();
            Integer maximumThreshold = getDimmerParameterResponse.getMaximumThreshold();
            if (c.this.C8()) {
                c.this.B8().h8(iIntValue, false);
                if (this.f91539d.getMaxThresholdEnable() != null && this.f91539d.getMaxThresholdEnable().intValue() == 1) {
                    c.this.B8().v7(maximumThreshold, false);
                }
            }
            r.a(c.f91537c, "get min threshold: " + iIntValue);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f91537c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f91537c, "get dimmer parameters failed");
        }
    }

    /* JADX INFO: compiled from: SetThresholdPresenter.java */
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
            r.b(c.f91537c, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f91537c, "set min threshold failed");
        }
    }

    public c(UserContext userContext) {
        this.f91538b = userContext;
    }

    @Override // vi.a
    public void J5(DeviceContext deviceContext) {
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        if (zk.c.b(deviceContext)) {
            deviceContextImpl.setIsLocal(Boolean.FALSE);
        }
        DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(ContextFactory.b(this.f91538b, deviceContextImpl)).withRequest(new GetDimmerParameterRequest()).build(), new a(new b.C0358b().g(deviceContext).i(Boolean.FALSE).f(), deviceContext));
    }

    @Override // vi.a
    public void J6(DeviceContext deviceContext, int i11, Integer num) {
        CalibrateBrightnessRequest calibrateBrightnessRequest = new CalibrateBrightnessRequest();
        calibrateBrightnessRequest.setMinThreshold(Integer.valueOf(i11));
        if (num != null) {
            calibrateBrightnessRequest.setMaxThreshold(num);
        }
        DeviceContextImpl deviceContextImpl = (DeviceContextImpl) deviceContext.m129clone();
        if (zk.c.b(deviceContext)) {
            deviceContextImpl.setIsLocal(Boolean.FALSE);
        }
        DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(ContextFactory.b(this.f91538b, deviceContextImpl)).withRequest(calibrateBrightnessRequest).build(), new b(new b.C0358b().g(deviceContext).i(Boolean.FALSE).f()));
    }
}
