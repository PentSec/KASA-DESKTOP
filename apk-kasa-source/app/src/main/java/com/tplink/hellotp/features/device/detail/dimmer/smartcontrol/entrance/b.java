package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartControlContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J \u0010\n\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H&J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0004\u001a\u00020\u0003H&¨\u0006\f"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/b;", "Lcom/tplink/hellotp/ui/mvp/b;", "Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/c;", "Lcom/tplinkra/iot/devices/DeviceContext;", "deviceContext", "", PreviewAudio.AUDIO_ENABLE, "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartMode", "Lpf0/j;", "F1", "w5", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface b extends com.tplink.hellotp.ui.mvp.b<c> {
    void F1(DeviceContext deviceContext, boolean z11, SmartMode smartMode);

    void w5(DeviceContext deviceContext);
}
