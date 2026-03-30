package com.tplink.iot.devices.lightstrip.lightingeffect;

import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import com.tplink.libtpnetwork.TPCloudNetwork.repository.LightingEffectRepository;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.j;
import yf0.l;

/* JADX INFO: compiled from: LightingEffectFactory.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class LightingEffectFactory$adjustLightningEffectIfNeeded$1 extends FunctionReferenceImpl implements l<String, PredefinedEffect> {
    LightingEffectFactory$adjustLightningEffectIfNeeded$1(Object obj) {
        super(1, obj, LightingEffectRepository.class, "getPredefinedEffectFromMap", "getPredefinedEffectFromMap(Ljava/lang/String;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffect;", 0);
    }

    @Override // yf0.l
    public final PredefinedEffect invoke(String p02) {
        j.h(p02, "p0");
        return ((LightingEffectRepository) this.receiver).v0(p02);
    }
}
