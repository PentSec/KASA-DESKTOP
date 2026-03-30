package com.tplink.libtpnetwork.robotnetwork.datamodel;

import ac0.a;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00010\n¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0005HÂ\u0003J\t\u0010\u0016\u001a\u00020\u0007HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0007HÆ\u0003J\u0010\u0010\u0018\u001a\u0004\u0018\u00010\nHÆ\u0003¢\u0006\u0002\u0010\u0011JD\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\nHÆ\u0001¢\u0006\u0002\u0010\u001aJ\u0013\u0010\u001b\u001a\u00020\u00072\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0005J\t\u0010\u001e\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0005HÖ\u0001R\u0016\u0010\b\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\t\u001a\u0004\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\r¨\u0006 "}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "", "mapId", "", "mMapName", "", "saved", "", "autoAreaFlag", "mapTimestamp", "", "(ILjava/lang/String;ZZLjava/lang/Long;)V", "getAutoAreaFlag", "()Z", "getMapId", "()I", "getMapTimestamp", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getSaved", "component1", "component2", "component3", "component4", "component5", "copy", "(ILjava/lang/String;ZZLjava/lang/Long;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapInfo;", "equals", "other", "getMapName", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapInfo {

    @c("auto_area_flag")
    private final boolean autoAreaFlag;

    @c("map_name")
    private final String mMapName;

    @c("map_id")
    private final int mapId;

    @c("update_time")
    private final Long mapTimestamp;

    @c("is_saved")
    private final boolean saved;

    public RobotMapInfo(int i11, String str, boolean z11, boolean z12, Long l11) {
        this.mapId = i11;
        this.mMapName = str;
        this.saved = z11;
        this.autoAreaFlag = z12;
        this.mapTimestamp = l11;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getMMapName() {
        return this.mMapName;
    }

    public static /* synthetic */ RobotMapInfo copy$default(RobotMapInfo robotMapInfo, int i11, String str, boolean z11, boolean z12, Long l11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotMapInfo.mapId;
        }
        if ((i12 & 2) != 0) {
            str = robotMapInfo.mMapName;
        }
        String str2 = str;
        if ((i12 & 4) != 0) {
            z11 = robotMapInfo.saved;
        }
        boolean z13 = z11;
        if ((i12 & 8) != 0) {
            z12 = robotMapInfo.autoAreaFlag;
        }
        boolean z14 = z12;
        if ((i12 & 16) != 0) {
            l11 = robotMapInfo.mapTimestamp;
        }
        return robotMapInfo.copy(i11, str2, z13, z14, l11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getSaved() {
        return this.saved;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getAutoAreaFlag() {
        return this.autoAreaFlag;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Long getMapTimestamp() {
        return this.mapTimestamp;
    }

    public final RobotMapInfo copy(int mapId, String mMapName, boolean saved, boolean autoAreaFlag, Long mapTimestamp) {
        return new RobotMapInfo(mapId, mMapName, saved, autoAreaFlag, mapTimestamp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapInfo)) {
            return false;
        }
        RobotMapInfo robotMapInfo = (RobotMapInfo) other;
        return this.mapId == robotMapInfo.mapId && j.c(this.mMapName, robotMapInfo.mMapName) && this.saved == robotMapInfo.saved && this.autoAreaFlag == robotMapInfo.autoAreaFlag && j.c(this.mapTimestamp, robotMapInfo.mapTimestamp);
    }

    public final boolean getAutoAreaFlag() {
        return this.autoAreaFlag;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final String getMapName() {
        String str = this.mMapName;
        if (str != null) {
            return a.a(str);
        }
        return null;
    }

    public final Long getMapTimestamp() {
        return this.mapTimestamp;
    }

    public final boolean getSaved() {
        return this.saved;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    /* JADX WARN: Type inference failed for: r1v7 */
    /* JADX WARN: Type inference failed for: r1v9 */
    /* JADX WARN: Type inference failed for: r3v0 */
    /* JADX WARN: Type inference failed for: r3v1, types: [int] */
    /* JADX WARN: Type inference failed for: r3v2 */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.mapId) * 31;
        String str = this.mMapName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        boolean z11 = this.saved;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode2 + r12) * 31;
        boolean z12 = this.autoAreaFlag;
        int i12 = (i11 + (z12 ? 1 : z12)) * 31;
        Long l11 = this.mapTimestamp;
        return i12 + (l11 != null ? l11.hashCode() : 0);
    }

    public String toString() {
        return "RobotMapInfo(mapId=" + this.mapId + ", mMapName=" + this.mMapName + ", saved=" + this.saved + ", autoAreaFlag=" + this.autoAreaFlag + ", mapTimestamp=" + this.mapTimestamp + ')';
    }

    public /* synthetic */ RobotMapInfo(int i11, String str, boolean z11, boolean z12, Long l11, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : str, (i12 & 4) != 0 ? false : z11, (i12 & 8) != 0 ? false : z12, l11);
    }
}
