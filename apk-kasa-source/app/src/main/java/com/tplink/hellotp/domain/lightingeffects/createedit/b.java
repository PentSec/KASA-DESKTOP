package com.tplink.hellotp.domain.lightingeffects.createedit;

import com.google.android.gms.measurement.api.AppMeasurementSdk;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.hellotp.domain.templating.input.Color;
import com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput;
import com.tplink.hellotp.domain.templating.input.Speed;
import com.tplink.hellotp.features.lightingeffects.createedit.colorpainting.selector.ColorPaintingSegment;
import com.tplinkra.common.color.HSB;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CustomEffectViewModelData.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0018\u0010\u0004\u001a\u00020\u0000*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u001a\u001a\u0010\b\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0007\u001a\u00020\u0002\u001a\u0012\u0010\n\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\t\u001a\u00020\u0005\u001a\u0012\u0010\r\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\f\u001a\u00020\u000b\u001a\u001a\u0010\u0010\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u000f\u001a\u00020\u000e\u001a\n\u0010\u0012\u001a\u00020\u0011*\u00020\u0000\u001a\u0012\u0010\u0013\u001a\u00020\u0000*\u00020\u00112\u0006\u0010\f\u001a\u00020\u000b¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/domain/lightingeffects/createedit/a;", "", "Lcom/tplinkra/common/color/HSB;", "newColors", "g", "", FirebaseAnalytics.Param.INDEX, "hsb", "e", "speed", "c", "", AppMeasurementSdk.ConditionalUserProperty.NAME, "f", "Lcom/tplink/hellotp/features/lightingeffects/createedit/colorpainting/selector/ColorPaintingSegment;", "segment", "d", "Lcom/tplink/hellotp/domain/templating/input/PredefinedEffectsTemplateInput;", "b", "a", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final CustomEffectViewModelData a(PredefinedEffectsTemplateInput predefinedEffectsTemplateInput, String name) {
        j.h(predefinedEffectsTemplateInput, "<this>");
        j.h(name, "name");
        ArrayList arrayList = new ArrayList();
        for (Color color : predefinedEffectsTemplateInput.getColors()) {
            Double dValueOf = null;
            Double dValueOf2 = color.getH() != null ? Double.valueOf(r4.intValue()) : null;
            Double dValueOf3 = color.getS() != null ? Double.valueOf(r6.intValue()) : null;
            if (color.getB() != null) {
                dValueOf = Double.valueOf(r1.intValue());
            }
            arrayList.add(new HSB(dValueOf2, dValueOf3, dValueOf));
        }
        Integer value = predefinedEffectsTemplateInput.getSpeed().getValue();
        return new CustomEffectViewModelData(name, arrayList, value != null ? value.intValue() : 50, 0, null, 24, null);
    }

    public static final PredefinedEffectsTemplateInput b(CustomEffectViewModelData customEffectViewModelData) {
        j.h(customEffectViewModelData, "<this>");
        ArrayList arrayList = new ArrayList();
        for (HSB hsb : customEffectViewModelData.d()) {
            Integer numValueOf = Integer.valueOf((int) hsb.getHue().doubleValue());
            Integer numValueOf2 = Integer.valueOf((int) hsb.getSaturation().doubleValue());
            Double brightness = hsb.getBrightness();
            arrayList.add(new Color(numValueOf, numValueOf2, brightness != null ? Integer.valueOf((int) brightness.doubleValue()) : null));
        }
        return new PredefinedEffectsTemplateInput(arrayList, new Speed(Integer.valueOf(customEffectViewModelData.getSpeed())), 0, 4, null);
    }

    public static final CustomEffectViewModelData c(CustomEffectViewModelData customEffectViewModelData, int i11) {
        j.h(customEffectViewModelData, "<this>");
        return CustomEffectViewModelData.b(customEffectViewModelData, null, null, i11, 0, null, 27, null);
    }

    public static final CustomEffectViewModelData d(CustomEffectViewModelData customEffectViewModelData, int i11, ColorPaintingSegment segment) {
        j.h(customEffectViewModelData, "<this>");
        j.h(segment, "segment");
        List listQ0 = CollectionsKt___CollectionsKt.q0(customEffectViewModelData.c());
        listQ0.set(i11, segment);
        return CustomEffectViewModelData.b(customEffectViewModelData, null, null, 0, 0, listQ0, 15, null);
    }

    public static final CustomEffectViewModelData e(CustomEffectViewModelData customEffectViewModelData, int i11, HSB hsb) {
        j.h(customEffectViewModelData, "<this>");
        j.h(hsb, "hsb");
        List listQ0 = CollectionsKt___CollectionsKt.q0(customEffectViewModelData.d());
        listQ0.set(i11, hsb);
        return CustomEffectViewModelData.b(customEffectViewModelData, null, listQ0, 0, 0, null, 29, null);
    }

    public static final CustomEffectViewModelData f(CustomEffectViewModelData customEffectViewModelData, String name) {
        j.h(customEffectViewModelData, "<this>");
        j.h(name, "name");
        return CustomEffectViewModelData.b(customEffectViewModelData, name, null, 0, 0, null, 30, null);
    }

    public static final CustomEffectViewModelData g(CustomEffectViewModelData customEffectViewModelData, List<? extends HSB> newColors) {
        j.h(customEffectViewModelData, "<this>");
        j.h(newColors, "newColors");
        return CustomEffectViewModelData.b(customEffectViewModelData, null, newColors, 0, 0, null, 29, null);
    }
}
