package tc;

import androidx.annotation.Nullable;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtapoiotnetwork.bean.lightstrip.params.LightingEffectData;
import com.tplinkra.iot.devices.common.LightState;
import com.tplinkra.iot.devices.common.LightingEffectStateMeta;
import com.tplinkra.iot.devices.lightingeffects.DeviceLightingEffectsHelper;
import com.tplinkra.lightingeffects.model.Type;
import java.util.ArrayList;
import java.util.List;
import v00.HSB;
import v00.RGB;

/* JADX INFO: compiled from: ConvertLightStateUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class a {
    @Nullable
    public static Integer[][] a(List<Integer> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (Integer num : list) {
            if (num != null) {
                HSB hsbD = RGB.a(num.intValue()).d();
                arrayList.add(new Integer[]{Integer.valueOf(hsbD.getHue()), Integer.valueOf(hsbD.getSaturation()), Integer.valueOf(hsbD.getBrightness())});
            }
        }
        return (Integer[][]) arrayList.toArray(new Integer[0][]);
    }

    public static LightStateBean b(LightState lightState) {
        if (lightState == null) {
            return null;
        }
        LightStateBean lightStateBean = new LightStateBean(lightState.getHue() != null ? lightState.getHue().intValue() : 0, lightState.getSaturation() != null ? lightState.getSaturation().intValue() : 0, lightState.getColorTemperature() != null ? lightState.getColorTemperature().intValue() : 0, lightState.getBrightness() != null ? lightState.getBrightness().intValue() : 1);
        if (lightState.getLightingEffectState() != null) {
            LightingEffectStateMeta lightingEffectState = lightState.getLightingEffectState();
            LightingEffectData lightingEffectData = new LightingEffectData();
            lightingEffectData.f67957id = lightingEffectState.getId();
            lightingEffectData.name = lightingEffectState.getName();
            Integer[][] numArrA = a(lightingEffectState.getColorList());
            lightingEffectData.display_colors = numArrA;
            lightingEffectData.enable = lightingEffectState.getOnOff();
            lightingEffectData.type = lightingEffectState.getAnimationType();
            lightingEffectData.custom = new DeviceLightingEffectsHelper().convertCustom(lightingEffectState.getType());
            if (Type.STATIC.name().equalsIgnoreCase(lightingEffectState.getAnimationType())) {
                lightingEffectData.sequence = numArrA;
            }
            lightStateBean.setLightingEffectData(lightingEffectData);
        }
        return lightStateBean;
    }
}
