package com.tplink.hellotp.features.device.detail.base.classa;

import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.c;
import com.tplink.hellotp.util.r;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoRequest;
import com.tplinkra.iot.devices.slot.impl.GetSlotsInfoResponse;
import com.tplinkra.iot.devices.slot.impl.SlotInfo;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.List;
import sb.b;

/* JADX INFO: compiled from: ClassADeviceDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class a extends com.tplink.hellotp.ui.mvp.a<b> implements sb.a {

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private static final String f12759d = "a";

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final zd0.a f12760b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f12761c;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.detail.base.classa.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ClassADeviceDetailPresenter.java */
    class C0248a extends c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f12762d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        C0248a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f12762d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(a.f12759d, "onComplete : getSlotsInfo");
            if (td0.c.c(iOTResponse, GetSlotsInfoResponse.class)) {
                GetSlotsInfoResponse getSlotsInfoResponse = (GetSlotsInfoResponse) iOTResponse.getData();
                a.this.F8(getSlotsInfoResponse.getSlotInfoList(), this.f12762d);
                if (a.this.C8()) {
                    a.this.B8().w5(getSlotsInfoResponse.getSlotInfoList());
                }
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(a.f12759d, "onException : getSlotsInfo" + r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(a.f12759d, "onFailed : getSlotsInfo" + r.d(iOTResponse.getException()));
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            r.a(a.f12759d, "onFinish : getSlotsInfo");
        }
    }

    a(zd0.a aVar, AppManager appManager) {
        this.f12760b = aVar;
        this.f12761c = appManager;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void F8(List<SlotInfo> list, DeviceContext deviceContext) {
        this.f12761c.i0(td0.b.m0(list, deviceContext));
    }

    @Override // sb.a
    public void R4(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f12760b), deviceContext);
        IOTRequest iOTRequest = new IOTRequest(iOTContextB, new GetSlotsInfoRequest());
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            r.b(f12759d, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            r.g(f12759d, "Could find implementation for smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequest, new C0248a(new b.C0358b().g(deviceContext).j(iOTContextB.getUserContext()).i(Boolean.FALSE).f(), deviceContext));
        }
    }
}
