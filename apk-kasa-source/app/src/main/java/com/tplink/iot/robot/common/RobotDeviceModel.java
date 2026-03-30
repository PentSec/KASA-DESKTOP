package com.tplink.iot.robot.common;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;
import kotlin.text.t;

/* JADX INFO: compiled from: RobotDeviceModel.kt */
/* JADX INFO: loaded from: classes5.dex */
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0010\u000e\n\u0002\b\u0010\b\u0086\u0001\u0018\u0000 \n2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\u000bB\u0011\b\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\b\u0010\u0003\u001a\u00020\u0002H\u0016R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u0005\u001a\u0004\b\u0006\u0010\u0007j\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011¨\u0006\u0012"}, d2 = {"Lcom/tplink/iot/robot/common/RobotDeviceModel;", "", "", "toString", "value", "Ljava/lang/String;", "getValue", "()Ljava/lang/String;", "<init>", "(Ljava/lang/String;ILjava/lang/String;)V", "Companion", "a", "ROBOT_OTHER", "ROBOT_RV10", "ROBOT_RV10_LITE", "ROBOT_RV10_PLUS", "ROBOT_RV30", "ROBOT_RV30_PLUS", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public enum RobotDeviceModel {
    ROBOT_OTHER("Other"),
    ROBOT_RV10("RV10"),
    ROBOT_RV10_LITE("RV10 Lite"),
    ROBOT_RV10_PLUS("RV10 Plus"),
    ROBOT_RV30("RV30"),
    ROBOT_RV30_PLUS("RV30 Plus");


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String value;

    /* JADX INFO: renamed from: com.tplink.iot.robot.common.RobotDeviceModel$a, reason: from kotlin metadata */
    /* JADX INFO: compiled from: RobotDeviceModel.kt */
    @Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¨\u0006\b"}, d2 = {"Lcom/tplink/iot/robot/common/RobotDeviceModel$a;", "", "", "model", "Lcom/tplink/iot/robot/common/RobotDeviceModel;", "a", "<init>", "()V", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotDeviceModel a(String model) {
            RobotDeviceModel robotDeviceModel;
            if (model == null || model.length() == 0) {
                return RobotDeviceModel.ROBOT_OTHER;
            }
            RobotDeviceModel[] robotDeviceModelArrValues = RobotDeviceModel.values();
            int length = robotDeviceModelArrValues.length;
            int i11 = 0;
            while (true) {
                if (i11 >= length) {
                    robotDeviceModel = null;
                    break;
                }
                robotDeviceModel = robotDeviceModelArrValues[i11];
                if (j.c(robotDeviceModel.getValue(), model)) {
                    break;
                }
                i11++;
            }
            if (robotDeviceModel != null) {
                return robotDeviceModel;
            }
            if (new Regex(".*\\(.*\\)$").matches(model)) {
                model = model.substring(0, StringsKt__StringsKt.Q(model, "(", 0, false, 6, null));
                j.g(model, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            for (RobotDeviceModel robotDeviceModel2 : RobotDeviceModel.values()) {
                if (t.r(robotDeviceModel2.getValue(), model, true)) {
                    return robotDeviceModel2;
                }
            }
            return RobotDeviceModel.ROBOT_OTHER;
        }

        private Companion() {
        }
    }

    RobotDeviceModel(String str) {
        this.value = str;
    }

    public final String getValue() {
        return this.value;
    }

    @Override // java.lang.Enum
    public String toString() {
        return this.value;
    }
}
