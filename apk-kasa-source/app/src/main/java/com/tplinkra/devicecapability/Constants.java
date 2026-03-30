package com.tplinkra.devicecapability;

import com.tplinkra.devicecapability.actions.ActionConstants;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public class Constants {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static Map<String, String> f72552a;

    static {
        HashMap map = new HashMap();
        f72552a = map;
        map.put(ActionConstants.ON, "traits.devices.OnOff");
        f72552a.put(ActionConstants.OFF, "traits.devices.OnOff");
        f72552a.put(ActionConstants.TOGGLE, "traits.devices.OnOff");
        f72552a.put(ActionConstants.BRIGHTNESS_ABSOLUTE, "traits.devices.Brightness");
        f72552a.put(ActionConstants.COLOR_TEMPERATURE_ABSOLUTE, "traits.devices.ColorTemperature");
        f72552a.put(ActionConstants.COLOR_ABSOLUTE, "traits.devices.ColorSpectrum");
        f72552a.put(ActionConstants.GET_DAILY_ENERGY_STATS, "traits.devices.EnergyMonitoring");
        f72552a.put(ActionConstants.GET_MONTHLY_ENERGY_STATS, "traits.devices.EnergyMonitoring");
        f72552a.put(ActionConstants.ERASE_ENERGY_STATS, "traits.devices.EnergyMonitoring");
        f72552a.put(ActionConstants.GET_REALTIME_ENERGY_STATS, "traits.devices.EnergyMonitoring");
        f72552a.put(ActionConstants.GET_DAILY_RUNTIME_STATS, "traits.devices.RuntimeStats");
        f72552a.put(ActionConstants.GET_MONTHLY_RUNTIME_STATS, "traits.devices.RuntimeStats");
        f72552a.put(ActionConstants.CREATE_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.GET_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.DELETE_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.DELETE_ALL_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.UPDATE_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.LIST_SCHEDULES, "traits.devices.Schedule");
        f72552a.put(ActionConstants.NEXT_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.SET_SCHEDULE, "traits.devices.Schedule");
        f72552a.put(ActionConstants.GET_CAMERA_STREAM, "traits.devices.CameraSpectrum");
        f72552a.put(ActionConstants.ACTIVATE_SCENE, "traits.devices.Scene");
        f72552a.put(ActionConstants.ACTIVATE_LIGHTING_EFFECT, "traits.devices.LightingEffects");
    }
}
