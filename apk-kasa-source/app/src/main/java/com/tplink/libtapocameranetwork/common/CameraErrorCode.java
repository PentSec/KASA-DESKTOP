package com.tplink.libtapocameranetwork.common;

import kotlin.Metadata;

/* JADX INFO: compiled from: CameraErrorCode.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\b2\u0006\u0010\u0002\u001a\u00020\u0003R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/common/CameraErrorCode;", "", "rawCode", "", "(Ljava/lang/String;II)V", "getRawCode", "()I", "isEqual", "", "SESSION_EXPIRED", "DEVICE_BLOCKED", "DEVICE_FACTORY", "OUT_OF_LIMIT", "OTHER_ERROR", "SYSTEM_BLOCKED", "NONCE_EXPIRED", "FFS_NONE_PWD", "TIMEOUT_ERROR", "UNSUPPORTED_METHOD", "ONE_SECOND_REPEAT_REQUEST", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum CameraErrorCode {
    SESSION_EXPIRED(-40401),
    DEVICE_BLOCKED(-40404),
    DEVICE_FACTORY(-40405),
    OUT_OF_LIMIT(-40406),
    OTHER_ERROR(-40407),
    SYSTEM_BLOCKED(-40408),
    NONCE_EXPIRED(-40409),
    FFS_NONE_PWD(-90000),
    TIMEOUT_ERROR(40108),
    UNSUPPORTED_METHOD(-40106),
    ONE_SECOND_REPEAT_REQUEST(-40109);

    private final int rawCode;

    CameraErrorCode(int i11) {
        this.rawCode = i11;
    }

    public final int getRawCode() {
        return this.rawCode;
    }

    public final boolean isEqual(int rawCode) {
        return this.rawCode == rawCode;
    }
}
