package g80;

import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.bulb.BrightnessPresetsBean;
import com.tplink.libtpnetwork.IoTNetwork.bean.common.BulbPresetDefine;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/* JADX INFO: compiled from: BulbPresetUtils.java */
/* JADX INFO: loaded from: classes6.dex */
public class b {
    public static List<Integer> a(BrightnessPresetsBean brightnessPresetsBean) {
        ArrayList arrayList = new ArrayList();
        if (brightnessPresetsBean == null || !brightnessPresetsBean.isSet()) {
            arrayList.addAll(Arrays.asList(BulbPresetDefine.DEFAULT_BRIGHTNESS_PRESETS));
        } else {
            BrightnessPresetsBean.PresetBean presets = brightnessPresetsBean.getPresets();
            if (presets != null && presets.getBrightness() != null && !presets.getBrightness().isEmpty()) {
                arrayList.addAll(presets.getBrightness());
            }
        }
        return arrayList;
    }

    public static List<LightStateBean> b(BrightnessPresetsBean brightnessPresetsBean) {
        ArrayList arrayList = new ArrayList();
        if (brightnessPresetsBean == null || !brightnessPresetsBean.isSet()) {
            arrayList.addAll(Arrays.asList(BulbPresetDefine.DEFAULT_LIGHT_STATE_PRESETS));
        } else {
            BrightnessPresetsBean.PresetBean presets = brightnessPresetsBean.getPresets();
            if (presets != null && presets.getStates() != null && !presets.getStates().isEmpty()) {
                arrayList.addAll(presets.getStates());
            }
        }
        return arrayList;
    }
}
