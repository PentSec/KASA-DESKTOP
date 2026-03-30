package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B[\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b\u0012\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\b\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0013J\u0011\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\bHÆ\u0003J\u0013\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\bHÆ\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u0010Jd\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b2\u0012\b\u0002\u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0002\u0010\u001fJ\u0013\u0010 \u001a\u00020\u00062\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020\u0003HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R \u0010\t\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013R\u001a\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0016\u0010\u0010R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e¨\u0006%"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;", "", "cleanMode", "", "mapId", "cleanOrder", "", "roomList", "", "cleanItemList", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "customRuleId", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "getCleanItemList", "()Ljava/util/List;", "getCleanMode", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getCleanOrder", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getCustomRuleId", "getMapId", "getRoomList", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/SmartActionCleanAttr;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SmartActionCleanAttr {

    @c("area_list")
    private final List<RobotCleanItemParams> cleanItemList;

    @c("clean_mode")
    private final Integer cleanMode;

    @c("clean_order")
    private final Boolean cleanOrder;

    @c("custom_rule_id")
    private final Integer customRuleId;

    @c("map_id")
    private final Integer mapId;

    @c("room_list")
    private final List<Integer> roomList;

    public SmartActionCleanAttr() {
        this(null, null, null, null, null, null, 63, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmartActionCleanAttr copy$default(SmartActionCleanAttr smartActionCleanAttr, Integer num, Integer num2, Boolean bool, List list, List list2, Integer num3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = smartActionCleanAttr.cleanMode;
        }
        if ((i11 & 2) != 0) {
            num2 = smartActionCleanAttr.mapId;
        }
        Integer num4 = num2;
        if ((i11 & 4) != 0) {
            bool = smartActionCleanAttr.cleanOrder;
        }
        Boolean bool2 = bool;
        if ((i11 & 8) != 0) {
            list = smartActionCleanAttr.roomList;
        }
        List list3 = list;
        if ((i11 & 16) != 0) {
            list2 = smartActionCleanAttr.cleanItemList;
        }
        List list4 = list2;
        if ((i11 & 32) != 0) {
            num3 = smartActionCleanAttr.customRuleId;
        }
        return smartActionCleanAttr.copy(num, num4, bool2, list3, list4, num3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getCleanOrder() {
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

    public final SmartActionCleanAttr copy(Integer cleanMode, Integer mapId, Boolean cleanOrder, List<Integer> roomList, List<RobotCleanItemParams> cleanItemList, Integer customRuleId) {
        return new SmartActionCleanAttr(cleanMode, mapId, cleanOrder, roomList, cleanItemList, customRuleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartActionCleanAttr)) {
            return false;
        }
        SmartActionCleanAttr smartActionCleanAttr = (SmartActionCleanAttr) other;
        return j.c(this.cleanMode, smartActionCleanAttr.cleanMode) && j.c(this.mapId, smartActionCleanAttr.mapId) && j.c(this.cleanOrder, smartActionCleanAttr.cleanOrder) && j.c(this.roomList, smartActionCleanAttr.roomList) && j.c(this.cleanItemList, smartActionCleanAttr.cleanItemList) && j.c(this.customRuleId, smartActionCleanAttr.customRuleId);
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    public final Boolean getCleanOrder() {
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

    public int hashCode() {
        Integer num = this.cleanMode;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.mapId;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.cleanOrder;
        int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Integer> list = this.roomList;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.customRuleId;
        return iHashCode5 + (num3 != null ? num3.hashCode() : 0);
    }

    public String toString() {
        return "SmartActionCleanAttr(cleanMode=" + this.cleanMode + ", mapId=" + this.mapId + ", cleanOrder=" + this.cleanOrder + ", roomList=" + this.roomList + ", cleanItemList=" + this.cleanItemList + ", customRuleId=" + this.customRuleId + ')';
    }

    public SmartActionCleanAttr(Integer num, Integer num2, Boolean bool, List<Integer> list, List<RobotCleanItemParams> list2, Integer num3) {
        this.cleanMode = num;
        this.mapId = num2;
        this.cleanOrder = bool;
        this.roomList = list;
        this.cleanItemList = list2;
        this.customRuleId = num3;
    }

    public /* synthetic */ SmartActionCleanAttr(Integer num, Integer num2, Boolean bool, List list, List list2, Integer num3, int i11, f fVar) {
        this((i11 & 1) != 0 ? 0 : num, (i11 & 2) != 0 ? null : num2, (i11 & 4) != 0 ? Boolean.FALSE : bool, (i11 & 8) != 0 ? null : list, (i11 & 16) != 0 ? null : list2, (i11 & 32) == 0 ? num3 : null);
    }
}
