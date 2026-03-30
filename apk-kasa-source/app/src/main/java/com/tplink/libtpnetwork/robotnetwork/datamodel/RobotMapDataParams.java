package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\nJ\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J&\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000b\u001a\u0004\b\t\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataParams;", "", "mapId", "", "mapHash", "", "(Ljava/lang/Integer;Ljava/lang/String;)V", "getMapHash", "()Ljava/lang/String;", "getMapId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotMapDataParams;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotMapDataParams {

    @c("map_hash")
    private final String mapHash;

    @c("map_id")
    private final Integer mapId;

    public RobotMapDataParams(Integer num, String str) {
        this.mapId = num;
        this.mapHash = str;
    }

    public static /* synthetic */ RobotMapDataParams copy$default(RobotMapDataParams robotMapDataParams, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = robotMapDataParams.mapId;
        }
        if ((i11 & 2) != 0) {
            str = robotMapDataParams.mapHash;
        }
        return robotMapDataParams.copy(num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMapHash() {
        return this.mapHash;
    }

    public final RobotMapDataParams copy(Integer mapId, String mapHash) {
        return new RobotMapDataParams(mapId, mapHash);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotMapDataParams)) {
            return false;
        }
        RobotMapDataParams robotMapDataParams = (RobotMapDataParams) other;
        return j.c(this.mapId, robotMapDataParams.mapId) && j.c(this.mapHash, robotMapDataParams.mapHash);
    }

    public final String getMapHash() {
        return this.mapHash;
    }

    public final Integer getMapId() {
        return this.mapId;
    }

    public int hashCode() {
        Integer num = this.mapId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.mapHash;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        return "RobotMapDataParams(mapId=" + this.mapId + ", mapHash=" + this.mapHash + ')';
    }

    public /* synthetic */ RobotMapDataParams(Integer num, String str, int i11, f fVar) {
        this(num, (i11 & 2) != 0 ? null : str);
    }
}
