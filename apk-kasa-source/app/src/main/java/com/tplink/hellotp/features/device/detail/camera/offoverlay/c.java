package com.tplink.hellotp.features.device.detail.camera.offoverlay;

import android.util.Log;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.SetEnableRequest;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: CameraOffOverlayPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
class c extends e<b> implements com.tplink.hellotp.features.device.detail.camera.offoverlay.a {

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private static final String f13161f = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final UserContext f13162c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final AppManager f13163d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.common.c f13164e;

    /* JADX INFO: compiled from: CameraOffOverlayPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13165d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ AndroidResponseHandler f13166e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
            super(bVar);
            this.f13165d = deviceContext;
            this.f13166e = androidResponseHandler;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(this.f13165d, CameraDeviceState.class);
            if (cameraDeviceState != null) {
                cameraDeviceState.setSwitchState(CameraSwitchState.ON);
                c.this.f13163d.i0(this.f13165d);
            }
            if (c.this.C8()) {
                ((b) c.this.B8()).H1(false);
            }
            AndroidResponseHandler androidResponseHandler = this.f13166e;
            if (androidResponseHandler != null) {
                androidResponseHandler.d(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f13161f, Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                ((b) c.this.B8()).H1(false);
            }
            AndroidResponseHandler androidResponseHandler = this.f13166e;
            if (androidResponseHandler != null) {
                androidResponseHandler.f(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f13161f, "On failed to enable camera");
            if (c.this.C8()) {
                ((b) c.this.B8()).H1(false);
            }
            AndroidResponseHandler androidResponseHandler = this.f13166e;
            if (androidResponseHandler != null) {
                androidResponseHandler.g(iOTResponse);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            if (c.this.C8()) {
                ((b) c.this.B8()).H1(false);
            }
        }
    }

    c(UserContext userContext, AppManager appManager, com.tplink.hellotp.domain.device.common.c cVar) {
        this.f13162c = userContext;
        this.f13163d = appManager;
        this.f13164e = cVar;
        cVar.c(this);
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.offoverlay.a
    public void O4(DeviceContext deviceContext, AndroidResponseHandler androidResponseHandler) {
        IOTContext iOTContextB = ContextFactory.b(this.f13162c, deviceContext);
        SetEnableRequest setEnableRequest = new SetEnableRequest();
        Boolean bool = Boolean.TRUE;
        setEnableRequest.setEnable(bool);
        this.f13164e.K0(IOTRequest.builder().iotContext(iOTContextB).request(setEnableRequest).build(), new a(new b.C0358b().g(deviceContext).i(bool).j(this.f13162c).f(), deviceContext, androidResponseHandler));
    }
}
