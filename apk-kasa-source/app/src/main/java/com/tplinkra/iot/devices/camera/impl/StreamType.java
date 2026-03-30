package com.tplinkra.iot.devices.camera.impl;

import com.tplink.libtpcommonstream.stream.control.common.UriStreamType;

/* JADX INFO: loaded from: classes7.dex */
public enum StreamType {
    MIXED("mixed"),
    VIDEO("video"),
    AUDIO("audio"),
    SPEAKER("speaker"),
    DOWNLOAD_SNAPSHOT("sd_download"),
    VIDEO_ON_DEMAND(UriStreamType.SD_VOD);

    private String value;

    StreamType(String str) {
        this.value = str;
    }

    public static StreamType fromValue(String str) {
        for (StreamType streamType : values()) {
            if (streamType.getValue().equalsIgnoreCase(str)) {
                return streamType;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }

    public void setValue(String str) {
        this.value = str;
    }
}
