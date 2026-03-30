package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ0\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0019"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetSingleRobotMapInfoParams;", "", "mapId", "", "mapName", "", "mapAngle", "(ILjava/lang/String;Ljava/lang/Integer;)V", "getMapAngle", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMapId", "()I", "getMapName", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "(ILjava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetSingleRobotMapInfoParams;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SetSingleRobotMapInfoParams {

    @c("rotate_angle")
    private final Integer mapAngle;

    @c("map_id")
    private final int mapId;

    @c("map_name")
    private final String mapName;

    public SetSingleRobotMapInfoParams(int i11, String str, Integer num) {
        this.mapId = i11;
        this.mapName = str;
        this.mapAngle = num;
    }

    public static /* synthetic */ SetSingleRobotMapInfoParams copy$default(SetSingleRobotMapInfoParams setSingleRobotMapInfoParams, int i11, String str, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = setSingleRobotMapInfoParams.mapId;
        }
        if ((i12 & 2) != 0) {
            str = setSingleRobotMapInfoParams.mapName;
        }
        if ((i12 & 4) != 0) {
            num = setSingleRobotMapInfoParams.mapAngle;
        }
        return setSingleRobotMapInfoParams.copy(i11, str, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMapName() {
        return this.mapName;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMapAngle() {
        return this.mapAngle;
    }

    public final SetSingleRobotMapInfoParams copy(int mapId, String mapName, Integer mapAngle) {
        return new SetSingleRobotMapInfoParams(mapId, mapName, mapAngle);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetSingleRobotMapInfoParams)) {
            return false;
        }
        SetSingleRobotMapInfoParams setSingleRobotMapInfoParams = (SetSingleRobotMapInfoParams) other;
        return this.mapId == setSingleRobotMapInfoParams.mapId && j.c(this.mapName, setSingleRobotMapInfoParams.mapName) && j.c(this.mapAngle, setSingleRobotMapInfoParams.mapAngle);
    }

    public final Integer getMapAngle() {
        return this.mapAngle;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final String getMapName() {
        return this.mapName;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.mapId) * 31;
        String str = this.mapName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Integer num = this.mapAngle;
        return iHashCode2 + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "SetSingleRobotMapInfoParams(mapId=" + this.mapId + ", mapName=" + this.mapName + ", mapAngle=" + this.mapAngle + ')';
    }

    public /* synthetic */ SetSingleRobotMapInfoParams(int i11, String str, Integer num, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? null : num);
    }
}
