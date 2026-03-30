package com.tplink.libtpnetwork.enumerate;

import java.util.ArrayList;
import java.util.List;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumClassifyType {
    GROUPS("Groups"),
    BULBS("Bulbs"),
    PLUGS("Plugs"),
    SWITCHES("Switches"),
    EXTENDER_SMART_PLUG("ExtenderSmartPlugs"),
    SENSORS("Sensors"),
    CAMERAS("Cameras"),
    HUBS("Hubs"),
    RANGE_EXTENDER("RangeExtender"),
    THERMOSTATS("Thermostats");

    private String classifyType;

    EnumClassifyType(String str) {
        this.classifyType = str;
    }

    public static List<EnumClassifyType> defaultClassifyData() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(GROUPS);
        arrayList.add(BULBS);
        arrayList.add(PLUGS);
        arrayList.add(SWITCHES);
        arrayList.add(EXTENDER_SMART_PLUG);
        arrayList.add(SENSORS);
        arrayList.add(CAMERAS);
        arrayList.add(HUBS);
        arrayList.add(RANGE_EXTENDER);
        arrayList.add(THERMOSTATS);
        return arrayList;
    }

    public static EnumClassifyType fromType(String str) {
        for (EnumClassifyType enumClassifyType : values()) {
            if (enumClassifyType.getClassifyType().equals(str)) {
                return enumClassifyType;
            }
        }
        return PLUGS;
    }

    public static List<EnumClassifyType> revertedDefaultClassifyData() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(THERMOSTATS);
        arrayList.add(RANGE_EXTENDER);
        arrayList.add(HUBS);
        arrayList.add(CAMERAS);
        arrayList.add(SENSORS);
        arrayList.add(EXTENDER_SMART_PLUG);
        arrayList.add(SWITCHES);
        arrayList.add(PLUGS);
        arrayList.add(BULBS);
        arrayList.add(GROUPS);
        return arrayList;
    }

    public String getClassifyType() {
        return this.classifyType;
    }
}
