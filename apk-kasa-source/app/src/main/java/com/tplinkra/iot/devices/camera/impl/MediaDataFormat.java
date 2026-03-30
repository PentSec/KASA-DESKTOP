package com.tplinkra.iot.devices.camera.impl;

/* JADX INFO: loaded from: classes7.dex */
public enum MediaDataFormat {
    IMAGE_JPEG("image/jpeg"),
    VIDEO_H264("video/x-h264"),
    AUDIO_AAC("audio/x-aac"),
    AUDIO_G711A("audio/g711a"),
    AUDIO_G711U("audio/g711u"),
    EVENT_LAST_FRAME("lastvideoframe"),
    EVENT_END_FRAME("endvideoframe");

    private String value;

    MediaDataFormat(String str) {
        this.value = str;
    }

    public static MediaDataFormat fromValue(String str) {
        for (MediaDataFormat mediaDataFormat : values()) {
            if (mediaDataFormat.value.equalsIgnoreCase(str)) {
                return mediaDataFormat;
            }
        }
        return null;
    }

    public String getValue() {
        return this.value;
    }
}
