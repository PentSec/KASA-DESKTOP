package jg;

import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoRequest;
import com.tplinkra.iot.devices.smartplug.impl.GetSetupInfoResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: HomkeKitSetupInfoComponentPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0007¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¨\u0006\n"}, d2 = {"Ljg/d;", "Lcom/tplink/hellotp/ui/mvp/a;", "Ljg/c;", "Ljg/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "M4", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class d extends com.tplink.hellotp.ui.mvp.a<c> implements b {
    @Override // jg.b
    public void M4(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(zd0.a.r(), deviceContext)).request(new GetSetupInfoRequest()).build();
        DeviceFactory.resolve(iOTRequestBuild, deviceContext).invoke(iOTRequestBuild, new a());
    }

    /* JADX INFO: compiled from: HomkeKitSetupInfoComponentPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"jg/d$a", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class a extends AndroidResponseHandler {
        a() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            c cVarB8;
            if (td0.c.c(iOTResponse, GetSetupInfoResponse.class)) {
                GetSetupInfoResponse getSetupInfoResponse = (GetSetupInfoResponse) (iOTResponse != null ? iOTResponse.getData() : null);
                if (getSetupInfoResponse == null || (cVarB8 = d.this.B8()) == null) {
                    return;
                }
                String setupCode = getSetupInfoResponse.getSetupCode();
                j.g(setupCode, "getSetupInfoResponse.setupCode");
                String setupPayload = getSetupInfoResponse.getSetupPayload();
                j.g(setupPayload, "getSetupInfoResponse.setupPayload");
                cVarB8.n6(setupCode, setupPayload);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
        }
    }
}
