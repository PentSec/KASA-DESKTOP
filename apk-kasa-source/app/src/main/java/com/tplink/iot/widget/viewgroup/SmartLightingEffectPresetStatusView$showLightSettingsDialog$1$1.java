package com.tplink.iot.widget.viewgroup;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* JADX INFO: compiled from: SmartLightingEffectPresetStatusView.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class SmartLightingEffectPresetStatusView$showLightSettingsDialog$1$1 extends FunctionReferenceImpl implements yf0.l<LightStateBean, pf0.j> {
    SmartLightingEffectPresetStatusView$showLightSettingsDialog$1$1(Object obj) {
        super(1, obj, SmartLightingEffectPresetStatusView.class, "doOnLightStatePicked", "doOnLightStatePicked(Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ pf0.j invoke(LightStateBean lightStateBean) {
        invoke2(lightStateBean);
        return pf0.j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LightStateBean lightStateBean) {
        ((SmartLightingEffectPresetStatusView) this.receiver).g(lightStateBean);
    }
}
