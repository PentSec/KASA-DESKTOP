package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001f\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 -2\u00020\u0001:\u0001-Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n\u0012\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0005HÆ\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\nHÆ\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\nHÆ\u0003J\u0010\u0010%\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\u0019Jr\u0010&\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n2\u0010\b\u0002\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\u00032\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010*\u001a\u00020\u0005HÖ\u0001J\t\u0010+\u001a\u00020,HÖ\u0001R\u001e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u0016\u0010\b\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0014R\u001a\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u001c\u0010\u0019R\u001e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0010¨\u0006."}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotSwitchCleanParams;", "", "cleanOn", "", "cleanMode", "", "mapId", "forceClean", "cleanOrder", "roomList", "", "cleanItemList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "customRuleId", "(ZILjava/lang/Integer;ZZLjava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCleanItemList", "()Ljava/util/List;", "getCleanMode", "()I", "getCleanOn", "()Z", "setCleanOn", "(Z)V", "getCleanOrder", "getCustomRuleId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getForceClean", "getMapId", "getRoomList", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(ZILjava/lang/Integer;ZZLjava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotSwitchCleanParams;", "equals", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotSwitchCleanParams {
    public static final int DEFAULT_CLEAN_MODE = 0;

    @c("area_list")
    private final List<RobotCleanItemParams> cleanItemList;

    @c("clean_mode")
    private final int cleanMode;

    @c("clean_on")
    private boolean cleanOn;

    @c("clean_order")
    private final boolean cleanOrder;

    @c("custom_rule_id")
    private final Integer customRuleId;

    @c("force_clean")
    private final boolean forceClean;

    @c("map_id")
    private final Integer mapId;

    @c("room_list")
    private final List<Integer> roomList;

    public RobotSwitchCleanParams(boolean z11, int i11, Integer num, boolean z12, boolean z13, List<Integer> list, List<RobotCleanItemParams> list2, Integer num2) {
        this.cleanOn = z11;
        this.cleanMode = i11;
        this.mapId = num;
        this.forceClean = z12;
        this.cleanOrder = z13;
        this.roomList = list;
        this.cleanItemList = list2;
        this.customRuleId = num2;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getCleanOn() {
        return this.cleanOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final boolean getForceClean() {
        return this.forceClean;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final List<Integer> component6() {
        return this.roomList;
    }

    public final List<RobotCleanItemParams> component7() {
        return this.cleanItemList;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    public final RobotSwitchCleanParams copy(boolean cleanOn, int cleanMode, Integer mapId, boolean forceClean, boolean cleanOrder, List<Integer> roomList, List<RobotCleanItemParams> cleanItemList, Integer customRuleId) {
        return new RobotSwitchCleanParams(cleanOn, cleanMode, mapId, forceClean, cleanOrder, roomList, cleanItemList, customRuleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotSwitchCleanParams)) {
            return false;
        }
        RobotSwitchCleanParams robotSwitchCleanParams = (RobotSwitchCleanParams) other;
        return this.cleanOn == robotSwitchCleanParams.cleanOn && this.cleanMode == robotSwitchCleanParams.cleanMode && j.c(this.mapId, robotSwitchCleanParams.mapId) && this.forceClean == robotSwitchCleanParams.forceClean && this.cleanOrder == robotSwitchCleanParams.cleanOrder && j.c(this.roomList, robotSwitchCleanParams.roomList) && j.c(this.cleanItemList, robotSwitchCleanParams.cleanItemList) && j.c(this.customRuleId, robotSwitchCleanParams.customRuleId);
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final int getCleanMode() {
        return this.cleanMode;
    }

    public final boolean getCleanOn() {
        return this.cleanOn;
    }

    public final boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    public final boolean getForceClean() {
        return this.forceClean;
    }

    public final Integer getMapId() {
        return this.mapId;
    }

    public final List<Integer> getRoomList() {
        return this.roomList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v16 */
    /* JADX WARN: Type inference failed for: r0v17 */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1, types: [int] */
    /* JADX WARN: Type inference failed for: r1v11 */
    /* JADX WARN: Type inference failed for: r2v10 */
    /* JADX WARN: Type inference failed for: r2v6, types: [int] */
    /* JADX WARN: Type inference failed for: r2v8 */
    public int hashCode() {
        boolean z11 = this.cleanOn;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        int iHashCode = ((r02 * 31) + Integer.hashCode(this.cleanMode)) * 31;
        Integer num = this.mapId;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        boolean z12 = this.forceClean;
        ?? r22 = z12;
        if (z12) {
            r22 = 1;
        }
        int i11 = (iHashCode2 + r22) * 31;
        boolean z13 = this.cleanOrder;
        int i12 = (i11 + (z13 ? 1 : z13)) * 31;
        List<Integer> list = this.roomList;
        int iHashCode3 = (i12 + (list == null ? 0 : list.hashCode())) * 31;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        int iHashCode4 = (iHashCode3 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num2 = this.customRuleId;
        return iHashCode4 + (num2 != null ? num2.hashCode() : 0);
    }

    public final void setCleanOn(boolean z11) {
        this.cleanOn = z11;
    }

    public String toString() {
        return "RobotSwitchCleanParams(cleanOn=" + this.cleanOn + ", cleanMode=" + this.cleanMode + ", mapId=" + this.mapId + ", forceClean=" + this.forceClean + ", cleanOrder=" + this.cleanOrder + ", roomList=" + this.roomList + ", cleanItemList=" + this.cleanItemList + ", customRuleId=" + this.customRuleId + ')';
    }

    public /* synthetic */ RobotSwitchCleanParams(boolean z11, int i11, Integer num, boolean z12, boolean z13, List list, List list2, Integer num2, int i12, f fVar) {
        this(z11, (i12 & 2) != 0 ? 0 : i11, (i12 & 4) != 0 ? null : num, (i12 & 8) != 0 ? false : z12, (i12 & 16) == 0 ? z13 : false, (i12 & 32) != 0 ? null : list, (i12 & 64) != 0 ? null : list2, (i12 & 128) == 0 ? num2 : null);
    }
}
