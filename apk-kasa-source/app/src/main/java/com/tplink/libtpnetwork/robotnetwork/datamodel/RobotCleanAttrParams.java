package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000bJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0007HÆ\u0003J\u0011\u0010\u001e\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0007HÆ\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0013J\\\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0003HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R\u001e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001e\u0010\u0005\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u000f\"\u0004\b\u0016\u0010\u0011R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\rR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u000f\"\u0004\b\u0019\u0010\u0011¨\u0006("}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanAttrParams;", "", "cleanTimes", "", "sweepLevel", "mopLevel", "roomList", "", "cleanItemList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "customRuleId", "(IIILjava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCleanItemList", "()Ljava/util/List;", "getCleanTimes", "()I", "setCleanTimes", "(I)V", "getCustomRuleId", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMopLevel", "setMopLevel", "getRoomList", "getSweepLevel", "setSweepLevel", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(IIILjava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanAttrParams;", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RobotCleanAttrParams {

    @c("area_list")
    private final List<RobotCleanItemParams> cleanItemList;

    @c(RobotCleanConfig.CLEAN_NUMBER)
    private int cleanTimes;

    @c("custom_rule_id")
    private final Integer customRuleId;

    @c(RobotCleanConfig.CISTERN)
    private int mopLevel;

    @c("room_list")
    private final List<Integer> roomList;

    @c(RobotCleanConfig.SUCTION)
    private int sweepLevel;

    public RobotCleanAttrParams() {
        this(0, 0, 0, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RobotCleanAttrParams copy$default(RobotCleanAttrParams robotCleanAttrParams, int i11, int i12, int i13, List list, List list2, Integer num, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            i11 = robotCleanAttrParams.cleanTimes;
        }
        if ((i14 & 2) != 0) {
            i12 = robotCleanAttrParams.sweepLevel;
        }
        int i15 = i12;
        if ((i14 & 4) != 0) {
            i13 = robotCleanAttrParams.mopLevel;
        }
        int i16 = i13;
        if ((i14 & 8) != 0) {
            list = robotCleanAttrParams.roomList;
        }
        List list3 = list;
        if ((i14 & 16) != 0) {
            list2 = robotCleanAttrParams.cleanItemList;
        }
        List list4 = list2;
        if ((i14 & 32) != 0) {
            num = robotCleanAttrParams.customRuleId;
        }
        return robotCleanAttrParams.copy(i11, i15, i16, list3, list4, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getMopLevel() {
        return this.mopLevel;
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

    public final RobotCleanAttrParams copy(int cleanTimes, int sweepLevel, int mopLevel, List<Integer> roomList, List<RobotCleanItemParams> cleanItemList, Integer customRuleId) {
        return new RobotCleanAttrParams(cleanTimes, sweepLevel, mopLevel, roomList, cleanItemList, customRuleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RobotCleanAttrParams)) {
            return false;
        }
        RobotCleanAttrParams robotCleanAttrParams = (RobotCleanAttrParams) other;
        return this.cleanTimes == robotCleanAttrParams.cleanTimes && this.sweepLevel == robotCleanAttrParams.sweepLevel && this.mopLevel == robotCleanAttrParams.mopLevel && j.c(this.roomList, robotCleanAttrParams.roomList) && j.c(this.cleanItemList, robotCleanAttrParams.cleanItemList) && j.c(this.customRuleId, robotCleanAttrParams.customRuleId);
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final int getCleanTimes() {
        return this.cleanTimes;
    }

    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    public final int getMopLevel() {
        return this.mopLevel;
    }

    public final List<Integer> getRoomList() {
        return this.roomList;
    }

    public final int getSweepLevel() {
        return this.sweepLevel;
    }

    public int hashCode() {
        int iHashCode = ((((Integer.hashCode(this.cleanTimes) * 31) + Integer.hashCode(this.sweepLevel)) * 31) + Integer.hashCode(this.mopLevel)) * 31;
        List<Integer> list = this.roomList;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num = this.customRuleId;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setCleanTimes(int i11) {
        this.cleanTimes = i11;
    }

    public final void setMopLevel(int i11) {
        this.mopLevel = i11;
    }

    public final void setSweepLevel(int i11) {
        this.sweepLevel = i11;
    }

    public String toString() {
        return "RobotCleanAttrParams(cleanTimes=" + this.cleanTimes + ", sweepLevel=" + this.sweepLevel + ", mopLevel=" + this.mopLevel + ", roomList=" + this.roomList + ", cleanItemList=" + this.cleanItemList + ", customRuleId=" + this.customRuleId + ')';
    }

    public RobotCleanAttrParams(int i11, int i12, int i13, List<Integer> list, List<RobotCleanItemParams> list2, Integer num) {
        this.cleanTimes = i11;
        this.sweepLevel = i12;
        this.mopLevel = i13;
        this.roomList = list;
        this.cleanItemList = list2;
        this.customRuleId = num;
    }

    public /* synthetic */ RobotCleanAttrParams(int i11, int i12, int i13, List list, List list2, Integer num, int i14, f fVar) {
        this((i14 & 1) != 0 ? 1 : i11, (i14 & 2) != 0 ? 2 : i12, (i14 & 4) == 0 ? i13 : 2, (i14 & 8) != 0 ? null : list, (i14 & 16) != 0 ? null : list2, (i14 & 32) != 0 ? null : num);
    }
}
