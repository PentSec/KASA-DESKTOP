package vb;

import android.util.Log;
import com.tplink.hellotp.data.cvr.cvrstatus.CVRStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus;
import com.tplink.hellotp.domain.sdcardsetting.SDCardStatus;
import com.tplink.hellotp.features.device.detail.camera.cvr.CameraCVRStatus;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.cache.CachePolicy;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.common.utils.Utils;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTContext;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.CameraDeviceState;
import com.tplinkra.iot.devices.camera.impl.CameraSwitchState;
import com.tplinkra.iot.devices.camera.impl.GetCloudStorageStatusResponse;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigRequest;
import com.tplinkra.iot.devices.camera.impl.GetMicConfigResponse;
import com.tplinkra.iot.devices.camera.impl.GetPlaybackInfoRequest;
import com.tplinkra.iot.devices.camera.impl.GetPlaybackInfoResponse;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusRequest;
import com.tplinkra.iot.devices.camera.impl.GetVideoOnDemandStatusResponse;
import com.tplinkra.iot.devices.common.GetDeviceContextRequest;
import com.tplinkra.iot.devices.common.GetDeviceContextResponse;
import com.tplinkra.iot.devices.common.GetTimeZoneRequest;
import com.tplinkra.iot.devices.common.GetTimeZoneResponse;
import com.tplinkra.iot.discovery.DiscoveryUtils;
import com.tplinkra.iot.factory.ContextFactory;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;
import vb.j;

/* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
/* JADX INFO: loaded from: classes3.dex */
public class p<V extends j> extends com.tplink.hellotp.ui.mvp.e<V> implements i<V> {

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    private static final String f91313s = "p";

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    private static Lock f91314v = new ReentrantLock();

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    protected final AppManager f91315c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    protected final zd0.a f91316d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    protected com.tplink.hellotp.features.kasacare.d f91317e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    private com.tplink.hellotp.data.cvr.cvrstatus.a f91318f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private CVRStatus f91319g;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private com.tplink.hellotp.features.kasacare.featurechecker.a f91320i;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    private com.tplink.hellotp.domain.cameracloudservice.a f91321k;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    private com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a f91322o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    private com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f f91323p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    private com.tplink.hellotp.domain.device.authentication.a f91324q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    private p8.a f91325r;

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class a implements p000do.c<Boolean> {

        /* JADX INFO: renamed from: a, reason: collision with root package name */
        final /* synthetic */ DeviceContext f91326a;

        a(DeviceContext deviceContext) {
            this.f91326a = deviceContext;
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            com.tplink.hellotp.util.r.b(p.f91313s, "Failed to check AZ setup");
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(Boolean bool) {
            com.tplink.hellotp.util.r.a(p.f91313s, "AZ setup needed? " + bool);
            boolean zO = Utils.O(bool, false);
            p.this.f91323p.d(this.f91326a.getDeviceId(), false);
            if (p.this.C8()) {
                ((j) p.this.B8()).S5(zO);
            }
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f91328c;

        b(DeviceContext deviceContext) {
            this.f91328c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            DeviceContext deviceContext;
            if (!td0.c.c(iOTResponse, GetDeviceContextResponse.class) || (deviceContext = ((GetDeviceContextResponse) iOTResponse.getData()).getDeviceContext()) == null || deviceContext.getDeviceState() == null) {
                return;
            }
            DeviceContextImpl deviceContextImpl = (DeviceContextImpl) this.f91328c;
            if (deviceContextImpl.getDeviceState() == null) {
                return;
            }
            p.this.Z8(this.f91328c);
            deviceContextImpl.getDeviceState().merge(deviceContext.getDeviceState());
            p.this.f91315c.i0(deviceContextImpl);
            if (p.this.C8() && p.this.O8(deviceContextImpl)) {
                ((j) p.this.B8()).Tg();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, com.tplink.hellotp.util.r.d(iOTResponse.getException()));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, "On failed to enable camera");
            if (wa.a.a(iOTResponse)) {
                p.this.R6(this.f91328c, iOTResponse.getErrorCode());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            if (p.this.C8()) {
                ((j) p.this.B8()).X();
            }
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class d implements p000do.c<IOTResponse<GetCloudStorageStatusResponse>> {
        d() {
        }

        @Override // p000do.c
        public void a(Throwable th2) {
            if (p.this.C8()) {
                ((j) p.this.B8()).y6(false);
            }
        }

        @Override // p000do.c
        /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
        public void onSuccess(IOTResponse<GetCloudStorageStatusResponse> iOTResponse) {
            if (iOTResponse == null || iOTResponse.getData() == null) {
                return;
            }
            boolean zIsEnabled = iOTResponse.getData().isEnabled();
            if (p.this.C8()) {
                ((j) p.this.B8()).y6(zIsEnabled);
            }
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class e extends mo.a {
        e(com.tplink.hellotp.util.b bVar) {
            super(bVar);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            super.d(iOTResponse);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            super.f(iOTResponse);
            com.tplink.hellotp.util.r.d(iOTResponse.getException());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            super.g(iOTResponse);
            com.tplink.hellotp.util.r.b(p.f91313s, "onFailed() " + iOTResponse.getMsg());
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse iOTResponse) {
            super.h(iOTResponse);
            p.f91314v.unlock();
            if (p.this.C8()) {
                if (!td0.c.q(iOTResponse)) {
                    ((j) p.this.B8()).nd();
                } else {
                    ((j) p.this.B8()).Ne();
                    ((j) p.this.B8()).X();
                }
            }
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class f extends AndroidResponseHandler {
        f() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetTimeZoneResponse.class)) {
                GetTimeZoneResponse getTimeZoneResponse = (GetTimeZoneResponse) iOTResponse.getData();
                if (p.this.C8()) {
                    ((j) p.this.B8()).Sc(getTimeZoneResponse.getTimezoneId());
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, td0.c.k(iOTResponse));
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, td0.c.j(iOTResponse));
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class g extends AndroidResponseHandler {
        g() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            if (td0.c.c(iOTResponse, GetMicConfigResponse.class) && p.this.C8()) {
                ((j) p.this.B8()).q3(((GetMicConfigResponse) iOTResponse.getData()).getVolume().intValue());
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, "get camera microphone failed");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            com.tplink.hellotp.util.r.b(p.f91313s, "get camera microphone failed");
        }
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class h extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f91335c;

        h(DeviceContext deviceContext) {
            this.f91335c = deviceContext;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetPlaybackInfoResponse getPlaybackInfoResponse = (GetPlaybackInfoResponse) iOTResponse.getData();
            if (getPlaybackInfoResponse != null) {
                SDCardStatus sDCardStatusA = SDCardStatus.INSTANCE.a(getPlaybackInfoResponse.getState());
                if (sDCardStatusA == null) {
                    sDCardStatusA = SDCardStatus.IO_ERROR;
                }
                CVRStatus cVRStatus = new CVRStatus(this.f91335c.getDeviceId(), getPlaybackInfoResponse.isEnabled(), sDCardStatusA, SDCardDetectStatus.INSTANCE.a(getPlaybackInfoResponse.getDetect_state()));
                CameraCVRStatus cameraCVRStatus = getPlaybackInfoResponse.isOccupied() ? CameraCVRStatus.OCCUPIED : CameraCVRStatus.IDLE;
                if (p.this.C8()) {
                    ((j) p.this.B8()).B6(cVRStatus, cameraCVRStatus);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
            if (p.this.C8()) {
                ((j) p.this.B8()).B6(null, null);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
            if (p.this.C8()) {
                ((j) p.this.B8()).B6(null, null);
            }
        }
    }

    public p(AppManager appManager, zd0.a aVar, com.tplink.hellotp.features.kasacare.d dVar, com.tplink.hellotp.data.cvr.cvrstatus.a aVar2, com.tplink.hellotp.features.kasacare.featurechecker.a aVar3, com.tplink.hellotp.domain.cameracloudservice.a aVar4, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a aVar5, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f fVar, com.tplink.hellotp.domain.device.authentication.a aVar6, p8.a aVar7) {
        this.f91315c = appManager;
        this.f91316d = aVar;
        this.f91317e = dVar;
        this.f91318f = aVar2;
        this.f91320i = aVar3;
        this.f91321k = aVar4;
        aVar2.c(this);
        this.f91321k.c(this);
        this.f91317e.b(this);
        this.f91322o = aVar5;
        aVar5.c(this);
        this.f91323p = fVar;
        this.f91324q = aVar6;
        aVar6.c(this);
        this.f91325r = aVar7;
        aVar7.c(this);
    }

    private Boolean N8(DeviceContext deviceContext) {
        return Boolean.valueOf(td0.b.m(deviceContext, "traits.devices.ContinuousVideoRecording"));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean O8(DeviceContext deviceContext) {
        CameraDeviceState cameraDeviceState = (CameraDeviceState) td0.b.e(deviceContext, CameraDeviceState.class);
        return cameraDeviceState != null && ((cameraDeviceState.getSwitchState() != null && cameraDeviceState.getSwitchState() == CameraSwitchState.OFF) || cameraDeviceState.getSwitchState() == null);
    }

    private boolean P8(DeviceContext deviceContext) {
        com.tplink.hellotp.features.kasacare.featurechecker.a aVar = this.f91320i;
        if (aVar == null) {
            return false;
        }
        return aVar.c(deviceContext, "kasacare.v3.features.manual-recording.v1");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void Q8(CVRStatus cVRStatus) {
        this.f91319g = cVRStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void R8(CVRStatus cVRStatus) {
        this.f91319g = cVRStatus;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void S8(CVRStatus cVRStatus) {
        this.f91319g = cVRStatus;
        if (C8()) {
            B8().z2(cVRStatus);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void T8() {
        if (C8()) {
            B8().X();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void U8(CVRStatus cVRStatus) {
        this.f91319g = cVRStatus;
        if (C8()) {
            B8().W5(cVRStatus);
        }
    }

    private void V8(DeviceContext deviceContext, boolean z11) {
        if (N8(deviceContext).booleanValue()) {
            if (z11) {
                this.f91318f.G(deviceContext, CachePolicy.Type.NETWORK_ONLY).f(new p000do.f() { // from class: vb.n
                    @Override // p000do.f
                    public final void onSuccess(Object obj) {
                        this.f91311a.S8((CVRStatus) obj);
                    }
                });
            } else {
                this.f91318f.G(deviceContext, CachePolicy.Type.CACHE_FIRST).f(new p000do.f() { // from class: vb.l
                    @Override // p000do.f
                    public final void onSuccess(Object obj) {
                        this.f91309a.Q8((CVRStatus) obj);
                    }
                });
                this.f91318f.G(deviceContext, CachePolicy.Type.NETWORK_ONLY).f(new p000do.f() { // from class: vb.m
                    @Override // p000do.f
                    public final void onSuccess(Object obj) {
                        this.f91310a.R8((CVRStatus) obj);
                    }
                });
            }
        }
    }

    private void W8(DeviceContext deviceContext) {
        this.f91321k.c0(deviceContext).c(new d());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Z8(DeviceContext deviceContext) {
        if (new com.tplink.hellotp.features.device.d(deviceContext).a()) {
            return;
        }
        ((DeviceContextImpl) deviceContext).setIsRemote(Boolean.TRUE);
    }

    @Override // vb.i
    public void C6(DeviceContext deviceContext) {
        GetPlaybackInfoRequest getPlaybackInfoRequest = new GetPlaybackInfoRequest();
        getPlaybackInfoRequest.setPlayerId(this.f91316d.X());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getPlaybackInfoRequest).deviceContext(deviceContext).userContext(td0.c.o(this.f91316d)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new h(deviceContext));
    }

    @Override // vb.i
    public void F2(DeviceContext deviceContext) {
        GetVideoOnDemandStatusRequest getVideoOnDemandStatusRequest = new GetVideoOnDemandStatusRequest();
        getVideoOnDemandStatusRequest.setAppId(this.f91316d.X());
        IOTRequest iOTRequestBuild = IOTRequest.builder().request(getVideoOnDemandStatusRequest).deviceContext(deviceContext).userContext(td0.c.o(this.f91316d)).build();
        SmartDevice smartDeviceR = td0.c.r(deviceContext, iOTRequestBuild);
        if (smartDeviceR == null) {
            return;
        }
        smartDeviceR.invoke(iOTRequestBuild, new c());
    }

    @Override // vb.i
    public void R6(DeviceContext deviceContext, Integer num) {
        if (num == null) {
            return;
        }
        if (num.intValue() == -20580) {
            if (C8()) {
                B8().nd();
            }
        } else if (wa.a.b(num)) {
            if (!f91314v.tryLock()) {
                com.tplink.hellotp.util.r.f(f91313s, "Already processing authorization error");
                return;
            }
            com.tplink.hellotp.util.r.f(f91313s, "Processing authorization error...");
            try {
                if (C8()) {
                    B8().Tg();
                }
                this.f91324q.q(deviceContext, this.f91316d.P()).c(new e(com.tplink.hellotp.util.b.a().g(deviceContext).j(td0.c.o(this.f91316d)).i(Boolean.FALSE).f()));
            } catch (Exception unused) {
                f91314v.unlock();
            }
        }
    }

    @Override // vb.i
    public void T2(DeviceContext deviceContext) {
        this.f91318f.G(deviceContext, CachePolicy.Type.CACHE_FIRST).f(new p000do.f() { // from class: vb.k
            @Override // p000do.f
            public final void onSuccess(Object obj) {
                this.f91308a.U8((CVRStatus) obj);
            }
        });
    }

    public void X8(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        if (td0.b.v(deviceContext)) {
            IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f91316d), deviceContext);
            IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetMicConfigRequest()).build();
            try {
                smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            } catch (UnknownDeviceException e11) {
                com.tplink.hellotp.util.r.b(f91313s, Log.getStackTraceString(e11));
                smartDeviceResolve = null;
            }
            if (smartDeviceResolve == null) {
                com.tplink.hellotp.util.r.b(f91313s, "Could not resolve smart device");
            } else {
                smartDeviceResolve.invoke(iOTRequestBuild, new g());
            }
        }
    }

    public void Y8(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        if (N8(deviceContext).booleanValue()) {
            IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f91316d), deviceContext);
            IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetTimeZoneRequest()).build();
            try {
                smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
            } catch (UnknownDeviceException e11) {
                com.tplink.hellotp.util.r.b(f91313s, Log.getStackTraceString(e11));
                smartDeviceResolve = null;
            }
            if (smartDeviceResolve == null) {
                com.tplink.hellotp.util.r.b(f91313s, "Could not resolve smart device");
            } else {
                smartDeviceResolve.invoke(iOTRequestBuild, new f());
            }
        }
    }

    @Override // vb.i
    public void a0(DeviceContext deviceContext) {
        this.f91322o.A(deviceContext).c(new a(deviceContext));
    }

    @Override // vb.i
    public void m6(DeviceContext deviceContext) {
        if (!P8(deviceContext)) {
            if (C8()) {
                B8().y6(false);
            }
        } else if (N8(deviceContext).booleanValue()) {
            W8(deviceContext);
        } else if (C8()) {
            B8().y6(true);
        }
    }

    @Override // vb.i
    public void o7(DeviceContext deviceContext) {
        SmartDevice smartDeviceResolve;
        IOTContext iOTContextB = ContextFactory.b(td0.c.o(this.f91316d), deviceContext);
        IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(iOTContextB).withRequest(new GetDeviceContextRequest()).build();
        try {
            smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), DiscoveryUtils.a(deviceContext.getModel(), deviceContext.getHardwareVersion()));
        } catch (UnknownDeviceException e11) {
            com.tplink.hellotp.util.r.b(f91313s, Log.getStackTraceString(e11));
            smartDeviceResolve = null;
        }
        if (smartDeviceResolve == null) {
            com.tplink.hellotp.util.r.b(f91313s, "Could not resolve smart device");
        } else {
            smartDeviceResolve.invoke(iOTRequestBuild, new b(deviceContext));
        }
        Y8(deviceContext);
        X8(deviceContext);
    }

    @Override // vb.i
    public void s2(DeviceContext deviceContext) {
        this.f91317e.c(deviceContext, new com.tplink.hellotp.features.kasacare.e() { // from class: vb.o
            @Override // com.tplink.hellotp.features.kasacare.e
            public final void a() {
                this.f91312a.T8();
            }
        });
    }

    @Override // vb.i
    public void y6(DeviceContext deviceContext) {
        V8(deviceContext, true);
    }

    /* JADX INFO: compiled from: CameraCommonDetailPresenter.java */
    class c extends AndroidResponseHandler {
        c() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse iOTResponse) {
            GetVideoOnDemandStatusResponse getVideoOnDemandStatusResponse = (GetVideoOnDemandStatusResponse) iOTResponse.getData();
            if (getVideoOnDemandStatusResponse != null) {
                CameraCVRStatus cameraCVRStatus = getVideoOnDemandStatusResponse.isOccupied() ? CameraCVRStatus.OCCUPIED : CameraCVRStatus.IDLE;
                if (p.this.C8()) {
                    ((j) p.this.B8()).Mc(cameraCVRStatus);
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse iOTResponse) {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse iOTResponse) {
        }
    }

    @Override // vb.i
    public void S3(DeviceContext deviceContext) {
    }
}
