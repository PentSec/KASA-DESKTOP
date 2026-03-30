package com.tplink.libtpnetwork.enumerate;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.hub.AbstractHub;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumIoTCategory {
    LIGHT("light"),
    LIGHT_STRIP("light.strip"),
    PLUG("plug"),
    PLUG_POWER_STRIP("plug.powerstrip"),
    PLUG_POWER_STRIP_SUB_PLUG("plug.powerstrip.sub-plug"),
    PLUG_POWER_STRIP_SUB_BULB("plug.powerstrip.sub-bulb"),
    SWITCH("switch"),
    HUB(AbstractHub.MODULE),
    HUB_PLUG("hub.plug"),
    CAMERA("camera"),
    TAPODOORBELL("tapodoorbell"),
    SUBG_PLUGSWITCH_PLUG("subg.plugswitch.plug"),
    SUBG_PLUGSWITCH_SWITCH("subg.plugswitch.switch"),
    SUBG_TRIGGER_BUTTON("subg.trigger.button"),
    SUBG_TRIGGER_CONTACT_SENSOR("subg.trigger.contact-sensor"),
    SUBG_TRIGGER_MOTION_SENSOR("subg.trigger.motion-sensor"),
    SUBG_TRIGGER_WATER_LEAK_SENSOR("subg.trigger.water-leak-sensor"),
    SUBG_TRIGGER_TEMP_HMDT_SENSOR("subg.trigger.temp-hmdt-sensor"),
    SUBG_TRV("subg.trv"),
    ROBOT_VAC("robot.vac"),
    KASA_SWITCH_STRIP_SUB_DIMMER("kasa.switch.outlet.sub-dimmer"),
    KASA_SWITCH_STRIP_SUB_FAN("kasa.switch.outlet.sub-fan");

    private final String value;

    EnumIoTCategory(String str) {
        this.value = str;
    }

    @Nullable
    public static EnumIoTCategory fromString(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        for (EnumIoTCategory enumIoTCategory : values()) {
            if (enumIoTCategory.value().equalsIgnoreCase(str)) {
                return enumIoTCategory;
            }
        }
        return null;
    }

    public String value() {
        return this.value;
    }
}
