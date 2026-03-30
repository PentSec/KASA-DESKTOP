package bc;

import android.util.Log;
import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f;
import com.tplink.hellotp.features.devicesettings.camera.sirensettings.SirenDuration;
import com.tplink.hellotp.features.kasacare.d;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.UserContext;
import com.tplinkra.iot.context.IOTContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenConfigResponse;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateRequest;
import com.tplinkra.iot.devices.siren.impl.GetSirenStateResponse;
import com.tplinkra.iot.factory.ContextFactory;
import vb.p;

/* JADX INFO: compiled from: OutdoorCameraDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class c extends p<bc.b> implements bc.a {

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    private static final String f1180y = "c";

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    private IOTContext f1181w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private SmartDevice f1182x;

    /* JADX INFO: compiled from: OutdoorCameraDetailPresenter.java */
    class a extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f1183d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        a(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f1183d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            if (iOTResponse == null || iOTResponse.getData() == null || !(iOTResponse.getData() instanceof GetSirenStateResponse)) {
                return;
            }
            GetSirenStateResponse getSirenStateResponse = (GetSirenStateResponse) iOTResponse.getData();
            long J = Utils.J(getSirenStateResponse.getTimeLeft(), SirenDuration.SHORT.getValue());
            r.a(c.f1180y, "Get camera siren status successful. time_left - " + J);
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Lb(getSirenStateResponse.getState().intValue() == 1, J);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f1180y, r.d(iOTResponse.getException()));
            long jD9 = c.this.d9(this.f1183d);
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Z8(false, jD9);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.b(c.f1180y, "Failed to get camera siren status.");
            long jD9 = c.this.d9(this.f1183d);
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Z8(false, jD9);
            }
        }
    }

    /* JADX INFO: compiled from: OutdoorCameraDetailPresenter.java */
    class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ DeviceContext f1185d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, DeviceContext deviceContext) {
            super(bVar);
            this.f1185d = deviceContext;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
            r.a(c.f1180y, "Get Siren Config Request: onComplete ");
            if (!td0.c.c(iOTResponse, GetSirenConfigResponse.class)) {
                if (c.this.C8()) {
                    ((bc.b) c.this.B8()).Z8(false, c.this.d9(this.f1185d));
                    return;
                }
                return;
            }
            GetSirenConfigResponse getSirenConfigResponse = (GetSirenConfigResponse) iOTResponse.getData();
            int iJ = Utils.J(getSirenConfigResponse.getDuration(), SirenDuration.SHORT.getValue());
            c.this.e9(this.f1185d, Integer.valueOf(iJ));
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Z8(Utils.O(getSirenConfigResponse.getEnable(), false), iJ);
                c.this.c9(this.f1185d);
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            r.b(c.f1180y, "Get Siren Config Request: onException " + iOTResponse.getException().getMessage());
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Z8(false, c.this.d9(this.f1185d));
            }
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            r.a(c.f1180y, "Get Siren Config Request: onFailed " + iOTResponse.getErrorCode());
            if (c.this.C8()) {
                ((bc.b) c.this.B8()).Z8(false, c.this.d9(this.f1185d));
            }
        }
    }

    public c(AppManager appManager, zd0.a aVar, d dVar, com.tplink.hellotp.data.cvr.cvrstatus.a aVar2, com.tplink.hellotp.features.kasacare.featurechecker.a aVar3, com.tplink.hellotp.domain.cameracloudservice.a aVar4, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a aVar5, f fVar, com.tplink.hellotp.domain.device.authentication.a aVar6, p8.a aVar7, DeviceContext deviceContext) {
        super(appManager, aVar, dVar, aVar2, aVar3, aVar4, aVar5, fVar, aVar6, aVar7);
        this.f1181w = new IOTContextImpl(td0.c.o(aVar), deviceContext);
        try {
            this.f1182x = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        } catch (UnknownDeviceException e11) {
            e11.printStackTrace();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public long d9(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState;
        long value = SirenDuration.SHORT.getValue();
        return (deviceContext == null || (cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class)) == null) ? value : Utils.J(cameraDeviceState.getSirenDuration(), r0.getValue());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void e9(DeviceContext deviceContext, Integer num) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        if (cameraDeviceState != null) {
            cameraDeviceState.setSirenDuration(Integer.valueOf(Utils.J(num, SirenDuration.SHORT.getValue())));
        }
        this.f91315c.i0(deviceContext);
    }

    @Override // bc.a
    public void D4(DeviceContext deviceContext) {
        GetSirenConfigRequest getSirenConfigRequest = new GetSirenConfigRequest();
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f91316d), deviceContext);
        SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(getSirenConfigRequest).build();
        if (smartDeviceResolve != null) {
            smartDeviceResolve.invoke(iOTRequestBuild, new b(new b.C0358b().g(deviceContext).j(iOTContextB.getUserContext()).i(Boolean.FALSE).f(), deviceContext));
        } else if (C8()) {
            ((bc.b) B8()).Z8(false, d9(deviceContext));
        }
    }

    public void c9(DeviceContext deviceContext) {
        try {
            UserContext userContextO = td0.c.o(this.f91316d);
            IOTContext iOTContextB = ContextFactory.b(userContextO, deviceContext);
            DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetSirenStateRequest()).build(), new a(new b.C0358b().g(deviceContext).i(Boolean.TRUE).j(userContextO).f(), deviceContext));
        } catch (UnknownDeviceException e11) {
            r.b(f1180y, Log.getStackTraceString(e11));
        }
    }
}
