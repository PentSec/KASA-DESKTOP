package bd0;

import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.lightingeffects.model.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: WidgetuiLightStateExt.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\n\u0010\u0002\u001a\u00020\u0001*\u00020\u0000\u001a\n\u0010\u0003\u001a\u00020\u0001*\u00020\u0000¨\u0006\u0004"}, d2 = {"Lcom/tplinkra/iot/devices/common/LightState;", "", "b", "a", "libwidgetui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final boolean a(LightState lightState) {
        j.h(lightState, "<this>");
        String lowerCase = Type.STATIC.toString().toLowerCase();
        j.g(lowerCase, "this as java.lang.String).toLowerCase()");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        return j.c(lowerCase, lightingEffectState != null ? lightingEffectState.getAnimationType() : null);
    }

    public static final boolean b(LightState lightState) {
        j.h(lightState, "<this>");
        if (lightState.getMode() == LightMode.LIGHTING_EFFECT) {
            return true;
        }
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        return lightingEffectState != null && lightingEffectState.isOn();
    }
}
