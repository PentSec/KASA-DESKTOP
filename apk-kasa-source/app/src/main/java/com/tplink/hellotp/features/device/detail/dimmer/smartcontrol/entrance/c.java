package com.tplink.hellotp.features.device.detail.dimmer.smartcontrol.entrance;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.smartplug.impl.model.SmartMode;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartControlContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J-\u0010\b\u001a\u00020\u00072\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\b\u0010\tJ\b\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\u0004H&¨\u0006\r"}, d2 = {"Lcom/tplink/hellotp/features/device/detail/dimmer/smartcontrol/entrance/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;", "smartMode", "", "motionEnabled", "lightEnabled", "Lpf0/j;", "Y6", "(Lcom/tplinkra/iot/devices/smartplug/impl/model/SmartMode;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "i", PreviewAudio.AUDIO_ENABLE, "R5", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c {
    void R5(boolean z11);

    void Y6(SmartMode smartMode, Boolean motionEnabled, Boolean lightEnabled);

    void i();
}
