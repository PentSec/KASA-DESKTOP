package com.tplink.iot.devices.lightstrip.view;

import com.tplink.iot.devices.lightstrip.viewmodel.LightStripLightSettingsViewModel;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: LightStripLightSettingsFragment.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class LightStripLightSettingsFragment$applyCustomizedEffect$1$effectData$1 extends FunctionReferenceImpl implements yf0.l<String, PredefinedEffect> {
    LightStripLightSettingsFragment$applyCustomizedEffect$1$effectData$1(Object obj) {
        super(1, obj, LightStripLightSettingsViewModel.class, "getPredefinedEffectFromMap", "getPredefinedEffectFromMap(Ljava/lang/String;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", 0);
    }

    @Override // yf0.l
    public final PredefinedEffect invoke(String p02) {
        kotlin.jvm.internal.j.h(p02, "p0");
        return ((LightStripLightSettingsViewModel) this.receiver).t(p02);
    }
}
