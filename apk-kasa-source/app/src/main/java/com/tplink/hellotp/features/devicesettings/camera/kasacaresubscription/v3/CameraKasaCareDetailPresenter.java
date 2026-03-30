package com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3;

import com.tplink.hellotp.features.kasacare.h;
import com.tplink.hellotp.features.kasacare.model.KasaCareSubscriptionPlan;
import com.tplink.hellotp.features.kasacare.model.legacy.DeviceKasaCareInfo;
import com.tplink.hellotp.features.kasacare.model.legacy.GetDeviceKasaCareInfoResponse;
import com.tplink.hellotp.ui.mvp.e;
import com.tplink.hellotp.util.r;
import com.tplinkra.android.AndroidResponseHandler;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CameraKasaCareDetailPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001dB'\u0012\u0006\u0010\r\u001a\u00020\n\u0012\u0006\u0010\u0011\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u0012\u0012\u0006\u0010\u0019\u001a\u00020\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0010\u0010\b\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0010\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\r\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u0011\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0015\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0019\u001a\u00020\u00168\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018¨\u0006\u001e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "J8", "D5", "v", "Lcom/tplink/hellotp/data/kasacare/d;", "c", "Lcom/tplink/hellotp/data/kasacare/d;", "kasaCareRepository", "Lcom/tplink/hellotp/features/kasacare/h;", "d", "Lcom/tplink/hellotp/features/kasacare/h;", "legacyKasaCareRepository", "Lcom/tplink/hellotp/features/kasacare/c;", "e", "Lcom/tplink/hellotp/features/kasacare/c;", "kasaCareInfoPersistence", "Lcom/tplink/hellotp/data/kasacare/b;", "f", "Lcom/tplink/hellotp/data/kasacare/b;", "kasaCareFreeStorageInfoRepository", "<init>", "(Lcom/tplink/hellotp/data/kasacare/d;Lcom/tplink/hellotp/features/kasacare/h;Lcom/tplink/hellotp/features/kasacare/c;Lcom/tplink/hellotp/data/kasacare/b;)V", "g", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraKasaCareDetailPresenter extends e<com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b> implements a {

    /* JADX INFO: renamed from: g, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    private static final String f16383i = CameraKasaCareDetailPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.d kasaCareRepository;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final h legacyKasaCareRepository;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence;

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.CameraKasaCareDetailPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraKasaCareDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailPresenter$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CameraKasaCareDetailPresenter.f16383i;
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: CameraKasaCareDetailPresenter.kt */
    @Metadata(d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0014\u0010\u0005\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0006\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016J\u0014\u0010\u0007\u001a\u00020\u00042\n\u0010\u0003\u001a\u0006\u0012\u0002\b\u00030\u0002H\u0016¨\u0006\b"}, d2 = {"com/tplink/hellotp/features/devicesettings/camera/kasacaresubscription/v3/CameraKasaCareDetailPresenter$b", "Lcom/tplinkra/android/AndroidResponseHandler;", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "Lpf0/j;", "d", "g", "f", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class b extends AndroidResponseHandler {
        b() {
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void d(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            if (td0.c.c(iotResponse, GetDeviceKasaCareInfoResponse.class)) {
                Object data = iotResponse.getData();
                j.f(data, "null cannot be cast to non-null type com.tplink.hellotp.features.kasacare.model.legacy.GetDeviceKasaCareInfoResponse");
                DeviceKasaCareInfo deviceKasaCareInfo = ((GetDeviceKasaCareInfoResponse) data).getDeviceKasaCareInfo();
                if (deviceKasaCareInfo != null) {
                    CameraKasaCareDetailPresenter cameraKasaCareDetailPresenter = CameraKasaCareDetailPresenter.this;
                    KasaCareSubscriptionPlan kasaCareSubscriptionPlanL = cameraKasaCareDetailPresenter.legacyKasaCareRepository.l(deviceKasaCareInfo.getKasaCareId());
                    com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) cameraKasaCareDetailPresenter.B8();
                    if (bVar != null) {
                        bVar.g(false);
                    }
                    com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar2 = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) cameraKasaCareDetailPresenter.B8();
                    if (bVar2 != null) {
                        bVar2.r3(kasaCareSubscriptionPlanL);
                    }
                }
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void f(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            String errorMsg = td0.c.k(iotResponse);
            r.b(CameraKasaCareDetailPresenter.INSTANCE.a(), errorMsg);
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) CameraKasaCareDetailPresenter.this.B8();
            if (bVar != null) {
                bVar.g(false);
            }
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar2 = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) CameraKasaCareDetailPresenter.this.B8();
            if (bVar2 != null) {
                j.g(errorMsg, "errorMsg");
                bVar2.R8(errorMsg);
            }
        }

        @Override // com.tplinkra.android.AndroidResponseHandler
        public void g(IOTResponse<?> iotResponse) {
            j.h(iotResponse, "iotResponse");
            String errorMsg = td0.c.j(iotResponse);
            r.b(CameraKasaCareDetailPresenter.INSTANCE.a(), errorMsg);
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) CameraKasaCareDetailPresenter.this.B8();
            if (bVar != null) {
                bVar.g(false);
            }
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar2 = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) CameraKasaCareDetailPresenter.this.B8();
            if (bVar2 != null) {
                j.g(errorMsg, "errorMsg");
                bVar2.R8(errorMsg);
            }
        }
    }

    public CameraKasaCareDetailPresenter(com.tplink.hellotp.data.kasacare.d kasaCareRepository, h legacyKasaCareRepository, com.tplink.hellotp.features.kasacare.c kasaCareInfoPersistence, com.tplink.hellotp.data.kasacare.b kasaCareFreeStorageInfoRepository) {
        j.h(kasaCareRepository, "kasaCareRepository");
        j.h(legacyKasaCareRepository, "legacyKasaCareRepository");
        j.h(kasaCareInfoPersistence, "kasaCareInfoPersistence");
        j.h(kasaCareFreeStorageInfoRepository, "kasaCareFreeStorageInfoRepository");
        this.kasaCareRepository = kasaCareRepository;
        this.legacyKasaCareRepository = legacyKasaCareRepository;
        this.kasaCareInfoPersistence = kasaCareInfoPersistence;
        this.kasaCareFreeStorageInfoRepository = kasaCareFreeStorageInfoRepository;
        kasaCareRepository.c(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void J8(DeviceContext deviceContext) {
        KasaCareSubscriptionPlan kasaCareSubscriptionPlanL;
        DeviceKasaCareInfo deviceKasaCareInfoF = this.legacyKasaCareRepository.f(deviceContext);
        if (deviceKasaCareInfoF != null && (kasaCareSubscriptionPlanL = this.legacyKasaCareRepository.l(deviceKasaCareInfoF.getKasaCareId())) != null) {
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) B8();
            if (bVar != null) {
                bVar.g(false);
            }
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar2 = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) B8();
            if (bVar2 != null) {
                bVar2.r3(kasaCareSubscriptionPlanL);
            }
        }
        this.legacyKasaCareRepository.h(deviceContext, new b());
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.a
    public void D5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        try {
            l.d(this, null, null, new CameraKasaCareDetailPresenter$loadKasaCarePlanInfo$1(this, deviceContext, null), 3, null);
        } catch (Exception e11) {
            r.b(f16383i, r.d(e11));
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) B8();
            if (bVar != null) {
                bVar.g(false);
            }
            com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b bVar2 = (com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.b) B8();
            if (bVar2 != null) {
                String strD = r.d(e11);
                j.g(strD, "getStackTraceString(ex)");
                bVar2.R8(strD);
            }
        }
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.kasacaresubscription.v3.a
    public void v(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CameraKasaCareDetailPresenter$loadFreeOfferingInfo$1(this, deviceContext, null), 3, null);
    }
}
