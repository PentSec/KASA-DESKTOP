package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfoList;", "", "mapNum", "", "mapInfoList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "usingMapId", "(ILjava/util/List;I)V", "getMapInfoList", "()Ljava/util/List;", "getMapNum", "()I", "getUsingMapId", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapInfoList {

    @c("map_list")
    private final List<RobotMapInfo> mapInfoList;

    @c("map_num")
    private final int mapNum;

    @c("current_map_id")
    private final int usingMapId;

    public RobotMapInfoList(int i11, List<RobotMapInfo> list, int i12) {
        this.mapNum = i11;
        this.mapInfoList = list;
        this.usingMapId = i12;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotMapInfoList copy$default(RobotMapInfoList robotMapInfoList, int i11, List list, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = robotMapInfoList.mapNum;
        }
        if ((i13 & 2) != 0) {
            list = robotMapInfoList.mapInfoList;
        }
        if ((i13 & 4) != 0) {
            i12 = robotMapInfoList.usingMapId;
        }
        return robotMapInfoList.copy(i11, list, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapNum() {
        return this.mapNum;
    }

    public final List<RobotMapInfo> component2() {
        return this.mapInfoList;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getUsingMapId() {
        return this.usingMapId;
    }

    public final RobotMapInfoList copy(int mapNum, List<RobotMapInfo> mapInfoList, int usingMapId) {
        return new RobotMapInfoList(mapNum, mapInfoList, usingMapId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapInfoList)) {
            return false;
        }
        RobotMapInfoList robotMapInfoList = (RobotMapInfoList) other;
        return this.mapNum == robotMapInfoList.mapNum && j.c(this.mapInfoList, robotMapInfoList.mapInfoList) && this.usingMapId == robotMapInfoList.usingMapId;
    }

    public final List<RobotMapInfo> getMapInfoList() {
        return this.mapInfoList;
    }

    public final int getMapNum() {
        return this.mapNum;
    }

    public final int getUsingMapId() {
        return this.usingMapId;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.mapNum) * 31;
        List<RobotMapInfo> list = this.mapInfoList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + Integer.hashCode(this.usingMapId);
    }

    public String toString() {
        return "RobotMapInfoList(mapNum=" + this.mapNum + ", mapInfoList=" + this.mapInfoList + ", usingMapId=" + this.usingMapId + ')';
    }

    public /* synthetic */ RobotMapInfoList(int i11, List list, int i12, int i13, f fVar) {
        this(i11, (i13 & 2) != 0 ? null : list, i12);
    }
}
