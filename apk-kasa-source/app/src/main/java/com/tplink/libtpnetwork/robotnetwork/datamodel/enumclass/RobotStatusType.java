package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotStatusType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u0012B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotStatusType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "STATUS_TYPE_STANDBY", "STATUS_TYPE_CLEANING", "STATUS_TYPE_BUILD_MAP", "STATUS_TYPE_BUILD_MAP_PAUSE", "STATUS_TYPE_REMOTE_CONTROL", "STATUS_TYPE_GOTO_CHARGE", "STATUS_TYPE_CHARGING", "STATUS_TYPE_CHARGE_DONE", "STATUS_TYPE_PAUSED", "STATUS_TYPE_SLEEP", "STATUS_TYPE_COLLECTING_DUST", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotStatusType {
    STATUS_TYPE_STANDBY(0),
    STATUS_TYPE_CLEANING(1),
    STATUS_TYPE_BUILD_MAP(2),
    STATUS_TYPE_BUILD_MAP_PAUSE(10),
    STATUS_TYPE_REMOTE_CONTROL(3),
    STATUS_TYPE_GOTO_CHARGE(4),
    STATUS_TYPE_CHARGING(5),
    STATUS_TYPE_CHARGE_DONE(6),
    STATUS_TYPE_PAUSED(7),
    STATUS_TYPE_SLEEP(8),
    STATUS_TYPE_COLLECTING_DUST(9);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: RobotStatusType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0017\u0010\u0003\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007¨\u0006\b"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotStatusType$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotStatusType;", "value", "", "(Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotStatusType;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotStatusType fromValue(Integer value) {
            for (RobotStatusType robotStatusType : RobotStatusType.values()) {
                int value2 = robotStatusType.getValue();
                if (value != null && value2 == value.intValue()) {
                    return robotStatusType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    RobotStatusType(int i11) {
        this.value = i11;
    }

    public final int getValue() {
        return this.value;
    }
}
