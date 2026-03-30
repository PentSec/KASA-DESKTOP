package uo;

import android.text.TextUtils;
import com.tplink.libtapoiotnetwork.bean.bulb.DefaultStatesBean;
import com.tplink.libtapoiotnetwork.bean.colorbulb.LightStateBean;
import com.tplink.libtpnetwork.enumerate.EnumAutoLightControlType;
import f00.EventValuePair;

/* JADX INFO: compiled from: BulbSettingFireBaseUtils.java */
/* JADX INFO: loaded from: classes3.dex */
public class c {
    public static void a(String str, com.google.gson.e eVar) {
        f00.c.g("bulb_setting", "change_preset", str, new EventValuePair(EnumAutoLightControlType.TYPE_PRESET, eVar));
    }

    public static void b(String str, DefaultStatesBean defaultStatesBean) {
        String type;
        if (defaultStatesBean == null) {
            return;
        }
        com.google.gson.j jVar = new com.google.gson.j();
        if (defaultStatesBean.getBrightness() != null) {
            DefaultStatesBean.BrightnessBean brightness = defaultStatesBean.getBrightness();
            type = brightness.getType();
            if (TextUtils.equals(type, "custom")) {
                jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(brightness.getValue()));
            }
        } else if (TextUtils.isEmpty(defaultStatesBean.getType())) {
            type = null;
        } else {
            type = defaultStatesBean.getType();
            LightStateBean lightState = defaultStatesBean.getLightState();
            if (TextUtils.equals(type, "custom") && lightState != null) {
                jVar.q(DefaultStatesBean.KEY_BRIGHTNESS, Integer.valueOf(lightState.getBrightness()));
                jVar.q("color_temperature", Integer.valueOf(lightState.getColorTemp()));
                jVar.q("hue", Integer.valueOf(lightState.getHue()));
                jVar.q("saturation", Integer.valueOf(lightState.getSaturation()));
            }
        }
        if (TextUtils.isEmpty(type)) {
            return;
        }
        if (TextUtils.equals(type, "custom")) {
            f00.c.g("bulb_setting", "default_state", str, new EventValuePair("type", "custom"), new EventValuePair("state_info", jVar));
        } else {
            f00.c.g("bulb_setting", "default_state", str, new EventValuePair("type", "last_states"));
        }
    }
}
