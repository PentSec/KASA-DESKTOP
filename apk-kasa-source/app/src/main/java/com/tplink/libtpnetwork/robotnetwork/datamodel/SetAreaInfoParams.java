package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0003J5\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0006HÖ\u0001R\u001c\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetAreaInfoParams;", "", "mapId", "", "typeList", "", "", "areaList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "(ILjava/util/List;Ljava/util/List;)V", "getAreaList", "()Ljava/util/List;", "getMapId", "()I", "getTypeList", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SetAreaInfoParams {

    @c("area_list")
    private final List<RobotAreaData> areaList;

    @c("map_id")
    private final int mapId;

    @c("type_list")
    private final List<String> typeList;

    public SetAreaInfoParams(int i11, List<String> list, List<RobotAreaData> areaList) {
        j.h(areaList, "areaList");
        this.mapId = i11;
        this.typeList = list;
        this.areaList = areaList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SetAreaInfoParams copy$default(SetAreaInfoParams setAreaInfoParams, int i11, List list, List list2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = setAreaInfoParams.mapId;
        }
        if ((i12 & 2) != 0) {
            list = setAreaInfoParams.typeList;
        }
        if ((i12 & 4) != 0) {
            list2 = setAreaInfoParams.areaList;
        }
        return setAreaInfoParams.copy(i11, list, list2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    public final List<String> component2() {
        return this.typeList;
    }

    public final List<RobotAreaData> component3() {
        return this.areaList;
    }

    public final SetAreaInfoParams copy(int mapId, List<String> typeList, List<RobotAreaData> areaList) {
        j.h(areaList, "areaList");
        return new SetAreaInfoParams(mapId, typeList, areaList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetAreaInfoParams)) {
            return false;
        }
        SetAreaInfoParams setAreaInfoParams = (SetAreaInfoParams) other;
        return this.mapId == setAreaInfoParams.mapId && j.c(this.typeList, setAreaInfoParams.typeList) && j.c(this.areaList, setAreaInfoParams.areaList);
    }

    public final List<RobotAreaData> getAreaList() {
        return this.areaList;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final List<String> getTypeList() {
        return this.typeList;
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.mapId) * 31;
        List<String> list = this.typeList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.areaList.hashCode();
    }

    public String toString() {
        return "SetAreaInfoParams(mapId=" + this.mapId + ", typeList=" + this.typeList + ", areaList=" + this.areaList + ')';
    }

    public /* synthetic */ SetAreaInfoParams(int i11, List list, List list2, int i12, f fVar) {
        this(i11, (i12 & 2) != 0 ? null : list, list2);
    }
}
