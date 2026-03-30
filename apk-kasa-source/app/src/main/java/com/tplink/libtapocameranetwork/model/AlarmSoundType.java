package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TypeWrapper.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0001\u0018\u0000 \f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\r"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmSoundType;", "", "raw", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getRaw", "()Ljava/lang/String;", "ALARM", "NOTICE", "DOG", "EMERGENCY", "RED_ALERT", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum AlarmSoundType {
    ALARM { // from class: com.tplink.libtapocameranetwork.model.AlarmSoundType.ALARM
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    NOTICE { // from class: com.tplink.libtapocameranetwork.model.AlarmSoundType.NOTICE
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    DOG { // from class: com.tplink.libtapocameranetwork.model.AlarmSoundType.DOG
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    EMERGENCY { // from class: com.tplink.libtapocameranetwork.model.AlarmSoundType.EMERGENCY
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    },
    RED_ALERT { // from class: com.tplink.libtapocameranetwork.model.AlarmSoundType.RED_ALERT
        @Override // java.lang.Enum
        public String toString() {
            return getRaw();
        }
    };


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String raw;

    /* JADX INFO: compiled from: TypeWrapper.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/AlarmSoundType$Companion;", "", "()V", "fromString", "Lcom/tplink/libtapocameranetwork/model/AlarmSoundType;", "raw", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final AlarmSoundType fromString(String raw) {
            j.h(raw, "raw");
            for (AlarmSoundType alarmSoundType : AlarmSoundType.values()) {
                if (j.c(alarmSoundType.getRaw(), raw)) {
                    return alarmSoundType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    /* synthetic */ AlarmSoundType(String str, f fVar) {
        this(str);
    }

    public static final AlarmSoundType fromString(String str) {
        return INSTANCE.fromString(str);
    }

    public final String getRaw() {
        return this.raw;
    }

    AlarmSoundType(String str) {
        this.raw = str;
    }
}
