package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J*\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetRobotAreaInfoParams;", "", "mapId", "", "typeList", "", "", "(Ljava/lang/Integer;Ljava/util/List;)V", "getMapId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getTypeList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetRobotAreaInfoParams;", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GetRobotAreaInfoParams {

    @c("map_id")
    private final Integer mapId;

    @c("type_list")
    private final List<String> typeList;

    public GetRobotAreaInfoParams(Integer num, List<String> typeList) {
        j.h(typeList, "typeList");
        this.mapId = num;
        this.typeList = typeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetRobotAreaInfoParams copy$default(GetRobotAreaInfoParams getRobotAreaInfoParams, Integer num, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = getRobotAreaInfoParams.mapId;
        }
        if ((i11 & 2) != 0) {
            list = getRobotAreaInfoParams.typeList;
        }
        return getRobotAreaInfoParams.copy(num, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    public final List<String> component2() {
        return this.typeList;
    }

    public final GetRobotAreaInfoParams copy(Integer mapId, List<String> typeList) {
        j.h(typeList, "typeList");
        return new GetRobotAreaInfoParams(mapId, typeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetRobotAreaInfoParams)) {
            return false;
        }
        GetRobotAreaInfoParams getRobotAreaInfoParams = (GetRobotAreaInfoParams) other;
        return j.c(this.mapId, getRobotAreaInfoParams.mapId) && j.c(this.typeList, getRobotAreaInfoParams.typeList);
    }

    public final Integer getMapId() {
        return this.mapId;
    }

    public final List<String> getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        Integer num = this.mapId;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.typeList.hashCode();
    }

    public String toString() {
        return "GetRobotAreaInfoParams(mapId=" + this.mapId + ", typeList=" + this.typeList + ')';
    }
}
