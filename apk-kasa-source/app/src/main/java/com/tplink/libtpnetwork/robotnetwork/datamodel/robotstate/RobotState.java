package com.tplink.libtpnetwork.robotnetwork.datamodel.robotstate;

import android.util.Log;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotState.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001:\u0001\u0014J\b\u0010\u0003\u001a\u00020\u0002H&J\b\u0010\u0004\u001a\u00020\u0002H&J\b\u0010\u0005\u001a\u00020\u0002H&J\b\u0010\u0006\u001a\u00020\u0002H&J\b\u0010\u0007\u001a\u00020\u0002H&J\b\u0010\b\u001a\u00020\u0002H&J\b\u0010\t\u001a\u00020\u0002H&J\b\u0010\n\u001a\u00020\u0002H&J\b\u0010\u000b\u001a\u00020\u0002H&J\b\u0010\f\u001a\u00020\u0002H&J\b\u0010\r\u001a\u00020\u0002H&J\b\u0010\u000e\u001a\u00020\u0002H&J\b\u0010\u000f\u001a\u00020\u0002H&J\u0010\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0016¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState;", "", "Lpf0/j;", "buildMap", "buildMapDone", "startClean", "pauseClean", "gotoCharge", "remoteMoveTo", "remoteMoving", "arriveAtBaseStation", "startCollectDust", "stopCollectDust", "arriveAtPosition", "stopGotoCharge", "stopClean", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState$RobotOperation;", "operation", "", "operate", "RobotOperation", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public interface RobotState {

    /* JADX INFO: compiled from: RobotState.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class DefaultImpls {
        public static boolean operate(RobotState robotState, RobotOperation operation) {
            j.h(operation, "operation");
            try {
                Log.e("RobotState", "operate: current state = " + robotState.getClass().getSimpleName() + " -> operation = " + operation + " \n ");
                switch (WhenMappings.$EnumSwitchMapping$0[operation.ordinal()]) {
                    case 1:
                        robotState.startClean();
                        return true;
                    case 2:
                        robotState.pauseClean();
                        return true;
                    case 3:
                        robotState.gotoCharge();
                        return true;
                    case 4:
                        robotState.stopGotoCharge();
                        return true;
                    case 5:
                        robotState.startCollectDust();
                        return true;
                    case 6:
                        robotState.stopCollectDust();
                        return true;
                    case 7:
                        robotState.arriveAtBaseStation();
                        return true;
                    case 8:
                        robotState.stopClean();
                        return true;
                    case 9:
                        robotState.buildMapDone();
                        return true;
                    case 10:
                        robotState.buildMap();
                        return true;
                    case 11:
                        robotState.remoteMoveTo();
                        return true;
                    case 12:
                        robotState.remoteMoving();
                        return true;
                    case 13:
                        robotState.arriveAtPosition();
                        return true;
                    default:
                        return true;
                }
            } catch (Exception e11) {
                Log.e("RobotState", "operate failed: " + e11.getMessage() + " \n ");
                return false;
            }
        }
    }

    /* JADX INFO: compiled from: RobotState.kt */
    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u000f\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000f¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/robotstate/RobotState$RobotOperation;", "", "(Ljava/lang/String;I)V", "BUILD_MAP", "BUILD_MAP_DONE", "START_CLEAN", "PAUSE_CLEAN", "GOTO_CHARGE", "REMOTE_MOVE_TO", "REMOTE_MOVING", "ARRIVE_AT_BASE_STATION", "START_COLLECT_DUST", "STOP_COLLECT_DUST", "ARRIVE_AT_POSITION", "STOP_GOTO_CHARGE", "STOP_CLEAN", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public enum RobotOperation {
        BUILD_MAP,
        BUILD_MAP_DONE,
        START_CLEAN,
        PAUSE_CLEAN,
        GOTO_CHARGE,
        REMOTE_MOVE_TO,
        REMOTE_MOVING,
        ARRIVE_AT_BASE_STATION,
        START_COLLECT_DUST,
        STOP_COLLECT_DUST,
        ARRIVE_AT_POSITION,
        STOP_GOTO_CHARGE,
        STOP_CLEAN
    }

    /* JADX INFO: compiled from: RobotState.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[RobotOperation.values().length];
            try {
                iArr[RobotOperation.START_CLEAN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[RobotOperation.PAUSE_CLEAN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[RobotOperation.GOTO_CHARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[RobotOperation.STOP_GOTO_CHARGE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[RobotOperation.START_COLLECT_DUST.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[RobotOperation.STOP_COLLECT_DUST.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[RobotOperation.ARRIVE_AT_BASE_STATION.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[RobotOperation.STOP_CLEAN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                iArr[RobotOperation.BUILD_MAP_DONE.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr[RobotOperation.BUILD_MAP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr[RobotOperation.REMOTE_MOVE_TO.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                iArr[RobotOperation.REMOTE_MOVING.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr[RobotOperation.ARRIVE_AT_POSITION.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    void arriveAtBaseStation();

    void arriveAtPosition();

    void buildMap();

    void buildMapDone();

    void gotoCharge();

    boolean operate(RobotOperation operation);

    void pauseClean();

    void remoteMoveTo();

    void remoteMoving();

    void startClean();

    void startCollectDust();

    void stopClean();

    void stopCollectDust();

    void stopGotoCharge();
}
