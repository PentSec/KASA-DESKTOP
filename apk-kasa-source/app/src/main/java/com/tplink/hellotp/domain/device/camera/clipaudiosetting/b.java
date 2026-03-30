package com.tplink.hellotp.domain.device.camera.clipaudiosetting;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.camera.impl.SetClipAudioEnableResponse;
import kotlin.Metadata;
import kotlin.coroutines.c;

/* JADX INFO: compiled from: UpdateClipAudioSettingInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H¦@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"}, d2 = {"Lcom/tplink/hellotp/domain/device/camera/clipaudiosetting/b;", "Lv8/b;", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/IOTResponse;", "Lcom/tplinkra/iot/devices/camera/impl/SetClipAudioEnableResponse;", "l0", "(ZLcom/tplinkra/iot/devices/DeviceContext;Lkotlin/coroutines/c;)Ljava/lang/Object;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends v8.b {
    Object l0(boolean z11, DeviceContext deviceContext, c<? super IOTResponse<SetClipAudioEnableResponse>> cVar);
}
