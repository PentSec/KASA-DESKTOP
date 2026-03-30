package zg;

import android.util.Log;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetDefaultManualActionResponse;
import com.tplinkra.iot.devices.smartplug.impl.model.ManualAction;

/* JADX INFO: compiled from: ManualControlsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class d extends com.tplink.hellotp.ui.mvp.a<b> implements zg.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f93835d = "d";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private zd0.a f93836b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private DeviceContext f93837c;

    /* JADX INFO: compiled from: ManualControlsPresenter.java */
    class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetDefaultManualActionResponse getDefaultManualActionResponse;
            if (td0.c.c(iOTResponse, GetDefaultManualActionResponse.class) && (getDefaultManualActionResponse = (GetDefaultManualActionResponse) iOTResponse.getData()) != null && d.this.C8()) {
                ManualAction manualAction = getDefaultManualActionResponse.getManualAction();
                c cVar = new c();
                cVar.g(manualAction.getOnBrightnessResumeType());
                cVar.f(manualAction.getOnBrightnessResumeValue());
                cVar.i(manualAction.getOnFadeInTime());
                cVar.h(manualAction.getOnFadeOutTime());
                if (d.this.B8() != null) {
                    d.this.B8().W2(cVar);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            Log.e(d.f93835d, "onFailed: " + iOTResponse.getException().getMessage());
            if (d.this.B8() != null) {
                d.this.B8().a(iOTResponse.getMsg());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            Log.e(d.f93835d, "onFailed: " + iOTResponse.getMsg());
            if (d.this.B8() != null) {
                d.this.B8().a(iOTResponse.getMsg());
            }
        }
    }

    public d(zd0.a aVar, DeviceContext deviceContext) {
        this.f93836b = aVar;
        this.f93837c = deviceContext;
    }

    @Override // zg.a
    public void w() {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextI = td0.c.i(this.f93836b, this.f93837c);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextI).withRequest(new GetDefaultManualActionRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(iOTRequestBuild, this.f93837c);
        } catch (UnknownDeviceException e11) {
            Log.e(f93835d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            Log.e(f93835d, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new a());
        }
    }
}
