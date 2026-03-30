package com.tplink.libtapocameranetwork.model.camerahub;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: CameraHubTypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\b\u0086\u0001\u0018\u0000 \u000b2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\n¨\u0006\f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenVolume;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "MUTE", "LOW", "NORMAL", "HIGH", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum SirenVolume {
    MUTE("mute"),
    LOW("low"),
    NORMAL("normal"),
    HIGH("high");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: CameraHubTypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006J\u0010\u0010\u0007\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenVolume$Companion;", "", "()V", "fromString", "Lcom/tplink/libtapocameranetwork/model/camerahub/SirenVolume;", "value", "", "fromStringOrLow", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final SirenVolume fromString(String value) {
            for (SirenVolume sirenVolume : SirenVolume.values()) {
                if (j.c(sirenVolume.getValue(), value)) {
                    return sirenVolume;
                }
            }
            return null;
        }

        public final SirenVolume fromStringOrLow(String value) {
            SirenVolume sirenVolumeFromString = fromString(value);
            return sirenVolumeFromString == null ? SirenVolume.LOW : sirenVolumeFromString;
        }

        private Companion() {
        }
    }

    SirenVolume(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
