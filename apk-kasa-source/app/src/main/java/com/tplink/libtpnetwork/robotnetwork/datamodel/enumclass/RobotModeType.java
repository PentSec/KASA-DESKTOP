package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotModeType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u000b\b\u0086\u0001\u0018\u0000 \r2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\rB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\u000e"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotModeType;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "MODE_TYPE_SMART", "MODE_TYPE_CHARGE_GO", "MODE_TYPE_ZONE", "MODE_TYPE_POSE", "MODE_TYPE_PART", "MODE_TYPE_SELECT_ROOM", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotModeType {
    MODE_TYPE_SMART(0),
    MODE_TYPE_CHARGE_GO(1),
    MODE_TYPE_ZONE(2),
    MODE_TYPE_POSE(3),
    MODE_TYPE_PART(4),
    MODE_TYPE_SELECT_ROOM(5);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int value;

    /* JADX INFO: compiled from: RobotModeType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotModeType$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotModeType;", "value", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotModeType fromValue(int value) {
            for (RobotModeType robotModeType : RobotModeType.values()) {
                if (robotModeType.getValue() == value) {
                    return robotModeType;
                }
            }
            return null;
        }

        private Companion() {
        }
    }

    RobotModeType(int i11) {
        this.value = i11;
    }

    public final int getValue() {
        return this.value;
    }
}
