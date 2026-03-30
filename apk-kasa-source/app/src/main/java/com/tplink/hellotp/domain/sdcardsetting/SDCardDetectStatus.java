package com.tplink.hellotp.domain.sdcardsetting;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.text.t;

/* JADX INFO: compiled from: SDCardDetectStatus.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u000e\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\nB\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "", "", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "OK", "NO_CARD", "CID_ILLEAGAL", "DILATANT_SUSPECT", EventConstants.Device.NAME_UNKNOWN, "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum SDCardDetectStatus {
    OK("ok"),
    NO_CARD("no sdcard"),
    CID_ILLEAGAL("cid_illegal"),
    DILATANT_SUSPECT("dilatant_suspect"),
    UNKNOWN(EventConstants.Device.NAME_UNKNOWN);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.hellotp.domain.sdcardsetting.SDCardDetectStatus$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: SDCardDetectStatus.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus$a;", "", "", "status", "Lcom/tplink/hellotp/domain/sdcardsetting/SDCardDetectStatus;", "a", "<init>", "()V", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SDCardDetectStatus a(String status) {
            for (SDCardDetectStatus sDCardDetectStatus : SDCardDetectStatus.values()) {
                if (t.r(sDCardDetectStatus.getValue(), status, true)) {
                    return sDCardDetectStatus;
                }
            }
            return SDCardDetectStatus.UNKNOWN;
        }

        private Companion() {
        }
    }

    SDCardDetectStatus(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
