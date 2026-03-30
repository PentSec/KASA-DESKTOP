package x8;

import com.tplink.hellotp.domain.templating.input.PredefinedEffectsTemplateInput;
import com.tplinkra.common.json.JsonUtils;
import com.tplinkra.lightingeffects.model.CustomizedEffect;
import com.tplinkra.lightingeffects.model.PredefinedEffectTemplate;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightingEffectTemplateProcessor.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u000e\u001a\u00020\f¢\u0006\u0004\b\u000f\u0010\u0010J\u0018\u0010\u0006\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002J\u0018\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u0004J\u0018\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004R\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\n\u0010\r¨\u0006\u0011"}, d2 = {"Lx8/a;", "", "", "templateStr", "Lcom/tplink/hellotp/domain/templating/input/PredefinedEffectsTemplateInput;", "input", "c", "Lcom/tplinkra/lightingeffects/model/PredefinedEffectTemplate;", "effectTemplate", "Lcom/tplinkra/lightingeffects/model/CustomizedEffect;", "a", "b", "La9/a;", "La9/a;", "templateProcessor", "<init>", "(La9/a;)V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final class a {

    /* JADX INFO: renamed from: a, reason: collision with root package name and from kotlin metadata */
    private final a9.a templateProcessor;

    public a(a9.a templateProcessor) {
        j.h(templateProcessor, "templateProcessor");
        this.templateProcessor = templateProcessor;
    }

    private final String c(String templateStr, PredefinedEffectsTemplateInput input) {
        HashMap map = new HashMap();
        map.put("colors", input.getColors());
        map.put("speed", input.getSpeed());
        return this.templateProcessor.a(templateStr, map);
    }

    public final CustomizedEffect a(PredefinedEffectTemplate effectTemplate, PredefinedEffectsTemplateInput input) {
        j.h(effectTemplate, "effectTemplate");
        j.h(input, "input");
        String strA = b.a(effectTemplate);
        if (strA != null) {
            return b(strA, input);
        }
        return null;
    }

    public final CustomizedEffect b(String templateStr, PredefinedEffectsTemplateInput input) {
        j.h(templateStr, "templateStr");
        j.h(input, "input");
        return (CustomizedEffect) JsonUtils.c(c(templateStr, input), CustomizedEffect.class);
    }
}
