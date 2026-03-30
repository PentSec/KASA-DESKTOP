package hc;

import android.os.Handler;
import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.common.FirmwareDownloadProgress;
import com.tplinkra.iot.devices.common.GetSystemInfoRequest;
import com.tplinkra.iot.devices.common.GetSystemInfoResponse;
import com.tplinkra.iot.devices.common.UpdateFwRequest;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: CameraUpgradeFwPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<hc.b> implements hc.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f77176i = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f77177b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private UserContext f77178c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f77179d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private AppManager f77180e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private boolean f77181f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private int f77182g;

    /* JADX INFO: compiled from: CameraUpgradeFwPresenter.java */
    class a extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f77183c;

        a(AndroidResponseHandler androidResponseHandler) {
            this.f77183c = androidResponseHandler;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f77176i, "KC getDownloadStatus: onComplete");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f77176i, "KC getDownloadStatus: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77176i, "KC getDownloadStatus: onFailed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void i(IOTResponse iOTResponse) {
            FirmwareDownloadProgress firmwareDownloadProgress;
            if (iOTResponse == null || (firmwareDownloadProgress = (FirmwareDownloadProgress) iOTResponse.getData()) == null || !c.this.C8()) {
                return;
            }
            c.this.B8().ub(firmwareDownloadProgress.getDownloadProgress().intValue());
            r.e(c.f77176i, "KC getDownloadStatus: onProgress  ratio : " + firmwareDownloadProgress.getDownloadProgress() + " status : " + firmwareDownloadProgress.getFwUpdateStatus());
            if (firmwareDownloadProgress.getDownloadProgress().intValue() == 100) {
                c.this.N8(this.f77183c);
            }
        }
    }

    /* JADX INFO: compiled from: CameraUpgradeFwPresenter.java */
    class b implements Runnable {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f77185a;

        /* JADX INFO: renamed from: b, reason: collision with root package name */
        final /* synthetic */ Handler f77186b;

        b(AndroidResponseHandler androidResponseHandler, Handler handler) {
            this.f77185a = androidResponseHandler;
            this.f77186b = handler;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (c.this.f77181f || c.this.f77182g > 5) {
                return;
            }
            c.J8(c.this);
            c.this.D8(this.f77185a);
            this.f77186b.postDelayed(this, 20000L);
        }
    }

    /* JADX INFO: renamed from: hc.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraUpgradeFwPresenter.java */
    class C0512c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f77188c;

        C0512c(AndroidResponseHandler androidResponseHandler) {
            this.f77188c = androidResponseHandler;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            r.e(c.f77176i, "KC getSystemInfo in firmware update: onComplete");
            if (((GetSystemInfoResponse) iOTResponse.getData()).getUpdating().booleanValue() || c.this.f77181f) {
                return;
            }
            c.this.f77181f = true;
            CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(c.this.f77179d, CameraDeviceState.class);
            if (cameraDeviceState != null) {
                cameraDeviceState.setUpdating(Boolean.FALSE);
                c.this.f77180e.i0(c.this.f77179d);
            }
            this.f77188c.d(iOTResponse);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            r.b(c.f77176i, "KC getSystemInfo in firmware update: onException");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f77176i, "KC getSystemInfo in firmware update: onFailed");
        }
    }

    public c(UserContext userContext, AppManager appManager) {
        this.f77178c = userContext;
        this.f77180e = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void D8(AndroidResponseHandler androidResponseHandler) {
        IOTContext iOTContextB = ContextFactory.b(this.f77178c, this.f77179d);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetSystemInfoRequest()).build();
        try {
            this.f77177b = DeviceFactory.resolve(this.f77179d.getDeviceType(), DiscoveryUtils.a(this.f77179d.getModel(), this.f77179d.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f77176i, Log.getStackTraceString(e11));
        }
        SmartDevice smartDevice = this.f77177b;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequestBuild, new C0512c(androidResponseHandler));
        } else {
            r.b(f77176i, "Could not resolve smart device");
        }
    }

    static /* synthetic */ int J8(c cVar) {
        int i11 = cVar.f77182g;
        cVar.f77182g = i11 + 1;
        return i11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void N8(AndroidResponseHandler androidResponseHandler) {
        this.f77182g = 0;
        this.f77181f = false;
        Handler handler = new Handler();
        handler.postDelayed(new b(androidResponseHandler, handler), 60000L);
    }

    @Override // hc.a
    public void Z(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        this.f77179d = deviceContext;
        IOTContext iOTContextB = ContextFactory.b(this.f77178c, deviceContext);
        UpdateFwRequest updateFwRequest = new UpdateFwRequest();
        Boolean bool = Boolean.FALSE;
        updateFwRequest.setRequireFwDownload(bool);
        updateFwRequest.setRequireDownloadStatus(Boolean.TRUE);
        updateFwRequest.setRequireFlash(bool);
        updateFwRequest.setPullingInterval(1000L);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(updateFwRequest).build();
        try {
            this.f77177b = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            r.b(f77176i, Log.getStackTraceString(e11));
        }
        SmartDevice smartDevice = this.f77177b;
        if (smartDevice != null) {
            smartDevice.invoke(iOTRequestBuild, new a(androidResponseHandler));
        } else {
            r.b(f77176i, "Could not resolve smart device");
        }
    }
}
