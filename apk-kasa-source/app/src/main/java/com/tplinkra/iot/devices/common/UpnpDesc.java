package com.tplinkra.iot.devices.common;

import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes7.dex */
public enum UpnpDesc {
    LIVE("tp_live"),
    VOD("tp_vod"),
    SPEAKER("tp_speaker");

    private static Map<String, UpnpDesc> dist = new HashMap();
    private String value;

    static {
        for (UpnpDesc upnpDesc : values()) {
            dist.put(upnpDesc.value, upnpDesc);
        }
    }

    UpnpDesc(String str) {
        this.value = str;
    }

    public static UpnpDesc parseValue(String str) {
        return dist.get(str);
    }

    public String getValue() {
        return this.value;
    }
}
