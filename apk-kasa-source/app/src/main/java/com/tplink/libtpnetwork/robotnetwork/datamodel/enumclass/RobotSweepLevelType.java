package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import kotlin.Metadata;
import kotlin.jvm.internal.f;

/* JADX INFO: compiled from: RobotSweepLevelType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\f\b\u0086\u0001\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000eB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\r¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotSweepLevelType;", "", "progressValue", "", "(Ljava/lang/String;II)V", "configValue", "getConfigValue", "()I", "getProgressValue", "SWEEP_LEVEL_TYPE_1", "SWEEP_LEVEL_TYPE_2", "SWEEP_LEVEL_TYPE_3", "SWEEP_LEVEL_TYPE_4", "SWEEP_LEVEL_TYPE_5", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotSweepLevelType {
    SWEEP_LEVEL_TYPE_1(1),
    SWEEP_LEVEL_TYPE_2(2),
    SWEEP_LEVEL_TYPE_3(3),
    SWEEP_LEVEL_TYPE_4(4),
    SWEEP_LEVEL_TYPE_5(5);


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final int configValue;
    private final int progressValue;

    /* JADX INFO: compiled from: RobotSweepLevelType.kt */
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006J\u000e\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0006¨\u0006\t"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotSweepLevelType$Companion;", "", "()V", "fromProgressValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotSweepLevelType;", "progressValue", "", "fromValue", "configValue", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotSweepLevelType fromProgressValue(int progressValue) {
            return progressValue <= 1 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_1 : progressValue <= 2 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_2 : progressValue <= 3 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_3 : progressValue <= 4 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_4 : RobotSweepLevelType.SWEEP_LEVEL_TYPE_5;
        }

        public final RobotSweepLevelType fromValue(int configValue) {
            return configValue <= 0 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_1 : configValue <= 1 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_2 : configValue <= 2 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_3 : configValue <= 3 ? RobotSweepLevelType.SWEEP_LEVEL_TYPE_4 : RobotSweepLevelType.SWEEP_LEVEL_TYPE_5;
        }

        private Companion() {
        }
    }

    RobotSweepLevelType(int i11) {
        this.progressValue = i11;
        this.configValue = i11 - 1;
    }

    public final int getConfigValue() {
        return this.configValue;
    }

    public final int getProgressValue() {
        return this.progressValue;
    }
}
