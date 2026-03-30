package com.tplink.hellotp.domain.sdcardsetting;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.t;

/* JADX INFO: compiled from: SDCardStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015¨\u0006\u0016"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "", "", "status", "Ljava/lang/String;", "getStatus", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "OK", "NO_SD_CARD", "FORMAT_NOT_SUPPORTED", "NO_PARTITION", "READ_ONLY", "INSUFFICIENT_SPACE", "MULTI_PARTITIONS", "UNMOUNT", "IO_ERROR", "CAPACITY_NOT_SUPPORTED", "FORMATTING", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum SDCardStatus {
    OK("ok"),
    NO_SD_CARD("no sdcard"),
    FORMAT_NOT_SUPPORTED("file system not support"),
    NO_PARTITION("no partition"),
    READ_ONLY("read only"),
    INSUFFICIENT_SPACE("insufficient space"),
    MULTI_PARTITIONS("multi-partitions"),
    UNMOUNT("unmount"),
    IO_ERROR("io error"),
    CAPACITY_NOT_SUPPORTED("capacity not support"),
    FORMATTING("formatting");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String status;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.sdcardsetting.SDCardStatus$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardStatus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0003\u001a\u00020\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus$a;", "", "", "status", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardStatus;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SDCardStatus a(String status) {
            j.h(status, "status");
            for (SDCardStatus sDCardStatus : SDCardStatus.values()) {
                if (t.r(sDCardStatus.getStatus(), status, true)) {
                    return sDCardStatus;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    SDCardStatus(String str) {
        this.status = str;
    }

    public final String getStatus() {
        return this.status;
    }
}
