package com.tplink.libtpp2pcommon.enumpkg;

/* JADX INFO: loaded from: classes6.dex */
public enum StreamType {
    STREAM_TYPE_PREVIEW(0),
    STREAM_TYPE_PLAYBACK(1),
    STREAM_TYPE_AUDIO(2),
    STREAM_TYPE_DOWNLOAD(3),
    STREAM_TYPE_USR_DEF_AUDIO(4);

    private final int value;

    StreamType(int value) {
        this.value = value;
    }

    public static StreamType fromValue(int value) {
        for (StreamType streamType : values()) {
            if (streamType.value == value) {
                return streamType;
            }
        }
        return STREAM_TYPE_PREVIEW;
    }

    public int getValue() {
        return this.value;
    }
}
