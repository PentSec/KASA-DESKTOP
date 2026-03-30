package com.tplink.iot.robot.setting.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: DataEnum.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/tplink/iot/robot/setting/model/VoiceDownloadStateEnum;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "IDLE", "READY_DOWNLOAD", "DOWNLOADING", "DOWNLOAD_COMPLETE", "DOWNLOAD_FAILED", "OTHER_FAILURES", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum VoiceDownloadStateEnum {
    IDLE(1),
    READY_DOWNLOAD(1),
    DOWNLOADING(2),
    DOWNLOAD_COMPLETE(3),
    DOWNLOAD_FAILED(4),
    OTHER_FAILURES(5);

    private final int value;

    VoiceDownloadStateEnum(int i11) {
        this.value = i11;
    }

    public final int getValue() {
        return this.value;
    }
}
