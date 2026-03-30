package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotPromptType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u001d\b\u0086\u0001\u0018\u0000 \u001f2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u001fB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001e¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotPromptType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "ROBOT_PROMPT_LOW_BATTERY_START", "ROBOT_PROMPT_LOW_BATTERY_START2", "ROBOT_PROMPT_MOP_INSTALL", "ROBOT_PROMPT_MOP_REMOVE", "ROBOT_PROMPT_START_COLLECT_DUST", "ROBOT_PROMPT_CLEAN_FINISH", "ROBOT_PROMPT_LOW_BATTERY_UP", "ROBOT_PROMPT_UPGRADING_CLEAN", "ROBOT_PROMPT_CHARGE_DONE", "ROBOT_PROMPT_CHARGE_UNKNOWN", "ROBOT_PROMPT_DUST_BAG_FULL", "ROBOT_PROMPT_DUST_BAG_UNINSTALLED", "ROBOT_PROMPT_DUST_STUCK", "ROBOT_PROMPT_FREQUENT_DUST", "ROBOT_PROMPT_LOW_BATTERY_OFF", "ROBOT_PROMPT_UP_FAILED", "ROBOT_PROMPT_UP_SUCCESS", "ROBOT_PROMPT_CHARGE_START_POSE", "ROBOT_PROMPT_CHARGE_CLOSE", "ROBOT_PROMPT_COLLECT_DUST_DONE", "ROBOT_PROMPT_DESIGNATED_AREA_LIMIT", "ROBOT_PROMPT_RECREATING_MAP", "ROBOT_PROMPT_RESTRICTED_AREA_DETECTED", "ROBOT_PROMPT_NULL", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotPromptType {
    ROBOT_PROMPT_LOW_BATTERY_START(1),
    ROBOT_PROMPT_LOW_BATTERY_START2(2),
    ROBOT_PROMPT_MOP_INSTALL(3),
    ROBOT_PROMPT_MOP_REMOVE(4),
    ROBOT_PROMPT_START_COLLECT_DUST(5),
    ROBOT_PROMPT_CLEAN_FINISH(6),
    ROBOT_PROMPT_LOW_BATTERY_UP(7),
    ROBOT_PROMPT_UPGRADING_CLEAN(8),
    ROBOT_PROMPT_CHARGE_DONE(9),
    ROBOT_PROMPT_CHARGE_UNKNOWN(10),
    ROBOT_PROMPT_DUST_BAG_FULL(11),
    ROBOT_PROMPT_DUST_BAG_UNINSTALLED(12),
    ROBOT_PROMPT_DUST_STUCK(13),
    ROBOT_PROMPT_FREQUENT_DUST(14),
    ROBOT_PROMPT_LOW_BATTERY_OFF(15),
    ROBOT_PROMPT_UP_FAILED(16),
    ROBOT_PROMPT_UP_SUCCESS(17),
    ROBOT_PROMPT_CHARGE_START_POSE(18),
    ROBOT_PROMPT_CHARGE_CLOSE(19),
    ROBOT_PROMPT_COLLECT_DUST_DONE(20),
    ROBOT_PROMPT_DESIGNATED_AREA_LIMIT(21),
    ROBOT_PROMPT_RECREATING_MAP(22),
    ROBOT_PROMPT_RESTRICTED_AREA_DETECTED(23),
    ROBOT_PROMPT_NULL(-1);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: RobotPromptType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0015\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotPromptType$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotPromptType;", "value", "", "(Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotPromptType;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotPromptType fromValue(Integer value) {
            for (RobotPromptType robotPromptType : RobotPromptType.values()) {
                int value2 = robotPromptType.getValue();
                if (value != null && value2 == value.intValue()) {
                    return robotPromptType;
                }
            }
            return RobotPromptType.ROBOT_PROMPT_NULL;
        }

        private Companion() {
        }
    }

    RobotPromptType(int i11) {
        this.value = i11;
    }

    public final int getValue() {
        return this.value;
    }
}
