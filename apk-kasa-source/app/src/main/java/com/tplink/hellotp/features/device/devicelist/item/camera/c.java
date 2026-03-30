package com.tplink.hellotp.features.device.devicelist.item.camera;

import android.util.Log;
import com.tplink.hellotp.features.device.detail.camera.pantilt.motorrectify.MotorRectifyState;
import com.tplink.hellotp.features.device.devicelist.DeviceListItemViewModel;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateResponse;
import com.tplinkra.iot.devices.camera.impl.SetEnableRequest;
import com.tplinkra.iot.factory.ContextFactory;

/* JADX INFO: compiled from: CameraListItemPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends e<com.tplink.hellotp.features.device.devicelist.item.camera.b> implements com.tplink.hellotp.features.device.devicelist.item.camera.a {

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f15011i = "c";

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    private final AppManager f15012c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    private final com.tplink.hellotp.discovery.d f15013d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private final UserContext f15014e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private final com.tplink.hellotp.data.kasacare.a f15015f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private final com.tplink.hellotp.domain.device.common.c f15016g;

    /* JADX INFO: compiled from: CameraListItemPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f15017d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ DeviceListItemViewModel f15018e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, boolean z11, DeviceListItemViewModel deviceListItemViewModel) {
            super(bVar);
            this.f15017d = z11;
            this.f15018e = deviceListItemViewModel;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.e(c.f15011i, "On Success to enable camera: " + String.valueOf(this.f15017d));
            c.this.I8(this.f15018e, this.f15017d);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).setPowerButtonView(this.f15017d, this.f15018e.a());
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f15011i, "On Exception to enable camera " + Log.getStackTraceString(iOTResponse.getException()));
            if (c.this.C8()) {
                c.this.I8(this.f15018e, !this.f15017d);
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).setPowerButtonView(!this.f15017d, this.f15018e.a());
            }
            c.this.H8();
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f15011i, "On failed to enable camera");
            if (c.this.C8()) {
                c.this.I8(this.f15018e, !this.f15017d);
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).setPowerButtonView(!this.f15017d, this.f15018e.a());
            }
            c.this.H8();
        }
    }

    /* JADX INFO: compiled from: CameraListItemPresenter.java */
    class b extends com.tplink.hellotp.util.c {
        b(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetPtzRectifyStateResponse getPtzRectifyStateResponse;
            super.d(iOTResponse);
            r.a(c.f15011i, "queryMotorRectifyState success");
            if (iOTResponse == null || (getPtzRectifyStateResponse = (GetPtzRectifyStateResponse) iOTResponse.getData()) == null) {
                return;
            }
            boolean zEquals = MotorRectifyState.RECTIFYING.equals(MotorRectifyState.fromValue(getPtzRectifyStateResponse.getRectifyStatus()));
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).Zb(zEquals);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).Zb(false);
            }
            r.b(c.f15011i, "queryMotorRectifyState exception");
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (c.this.C8()) {
                ((com.tplink.hellotp.features.device.devicelist.item.camera.b) c.this.B8()).Zb(false);
            }
            r.b(c.f15011i, "queryMotorRectifyState failed");
        }
    }

    /* JADX INFO: renamed from: com.tplink.hellotp.features.device.devicelist.item.camera.c$c, reason: collision with other inner class name */
    /* JADX INFO: compiled from: CameraListItemPresenter.java */
    class RunnableC0274c implements Runnable {
        RunnableC0274c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            c.this.f15013d.o();
        }
    }

    public c(UserContext userContext, AppManager appManager, com.tplink.hellotp.discovery.d dVar, com.tplink.hellotp.data.kasacare.a aVar, com.tplink.hellotp.domain.device.common.c cVar) {
        this.f15014e = userContext;
        this.f15012c = appManager;
        this.f15013d = dVar;
        this.f15015f = aVar;
        aVar.c(this);
        this.f15016g = cVar;
        cVar.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void H8() {
        new Thread(new RunnableC0274c()).start();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I8(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContextC, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setSwitchState(z11 ? CameraSwitchState.ON : CameraSwitchState.OFF);
            this.f15012c.i0(deviceContextC);
        }
        deviceListItemViewModel.k(deviceContextC);
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.a
    public void C1(DeviceListItemViewModel deviceListItemViewModel) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTContext iOTContextB = ContextFactory.b(this.f15014e, deviceContextC);
        this.f15016g.K0(IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetPtzRectifyStateRequest()).build(), new b(new b.C0358b().g(deviceContextC).i(Boolean.TRUE).j(this.f15014e).f()));
    }

    @Override // com.tplink.hellotp.features.device.devicelist.item.camera.a
    public void c(DeviceListItemViewModel deviceListItemViewModel, boolean z11) {
        DeviceContext deviceContextC = deviceListItemViewModel.c();
        IOTContext iOTContextB = ContextFactory.b(this.f15014e, deviceContextC);
        SetEnableRequest setEnableRequest = new SetEnableRequest();
        setEnableRequest.setEnable(Boolean.valueOf(z11));
        this.f15016g.K0(IOTRequest.builder().withIotContext(iOTContextB).withRequest(setEnableRequest).build(), new a(new b.C0358b().g(deviceContextC).i(Boolean.TRUE).j(this.f15014e).f(), z11, deviceListItemViewModel));
    }
}
