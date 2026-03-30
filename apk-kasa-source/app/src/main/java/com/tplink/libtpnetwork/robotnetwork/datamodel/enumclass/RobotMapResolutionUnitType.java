package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotMapResolutionUnitType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u0000 \t2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\tB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\b¨\u0006\n"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "UNIT_TYPE_CM", "UNIT_TYPE_MM", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotMapResolutionUnitType {
    UNIT_TYPE_CM("cm"),
    UNIT_TYPE_MM("mm");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: compiled from: RobotMapResolutionUnitType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType$Companion;", "", "()V", "fromValue", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotMapResolutionUnitType;", "value", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotMapResolutionUnitType fromValue(String value) {
            RobotMapResolutionUnitType robotMapResolutionUnitType;
            RobotMapResolutionUnitType[] robotMapResolutionUnitTypeArrValues = RobotMapResolutionUnitType.values();
            int length = robotMapResolutionUnitTypeArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    robotMapResolutionUnitType = null;
                    break;
                }
                robotMapResolutionUnitType = robotMapResolutionUnitTypeArrValues[i11];
                if (j.c(robotMapResolutionUnitType.getValue(), value)) {
                    break;
                }
                i11++;
            }
            return robotMapResolutionUnitType == null ? RobotMapResolutionUnitType.UNIT_TYPE_CM : robotMapResolutionUnitType;
        }

        private Companion() {
        }
    }

    RobotMapResolutionUnitType(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }
}
