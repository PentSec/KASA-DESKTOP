package com.tplink.libtpnetwork.enumerate;

import androidx.annotation.Nullable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumKasaHubAvatarType {
    KASA_HUB("kasa_hub", false),
    KASA_ALARM("kasa_alarm"),
    KASA_ALARM_2("kasa_alarm_2"),
    KASA_DOORBELL("kasa_doorbell"),
    KASA_CLOCK("kasa_clock"),
    KASA_CLOCK_2("kasa_clock_2"),
    KASA_GATEWAY("kasa_gateway");

    private static final Map<String, EnumKasaHubAvatarType> typeMap = new HashMap();
    private boolean isCommon;
    private String name;

    static {
        for (EnumKasaHubAvatarType enumKasaHubAvatarType : values()) {
            typeMap.put(enumKasaHubAvatarType.name, enumKasaHubAvatarType);
        }
    }

    EnumKasaHubAvatarType(String str) {
        this.name = str;
        this.isCommon = true;
    }

    @Nullable
    public static EnumKasaHubAvatarType fromString(@Nullable String str) {
        return typeMap.get(str);
    }

    private static List<String> getKasaHubCommonAvatarNames() {
        ArrayList arrayList = new ArrayList();
        for (EnumKasaHubAvatarType enumKasaHubAvatarType : values()) {
            if (enumKasaHubAvatarType.isCommon) {
                arrayList.add(enumKasaHubAvatarType.name);
            }
        }
        return arrayList;
    }

    public static List<String> getKasaIoTHubAvatarNames() {
        List<String> kasaHubCommonAvatarNames = getKasaHubCommonAvatarNames();
        kasaHubCommonAvatarNames.add(0, KASA_HUB.name);
        return kasaHubCommonAvatarNames;
    }

    public String getName() {
        return this.name;
    }

    EnumKasaHubAvatarType(String str, boolean z11) {
        this.name = str;
        this.isCommon = z11;
    }
}
