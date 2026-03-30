package com.tplink.iot.devices.lightstrip.widget;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import kotlin.Metadata;
import kotlin.jvm.internal.FunctionReferenceImpl;
import pf0.j;
import yf0.l;

/* JADX INFO: compiled from: LightingEffectPresetStatusView.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
/* synthetic */ class LightingEffectPresetStatusView$showLightSettingsDialog$1$1 extends FunctionReferenceImpl implements l<LightStateBean, j> {
    LightingEffectPresetStatusView$showLightSettingsDialog$1$1(Object obj) {
        super(1, obj, LightingEffectPresetStatusView.class, "doOnLightStatePicked", "doOnLightStatePicked(Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;)V", 0);
    }

    @Override // yf0.l
    public /* bridge */ /* synthetic */ j invoke(LightStateBean lightStateBean) {
        invoke2(lightStateBean);
        return j.f86523a;
    }

    /* JADX INFO: renamed from: invoke, reason: avoid collision after fix types in other method */
    public final void invoke2(LightStateBean lightStateBean) {
        ((LightingEffectPresetStatusView) this.receiver).g(lightStateBean);
    }
}
