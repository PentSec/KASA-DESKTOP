package com.tplink.hellotp.domain.device.light.preset;

import androidx.exifinterface.media.ExifInterface;
import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.LightState;
import kotlin.Metadata;

/* JADX INFO: compiled from: ApplyLightPresetInteractor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\u0006\u0012\u0002\b\u00030\b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H¦@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\nJ.\u0010\f\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u000b2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006H&\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/domain/device/light/preset/a;", "Lv8/b;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "Lcom/tplinkra/iot/devices/common/LightState;", "lightState", "", "context", "Lcom/tplinkra/iot/IOTResponse;", ExifInterface.LONGITUDE_WEST, "(Lcom/tplinkra/iot/devices/DeviceContext;Lcom/tplinkra/iot/devices/common/LightState;Ljava/lang/String;Lkotlin/coroutines/c;)Ljava/lang/Object;", "Ldo/b;", "d0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface a extends v8.b {

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.device.light.preset.a$a, reason: collision with other inner class name */
    /* JADX INFO: compiled from: ApplyLightPresetInteractor.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class C0227a {
        public static /* synthetic */ Object a(a aVar, DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c cVar, int i11, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: executePreset");
            }
            if ((i11 & 4) != 0) {
                str = null;
            }
            return aVar.W(deviceContext, lightState, str, cVar);
        }
    }

    Object W(DeviceContext deviceContext, LightState lightState, String str, kotlin.coroutines.c<? super IOTResponse<?>> cVar);

    p000do.b<IOTResponse<?>> d0(DeviceContext deviceContext, LightState lightState, String context);
}
