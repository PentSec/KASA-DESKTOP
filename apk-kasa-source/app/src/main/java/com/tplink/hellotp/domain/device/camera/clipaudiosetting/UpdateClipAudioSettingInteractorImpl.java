package com.tplink.hellotp.domain.device.camera.clipaudiosetting;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;
import kotlin.jvm.internal.j;
import kotlinx.coroutines.v0;

/* JADX INFO: compiled from: UpdateClipAudioSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nR\u0014\u0010\u000e\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"}, d2 = {"Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/UpdateClipAudioSettingInteractorImpl;", "Lcom/tplink/hellotp/domain/device/common/a;", "Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/b;", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/SetClipAudioEnableResponse;", "l0", "(ZLcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Lzd0/a;", "m", "Lzd0/a;", "appConfig", "<init>", "(Lzd0/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class UpdateClipAudioSettingInteractorImpl extends com.tplink.hellotp.domain.device.common.a implements b {

    /* JADX INFO: renamed from: m, reason: collision with root package name and from kotlin metadata */
    private final zd0.a appConfig;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpdateClipAudioSettingInteractorImpl(zd0.a appConfig) {
        super(null, 1, null);
        j.h(appConfig, "appConfig");
        this.appConfig = appConfig;
    }

    @Override // com.tplink.hellotp.domain.device.camera.clipaudiosetting.b
    public Object l0(boolean z11, DeviceContext deviceContext, c<? super IOTResponse<SetClipAudioEnableResponse>> cVar) {
        return kotlinx.coroutines.j.g(v0.b(), new UpdateClipAudioSettingInteractorImpl$updateClipAudioSetting$2(deviceContext, this, z11, null), cVar);
    }
}
