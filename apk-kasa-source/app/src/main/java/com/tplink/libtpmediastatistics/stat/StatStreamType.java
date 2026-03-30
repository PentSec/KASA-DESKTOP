package com.tplink.libtpmediastatistics.stat;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

/* JADX INFO: loaded from: classes6.dex */
public enum StatStreamType {
    PREVIEW(UriStreamType.PREVIEW),
    PLAYBACK("playback"),
    TALK(UriStreamType.TALK),
    DOWNLOAD_IMAGE("downloadImage"),
    UPLOAD_AUDIO("uploadAudio"),
    DOWNLOAD_VIDEO("downloadVideo");

    private static Map<String, StatStreamType> dist = new HashMap();
    private String value;

    static {
        for (StatStreamType statStreamType : values()) {
            dist.put(statStreamType.value(), statStreamType);
        }
    }

    StatStreamType(String value) {
        this.value = value;
    }

    public static Set<Map.Entry<String, StatStreamType>> entrySet() {
        return dist.entrySet();
    }

    public static StatStreamType fromValue(String value) {
        return dist.get(value);
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
