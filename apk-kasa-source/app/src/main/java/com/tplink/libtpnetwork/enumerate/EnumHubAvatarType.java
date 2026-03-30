package com.tplink.libtpnetwork.enumerate;

import androidx.annotation.Nullable;
import com.tplinkra.iot.devices.hub.AbstractHub;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumHubAvatarType {
    HUB(AbstractHub.MODULE),
    HUB_H200("hub_h200"),
    ALARM("alarm"),
    ALARM_2("alarm_2"),
    DOORBELL("doorbell"),
    CLOCK(RtspHeaders.Values.CLOCK),
    CLOCK_2("clock_2"),
    GATEWAY("gateway");

    private static final Map<String, EnumHubAvatarType> typeMap = new HashMap();
    private String name;

    static {
        for (EnumHubAvatarType enumHubAvatarType : values()) {
            typeMap.put(enumHubAvatarType.name, enumHubAvatarType);
        }
    }

    EnumHubAvatarType(String str) {
        this.name = str;
    }

    @Nullable
    public static EnumHubAvatarType fromString(String str) {
        return typeMap.get(str);
    }

    private static List<String> getAllAvatarNames() {
        ArrayList arrayList = new ArrayList();
        for (EnumHubAvatarType enumHubAvatarType : values()) {
            arrayList.add(enumHubAvatarType.name);
        }
        return arrayList;
    }

    public static List<String> getCameraHubAvatarNames() {
        List<String> allAvatarNames = getAllAvatarNames();
        allAvatarNames.remove(HUB.name);
        return allAvatarNames;
    }

    public static List<String> getIoTHubAvatarNames() {
        List<String> allAvatarNames = getAllAvatarNames();
        allAvatarNames.remove(HUB_H200.name);
        return allAvatarNames;
    }

    public String getName() {
        return this.name;
    }
}
