package zf;

import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoRotationDegreeResponse;
import com.tplinkra.iot.devices.camera.impl.SetVideoRotationDegreeRequest;

/* JADX INFO: compiled from: KCSetRotationPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<zf.b> implements zf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f93825b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f93826c;

    /* JADX INFO: compiled from: KCSetRotationPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SetVideoRotationDegreeRequest f93827c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ Integer f93828d;

        a(SetVideoRotationDegreeRequest setVideoRotationDegreeRequest, Integer num) {
            this.f93827c = setVideoRotationDegreeRequest;
            this.f93828d = num;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC setRotation: onComplete" + this.f93827c.getRotationDegree());
            if (c.this.B8() != null) {
                c.this.B8().lf(this.f93828d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC setRotation: onException " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().z7();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC setRotation: onFailed " + iOTResponse.getErrorCode());
            if (c.this.B8() != null) {
                c.this.B8().z7();
            }
        }
    }

    /* JADX INFO: compiled from: KCSetRotationPresenter.java */
    class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC getRotation: onComplete");
            if (c.this.B8() == null || iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            c.this.B8().c0(((GetVideoRotationDegreeResponse) iOTResponse.getData()).getRotationDegree());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC getRotation: onFailed " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().z7();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCSetRotationPresenter", "KC getRotation: onFailed " + iOTResponse.getErrorCode());
            if (c.this.B8() != null) {
                c.this.B8().z7();
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        this.f93825b = new IOTContextImpl(userContext, deviceContext);
        try {
            this.f93826c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // zf.a
    public void V7() {
        IOTRequest iOTRequest = new IOTRequest(this.f93825b, new GetVideoRotationDegreeRequest());
        SmartDevice smartDevice = this.f93826c;
        if (smartDevice == null) {
            B8().z7();
        } else {
            smartDevice.invoke(iOTRequest, new b());
        }
    }

    @Override // zf.a
    public void n(Integer num) {
        SetVideoRotationDegreeRequest setVideoRotationDegreeRequest = new SetVideoRotationDegreeRequest();
        setVideoRotationDegreeRequest.setRotationDegree(num);
        IOTRequest iOTRequest = new IOTRequest(this.f93825b, setVideoRotationDegreeRequest);
        SmartDevice smartDevice = this.f93826c;
        if (smartDevice == null) {
            B8().z7();
        } else {
            smartDevice.invoke(iOTRequest, new a(setVideoRotationDegreeRequest, num));
        }
    }
}
