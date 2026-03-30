package com.tplink.libtpmediastatistics;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;

/* JADX INFO: loaded from: classes6.dex */
public enum StatisticsStreamType {
    MIXED("mixed"),
    VIDEO("video"),
    AUDIO("audio"),
    DOUBLE_TALK("dtspk"),
    SD_VOD(UriStreamType.SD_VOD),
    SD_DOWNLOAD("sd_download");

    private String value;

    StatisticsStreamType(String value) {
        this.value = value;
    }

    public static StatisticsStreamType fromValue(String v11) {
        for (StatisticsStreamType statisticsStreamType : values()) {
            if (statisticsStreamType.value.equalsIgnoreCase(v11)) {
                return statisticsStreamType;
            }
        }
        return MIXED;
    }

    @Override // java.lang.Enum
    public String toString() {
        return value();
    }

    public String value() {
        return this.value;
    }
}
