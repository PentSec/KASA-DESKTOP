package com.tplinkra.iot.devices.camera.impl;

import com.tplinkra.common.exceptions.IOTRuntimeException;

/* JADX INFO: loaded from: classes7.dex */
public enum VideoResolution {
    RESOLUTION_2560x1440("2560x1440", 2560, 1440, 12.0f),
    RESOLUTION_2304x1296("2304x1296", 2304, 1296, 10.0f),
    RESOLUTION_1080P("1080P", 1920, 1080, 8.0f),
    RESOLUTION_720P("720P", 1280, 720, 6.0f),
    RESOLUTION_360P("360P", 640, 360, 2.0f);

    private int height;
    private float maxZoom;
    private String value;
    private int width;

    VideoResolution(String str, int i11, int i12, float f11) {
        this.value = str;
        this.width = i11;
        this.height = i12;
        this.maxZoom = f11;
    }

    public static VideoResolution fromValue(String str) throws IOTRuntimeException {
        for (VideoResolution videoResolution : values()) {
            if (videoResolution.getValue().equalsIgnoreCase(str)) {
                return videoResolution;
            }
        }
        return null;
    }

    public int getHeight() {
        return this.height;
    }

    public float getMaxZoom() {
        return this.maxZoom;
    }

    public String getValue() {
        return this.value;
    }

    public int getWidth() {
        return this.width;
    }
}
