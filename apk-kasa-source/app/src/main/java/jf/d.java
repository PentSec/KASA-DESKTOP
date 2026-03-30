package jf;

import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubNetworkInfoPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0011\b\u0016\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u000e"}, d2 = {"Ljf/d;", "Lcom/tplink/hellotp/ui/mvp/a;", "Ljf/c;", "Ljf/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "f1", "Lzd0/a;", "b", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends com.tplink.hellotp.ui.mvp.a<c> implements b {

    /* JADX INFO: renamed from: b, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: compiled from: CameraHubNetworkInfoPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"jf/d$a", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ d f79993d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, d dVar) {
            super(bVar);
            this.f79993d = dVar;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            int iIntValue;
            super.d(iOTResponse);
            Object data = iOTResponse != null ? iOTResponse.getData() : null;
            GetDeviceContextResponse getDeviceContextResponse = data instanceof GetDeviceContextResponse ? (GetDeviceContextResponse) data : null;
            if (getDeviceContextResponse != null) {
                d dVar = this.f79993d;
                DeviceContext deviceContext = getDeviceContextResponse.getDeviceContext();
                Integer rssi = deviceContext != null ? deviceContext.getRSSI() : null;
                if (rssi == null) {
                    iIntValue = -1;
                } else {
                    j.g(rssi, "it.deviceContext?.rssi ?: -1");
                    iIntValue = rssi.intValue();
                }
                c cVarB8 = dVar.B8();
                if (cVarB8 != null) {
                    cVarB8.F6(iIntValue);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            super.f(iOTResponse);
            String exceptionString = td0.c.k(iOTResponse);
            c cVarB8 = this.f79993d.B8();
            if (cVarB8 != null) {
                j.g(exceptionString, "exceptionString");
                cVarB8.a(exceptionString);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            super.g(iOTResponse);
            String errorString = td0.c.j(iOTResponse);
            c cVarB8 = this.f79993d.B8();
            if (cVarB8 != null) {
                j.g(errorString, "errorString");
                cVarB8.a(errorString);
            }
        }
    }

    public d(zd0.a appConfig) {
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // jf.b
    public void f1(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(new GetDeviceContextRequest()).deviceContext(deviceContext).userContext(td0.c.o(this.appConfig)).build();
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        com.tplink.hellotp.util.b bVarF = com.tplink.hellotp.util.b.a().g(deviceContext).i(Boolean.FALSE).f();
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new a(bVarF, this));
        }
    }
}
