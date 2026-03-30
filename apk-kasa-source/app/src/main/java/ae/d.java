package ae;

import com.tplink.hellotp.domain.lightingeffects.LightingEffectType;
import com.tplinkra.iot.devices.common.LightMode;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.lightingeffects.model.Type;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStateExt.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\u001a\f\u0010\u0002\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\f\u0010\u0003\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\n\u0010\u0005\u001a\u00020\u0004*\u00020\u0000\u001a\f\u0010\u0006\u001a\u0004\u0018\u00010\u0001*\u00020\u0000\u001a\n\u0010\u0007\u001a\u00020\u0004*\u00020\u0000\u001a\n\u0010\b\u001a\u00020\u0004*\u00020\u0000¨\u0006\t"}, d2 = {"Lcom/tplinkra/iot/devices/common/LightState;", "", "b", "c", "", "e", "a", "f", "d", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class d {
    public static final String a(LightState lightState) {
        j.h(lightState, "<this>");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        if (lightingEffectState != null) {
            return lightingEffectState.getImageUrl();
        }
        return null;
    }

    public static final String b(LightState lightState) {
        j.h(lightState, "<this>");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        if (lightingEffectState != null) {
            return lightingEffectState.getId();
        }
        return null;
    }

    public static final String c(LightState lightState) {
        j.h(lightState, "<this>");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        if (lightingEffectState != null) {
            return lightingEffectState.getName();
        }
        return null;
    }

    public static final boolean d(LightState lightState) {
        j.h(lightState, "<this>");
        String lowerCase = Type.STATIC.toString().toLowerCase();
        j.g(lowerCase, "this as java.lang.String).toLowerCase()");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        return j.c(lowerCase, lightingEffectState != null ? lightingEffectState.getAnimationType() : null);
    }

    public static final boolean e(LightState lightState) {
        j.h(lightState, "<this>");
        if (lightState.getMode() == LightMode.LIGHTING_EFFECT) {
            return true;
        }
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        return lightingEffectState != null && lightingEffectState.isOn();
    }

    public static final boolean f(LightState lightState) {
        j.h(lightState, "<this>");
        LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
        return j.c(lightingEffectState != null ? lightingEffectState.getType() : null, LightingEffectType.PREDEFINED.getValue());
    }
}
