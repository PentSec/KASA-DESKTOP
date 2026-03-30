package com.tplink.hellotp.features.device.detail.light.preset;

import com.tplinkra.iot.IOTResponse;
import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: LightPresetSelectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\bf\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002J\u0016\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H&J\u0014\u0010\u000b\u001a\u00020\u00072\n\u0010\n\u001a\u0006\u0012\u0002\b\u00030\tH&J\u0010\u0010\u000e\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\fH&J\u0018\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H&J\u001a\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u00112\b\u0010\r\u001a\u0004\u0018\u00010\fH&¨\u0006\u0015"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/light/preset/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "Llo/a;", "Lcom/tplink/hellotp/features/device/detail/light/preset/e;", "", "Lcom/tplink/hellotp/features/device/detail/light/preset/f;", "viewModels", "Lpf0/j;", "u6", "Lcom/tplinkra/iot/IOTResponse;", "iotResponse", "n", "Lcom/tplinkra/iot/devices/common/LightState;", "newPresetLightState", "wb", "", "show", "", "position", "o0", "ha", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c, lo.a<e> {
    void ha(int i11, LightState lightState);

    void n(IOTResponse<?> iOTResponse);

    void o0(boolean z11, int i11);

    void u6(List<LightPresetSelectionItemViewModel> list);

    void wb(LightState lightState);
}
