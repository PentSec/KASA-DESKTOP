package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpnetwork.robotnetwork.datamodel.enumclass.RobotComponentType;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010J\u000e\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u0010J\t\u0010\u0012\u001a\u00020\u000eHÖ\u0001J\u0006\u0010\u0013\u001a\u00020\u000bJ\u0006\u0010\u0014\u001a\u00020\u000bJ\u0006\u0010\u0015\u001a\u00020\u000bJ\u0006\u0010\u0016\u001a\u00020\u000bJ\u0006\u0010\u0017\u001a\u00020\u000bJ\u0006\u0010\u0018\u001a\u00020\u000bJ\u0006\u0010\u0019\u001a\u00020\u000bJ\u0006\u0010\u001a\u001a\u00020\u000bJ\u0006\u0010\u001b\u001a\u00020\u000bJ\u0006\u0010\u001c\u001a\u00020\u000bJ\u0006\u0010\u001d\u001a\u00020\u000bJ\u0006\u0010\u001e\u001a\u00020\u000bJ\u0006\u0010\u001f\u001a\u00020\u000bJ\u0006\u0010 \u001a\u00020\u000bJ\t\u0010!\u001a\u00020\"HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006#"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponent;", "", "componentList", "Ljava/util/ArrayList;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotComponentBean;", "(Ljava/util/ArrayList;)V", "getComponentList", "()Ljava/util/ArrayList;", "component1", "copy", "equals", "", "other", "getComponentVersion", "", "type", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/enumclass/RobotComponentType;", "hasComponent", "hashCode", "isSupportAdjustVolume", "isSupportAutoSwitchMap", "isSupportBleWholeSetup", "isSupportChargePoseClean", "isSupportContinueBreakPointSweep", "isSupportDeviceLocalTime", "isSupportDustCollection", "isSupportFirmwareAutoUpdate", "isSupportLanguage", "isSupportManageNetwork", "isSupportMapManagement", "isSupportMopMode", "isSupportQuickBuildMap", "isSupportScheduleAlert", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotComponent {

    @c("component_list")
    private final ArrayList<RobotComponentBean> componentList;

    public RobotComponent(ArrayList<RobotComponentBean> componentList) {
        j.h(componentList, "componentList");
        this.componentList = componentList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotComponent copy$default(RobotComponent robotComponent, ArrayList arrayList, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            arrayList = robotComponent.componentList;
        }
        return robotComponent.copy(arrayList);
    }

    public final ArrayList<RobotComponentBean> component1() {
        return this.componentList;
    }

    public final RobotComponent copy(ArrayList<RobotComponentBean> componentList) {
        j.h(componentList, "componentList");
        return new RobotComponent(componentList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof RobotComponent) && j.c(this.componentList, ((RobotComponent) other).componentList);
    }

    public final ArrayList<RobotComponentBean> getComponentList() {
        return this.componentList;
    }

    public final int getComponentVersion(RobotComponentType type) {
        Object next;
        j.h(type, "type");
        Iterator<T> it = this.componentList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (type == RobotComponentType.INSTANCE.fromComponentName(((RobotComponentBean) next).getId())) {
                break;
            }
        }
        RobotComponentBean robotComponentBean = (RobotComponentBean) next;
        if (robotComponentBean != null) {
            return robotComponentBean.getVersion();
        }
        return -1;
    }

    public final boolean hasComponent(RobotComponentType type) {
        j.h(type, "type");
        return type.isTargetComponentVersionAppSupport(getComponentVersion(type));
    }

    public int hashCode() {
        return this.componentList.hashCode();
    }

    public final boolean isSupportAdjustVolume() {
        RobotComponentType robotComponentType = RobotComponentType.SPEAKER;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 2;
    }

    public final boolean isSupportAutoSwitchMap() {
        RobotComponentType robotComponentType = RobotComponentType.MAP;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 3;
    }

    public final boolean isSupportBleWholeSetup() {
        return hasComponent(RobotComponentType.BLE_WHOLE_SETUP);
    }

    public final boolean isSupportChargePoseClean() {
        return hasComponent(RobotComponentType.CHARGE_POSE_CLEAN);
    }

    public final boolean isSupportContinueBreakPointSweep() {
        return hasComponent(RobotComponentType.CONTINUE_BREAKPOINT_SWEEP);
    }

    public final boolean isSupportDeviceLocalTime() {
        return hasComponent(RobotComponentType.DEVICE_LOCAL_TIME);
    }

    public final boolean isSupportDustCollection() {
        return hasComponent(RobotComponentType.DUST_BUCKET);
    }

    public final boolean isSupportFirmwareAutoUpdate() {
        return hasComponent(RobotComponentType.FIRMWARE);
    }

    public final boolean isSupportLanguage() {
        RobotComponentType robotComponentType = RobotComponentType.SPEAKER;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 2;
    }

    public final boolean isSupportManageNetwork() {
        RobotComponentType robotComponentType = RobotComponentType.WIRELESS;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 2;
    }

    public final boolean isSupportMapManagement() {
        RobotComponentType robotComponentType = RobotComponentType.MAP;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 2;
    }

    public final boolean isSupportMopMode() {
        return hasComponent(RobotComponentType.MOP);
    }

    public final boolean isSupportQuickBuildMap() {
        RobotComponentType robotComponentType = RobotComponentType.MAP;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 3;
    }

    public final boolean isSupportScheduleAlert() {
        RobotComponentType robotComponentType = RobotComponentType.SCHEDULE;
        return hasComponent(robotComponentType) && getComponentVersion(robotComponentType) >= 2;
    }

    public String toString() {
        return "RobotComponent(componentList=" + this.componentList + ')';
    }
}
