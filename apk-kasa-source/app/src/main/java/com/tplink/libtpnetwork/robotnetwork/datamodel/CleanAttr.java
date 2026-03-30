package com.tplink.libtpnetwork.robotnetwork.datamodel;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.s;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b#\b\u0087\b\u0018\u0000 L2\u00020\u0001:\u0001LB\u0085\u0001\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u0004\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f\u0012\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f\u0012\u0012\b\u0002\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f\u0012\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\bJ\u0010KJ\u0006\u0010\u0003\u001a\u00020\u0002J\t\u0010\u0005\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0006\u001a\u00020\u0004HÆ\u0003J\t\u0010\u0007\u001a\u00020\u0004HÆ\u0003J\t\u0010\b\u001a\u00020\u0004HÆ\u0003J\u0012\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0012\u0010\u000b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\nJ\u0012\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000fHÆ\u0003J\u0013\u0010\u0012\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000fHÆ\u0003J\u0012\u0010\u0013\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0013\u0010\nJ\u008e\u0001\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0014\u001a\u00020\u00042\b\b\u0002\u0010\u0015\u001a\u00020\u00042\b\b\u0002\u0010\u0016\u001a\u00020\u00042\b\b\u0002\u0010\u0017\u001a\u00020\u00042\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\f2\u0010\b\u0002\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f2\u0012\b\u0002\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f2\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\t\u0010!\u001a\u00020 HÖ\u0001J\t\u0010\"\u001a\u00020\u0004HÖ\u0001J\u0013\u0010%\u001a\u00020\f2\b\u0010$\u001a\u0004\u0018\u00010#HÖ\u0003J\t\u0010&\u001a\u00020\u0004HÖ\u0001J\u0019\u0010+\u001a\u00020*2\u0006\u0010(\u001a\u00020'2\u0006\u0010)\u001a\u00020\u0004HÖ\u0001R\"\u0010\u0014\u001a\u00020\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\"\u0010\u0015\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010,\u001a\u0004\b1\u0010.\"\u0004\b2\u00100R\"\u0010\u0016\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010,\u001a\u0004\b3\u0010.\"\u0004\b4\u00100R\"\u0010\u0017\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0017\u0010,\u001a\u0004\b5\u0010.\"\u0004\b6\u00100R$\u0010\u0018\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u00107\u001a\u0004\b8\u0010\n\"\u0004\b9\u0010:R$\u0010\u0019\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0019\u00107\u001a\u0004\b;\u0010\n\"\u0004\b<\u0010:R$\u0010\u001a\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010=\u001a\u0004\b>\u0010\u000e\"\u0004\b?\u0010@R*\u0010\u001b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001b\u0010A\u001a\u0004\bB\u0010C\"\u0004\bD\u0010ER,\u0010\u001c\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0011\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010A\u001a\u0004\bF\u0010C\"\u0004\bG\u0010ER$\u0010\u001d\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001d\u00107\u001a\u0004\bH\u0010\n\"\u0004\bI\u0010:¨\u0006M"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "Landroid/os/Parcelable;", "Lcom/tplink/iot/cloud/bean/robot/CleanAttr;", "toCloudModel", "", "component1", "component2", "component3", "component4", "component5", "()Ljava/lang/Integer;", "component6", "", "component7", "()Ljava/lang/Boolean;", "", "component8", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "component9", "component10", RobotCleanConfig.CISTERN, "suctionLevel", RobotCleanConfig.SUCTION, "cleanNumber", "cleanMode", "mapId", "cleanOrder", "roomList", "cleanItemList", "customRuleId", "copy", "(IIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "", "toString", "hashCode", "", "other", "equals", "describeContents", "Landroid/os/Parcel;", "parcel", "flags", "Lpf0/j;", "writeToParcel", "I", "getCistern", "()I", "setCistern", "(I)V", "getSuctionLevel", "setSuctionLevel", "getSuction", "setSuction", "getCleanNumber", "setCleanNumber", "Ljava/lang/Integer;", "getCleanMode", "setCleanMode", "(Ljava/lang/Integer;)V", "getMapId", "setMapId", "Ljava/lang/Boolean;", "getCleanOrder", "setCleanOrder", "(Ljava/lang/Boolean;)V", "Ljava/util/List;", "getRoomList", "()Ljava/util/List;", "setRoomList", "(Ljava/util/List;)V", "getCleanItemList", "setCleanItemList", "getCustomRuleId", "setCustomRuleId", "<init>", "(IIIILjava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;)V", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CleanAttr implements Parcelable {
    private int cistern;

    @c("area_list")
    private List<RobotCleanItemParams> cleanItemList;

    @c("clean_mode")
    private Integer cleanMode;

    @c(RobotCleanConfig.CLEAN_NUMBER)
    private int cleanNumber;

    @c("clean_order")
    private Boolean cleanOrder;

    @c("custom_rule_id")
    private Integer customRuleId;

    @c("map_id")
    private Integer mapId;

    @c("room_list")
    private List<Integer> roomList;

    @c(RobotCleanConfig.SUCTION)
    private int suction;

    @c("suction_level")
    private int suctionLevel;

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final Parcelable.Creator<CleanAttr> CREATOR = new Creator();

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006¨\u0006\u0007"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr$Companion;", "", "()V", "createFromCloudModel", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CleanAttr;", "cloudCleanAttr", "Lcom/tplink/iot/cloud/bean/robot/CleanAttr;", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final CleanAttr createFromCloudModel(com.tplink.iot.cloud.bean.robot.CleanAttr cloudCleanAttr) {
            ArrayList arrayList;
            j.h(cloudCleanAttr, "cloudCleanAttr");
            int cistern = cloudCleanAttr.getCistern();
            int suctionLevel = cloudCleanAttr.getSuctionLevel();
            int suction = cloudCleanAttr.getSuction();
            int cleanNumber = cloudCleanAttr.getCleanNumber();
            Integer cleanMode = cloudCleanAttr.getCleanMode();
            Integer mapId = cloudCleanAttr.getMapId();
            Boolean cleanOrder = cloudCleanAttr.getCleanOrder();
            List<Integer> roomList = cloudCleanAttr.getRoomList();
            List<com.tplink.iot.cloud.bean.robot.RobotCleanItemParams> cleanItemList = cloudCleanAttr.getCleanItemList();
            if (cleanItemList != null) {
                List<com.tplink.iot.cloud.bean.robot.RobotCleanItemParams> list = cleanItemList;
                arrayList = new ArrayList(s.s(list, 10));
                for (com.tplink.iot.cloud.bean.robot.RobotCleanItemParams robotCleanItemParams : list) {
                    arrayList.add(robotCleanItemParams != null ? RobotCleanItemParams.INSTANCE.createFromCloudModel(robotCleanItemParams) : null);
                }
            } else {
                arrayList = null;
            }
            return new CleanAttr(cistern, suctionLevel, suction, cleanNumber, cleanMode, mapId, cleanOrder, roomList, arrayList, cloudCleanAttr.getCustomRuleId());
        }

        private Companion() {
        }
    }

    /* JADX INFO: compiled from: DataModel.kt */
    @Metadata(k = 3, mv = {1, 7, 1}, xi = 48)
    public static final class Creator implements Parcelable.Creator<CleanAttr> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanAttr createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            ArrayList arrayList2;
            j.h(parcel, "parcel");
            int i11 = parcel.readInt();
            int i12 = parcel.readInt();
            int i13 = parcel.readInt();
            int i14 = parcel.readInt();
            Integer numValueOf = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Integer numValueOf2 = parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt());
            Boolean boolValueOf = parcel.readInt() == 0 ? null : Boolean.valueOf(parcel.readInt() != 0);
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i15 = parcel.readInt();
                ArrayList arrayList3 = new ArrayList(i15);
                for (int i16 = 0; i16 != i15; i16++) {
                    arrayList3.add(Integer.valueOf(parcel.readInt()));
                }
                arrayList = arrayList3;
            }
            if (parcel.readInt() == 0) {
                arrayList2 = null;
            } else {
                int i17 = parcel.readInt();
                ArrayList arrayList4 = new ArrayList(i17);
                for (int i18 = 0; i18 != i17; i18++) {
                    arrayList4.add(parcel.readInt() == 0 ? null : RobotCleanItemParams.CREATOR.createFromParcel(parcel));
                }
                arrayList2 = arrayList4;
            }
            return new CleanAttr(i11, i12, i13, i14, numValueOf, numValueOf2, boolValueOf, arrayList, arrayList2, parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CleanAttr[] newArray(int i11) {
            return new CleanAttr[i11];
        }
    }

    public CleanAttr() {
        this(0, 0, 0, 0, null, null, null, null, null, null, 1023, null);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getCistern() {
        return this.cistern;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Integer getCustomRuleId() {
        return this.customRuleId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSuctionLevel() {
        return this.suctionLevel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getSuction() {
        return this.suction;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getCleanNumber() {
        return this.cleanNumber;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final Boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final List<Integer> component8() {
        return this.roomList;
    }

    public final List<RobotCleanItemParams> component9() {
        return this.cleanItemList;
    }

    public final CleanAttr copy(int cistern, int suctionLevel, int suction, int cleanNumber, Integer cleanMode, Integer mapId, Boolean cleanOrder, List<Integer> roomList, List<RobotCleanItemParams> cleanItemList, Integer customRuleId) {
        return new CleanAttr(cistern, suctionLevel, suction, cleanNumber, cleanMode, mapId, cleanOrder, roomList, cleanItemList, customRuleId);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CleanAttr)) {
            return false;
        }
        CleanAttr cleanAttr = (CleanAttr) other;
        return this.cistern == cleanAttr.cistern && this.suctionLevel == cleanAttr.suctionLevel && this.suction == cleanAttr.suction && this.cleanNumber == cleanAttr.cleanNumber && j.c(this.cleanMode, cleanAttr.cleanMode) && j.c(this.mapId, cleanAttr.mapId) && j.c(this.cleanOrder, cleanAttr.cleanOrder) && j.c(this.roomList, cleanAttr.roomList) && j.c(this.cleanItemList, cleanAttr.cleanItemList) && j.c(this.customRuleId, cleanAttr.customRuleId);
    }

    public final int getCistern() {
        return this.cistern;
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final Integer getCleanMode() {
        return this.cleanMode;
    }

    public final int getCleanNumber() {
        return this.cleanNumber;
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

    public final int getSuction() {
        return this.suction;
    }

    public final int getSuctionLevel() {
        return this.suctionLevel;
    }

    public int hashCode() {
        int iHashCode = ((((((Integer.hashCode(this.cistern) * 31) + Integer.hashCode(this.suctionLevel)) * 31) + Integer.hashCode(this.suction)) * 31) + Integer.hashCode(this.cleanNumber)) * 31;
        Integer num = this.cleanMode;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.mapId;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.cleanOrder;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<Integer> list = this.roomList;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Integer num3 = this.customRuleId;
        return iHashCode6 + (num3 != null ? num3.hashCode() : 0);
    }

    public final void setCistern(int i11) {
        this.cistern = i11;
    }

    public final void setCleanItemList(List<RobotCleanItemParams> list) {
        this.cleanItemList = list;
    }

    public final void setCleanMode(Integer num) {
        this.cleanMode = num;
    }

    public final void setCleanNumber(int i11) {
        this.cleanNumber = i11;
    }

    public final void setCleanOrder(Boolean bool) {
        this.cleanOrder = bool;
    }

    public final void setCustomRuleId(Integer num) {
        this.customRuleId = num;
    }

    public final void setMapId(Integer num) {
        this.mapId = num;
    }

    public final void setRoomList(List<Integer> list) {
        this.roomList = list;
    }

    public final void setSuction(int i11) {
        this.suction = i11;
    }

    public final void setSuctionLevel(int i11) {
        this.suctionLevel = i11;
    }

    public final com.tplink.iot.cloud.bean.robot.CleanAttr toCloudModel() {
        int i11 = this.cistern;
        int i12 = this.suctionLevel;
        int i13 = this.suction;
        int i14 = this.cleanNumber;
        Integer num = this.cleanMode;
        Integer num2 = this.mapId;
        Boolean bool = this.cleanOrder;
        List<Integer> list = this.roomList;
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        ArrayList arrayList = null;
        if (list2 != null) {
            List<RobotCleanItemParams> list3 = list2;
            ArrayList arrayList2 = new ArrayList(s.s(list3, 10));
            for (RobotCleanItemParams robotCleanItemParams : list3) {
                arrayList2.add(robotCleanItemParams != null ? robotCleanItemParams.toCloudModel() : null);
            }
            arrayList = arrayList2;
        }
        return new com.tplink.iot.cloud.bean.robot.CleanAttr(i11, i12, i13, i14, num, num2, bool, list, arrayList, this.customRuleId);
    }

    public String toString() {
        return "CleanAttr(cistern=" + this.cistern + ", suctionLevel=" + this.suctionLevel + ", suction=" + this.suction + ", cleanNumber=" + this.cleanNumber + ", cleanMode=" + this.cleanMode + ", mapId=" + this.mapId + ", cleanOrder=" + this.cleanOrder + ", roomList=" + this.roomList + ", cleanItemList=" + this.cleanItemList + ", customRuleId=" + this.customRuleId + ')';
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel out, int i11) {
        j.h(out, "out");
        out.writeInt(this.cistern);
        out.writeInt(this.suctionLevel);
        out.writeInt(this.suction);
        out.writeInt(this.cleanNumber);
        Integer num = this.cleanMode;
        if (num == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num.intValue());
        }
        Integer num2 = this.mapId;
        if (num2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num2.intValue());
        }
        Boolean bool = this.cleanOrder;
        if (bool == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(bool.booleanValue() ? 1 : 0);
        }
        List<Integer> list = this.roomList;
        if (list == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list.size());
            Iterator<Integer> it = list.iterator();
            while (it.hasNext()) {
                out.writeInt(it.next().intValue());
            }
        }
        List<RobotCleanItemParams> list2 = this.cleanItemList;
        if (list2 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(list2.size());
            for (RobotCleanItemParams robotCleanItemParams : list2) {
                if (robotCleanItemParams == null) {
                    out.writeInt(0);
                } else {
                    out.writeInt(1);
                    robotCleanItemParams.writeToParcel(out, i11);
                }
            }
        }
        Integer num3 = this.customRuleId;
        if (num3 == null) {
            out.writeInt(0);
        } else {
            out.writeInt(1);
            out.writeInt(num3.intValue());
        }
    }

    public CleanAttr(int i11, int i12, int i13, int i14, Integer num, Integer num2, Boolean bool, List<Integer> list, List<RobotCleanItemParams> list2, Integer num3) {
        this.cistern = i11;
        this.suctionLevel = i12;
        this.suction = i13;
        this.cleanNumber = i14;
        this.cleanMode = num;
        this.mapId = num2;
        this.cleanOrder = bool;
        this.roomList = list;
        this.cleanItemList = list2;
        this.customRuleId = num3;
    }

    public /* synthetic */ CleanAttr(int i11, int i12, int i13, int i14, Integer num, Integer num2, Boolean bool, List list, List list2, Integer num3, int i15, f fVar) {
        this((i15 & 1) != 0 ? 2 : i11, (i15 & 2) != 0 ? 2 : i12, (i15 & 4) == 0 ? i13 : 2, (i15 & 8) != 0 ? 1 : i14, (i15 & 16) != 0 ? 0 : num, (i15 & 32) != 0 ? null : num2, (i15 & 64) != 0 ? Boolean.FALSE : bool, (i15 & 128) != 0 ? null : list, (i15 & 256) != 0 ? null : list2, (i15 & 512) == 0 ? num3 : null);
    }
}
