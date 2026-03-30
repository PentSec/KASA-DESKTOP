package com.tplink.hellotp.features.devicesettings.camera.cvrsettings;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.l;

/* JADX INFO: compiled from: CameraCVRSettingPresenter.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B!\b\u0016\u0012\u0006\u0010\u000e\u001a\u00020\u000b\u0012\u0006\u0010\u0012\u001a\u00020\u000f\u0012\u0006\u0010\u0016\u001a\u00020\u0013¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016J\u0018\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\bH\u0016R\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0012\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0016\u001a\u00020\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0019"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/CameraCVRSettingPresenter;", "Lcom/tplink/hellotp/ui/mvp/e;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/b;", "Lcom/tplink/hellotp/features/devicesettings/camera/cvrsettings/a;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lpf0/j;", "d3", "", PreviewAudio.AUDIO_ENABLE, "I2", "Lzd0/a;", "c", "Lzd0/a;", "appConfig", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "d", "Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;", "cvrSwitchInteractor", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "e", "Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;", "sdCardStatusInteractor", "<init>", "(Lzd0/a;Lcom/tplink/hellotp/domain/cvr/onoffswitch/a;Lcom/tplink/hellotp/domain/sdcardsetting/querysdcardstatus/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class CameraCVRSettingPresenter extends com.tplink.hellotp.ui.mvp.e<b> implements a {

    /* JADX INFO: renamed from: c, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX INFO: renamed from: d, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor;

    /* JADX INFO: renamed from: e, reason: collision with root package name and from kotlin metadata */
    private final com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a sdCardStatusInteractor;

    public CameraCVRSettingPresenter(zd0.a appConfig, com.tplink.hellotp.domain.cvr.onoffswitch.a cvrSwitchInteractor, com.tplink.hellotp.domain.sdcardsetting.querysdcardstatus.a sdCardStatusInteractor) {
        j.h(appConfig, "appConfig");
        j.h(cvrSwitchInteractor, "cvrSwitchInteractor");
        j.h(sdCardStatusInteractor, "sdCardStatusInteractor");
        this.appConfig = appConfig;
        this.cvrSwitchInteractor = cvrSwitchInteractor;
        this.sdCardStatusInteractor = sdCardStatusInteractor;
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.a
    public void I2(DeviceContext deviceContext, boolean z11) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CameraCVRSettingPresenter$toggleCVRSetting$1(this, deviceContext, z11, null), 3, null);
    }

    @Override // com.tplink.hellotp.features.devicesettings.camera.cvrsettings.a
    public void d3(DeviceContext deviceContext) {
        j.h(deviceContext, "deviceContext");
        l.d(this, null, null, new CameraCVRSettingPresenter$queryDeviceCVRSettingState$1(this, deviceContext, null), 3, null);
    }
}
