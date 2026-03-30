package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaInfo;", "", "mapId", "", "areaList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "(ILjava/util/List;)V", "getAreaList", "()Ljava/util/List;", "getMapId", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotAreaInfo {

    @c("area_list")
    private final List<RobotAreaData> areaList;

    @c("map_id")
    private final int mapId;

    public RobotAreaInfo(int i11, List<RobotAreaData> areaList) {
        j.h(areaList, "areaList");
        this.mapId = i11;
        this.areaList = areaList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotAreaInfo copy$default(RobotAreaInfo robotAreaInfo, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotAreaInfo.mapId;
        }
        if ((i12 & 2) != 0) {
            list = robotAreaInfo.areaList;
        }
        return robotAreaInfo.copy(i11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    public final List<RobotAreaData> component2() {
        return this.areaList;
    }

    public final RobotAreaInfo copy(int mapId, List<RobotAreaData> areaList) {
        j.h(areaList, "areaList");
        return new RobotAreaInfo(mapId, areaList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotAreaInfo)) {
            return false;
        }
        RobotAreaInfo robotAreaInfo = (RobotAreaInfo) other;
        return this.mapId == robotAreaInfo.mapId && j.c(this.areaList, robotAreaInfo.areaList);
    }

    public final List<RobotAreaData> getAreaList() {
        return this.areaList;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.mapId) * 31) + this.areaList.hashCode();
    }

    public String toString() {
        return "RobotAreaInfo(mapId=" + this.mapId + ", areaList=" + this.areaList + ')';
    }
}
