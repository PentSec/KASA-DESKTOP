package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0003J8\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u0007HÆ\u0001¢\u0006\u0002\u0010\u0016J\u0013\u0010\u0017\u001a\u00020\u00052\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\b\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001c"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetRobotMapInfoParams;", "", "usingMapId", "", "autoChangeMap", "", "mapInfoList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetSingleRobotMapInfoParams;", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "getAutoChangeMap", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getMapInfoList", "()Ljava/util/List;", "getUsingMapId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SetRobotMapInfoParams;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SetRobotMapInfoParams {

    @c("auto_change_map")
    private final Boolean autoChangeMap;

    @c("map_list")
    private final List<SetSingleRobotMapInfoParams> mapInfoList;

    @c("current_map_id")
    private final Integer usingMapId;

    public SetRobotMapInfoParams() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SetRobotMapInfoParams copy$default(SetRobotMapInfoParams setRobotMapInfoParams, Integer num, Boolean bool, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = setRobotMapInfoParams.usingMapId;
        }
        if ((i11 & 2) != 0) {
            bool = setRobotMapInfoParams.autoChangeMap;
        }
        if ((i11 & 4) != 0) {
            list = setRobotMapInfoParams.mapInfoList;
        }
        return setRobotMapInfoParams.copy(num, bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getUsingMapId() {
        return this.usingMapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getAutoChangeMap() {
        return this.autoChangeMap;
    }

    public final List<SetSingleRobotMapInfoParams> component3() {
        return this.mapInfoList;
    }

    public final SetRobotMapInfoParams copy(Integer usingMapId, Boolean autoChangeMap, List<SetSingleRobotMapInfoParams> mapInfoList) {
        return new SetRobotMapInfoParams(usingMapId, autoChangeMap, mapInfoList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SetRobotMapInfoParams)) {
            return false;
        }
        SetRobotMapInfoParams setRobotMapInfoParams = (SetRobotMapInfoParams) other;
        return j.c(this.usingMapId, setRobotMapInfoParams.usingMapId) && j.c(this.autoChangeMap, setRobotMapInfoParams.autoChangeMap) && j.c(this.mapInfoList, setRobotMapInfoParams.mapInfoList);
    }

    public final Boolean getAutoChangeMap() {
        return this.autoChangeMap;
    }

    public final List<SetSingleRobotMapInfoParams> getMapInfoList() {
        return this.mapInfoList;
    }

    public final Integer getUsingMapId() {
        return this.usingMapId;
    }

    public int hashCode() {
        Integer num = this.usingMapId;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Boolean bool = this.autoChangeMap;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        List<SetSingleRobotMapInfoParams> list = this.mapInfoList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "SetRobotMapInfoParams(usingMapId=" + this.usingMapId + ", autoChangeMap=" + this.autoChangeMap + ", mapInfoList=" + this.mapInfoList + ')';
    }

    public SetRobotMapInfoParams(Integer num, Boolean bool, List<SetSingleRobotMapInfoParams> list) {
        this.usingMapId = num;
        this.autoChangeMap = bool;
        this.mapInfoList = list;
    }

    public /* synthetic */ SetRobotMapInfoParams(Integer num, Boolean bool, List list, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : bool, (i11 & 4) != 0 ? null : list);
    }
}
