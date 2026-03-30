package com.tplink.hellotp.features.devicesettings.smartbulb.defaultstates;

import com.tplinkra.iot.devices.common.LightState;
import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: SmartBulbSelectDefaultStateContract.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J(\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u00022\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005H&J\b\u0010\t\u001a\u00020\u0007H&J\b\u0010\n\u001a\u00020\u0007H&J\u0010\u0010\r\u001a\u00020\u00072\u0006\u0010\f\u001a\u00020\u000bH&¨\u0006\u000e"}, d2 = {"Lcom/tplink/hellotp/features/devicesettings/smartbulb/defaultstates/c;", "Lcom/tplink/hellotp/ui/mvp/c;", "Lcom/tplinkra/iot/devices/common/LightState;", "hardOnState", "softOnState", "", "presets", "Lpf0/j;", "hf", "T7", "Kd", "", "show", "e", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface c extends com.tplink.hellotp.ui.mvp.c {
    void Kd();

    void T7();

    void e(boolean z11);

    void hf(LightState lightState, LightState lightState2, List<? extends LightState> list);
}
