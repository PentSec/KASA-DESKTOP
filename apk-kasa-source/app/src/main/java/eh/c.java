package eh;

import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoResponse;
import com.tplinkra.iot.devices.slot.impl.SetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.List;

/* JADX INFO: compiled from: SwapSlotsPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends com.tplink.hellotp.ui.mvp.a<eh.b> implements eh.a {

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f75184e = "c";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private SmartDevice f75185b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private IOTContext f75186c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private DeviceContext f75187d;

    /* JADX INFO: compiled from: SwapSlotsPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ AppManager f75188d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ List f75189e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, AppManager appManager, List list) {
            super(bVar);
            this.f75188d = appManager;
            this.f75189e = list;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(c.f75184e, "onComplete : setSlotsInfo");
            this.f75188d.i0(td0.b.m0(this.f75189e, c.this.f75187d));
            if (c.this.C8()) {
                c.this.B8().d2(this.f75189e);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f75184e, "onException : setSlotsInfo" + Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().d2(null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f75184e, "onFailed : setSlotsInfo");
            if (c.this.C8()) {
                c.this.B8().d2(null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            r.b(c.f75184e, "onFinish : setSlotsInfo");
            if (c.this.C8()) {
                c.this.B8().L6(false);
            }
        }
    }

    /* JADX INFO: compiled from: SwapSlotsPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(c.f75184e, "onComplete : getSlotsInfo");
            if (td0.c.c(iOTResponse, GetSlotsInfoResponse.class)) {
                GetSlotsInfoResponse getSlotsInfoResponse = (GetSlotsInfoResponse) iOTResponse.getData();
                if (!c.this.C8() || getSlotsInfoResponse == null || getSlotsInfoResponse.getSlotInfoList().isEmpty()) {
                    return;
                }
                c.this.B8().ie(getSlotsInfoResponse.getSlotInfoList());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f75184e, "onException : getSlotsInfo" + Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.B8().ie(null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f75184e, "onFailed : getSlotsInfo");
            if (c.this.C8()) {
                c.this.B8().ie(null);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            r.b(c.f75184e, "onFinish : getSlotsInfo");
            if (c.this.C8()) {
                c.this.B8().L6(false);
            }
        }
    }

    public c(DeviceContext deviceContext, UserContext userContext) {
        if (deviceContext != null) {
            this.f75187d = deviceContext;
            try {
                this.f75185b = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
                this.f75186c = ContextFactory.b(userContext, deviceContext);
            } catch (UnknownDeviceException unused) {
                r.b(f75184e, " UnknownDeviceException");
            }
        }
    }

    @Override // eh.a
    public void I7() {
        if (this.f75185b != null) {
            this.f75185b.invoke(new IOTRequest(this.f75186c, new GetSlotsInfoRequest()), new b(new b.C0358b().g(this.f75187d).j(this.f75186c.getUserContext()).i(Boolean.FALSE).f()));
        }
    }

    @Override // eh.a
    public void w2(List<SlotInfo> list, AppManager appManager) {
        if (this.f75185b != null) {
            SetSlotsInfoRequest setSlotsInfoRequest = new SetSlotsInfoRequest();
            setSlotsInfoRequest.setSlotInfoList(list);
            this.f75185b.invoke(new IOTRequest(this.f75186c, setSlotsInfoRequest), new a(new b.C0358b().g(this.f75187d).j(this.f75186c.getUserContext()).i(Boolean.TRUE).f(), appManager, list));
        }
    }
}
