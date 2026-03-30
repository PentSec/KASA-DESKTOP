package com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone;

import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: MandatoryActivityZoneSetupPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u000fB\u000f\u0012\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000b\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\n¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/MandatoryActivityZoneSetupPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/d;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "R3", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "c", "Lcom/tplink/hellotp/domain/device/camera/preset/a;", "getCameraPresetsInteractor", "<init>", "(Lcom/tplink/hellotp/domain/device/camera/preset/a;)V", "d", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class MandatoryActivityZoneSetupPresenter extends com.tplink.hellotp.ui.mvp.e<e> implements d {

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    private static final String f16000e = MandatoryActivityZoneSetupPresenter.class.getSimpleName();

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.MandatoryActivityZoneSetupPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: MandatoryActivityZoneSetupPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\b\u0010\tR\u001f\u0010\u0004\u001a\n \u0003*\u0004\u0018\u00010\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/activityzone/mandatoryactivityzone/MandatoryActivityZoneSetupPresenter$a;", "", "", "kotlin.jvm.PlatformType", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(kotlin.jvm.internal.f fVar) {
            this();
        }

        public final String a() {
            return MandatoryActivityZoneSetupPresenter.f16000e;
        }

        private Companion() {
        }
    }

    public MandatoryActivityZoneSetupPresenter(com.tplink.hellotp.domain.device.camera.preset.a getCameraPresetsInteractor) {
        j.h(getCameraPresetsInteractor, "getCameraPresetsInteractor");
        this.getCameraPresetsInteractor = getCameraPresetsInteractor;
        getCameraPresetsInteractor.c(this);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.activityzone.mandatoryactivityzone.d
    public void R3(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new MandatoryActivityZoneSetupPresenter$getCameraViewpoints$1(this, deviceContext, null), 3, null);
    }
}
