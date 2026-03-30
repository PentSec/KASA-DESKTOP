package com.tplink.hellotp.features.device.detail.camera.pantilt.preset;

import com.tplinkra.iot.devices.camera.impl.PresetAttribute;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: CameraPresetSelectionContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0006\u001a\u00020\u00052\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H&J\u0010\u0010\t\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\"\u0010\u000f\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0007H&J\u0010\u0010\u0010\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\nH&J\u0018\u0010\u0013\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\nH&¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/b;", "Lcom/tplink/hellotp/ui/mvp/c;", "", "Lcom/tplink/hellotp/features/device/detail/camera/pantilt/preset/c;", "viewModels", "Lpf0/j;", "Qg", "", "errorMessage", "C", "", "position", "Lcom/tplinkra/iot/devices/camera/impl/PresetAttribute;", "presetAttribute", "refreshSignature", "J3", "i6", "", "show", "o0", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.c {
    void C(String str);

    void J3(int i11, PresetAttribute presetAttribute, String str);

    void Qg(List<CameraPresetSelectionItemViewModel> list);

    void i6(int i11);

    void o0(boolean z11, int i11);
}
