package com.tplink.hellotp.domain.templating.input;

import com.tplink.hellotp.util.h;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectsTemplateInput.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\f\n\u0000\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0000\u001a\n\u0010\u0000\u001a\u00020\u0001*\u00020\u0002¨\u0006\u0003"}, d2 = {"toRGBColor", "", "Lcom/tplink/hellotp/domain/templating/input/Color;", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PredefinedEffectsTemplateInputKt {
    public static final int toRGBColor(Color color) {
        j.h(color, "<this>");
        Integer h11 = color.getH();
        int iIntValue = h11 != null ? h11.intValue() : 0;
        Integer s11 = color.getS();
        int iIntValue2 = s11 != null ? s11.intValue() : 0;
        Integer b11 = color.getB();
        return h.a(iIntValue, iIntValue2, b11 != null ? b11.intValue() : 100);
    }
}
