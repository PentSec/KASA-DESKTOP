package zb;

import com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.f;
import com.tplink.hellotp.model.AppManager;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTRequest;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.context.DeviceContextImpl;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.SmartDevice;
import com.tplinkra.iot.devices.camera.impl.GetQuickResponseListRequest;
import com.tplinkra.iot.devices.camera.impl.GetQuickResponseListResponse;
import com.tplinkra.iot.devices.common.QuickResponseFile;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import vb.p;

/* JADX INFO: compiled from: DoorBellCameraDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u001e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001fB]\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014\u0012\u0006\u0010\u0017\u001a\u00020\u0016\u0012\u0006\u0010\u0019\u001a\u00020\u0018\u0012\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¨\u0006 "}, d2 = {"Lzb/e;", "Lvb/p;", "Lzb/b;", "Lzb/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "s6", "Lcom/tplink/hellotp/model/AppManager;", "appManager", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/features/kasacare/d;", "downloader", "Lcom/tplink/hellotp/data/cvr/cvrstatus/a;", "cameraCVRStatusRepository", "Lcom/tplink/hellotp/features/kasacare/featurechecker/a;", "kasaCareFeatureChecker", "Lcom/tplink/hellotp/domain/cameracloudservice/a;", "queryCameraCloudServiceInteractor", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/a;", "checkActivityZoneSetupInteractor", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;", "mandatoryActivityZoneSetupPersistence", "Lcom/tplink/hellotp/domain/device/authentication/a;", "setDeviceLocalPasswordInteractor", "Lp8/a;", "credentialCheckInteractor", "<init>", "(Lcom/tplink/hellotp/model/AppManager;Lzd0/a;Lcom/tplink/hellotp/features/kasacare/d;Lcom/tplink/hellotp/data/cvr/cvrstatus/a;Lcom/tplink/hellotp/features/kasacare/featurechecker/a;Lcom/tplink/hellotp/domain/cameracloudservice/a;Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/a;Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/f;Lcom/tplink/hellotp/domain/device/authentication/a;Lp8/a;)V", "w", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class e extends p<zb.b> implements a {

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    private static final String f93757x = e.class.getSimpleName();

    /* JADX INFO: compiled from: DoorBellCameraDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0016\u0010\u0006\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016J\u0016\u0010\u0007\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0002H\u0016¨\u0006\b"}, d2 = {"zb/e$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {

        /* JADX INFO: renamed from: c, reason: collision with root package name */
        final /* synthetic */ DeviceContext f93758c;

        /* JADX INFO: renamed from: d, reason: collision with root package name */
        final /* synthetic */ e f93759d;

        b(DeviceContext deviceContext, e eVar) {
            this.f93758c = deviceContext;
            this.f93759d = eVar;
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            zb.b bVar;
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetQuickResponseListResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplinkra.iot.devices.camera.impl.GetQuickResponseListResponse");
                List<QuickResponseFile> files = ((GetQuickResponseListResponse) data).getFiles();
                DeviceContext deviceContext = this.f93758c;
                j.f(deviceContext, "null cannot be cast to non-null type com.tplinkra.iot.context.DeviceContextImpl");
                ((DeviceContextImpl) deviceContext).setQuickResponseFiles(files);
                if (!this.f93759d.C8() || (bVar = (zb.b) this.f93759d.B8()) == null) {
                    return;
                }
                bVar.hd();
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iOTResponse) {
            zb.b bVar;
            if (this.f93759d.C8() && (bVar = (zb.b) this.f93759d.B8()) != null) {
                bVar.e(false);
            }
            if (iOTResponse == null || iOTResponse.getException() == null) {
                return;
            }
            r.c(e.f93757x, "Failed to get Quick Response List", iOTResponse.getException());
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iOTResponse) {
            zb.b bVar;
            r.b(e.f93757x, "Failed to get Quick Response List");
            if (!this.f93759d.C8() || (bVar = (zb.b) this.f93759d.B8()) == null) {
                return;
            }
            bVar.e(false);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(AppManager appManager, zd0.a aVar, com.tplink.hellotp.features.kasacare.d dVar, com.tplink.hellotp.data.cvr.cvrstatus.a cameraCVRStatusRepository, com.tplink.hellotp.features.kasacare.featurechecker.a kasaCareFeatureChecker, com.tplink.hellotp.domain.cameracloudservice.a queryCameraCloudServiceInteractor, com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.a checkActivityZoneSetupInteractor, f mandatoryActivityZoneSetupPersistence, com.tplink.hellotp.domain.device.authentication.a setDeviceLocalPasswordInteractor, p8.a credentialCheckInteractor) {
        super(appManager, aVar, dVar, cameraCVRStatusRepository, kasaCareFeatureChecker, queryCameraCloudServiceInteractor, checkActivityZoneSetupInteractor, mandatoryActivityZoneSetupPersistence, setDeviceLocalPasswordInteractor, credentialCheckInteractor);
        j.h(cameraCVRStatusRepository, "cameraCVRStatusRepository");
        j.h(kasaCareFeatureChecker, "kasaCareFeatureChecker");
        j.h(queryCameraCloudServiceInteractor, "queryCameraCloudServiceInteractor");
        j.h(checkActivityZoneSetupInteractor, "checkActivityZoneSetupInteractor");
        j.h(mandatoryActivityZoneSetupPersistence, "mandatoryActivityZoneSetupPersistence");
        j.h(setDeviceLocalPasswordInteractor, "setDeviceLocalPasswordInteractor");
        j.h(credentialCheckInteractor, "credentialCheckInteractor");
    }

    @Override // zb.a
    public void s6(DeviceContext deviceContext) {
        IOTRequest iOTRequestBuild = IOTRequest.builder().iotContext(td0.c.i(this.f91316d, deviceContext)).request(new GetQuickResponseListRequest()).build();
        j.g(iOTRequestBuild, "builder<Request>()\n     …\n                .build()");
        SmartDevice smartDeviceM = td0.c.m(iOTRequestBuild, deviceContext);
        if (smartDeviceM != null) {
            smartDeviceM.invoke(iOTRequestBuild, new b(deviceContext, this));
        }
    }
}
