package com.tplinkra.camera;

import com.tplinkra.camera.impl.RetrieveActivityRequest;
import com.tplinkra.common.flags.Flags;

/* JADX INFO: loaded from: classes5.dex */
public class CameraStorageConstants {

    public static class ActivityType {
    }

    public static class ContentType {
    }

    public static class DefaultValue {
    }

    public static class FileFormat {
    }

    public static class FileName {
    }

    public static class TableName {
    }

    public static String getVideoFileNameForEvent() {
        return Flags.c("camera-storage.video-format", RetrieveActivityRequest.DATA_TYPE_MOV) ? "video.mov" : "video.mp4";
    }
}
