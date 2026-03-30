package te;

import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;

/* JADX INFO: compiled from: SetDeviceNamePresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<b> implements te.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f90089d = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final u8.a f90090b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f90091c;

    /* JADX INFO: compiled from: SetDeviceNamePresenter.java */
    class a extends mo.a {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f90092d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ String f90093e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, String str) {
            super(bVar);
            this.f90092d = deviceContext;
            this.f90093e = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f90089d, " onComplete ");
            if (!td0.c.q(iOTResponse)) {
                if (c.this.C8()) {
                    c.this.B8().L(false);
                    c.this.B8().bd(iOTResponse);
                    return;
                }
                return;
            }
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f90092d;
            deviceContextImpl.setDeviceAlias(this.f90093e);
            c.this.F8(deviceContextImpl);
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().Ib(this.f90092d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f90089d, r.d(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().bd(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f90089d, " failed " + iOTResponse.getMsg());
            if (c.this.C8()) {
                c.this.B8().L(false);
                c.this.B8().bd(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                c.this.B8().L(false);
            }
        }
    }

    public c(u8.a aVar, AppManager appManager) {
        this.f90090b = aVar;
        this.f90091c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(DeviceContext deviceContext) {
        this.f90091c.i0(deviceContext);
    }

    @Override // te.a
    public void z(DeviceContext deviceContext, String str) {
        this.f90090b.z(deviceContext, str).c(new a(new b.C0358b().g(deviceContext).i(Boolean.FALSE).f(), deviceContext, str));
    }
}
