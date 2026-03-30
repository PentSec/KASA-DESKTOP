package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.iot.cloud.bean.thing.common.ThingModel;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u0010\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0002\u0010\u0011J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001J\u0010\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u0019H\u0016J\u0014\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00150\u001bH\u0016J*\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u00150\u001b2\u0014\u0010\u001d\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u0015\u0018\u00010\u001eH\u0016J\t\u0010\u001f\u001a\u00020\u001cHÖ\u0001R\u001e\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000b\u001a\u0004\b\f\u0010\b\"\u0004\b\r\u0010\n¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotDeviceInfoParams;", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/DeviceInfoParams;", "()V", "cleanMode", "", "cleanStatus", "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "getCleanMode", "()Ljava/lang/Integer;", "setCleanMode", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getCleanStatus", "setCleanStatus", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotDeviceInfoParams;", "equals", "", "other", "", "hashCode", "isMatchThingModel", "thingModel", "Lcom/tplink/iot/cloud/bean/thing/common/ThingModel;", "toMap", "", "", "oldMap", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotDeviceInfoParams extends DeviceInfoParams {
    private Integer cleanMode;
    private Integer cleanStatus;

    public RobotDeviceInfoParams(Integer num, Integer num2) {
        this.cleanMode = num;
        this.cleanStatus = num2;
    }

    public static /* synthetic */ RobotDeviceInfoParams copy$default(RobotDeviceInfoParams robotDeviceInfoParams, Integer num, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = robotDeviceInfoParams.cleanMode;
        }
        if ((i11 & 2) != 0) {
            num2 = robotDeviceInfoParams.cleanStatus;
        }
        return robotDeviceInfoParams.copy(num, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getCleanStatus() {
        return this.cleanStatus;
    }

    public final RobotDeviceInfoParams copy(Integer cleanMode, Integer cleanStatus) {
        return new RobotDeviceInfoParams(cleanMode, cleanStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotDeviceInfoParams)) {
            return false;
        }
        RobotDeviceInfoParams robotDeviceInfoParams = (RobotDeviceInfoParams) other;
        return j.c(this.cleanMode, robotDeviceInfoParams.cleanMode) && j.c(this.cleanStatus, robotDeviceInfoParams.cleanStatus);
    }

    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    public final Integer getCleanStatus() {
        return this.cleanStatus;
    }

    public int hashCode() {
        Integer num = this.cleanMode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.cleanStatus;
        return iHashCode + (num2 != null ? num2.hashCode() : 0);
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.DeviceInfoParams
    public boolean isMatchThingModel(ThingModel thingModel) {
        j.h(thingModel, "thingModel");
        return thingModel.getThingProperty("vacStatus") != null;
    }

    public final void setCleanMode(Integer num) {
        this.cleanMode = num;
    }

    public final void setCleanStatus(Integer num) {
        this.cleanStatus = num;
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.DeviceInfoParams
    public Map<String, Object> toMap() {
        return toMap(null);
    }

    public String toString() {
        return "RobotDeviceInfoParams(cleanMode=" + this.cleanMode + ", cleanStatus=" + this.cleanStatus + ')';
    }

    @Override // com.tplink.libtpnetwork.robotnetwork.datamodel.DeviceInfoParams
    public Map<String, Object> toMap(Map<String, ? extends Object> oldMap) {
        Map<String, Object> map = super.toMap(oldMap);
        Integer num = this.cleanMode;
        if (num != null) {
            map.put("cleanStatus", Integer.valueOf(num.intValue()));
        }
        Integer num2 = this.cleanStatus;
        if (num2 != null) {
            map.put("vacStatus", Integer.valueOf(num2.intValue()));
        }
        return map;
    }

    public RobotDeviceInfoParams() {
        this(null, null);
    }
}
