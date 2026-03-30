package com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass;

import com.tplinkra.db.android.model.lightingeffects.LocalDBAbstractLightingEffect;
import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.collections.m;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: RobotComponentType.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0086\u0001\u0018\u0000 \"2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\"B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001b\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!¨\u0006#"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotComponentType;", "", "componentName", "", "supportVersions", "", "", "(Ljava/lang/String;ILjava/lang/String;[Ljava/lang/Integer;)V", "getComponentName", "()Ljava/lang/String;", "getSupportVersions", "()[Ljava/lang/Integer;", "[Ljava/lang/Integer;", "isTargetComponentVersionAppSupport", "", LocalDBAbstractLightingEffect.VERSION, EventConstants.Device.NAME_UNKNOWN, "QUICK_SETUP", "IOT_CLOUD", "INHERIT", "FIRMWARE", "BLE_WHOLE_SETUP", "WIRELESS", "MAP", "CHARGER_BASE", "LED", "CLEAN", "DUST_BUCKET", "MOP", "SPEAKER", "DEVICE_LOCAL_TIME", "CHARGE_POSE_CLEAN", EventConstants.Schedule.NAME_SCHEDULE, "CONTINUE_BREAKPOINT_SWEEP", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public enum RobotComponentType {
    UNKNOWN("unknown", null),
    QUICK_SETUP("quick_setup", new Integer[]{1}),
    IOT_CLOUD("iot_cloud", new Integer[]{1}),
    INHERIT("inherit", new Integer[]{1}),
    FIRMWARE("firmware", new Integer[]{1, 2}),
    BLE_WHOLE_SETUP("ble_whole_setup", new Integer[]{1}),
    WIRELESS("wireless", new Integer[]{1}),
    MAP("map", new Integer[]{1, 2}),
    CHARGER_BASE("charger_base", new Integer[]{1}),
    LED("led", new Integer[]{1}),
    CLEAN("clean", new Integer[]{1}),
    DUST_BUCKET("dust_bucket", new Integer[]{1}),
    MOP("mop", new Integer[]{1}),
    SPEAKER("speaker", new Integer[]{1, 2}),
    DEVICE_LOCAL_TIME("device_local_time", new Integer[]{1}),
    CHARGE_POSE_CLEAN("charge_pose_clean", new Integer[]{1}),
    SCHEDULE("schedule", new Integer[]{1, 2}),
    CONTINUE_BREAKPOINT_SWEEP("continue_breakpoint_sweep", new Integer[]{1});


    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String componentName;
    private final Integer[] supportVersions;

    /* JADX INFO: compiled from: RobotComponentType.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotComponentType$Companion;", "", "()V", "fromComponentName", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotComponentType;", "componentName", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final RobotComponentType fromComponentName(String componentName) {
            j.h(componentName, "componentName");
            for (RobotComponentType robotComponentType : RobotComponentType.values()) {
                if (j.c(robotComponentType.getComponentName(), componentName)) {
                    return robotComponentType;
                }
            }
            return RobotComponentType.UNKNOWN;
        }

        private Companion() {
        }
    }

    RobotComponentType(String str, Integer[] numArr) {
        this.componentName = str;
        this.supportVersions = numArr;
    }

    public final String getComponentName() {
        return this.componentName;
    }

    public final Integer[] getSupportVersions() {
        return this.supportVersions;
    }

    public final boolean isTargetComponentVersionAppSupport(int version) {
        Integer[] numArr = this.supportVersions;
        if (numArr != null) {
            return m.o(numArr, Integer.valueOf(version));
        }
        return false;
    }
}
