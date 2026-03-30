package yf;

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
import com.tplinkra.iot.devices.camera.impl.SetVideoResolutionRequest;
import com.tplinkra.iot.devices.camera.impl.VideoResolution;

/* JADX INFO: compiled from: KCSetResolutionPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements yf.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private IOTContext f93329b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private SmartDevice f93330c;

    /* JADX INFO: compiled from: KCSetResolutionPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ SetVideoResolutionRequest f93331c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ VideoResolution f93332d;

        a(SetVideoResolutionRequest setVideoResolutionRequest, VideoResolution videoResolution) {
            this.f93331c = setVideoResolutionRequest;
            this.f93332d = videoResolution;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.a("KCSetResolutionPresenter", "KC setResolution complete: " + this.f93331c.getVideoResolution());
            if (c.this.B8() != null) {
                c.this.B8().Cg(this.f93332d);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.a("KCSetResolutionPresenter", "KC setResolution fail: " + iOTResponse.getException().getMessage());
            if (c.this.B8() != null) {
                c.this.B8().X4();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a("KCSetResolutionPresenter", "KC setResolution fail: " + iOTResponse.getErrorCode());
            if (c.this.B8() != null) {
                c.this.B8().X4();
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        this.f93329b = new IOTContextImpl(userContext, deviceContext);
        try {
            this.f93330c = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    @Override // yf.a
    public void u5(VideoResolution videoResolution, int i11) {
        SetVideoResolutionRequest setVideoResolutionRequest = new SetVideoResolutionRequest();
        setVideoResolutionRequest.setChannel(Integer.valueOf(i11));
        setVideoResolutionRequest.setVideoResolution(videoResolution);
        this.f93330c.invoke(new IOTRequest(this.f93329b, setVideoResolutionRequest), new a(setVideoResolutionRequest, videoResolution));
    }
}
