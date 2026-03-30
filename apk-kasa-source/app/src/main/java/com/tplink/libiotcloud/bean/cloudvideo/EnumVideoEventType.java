package com.tplink.libiotcloud.bean.cloudvideo;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: EnumVideoEventType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0018\b\u0086\u0001\u0018\u0000 \u001c2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001cB\u0017\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001b¨\u0006\u001d"}, d2 = {"Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "", "eventType", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;I)V", "getEventType", "()Ljava/lang/String;", "getValue", "()I", EventType.MOTION, "PERSON", EventType.PERSON_ENHANCED, EventType.BABY_CRY, EventType.INTRUSION, EventType.LINE_CROSSING, EventType.OCCLUSION, EventType.VEHICLE, EventType.PET, "PACKAGE_DELIVERY", "PACKAGE_PICK_UP", "MISSED_RING", "ANSWERED_RING", "ANTI_THEFT", "GLASS_BREAKING", "MEOW", "BARK", "Companion", "libiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum EnumVideoEventType {
    MOTION(EventType.MOTION, 2),
    PERSON(EventType.PERSON, 6),
    PERSON_ENHANCED(EventType.PERSON_ENHANCED, 6),
    BABY_CRY(EventType.BABY_CRY, 7),
    INTRUSION(EventType.INTRUSION, 5),
    LINE_CROSSING(EventType.LINE_CROSSING, 4),
    OCCLUSION(EventType.OCCLUSION, 3),
    VEHICLE(EventType.VEHICLE, 8),
    PET(EventType.PET, 9),
    PACKAGE_DELIVERY("PACKAGE_DELIVERY", 15),
    PACKAGE_PICK_UP("PACKAGE_PICK_UP", 16),
    MISSED_RING("MISSED_RING", 17),
    ANSWERED_RING("ANSWERED_RING", 18),
    ANTI_THEFT("ANTI_THEFT", 19),
    GLASS_BREAKING("GLASS_BREAKING", 13),
    MEOW("MEOW", 12),
    BARK("BARK", 11);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String eventType;
    private final int value;

    /* JADX INFO: compiled from: EnumVideoEventType.kt */
    @Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0012\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007J\u0012\u0010\u0007\u001a\u00020\b2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\t"}, d2 = {"Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType$Companion;", "", "()V", "contains", "", "eventType", "", "fromDeviceType", "Lcom/tplink/libiotcloud/bean/cloudvideo/EnumVideoEventType;", "libiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean contains(String eventType) {
            if (eventType == null || eventType.length() == 0) {
                return false;
            }
            for (EnumVideoEventType enumVideoEventType : EnumVideoEventType.values()) {
                if (j.c(enumVideoEventType.getEventType(), eventType)) {
                    return true;
                }
            }
            return false;
        }

        public final EnumVideoEventType fromDeviceType(String eventType) {
            for (EnumVideoEventType enumVideoEventType : EnumVideoEventType.values()) {
                if (j.c(enumVideoEventType.getEventType(), eventType)) {
                    return enumVideoEventType;
                }
            }
            return EnumVideoEventType.MOTION;
        }

        private Companion() {
        }
    }

    EnumVideoEventType(String str, int i11) {
        this.eventType = str;
        this.value = i11;
    }

    public static final boolean contains(String str) {
        return INSTANCE.contains(str);
    }

    public static final EnumVideoEventType fromDeviceType(String str) {
        return INSTANCE.fromDeviceType(str);
    }

    public final String getEventType() {
        return this.eventType;
    }

    public final int getValue() {
        return this.value;
    }
}
