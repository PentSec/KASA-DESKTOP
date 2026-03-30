package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BU\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J\t\u0010\u001a\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0014J^\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0015\u001a\u0004\b\u0016\u0010\u0014R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;", "", "cleanMode", "", "mapId", "cleanOrder", "", "roomList", "", "cleanItemList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "customRuleId", "(ILjava/lang/Integer;ZLjava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCleanItemList", "()Ljava/util/List;", "getCleanMode", "()I", "getCleanOrder", "()Z", "getCustomRuleId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMapId", "getRoomList", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(ILjava/lang/Integer;ZLjava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotRunningCleanConfig;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotRunningCleanConfig {

    @c("area_list")
    private final List<RobotCleanItemParams> cleanItemList;

    @c("clean_mode")
    private final int cleanMode;

    @c("clean_order")
    private final boolean cleanOrder;

    @c("custom_rule_id")
    private final Integer customRuleId;

    @c("map_id")
    private final Integer mapId;

    @c("room_list")
    private final List<Integer> roomList;

    public RobotRunningCleanConfig() {
        this(0, null, false, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotRunningCleanConfig copy$default(RobotRunningCleanConfig robotRunningCleanConfig, int i11, Integer num, boolean z11, List list, List list2, Integer num2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = robotRunningCleanConfig.cleanMode;
        }
        if ((i12 & 2) != 0) {
            num = robotRunningCleanConfig.mapId;
        }
        Integer num3 = num;
        if ((i12 & 4) != 0) {
            z11 = robotRunningCleanConfig.cleanOrder;
        }
        boolean z12 = z11;
        if ((i12 & 8) != 0) {
            list = robotRunningCleanConfig.roomList;
        }
        List list3 = list;
        if ((i12 & 16) != 0) {
            list2 = robotRunningCleanConfig.cleanItemList;
        }
        List list4 = list2;
        if ((i12 & 32) != 0) {
            num2 = robotRunningCleanConfig.customRuleId;
        }
        return robotRunningCleanConfig.copy(i11, num3, z12, list3, list4, num2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final List<Integer> component4() {
        return this.roomList;
    }

    public final List<RobotCleanItemParams> component5() {
        return this.cleanItemList;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    public final RobotRunningCleanConfig copy(int cleanMode, Integer mapId, boolean cleanOrder, List<Integer> roomList, List<RobotCleanItemParams> cleanItemList, Integer customRuleId) {
        return new RobotRunningCleanConfig(cleanMode, mapId, cleanOrder, roomList, cleanItemList, customRuleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotRunningCleanConfig)) {
            return false;
        }
        RobotRunningCleanConfig robotRunningCleanConfig = (RobotRunningCleanConfig) other;
        return this.cleanMode == robotRunningCleanConfig.cleanMode && j.c(this.mapId, robotRunningCleanConfig.mapId) && this.cleanOrder == robotRunningCleanConfig.cleanOrder && j.c(this.roomList, robotRunningCleanConfig.roomList) && j.c(this.cleanItemList, robotRunningCleanConfig.cleanItemList) && j.c(this.customRuleId, robotRunningCleanConfig.customRuleId);
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final int getCleanMode() {
        return this.cleanMode;
    }

    public final boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    public final Integer getMapId() {
        return this.mapId;
    }

    public final List<Integer> getRoomList() {
        return this.roomList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v14 */
    /* JADX WARN: Type inference failed for: r1v16 */
    /* JADX WARN: Type inference failed for: r1v4, types: [int] */
    public int hashCode() {
        int iHashCode = Integer.hashCode(this.cleanMode) * 31;
        Integer num = this.mapId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        boolean z11 = this.cleanOrder;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        int i11 = (iHashCode2 + r12) * 31;
        List<Integer> list = this.roomList;
        int iHashCode3 = (i11 + (list == null ? 0 : list.hashCode())) * 31;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.customRuleId;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public String toString() {
        return "RobotRunningCleanConfig(cleanMode=" + this.cleanMode + ", mapId=" + this.mapId + ", cleanOrder=" + this.cleanOrder + ", roomList=" + this.roomList + ", cleanItemList=" + this.cleanItemList + ", customRuleId=" + this.customRuleId + ')';
    }

    public RobotRunningCleanConfig(int i11, Integer num, boolean z11, List<Integer> list, List<RobotCleanItemParams> list2, Integer num2) {
        this.cleanMode = i11;
        this.mapId = num;
        this.cleanOrder = z11;
        this.roomList = list;
        this.cleanItemList = list2;
        this.customRuleId = num2;
    }

    public /* synthetic */ RobotRunningCleanConfig(int i11, Integer num, boolean z11, List list, List list2, Integer num2, int i12, f fVar) {
        this((i12 & 1) != 0 ? 0 : i11, (i12 & 2) != 0 ? null : num, (i12 & 4) == 0 ? z11 : false, (i12 & 8) != 0 ? null : list, (i12 & 16) != 0 ? null : list2, (i12 & 32) != 0 ? null : num2);
    }
}
