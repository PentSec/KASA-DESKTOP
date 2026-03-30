package com.tplink.hellotp.features.rules;

import androidx.annotation.Nullable;
import com.tplink.hellotp.model.AppManager;
import com.tplinkra.iot.devices.DeviceContext;
import com.tplinkra.iot.devices.common.Schedule;
import com.tplinkra.router.iotrouter.xml.ControlCategory;
import com.tplinkra.router.iotrouter.xml.DeviceControl;
import com.tplinkra.router.iotrouter.xml.DeviceProperties;
import com.tplinkra.router.iotrouter.xml.Rule;
import com.tplinkra.router.iotrouter.xml.RuleSchedule;
import com.tplinkra.scenes.impl.IOTScene;
import java.util.ArrayList;
import java.util.List;

/* JADX INFO: compiled from: RuleHelper.java */
/* JADX INFO: loaded from: classes3.dex */
public class d {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    private final AppManager f20456a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    private final com.tplink.hellotp.features.scene.d f20457b;

    public d(AppManager appManager, com.tplink.hellotp.features.scene.d dVar) {
        this.f20456a = appManager;
        this.f20457b = dVar;
    }

    @Nullable
    public static DeviceControl a(Rule rule) {
        DeviceProperties devicePropertiesB = b(rule);
        if (devicePropertiesB != null) {
            return devicePropertiesB.getDeviceControl();
        }
        return null;
    }

    @Nullable
    public static DeviceProperties b(Rule rule) {
        List<DeviceProperties> deviceProperties;
        if (rule == null || rule.getAction() == null || (deviceProperties = rule.getAction().getDeviceProperties()) == null || deviceProperties.isEmpty()) {
            return null;
        }
        return deviceProperties.get(0);
    }

    @Nullable
    public static DeviceControl c(Rule rule) {
        DeviceProperties devicePropertiesD = d(rule);
        if (devicePropertiesD != null) {
            return devicePropertiesD.getDeviceControl();
        }
        return null;
    }

    @Nullable
    public static DeviceProperties d(Rule rule) {
        List<DeviceProperties> deviceProperties;
        if (rule == null || rule.getCondition() == null || (deviceProperties = rule.getCondition().getDeviceProperties()) == null || deviceProperties.isEmpty()) {
            return null;
        }
        return deviceProperties.get(0);
    }

    private static List<Integer> e(String str) {
        ArrayList arrayList = new ArrayList();
        for (int i11 = 0; i11 < 7; i11++) {
            if (i11 >= str.length()) {
                arrayList.add(0);
            } else if (org.apache.commons.lang.b.e(str.charAt(i11), 49, 48)) {
                arrayList.add(1);
            } else {
                arrayList.add(0);
            }
        }
        return arrayList;
    }

    @Nullable
    public static Schedule f(Rule rule) {
        if (rule == null || rule.getSchedule() == null) {
            return null;
        }
        Schedule schedule = new Schedule();
        RuleSchedule schedule2 = rule.getSchedule();
        schedule.setMin(schedule2.getStartTime());
        Integer daysOfWeek = schedule2.getDaysOfWeek();
        if (daysOfWeek != null) {
            schedule.setWday(e(new StringBuilder(Integer.toBinaryString(daysOfWeek.intValue())).reverse().toString()));
        }
        if (h(rule)) {
            schedule.setTimeOption(Schedule.TimeOption.SUNSET);
            return schedule;
        }
        if (g(rule)) {
            schedule.setTimeOption(Schedule.TimeOption.SUNRISE);
            return schedule;
        }
        if (schedule2.getStartTime() == null) {
            return schedule;
        }
        schedule.setTimeOption(Schedule.TimeOption.TIME);
        return schedule;
    }

    private static boolean g(Rule rule) {
        DeviceControl deviceControlC = c(rule);
        if (deviceControlC != null) {
            return (deviceControlC.getStatus() != null && deviceControlC.getStatus().intValue() == Schedule.TimeOption.SUNRISE.getValue()) && deviceControlC.getCategory() == ControlCategory.CONTROL_SUNSETSUNRISE;
        }
        return false;
    }

    private static boolean h(Rule rule) {
        DeviceControl deviceControlC = c(rule);
        if (deviceControlC != null) {
            return (deviceControlC.getStatus() != null && deviceControlC.getStatus().intValue() == Schedule.TimeOption.SUNSET.getValue()) && deviceControlC.getCategory() == ControlCategory.CONTROL_SUNSETSUNRISE;
        }
        return false;
    }

    @Nullable
    public DeviceContext i(Rule rule) {
        DeviceProperties devicePropertiesB = b(rule);
        if (devicePropertiesB != null) {
            return this.f20456a.z(devicePropertiesB.getDeviceUid());
        }
        return null;
    }

    @Nullable
    public DeviceContext j(Rule rule) {
        DeviceProperties devicePropertiesD = d(rule);
        if (devicePropertiesD != null) {
            return this.f20456a.z(devicePropertiesD.getDeviceUid());
        }
        return null;
    }

    @Nullable
    public IOTScene k(Rule rule) {
        Long cloudSceneMap = rule.getCloudSceneMap();
        if (cloudSceneMap != null) {
            return this.f20457b.d(cloudSceneMap);
        }
        return null;
    }

    @Nullable
    public String l() {
        DeviceContext routerDevice = this.f20456a.getRouterDevice();
        if (routerDevice != null) {
            return routerDevice.getDeviceId();
        }
        return null;
    }
}
