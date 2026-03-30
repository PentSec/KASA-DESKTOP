package com.tplink.iot.devices.lightstrip.lightingeffect.template;

import ac0.a;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: PredefinedEffectTemplateExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u000e\n\u0000\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\f\u0010\u0000\u001a\u0004\u0018\u00010\u0001*\u00020\u0002\u001a\u0014\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0001¨\u0006\u0005"}, d2 = {"decodeTemplate", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffectTemplate;", "encodeTemplate", "rawString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1}, xi = 48)
public final class PredefinedEffectTemplateExtKt {
    public static final String decodeTemplate(PredefinedEffectTemplate predefinedEffectTemplate) {
        j.h(predefinedEffectTemplate, "<this>");
        return a.a(predefinedEffectTemplate.getTemplate());
    }

    public static final String encodeTemplate(PredefinedEffectTemplate predefinedEffectTemplate, String rawString) {
        j.h(predefinedEffectTemplate, "<this>");
        j.h(rawString, "rawString");
        predefinedEffectTemplate.setTemplate(a.c(rawString));
        return predefinedEffectTemplate.getTemplate();
    }
}
