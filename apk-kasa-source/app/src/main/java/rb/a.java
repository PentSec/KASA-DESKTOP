package rb;

import android.util.Log;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import rb.d;

/* JADX INFO: compiled from: AbstractDeviceCommonDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public abstract class a<V extends d> extends com.tplink.hellotp.ui.mvp.e<V> implements c<V> {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f87875e = "a";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final zd0.a f87876c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.common.c f87877d;

    /* JADX INFO: renamed from: rb.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: AbstractDeviceCommonDetailPresenter.java */
    class C0702a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f87878d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0702a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f87878d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (td0.c.c(iOTResponse, GetDeviceContextResponse.class)) {
                DeviceContext deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext();
                if (a.this.C8()) {
                    DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f87878d;
                    deviceContextImpl.mergeFrom((DeviceContextImpl) deviceContext);
                    ((d) a.this.B8()).E1(deviceContextImpl);
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f87875e, Log.getStackTraceString(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f87875e, "Could not update device context");
        }
    }

    protected a(zd0.a aVar, com.tplink.hellotp.domain.device.common.c cVar) {
        this.f87876c = aVar;
        this.f87877d = cVar;
        cVar.c(this);
    }

    @Override // rb.c
    public void P1(DeviceContext deviceContext) {
        GetDeviceContextRequest getDeviceContextRequest = new GetDeviceContextRequest();
        IOTContext iOTContextI = td0.c.i(this.f87876c, deviceContext);
        this.f87877d.K0(new IOTRequest(iOTContextI, getDeviceContextRequest), new C0702a(new b.C0358b().g(deviceContext).j(iOTContextI.getUserContext()).i(Boolean.TRUE).f(), deviceContext));
    }
}
