package ir;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.CustomizedEffect;
import com.tplink.libtpnetwork.IoTNetwork.bean.lightstrip.lightingeffect.model.PredefinedEffect;
import cr.d;
import hr.ColorPaintingItem;
import hr.CustomizedEffectsItem;
import hr.NormalColorItem;
import hr.PredefinedEffectsItem;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: LightStripEffectsBaseItemExt.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u001a\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001\u001a\f\u0010\u0005\u001a\u0004\u0018\u00010\u0003*\u00020\u0000\u001a\f\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0000¨\u0006\b"}, d2 = {"Lir/a;", "", "isSupportSegment", "Lcom/tplink/libtapoiotnetwork/bean/colorbulb/LightStateBean;", "b", "c", "", "a", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 2, mv = {1, 7, 1})
public final class b {
    public static final String a(a aVar) {
        j.h(aVar, "<this>");
        if (aVar instanceof NormalColorItem) {
            return ((NormalColorItem) aVar).c();
        }
        if (aVar instanceof ColorPaintingItem) {
            return ((ColorPaintingItem) aVar).e();
        }
        if (aVar instanceof CustomizedEffectsItem) {
            return ((CustomizedEffectsItem) aVar).e();
        }
        if (!(aVar instanceof PredefinedEffectsItem)) {
            return null;
        }
        PredefinedEffectsItem predefinedEffectsItem = (PredefinedEffectsItem) aVar;
        return predefinedEffectsItem.getIsDaylight() ? "PredefinedEffect_Daylight" : predefinedEffectsItem.f();
    }

    public static final LightStateBean b(a aVar, boolean z11) {
        LightingEffectData lightingEffectDataG;
        LightStateBean lightStateBean;
        LightingEffectData lightingEffectDataF;
        LightingEffectData lightingEffectDataF2;
        j.h(aVar, "<this>");
        if (aVar instanceof NormalColorItem) {
            return ((NormalColorItem) aVar).getLightStateBean();
        }
        if (aVar instanceof ColorPaintingItem) {
            CustomizedEffect customizedEffect = ((ColorPaintingItem) aVar).getCustomizedEffect();
            if (customizedEffect == null || (lightingEffectDataF2 = d.F(customizedEffect)) == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(lightingEffectDataF2);
        } else if (aVar instanceof CustomizedEffectsItem) {
            CustomizedEffect customizedEffect2 = ((CustomizedEffectsItem) aVar).getCustomizedEffect();
            CustomizedEffect customizedEffectB = customizedEffect2 != null ? d.b(customizedEffect2, z11) : null;
            if (customizedEffectB == null || (lightingEffectDataF = d.F(customizedEffectB)) == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(lightingEffectDataF);
        } else {
            if (!(aVar instanceof PredefinedEffectsItem)) {
                return null;
            }
            PredefinedEffectsItem predefinedEffectsItem = (PredefinedEffectsItem) aVar;
            if (predefinedEffectsItem.getIsDaylight()) {
                return predefinedEffectsItem.getDaylightState();
            }
            PredefinedEffect predefinedEffect = predefinedEffectsItem.getPredefinedEffect();
            PredefinedEffect predefinedEffectD = predefinedEffect != null ? d.d(predefinedEffect, z11) : null;
            if (predefinedEffectD == null || (lightingEffectDataG = d.G(predefinedEffectD)) == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(lightingEffectDataG);
        }
        return lightStateBean;
    }

    public static final LightStateBean c(a aVar) {
        LightingEffectData presetLightingEffectData;
        LightStateBean lightStateBean;
        j.h(aVar, "<this>");
        if (aVar instanceof NormalColorItem) {
            return ((NormalColorItem) aVar).getLightStateBean();
        }
        if (aVar instanceof ColorPaintingItem) {
            LightingEffectData presetLightingEffectData2 = ((ColorPaintingItem) aVar).getPresetLightingEffectData();
            if (presetLightingEffectData2 == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(presetLightingEffectData2);
        } else if (aVar instanceof CustomizedEffectsItem) {
            LightingEffectData presetLightingEffectData3 = ((CustomizedEffectsItem) aVar).getPresetLightingEffectData();
            if (presetLightingEffectData3 == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(presetLightingEffectData3);
        } else {
            if (!(aVar instanceof PredefinedEffectsItem) || (presetLightingEffectData = ((PredefinedEffectsItem) aVar).getPresetLightingEffectData()) == null) {
                return null;
            }
            lightStateBean = new LightStateBean();
            lightStateBean.setLightingEffectData(presetLightingEffectData);
        }
        return lightStateBean;
    }
}
