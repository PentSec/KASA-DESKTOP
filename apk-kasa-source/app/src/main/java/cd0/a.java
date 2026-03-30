package cd0;

import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.Type;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WidgetUiLightingEffectExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0003"}, d2 = {"Lcom/tplink/libtapoiotnetwork/bean/lightstrip/params/LightingEffectData;", "", "a", "libwidgetui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class a {
    public static final boolean a(LightingEffectData lightingEffectData) {
        j.h(lightingEffectData, "<this>");
        String str = lightingEffectData.type;
        String string = Type.STATIC.toString();
        Locale ROOT = Locale.ROOT;
        j.g(ROOT, "ROOT");
        String lowerCase = string.toLowerCase(ROOT);
        j.g(lowerCase, "this as java.lang.String).toLowerCase(locale)");
        return j.c(str, lowerCase);
    }
}
