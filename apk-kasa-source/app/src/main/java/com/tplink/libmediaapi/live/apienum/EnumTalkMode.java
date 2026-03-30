package com.tplink.libmediaapi.live.apienum;

import com.tplink.libtpstreampreconnect.bean.TalkMode;
import java.util.HashMap;
import java.util.Map;

/* JADX INFO: loaded from: classes6.dex */
public enum EnumTalkMode {
    HALP_DUPLEX(TalkMode.HALP_DUPLEX),
    VAD(TalkMode.VAD),
    AEC(TalkMode.AEC);

    private static Map<String, EnumTalkMode> typeMap = new HashMap();
    private String name;

    static {
        for (EnumTalkMode enumTalkMode : values()) {
            typeMap.put(enumTalkMode.name, enumTalkMode);
        }
    }

    EnumTalkMode(String name) {
        this.name = name;
    }

    public static EnumTalkMode fromString(String string) {
        return typeMap.get(string);
    }

    public String getName() {
        return this.name;
    }
}
