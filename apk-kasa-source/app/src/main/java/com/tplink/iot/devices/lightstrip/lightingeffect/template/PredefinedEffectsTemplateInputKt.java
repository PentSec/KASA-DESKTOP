package com.tplink.iot.devices.lightstrip.lightingeffect.template;

import androidx.annotation.ColorInt;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\f\u0010\u0000\u001a\u00020\u0001*\u00020\u0002H\u0007¨\u0006\u0003"}, d2 = {"toColorInt", "", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LEColor;", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PredefinedEffectsTemplateInputKt {
    @ColorInt
    public static final int toColorInt(LEColor lEColor) {
        j.h(lEColor, "<this>");
        return lEColor.toHSB().g();
    }
}
