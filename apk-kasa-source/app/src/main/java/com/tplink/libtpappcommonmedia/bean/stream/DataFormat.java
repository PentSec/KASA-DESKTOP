package com.tplink.libtpappcommonmedia.bean.stream;

/* JADX INFO: loaded from: classes6.dex */
public enum DataFormat {
    VIDEO_MP2T("video/mp2t"),
    AUDIO_MP2T("audio/mp2t"),
    VOD_STREAM_FINISH("vodStreamFinish");

    private String value;

    DataFormat(String value) {
        this.value = value;
    }

    public static DataFormat fromValue(String v11) {
        for (DataFormat dataFormat : values()) {
            if (dataFormat.value.equalsIgnoreCase(v11)) {
                return dataFormat;
            }
        }
        return null;
    }

    public String value() {
        return this.value;
    }
}
