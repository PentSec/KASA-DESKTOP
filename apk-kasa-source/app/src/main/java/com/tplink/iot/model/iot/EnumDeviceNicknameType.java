package com.tplink.iot.model.iot;

import com.tplink.kasa_android.R;
import com.tplink.libbaseui.base.utils.q;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;

/* JADX INFO: loaded from: classes4.dex */
public enum EnumDeviceNicknameType {
    BEDROOM("bedroom"),
    HALLWAY("hallway"),
    KITCHEN("kitchen"),
    LIVING_ROOM("living_room"),
    MASTER_BEDROOM("master_bedroom"),
    OFFICE("office"),
    STUDY("study"),
    CUSTOM("custom");

    private static Locale sLocale = null;
    private static Map<EnumDeviceNicknameType, String> sMap = new HashMap();
    private static Map<String, EnumDeviceNicknameType> sTypeMap = new HashMap();
    private String name;

    static {
        initMap();
    }

    EnumDeviceNicknameType(String str) {
        this.name = str;
    }

    public static EnumDeviceNicknameType fromString(String str) {
        initMap();
        return sTypeMap.get(str);
    }

    public static String fromType(EnumDeviceNicknameType enumDeviceNicknameType) {
        initMap();
        return sMap.get(enumDeviceNicknameType);
    }

    private static void initMap() {
        if (Locale.getDefault().equals(sLocale)) {
            return;
        }
        sLocale = Locale.getDefault();
        sMap.put(BEDROOM, q.b(R.string.location_bedroom));
        sMap.put(HALLWAY, q.b(R.string.location_hallway));
        sMap.put(KITCHEN, q.b(R.string.location_kitchen));
        sMap.put(LIVING_ROOM, q.b(R.string.location_living_room));
        sMap.put(MASTER_BEDROOM, q.b(R.string.location_master_bedroom));
        sMap.put(OFFICE, q.b(R.string.location_office));
        sMap.put(STUDY, q.b(R.string.location_study));
        sMap.put(CUSTOM, q.b(R.string.location_custom));
        for (EnumDeviceNicknameType enumDeviceNicknameType : values()) {
            sTypeMap.put(enumDeviceNicknameType.getName(), enumDeviceNicknameType);
        }
    }

    public String getName() {
        return this.name;
    }
}
