package com.tplink.libtpnetwork.robotnetwork.datamodel;

import ac0.a;
import com.google.android.gms.measurement.api.AppMeasurementSdk;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 BK\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\nJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÂ\u0003J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJ\u0017\u0010\u0015\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\fJV\u0010\u0018\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0016\b\u0002\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003J\t\u0010\u001e\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000e\u0010\fR\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0002X\u0083\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R$\u0010\u0006\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0007\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006!"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "", "mName", "", "id", "", "vertexes", "", "type", "color", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)V", "getColor", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getId", "getType", "()Ljava/lang/String;", "getVertexes", "()Ljava/util/List;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/util/List;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotAreaData;", "equals", "", "other", "getName", "hashCode", "toString", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotAreaData {
    public static final String AREA_TYPE_AREA = "area";
    public static final String AREA_TYPE_FORBID = "forbid";
    public static final String AREA_TYPE_ROOM = "room";
    public static final String AREA_TYPE_VIRTUAL_WALL = "virtual_wall";

    @c("color")
    private final Integer color;

    @c("id")
    private final Integer id;

    @c(AppMeasurementSdk.ConditionalUserProperty.NAME)
    private final String mName;

    @c("type")
    private final String type;

    @c("vertexs")
    private final List<List<Integer>> vertexes;

    /* JADX WARN: Multi-variable type inference failed */
    public RobotAreaData(String str, Integer num, List<? extends List<Integer>> list, String str2, Integer num2) {
        this.mName = str;
        this.id = num;
        this.vertexes = list;
        this.type = str2;
        this.color = num2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    private final String getMName() {
        return this.mName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotAreaData copy$default(RobotAreaData robotAreaData, String str, Integer num, List list, String str2, Integer num2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = robotAreaData.mName;
        }
        if ((i11 & 2) != 0) {
            num = robotAreaData.id;
        }
        Integer num3 = num;
        if ((i11 & 4) != 0) {
            list = robotAreaData.vertexes;
        }
        List list2 = list;
        if ((i11 & 8) != 0) {
            str2 = robotAreaData.type;
        }
        String str3 = str2;
        if ((i11 & 16) != 0) {
            num2 = robotAreaData.color;
        }
        return robotAreaData.copy(str, num3, list2, str3, num2);
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    public final List<List<Integer>> component3() {
        return this.vertexes;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getColor() {
        return this.color;
    }

    public final RobotAreaData copy(String mName, Integer id2, List<? extends List<Integer>> vertexes, String type, Integer color) {
        return new RobotAreaData(mName, id2, vertexes, type, color);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotAreaData)) {
            return false;
        }
        RobotAreaData robotAreaData = (RobotAreaData) other;
        return j.c(this.mName, robotAreaData.mName) && j.c(this.id, robotAreaData.id) && j.c(this.vertexes, robotAreaData.vertexes) && j.c(this.type, robotAreaData.type) && j.c(this.color, robotAreaData.color);
    }

    public final Integer getColor() {
        return this.color;
    }

    public final Integer getId() {
        return this.id;
    }

    public final String getName() {
        String str = this.mName;
        if (str != null) {
            return a.a(str);
        }
        return null;
    }

    public final String getType() {
        return this.type;
    }

    public final List<List<Integer>> getVertexes() {
        return this.vertexes;
    }

    public int hashCode() {
        String str = this.mName;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.id;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        List<List<Integer>> list = this.vertexes;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.type;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.color;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "RobotAreaData(mName=" + this.mName + ", id=" + this.id + ", vertexes=" + this.vertexes + ", type=" + this.type + ", color=" + this.color + ')';
    }

    public /* synthetic */ RobotAreaData(String str, Integer num, List list, String str2, Integer num2, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : str, (i11 & 2) != 0 ? null : num, (i11 & 4) != 0 ? null : list, str2, (i11 & 16) != 0 ? null : num2);
    }
}
