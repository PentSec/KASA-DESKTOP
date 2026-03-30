package com.tplink.hellotp.features.device.detail.camera.pantilt;

import android.util.Log;
import com.tplink.hellotp.features.device.detail.camera.pantilt.motorrectify.MotorRectifyState;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.tpanalytics.AnalyticsUtil;
import com.tplink.hellotp.util.b;
import com.tplink.hellotp.util.r;
import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplink.libtpcommonstream.stream.control.common.StreamControlType;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.factory.device.DeviceFactory;
import com.tplinkra.factory.device.UnknownDeviceException;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.AbstractPanTiltZoomCamera;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateRequest;
import com.tplinkra.iot.devices.camera.impl.GetPtzRectifyStateResponse;
import com.tplinkra.iot.devices.camera.impl.SetMotorRectifyRequest;
import com.tplinkra.iot.devices.camera.impl.SetPatrolIsEnableRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vb.p;

/* JADX INFO: compiled from: PanTiltCameraDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 (2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001)B]\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a\u0012\u0006\u0010\u001d\u001a\u00020\u001c\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u0012\u0006\u0010!\u001a\u00020 \u0012\u0006\u0010#\u001a\u00020\"\u0012\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J.\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\nH\u0002J\u0010\u0010\u000e\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\bH\u0016J \u0010\u0011\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¨\u0006*"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/i;", "Lvb/p;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/d;", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", "triggeredBy", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "c9", "J3", "showMsg", "X7", "c6", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/kasacare/d;", "downloader", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "cameraCVRStatusRepository", "Lcom/tplink/hellotp/features/kasacare/featurechecker/a;", "kasaCareFeatureChecker", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "queryCameraCloudServiceInteractor", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/a;", "checkActivityZoneSetupInteractor", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;", "mandatoryActivityZoneSetupPersistence", "Lcom/tplink/hellotp/domain/device/authentication/a;", "setDeviceLocalPasswordInteractor", "Lp8/a;", "credentialCheckInteractor", "<init>", "(Lcom/tplink/hellotp/model/AppManager;Lzd0/a;Lcom/tplink/hellotp/features/kasacare/d;Lcom/tplink/hellotp/data/cvr/cvrstatus/a;Lcom/tplink/hellotp/features/kasacare/featurechecker/a;Lcom/tplink/hellotp/domain/cameracloudservice/a;Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/a;Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;Lcom/tplink/hellotp/domain/device/authentication/a;Lp8/a;)V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class i extends p<com.tplink.hellotp.features.device.detail.camera.pantilt.d> implements com.tplink.hellotp.features.device.detail.camera.pantilt.c {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f13236x = i.class.getSimpleName();

    /* JADX INFO: compiled from: PanTiltCameraDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0007\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\n\u001a\u00020\u00042\f\u0010\t\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\u000b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/i$b", "Lcom/tplink/hellotp/util/c;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "f", "p0", "g", StreamControlType.RESPONSE, "h", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends com.tplink.hellotp.util.c {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ i f13237d;

        /* JADX INFO: renamed from: e, reason: collision with root package name */
        final /* synthetic */ boolean f13238e;

        /* JADX INFO: renamed from: f, reason: collision with root package name */
        final /* synthetic */ DeviceContext f13239f;

        /* JADX INFO: renamed from: g, reason: collision with root package name */
        final /* synthetic */ String f13240g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        b(com.tplink.hellotp.util.b bVar, i iVar, boolean z11, DeviceContext deviceContext, String str) {
            super(bVar);
            this.f13237d = iVar;
            this.f13238e = z11;
            this.f13239f = deviceContext;
            this.f13240g = str;
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            super.d(iOTResponse);
            if (!this.f13237d.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) this.f13237d.B8()) == null) {
                return;
            }
            dVar.Q5(this.f13238e);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            super.f(iOTResponse);
            String errorMessage = td0.c.k(iOTResponse);
            if (!this.f13237d.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) this.f13237d.B8()) == null) {
                return;
            }
            j.g(errorMessage, "errorMessage");
            dVar.a(errorMessage);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            String errorMessage = td0.c.j(iOTResponse);
            if (!this.f13237d.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) this.f13237d.B8()) == null) {
                return;
            }
            j.g(errorMessage, "errorMessage");
            dVar.a(errorMessage);
        }

        @Override // com.tplink.hellotp.util.c, com.tplinkra.android.AndroidResponseHandler
        public void h(IOTResponse<?> iOTResponse) {
            super.h(iOTResponse);
            this.f13237d.c9(this.f13239f, this.f13240g, this.f13238e, iOTResponse);
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\b\u001a\u00020\u00042\f\u0010\u0006\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\t"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/i$c", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", StreamControlType.RESPONSE, "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class c extends AndroidResponseHandler {

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ boolean f13242d;

        c(boolean z11) {
            this.f13242d = z11;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            r.a(i.f13236x, "getPtzRectifyState success");
            GetPtzRectifyStateResponse getPtzRectifyStateResponse = (GetPtzRectifyStateResponse) (iOTResponse != null ? iOTResponse.getData() : null);
            if (getPtzRectifyStateResponse != null) {
                i iVar = i.this;
                boolean z11 = this.f13242d;
                boolean zEquals = MotorRectifyState.RECTIFYING.equals(MotorRectifyState.fromValue(getPtzRectifyStateResponse.getRectifyStatus()));
                if (!iVar.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) iVar.B8()) == null) {
                    return;
                }
                dVar.e7(zEquals, z11);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            r.b(i.f13236x, "getPtzRectifyState exception");
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            r.b(i.f13236x, "getPtzRectifyState failed");
        }
    }

    /* JADX INFO: compiled from: PanTiltCameraDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0016\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/device/detail/camera/pantilt/i$d", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", StreamControlType.RESPONSE, "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class d extends AndroidResponseHandler {
        d() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            r.a(i.f13236x, "setMotorRectify success");
            if (!i.this.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) i.this.B8()) == null) {
                return;
            }
            dVar.B7(true);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            r.a(i.f13236x, "setMotorRectify exception");
            if (!i.this.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) i.this.B8()) == null) {
                return;
            }
            dVar.B7(false);
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            com.tplink.hellotp.features.device.detail.camera.pantilt.d dVar;
            r.a(i.f13236x, "setMotorRectify failed");
            if (!i.this.C8() || (dVar = (com.tplink.hellotp.features.device.detail.camera.pantilt.d) i.this.B8()) == null) {
                return;
            }
            dVar.B7(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(AppManager appManager, zd0.a aVar, com.tplink.hellotp.features.kasacare.d dVar, com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository, com.tplink.hellotp.features.kasacare.featurechecker.a kasaCareFeatureChecker, com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a checkActivityZoneSetupInteractor, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f mandatoryActivityZoneSetupPersistence, com.tplink.hellotp.domain.device.authentication.a setDeviceLocalPasswordInteractor, p8.a credentialCheckInteractor) {
        super(appManager, aVar, dVar, cameraCVRStatusRepository, kasaCareFeatureChecker, queryCameraCloudServiceInteractor, checkActivityZoneSetupInteractor, mandatoryActivityZoneSetupPersistence, setDeviceLocalPasswordInteractor, credentialCheckInteractor);
        j.h(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        j.h(kasaCareFeatureChecker, "kasaCareFeatureChecker");
        j.h(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        j.h(checkActivityZoneSetupInteractor, "checkActivityZoneSetupInteractor");
        j.h(mandatoryActivityZoneSetupPersistence, "mandatoryActivityZoneSetupPersistence");
        j.h(setDeviceLocalPasswordInteractor, "setDeviceLocalPasswordInteractor");
        j.h(credentialCheckInteractor, "credentialCheckInteractor");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void c9(DeviceContext deviceContext, String str, boolean z11, IOTResponse<?> iOTResponse) {
        com.tplink.hellotp.tpanalytics.a.c(AnalyticsUtil.f(deviceContext, str, Boolean.valueOf(z11), iOTResponse));
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.c
    public void J3(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        if (td0.b.Y(deviceContext)) {
            IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.f91316d, deviceContext)).withRequest(new SetMotorRectifyRequest()).build();
            try {
                SmartDevice smartDeviceResolve = DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel());
                if (smartDeviceResolve != null) {
                    smartDeviceResolve.invoke(iOTRequestBuild, new d());
                }
            } catch (UnknownDeviceException e11) {
                r.b(f13236x, Log.getStackTraceString(e11));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.c
    public void X7(DeviceContext deviceContext, boolean z11) {
        j.h(deviceContext, "deviceContext");
        if (td0.b.Y(deviceContext)) {
            IOTRequest iOTRequestBuild = IOTRequest.builder().withIotContext(td0.c.i(this.f91316d, deviceContext)).withRequest(new GetPtzRectifyStateRequest()).build();
            try {
                r.a(f13236x, AbstractPanTiltZoomCamera.getPtzRectifyState);
                DeviceFactory.resolve(deviceContext.getDeviceType(), deviceContext.getModel()).invoke(iOTRequestBuild, new c(z11));
            } catch (UnknownDeviceException e11) {
                r.b(f13236x, Log.getStackTraceString(e11));
            }
        }
    }

    @Override // com.tplink.hellotp.features.device.detail.camera.pantilt.c
    public void c6(DeviceContext deviceContext, boolean z11, String triggeredBy) {
        j.h(deviceContext, "deviceContext");
        j.h(triggeredBy, "triggeredBy");
        SetPatrolIsEnableRequest setPatrolIsEnableRequest = new SetPatrolIsEnableRequest();
        setPatrolIsEnableRequest.setEnable(Boolean.valueOf(z11));
        IOTRequest iOTRequestBuild = IOTRequest.builder().withRequest(setPatrolIsEnableRequest).withUserContext(td0.c.o(this.f91316d)).withDeviceContext(deviceContext).build();
        com.tplink.hellotp.util.b bVarF = new b.C0358b().j(td0.c.o(this.f91316d)).i(Boolean.FALSE).f();
        try {
            SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
            if (smartDeviceM != null) {
                smartDeviceM.invoke(iOTRequestBuild, new b(bVarF, this, z11, deviceContext, triggeredBy));
            }
        } catch (Exception e11) {
            r.c(f13236x, "Failed to set patrol mode", e11);
        }
    }
}
