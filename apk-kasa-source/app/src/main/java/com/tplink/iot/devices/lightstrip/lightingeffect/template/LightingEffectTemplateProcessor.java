package com.tplink.iot.devices.lightstrip.lightingeffect.template;

import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffectTemplate;
import dr.a;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import xc0.b;

/* JADX INFO: compiled from: LightingEffectTemplateProcessor.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\u000fJ\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\f\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/LightingEffectTemplateProcessor;", "", "", "templateStr", "Lcom/tplink/iot/devices/lightstrip/lightingeffect/template/PredefinedEffectsTemplateInput;", "input", "compileTemplate", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/PredefinedEffectTemplate;", "effectTemplate", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/lightstrip/lightingeffect/model/CustomizedEffect;", "compileEffect", "Ldr/a;", "templateProcessor", "Ldr/a;", "<init>", "(Ldr/a;)V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class LightingEffectTemplateProcessor {
    private final a templateProcessor;

    public LightingEffectTemplateProcessor(a templateProcessor) {
        j.h(templateProcessor, "templateProcessor");
        this.templateProcessor = templateProcessor;
    }

    private final String compileTemplate(String templateStr, PredefinedEffectsTemplateInput input) {
        HashMap map = new HashMap();
        map.put("colors", input.getColors());
        map.put("speed", input.getSpeed());
        return this.templateProcessor.a(templateStr, map);
    }

    public final CustomizedEffect compileEffect(PredefinedEffectTemplate effectTemplate, PredefinedEffectsTemplateInput input) {
        j.h(effectTemplate, "effectTemplate");
        j.h(input, "input");
        String strDecodeTemplate = PredefinedEffectTemplateExtKt.decodeTemplate(effectTemplate);
        if (strDecodeTemplate != null) {
            return compileEffect(strDecodeTemplate, input);
        }
        return null;
    }

    public final CustomizedEffect compileEffect(String templateStr, PredefinedEffectsTemplateInput input) {
        j.h(templateStr, "templateStr");
        j.h(input, "input");
        return (CustomizedEffect) b.d(compileTemplate(templateStr, input), CustomizedEffect.class);
    }
}
