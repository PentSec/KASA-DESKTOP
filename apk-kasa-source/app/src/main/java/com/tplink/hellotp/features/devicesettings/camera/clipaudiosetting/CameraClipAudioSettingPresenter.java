package com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting;

import com.tplink.hellotp.ui.mvp.e;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CameraClipAudioSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 \u00192\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003:\u0001\u001aB\u001f\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004H\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u001b"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/c;", "Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "f5", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "C0", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/a;", "d", "Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/a;", "getClipAudioSettingInteractor", "Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/b;", "e", "Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/b;", "updateClipAudioSettingInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/a;Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/b;)V", "f", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraClipAudioSettingPresenter extends e<c> implements b {

    /* JADX INFO: renamed from: f, reason: collision with root package name and from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    private static final String f16256g;

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.clipaudiosetting.a getClipAudioSettingInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.device.camera.clipaudiosetting.b updateClipAudioSettingInteractor;

    /* JADX INFO: renamed from: com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.CameraClipAudioSettingPresenter$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: CameraClipAudioSettingPresenter.kt */
    @Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/clipaudiosetting/CameraClipAudioSettingPresenter$a;", "", "", "TAG", "Ljava/lang/String;", "a", "()Ljava/lang/String;", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final String a() {
            return CameraClipAudioSettingPresenter.f16256g;
        }

        private Companion() {
        }
    }

    static {
        String simpleName = CameraClipAudioSettingPresenter.class.getSimpleName();
        j.g(simpleName, "CameraClipAudioSettingPr…er::class.java.simpleName");
        f16256g = simpleName;
    }

    public CameraClipAudioSettingPresenter(zd0.a appConfig, com.tplink.hellotp.domain.device.camera.clipaudiosetting.a getClipAudioSettingInteractor, com.tplink.hellotp.domain.device.camera.clipaudiosetting.b updateClipAudioSettingInteractor) {
        j.h(appConfig, "appConfig");
        j.h(getClipAudioSettingInteractor, "getClipAudioSettingInteractor");
        j.h(updateClipAudioSettingInteractor, "updateClipAudioSettingInteractor");
        this.appConfig = appConfig;
        this.getClipAudioSettingInteractor = getClipAudioSettingInteractor;
        this.updateClipAudioSettingInteractor = updateClipAudioSettingInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.b
    public void C0(boolean z11, DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CameraClipAudioSettingPresenter$updateClipAudioSetting$1(this, z11, deviceContext, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.clipaudiosetting.b
    public void f5(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CameraClipAudioSettingPresenter$getClipAudioSetting$1(this, deviceContext, null), 3, null);
    }
}
