package com.tplink.libtpnetwork.robotnetwork.datamodel;

import ac0.a;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\"\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r\u0012\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010¢\u0006\u0004\b1\u00102J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÂ\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\u0012\u0010\t\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\f\u0010\nJ\u0012\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0011\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0003J^\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\r2\u0010\b\u0002\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u0010HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u001b\u001a\u00020\u0002HÖ\u0001J\t\u0010\u001c\u001a\u00020\bHÖ\u0001J\u0013\u0010\u001e\u001a\u00020\r2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003R$\u0010\u0013\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u001f\u001a\u0004\b \u0010\n\"\u0004\b!\u0010\"R\u0018\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010#R$\u0010\u0015\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0015\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R$\u0010\u0016\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u001f\u001a\u0004\b(\u0010\n\"\u0004\b)\u0010\"R\u001c\u0010\u0017\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0017\u0010*\u001a\u0004\b+\u0010\u000fR*\u0010\u0018\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0018\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100¨\u00063"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "", "", "component2", "getRuleName", "ruleName", "Lpf0/j;", "setRuleName", "", "component1", "()Ljava/lang/Integer;", "component3", "component4", "", "component5", "()Ljava/lang/Boolean;", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RobotCleanItemParams;", "component6", "id", "mRuleName", RtspHeaders.Values.MODE, "mapId", "cleanOrder", "cleanItemList", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleData;", "toString", "hashCode", "other", "equals", "Ljava/lang/Integer;", "getId", "setId", "(Ljava/lang/Integer;)V", "Ljava/lang/String;", AbstractSmartPlug.getMode, "()Ljava/lang/String;", AbstractSmartPlug.setMode, "(Ljava/lang/String;)V", "getMapId", "setMapId", "Ljava/lang/Boolean;", "getCleanOrder", "Ljava/util/List;", "getCleanItemList", "()Ljava/util/List;", "setCleanItemList", "(Ljava/util/List;)V", "<init>", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Boolean;Ljava/util/List;)V", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CustomCleanRuleData {

    @c("area_list")
    private List<RobotCleanItemParams> cleanItemList;

    @c("clean_order")
    private final Boolean cleanOrder;

    @c("rule_id")
    private Integer id;

    @c("rule_name")
    private String mRuleName;

    @c("map_id")
    private Integer mapId;

    @c(RtspHeaders.Values.MODE)
    private String mode;

    public CustomCleanRuleData(Integer num, String str, String str2, Integer num2, Boolean bool, List<RobotCleanItemParams> list) {
        this.id = num;
        this.mRuleName = str;
        this.mode = str2;
        this.mapId = num2;
        this.cleanOrder = bool;
        this.cleanItemList = list;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getMRuleName() {
        return this.mRuleName;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CustomCleanRuleData copy$default(CustomCleanRuleData customCleanRuleData, Integer num, String str, String str2, Integer num2, Boolean bool, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = customCleanRuleData.id;
        }
        if ((i11 & 2) != 0) {
            str = customCleanRuleData.mRuleName;
        }
        String str3 = str;
        if ((i11 & 4) != 0) {
            str2 = customCleanRuleData.mode;
        }
        String str4 = str2;
        if ((i11 & 8) != 0) {
            num2 = customCleanRuleData.mapId;
        }
        Integer num3 = num2;
        if ((i11 & 16) != 0) {
            bool = customCleanRuleData.cleanOrder;
        }
        Boolean bool2 = bool;
        if ((i11 & 32) != 0) {
            list = customCleanRuleData.cleanItemList;
        }
        return customCleanRuleData.copy(num, str3, str4, num3, bool2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getMode() {
        return this.mode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final List<RobotCleanItemParams> component6() {
        return this.cleanItemList;
    }

    public final CustomCleanRuleData copy(Integer id2, String mRuleName, String mode, Integer mapId, Boolean cleanOrder, List<RobotCleanItemParams> cleanItemList) {
        return new CustomCleanRuleData(id2, mRuleName, mode, mapId, cleanOrder, cleanItemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomCleanRuleData)) {
            return false;
        }
        CustomCleanRuleData customCleanRuleData = (CustomCleanRuleData) other;
        return j.c(this.id, customCleanRuleData.id) && j.c(this.mRuleName, customCleanRuleData.mRuleName) && j.c(this.mode, customCleanRuleData.mode) && j.c(this.mapId, customCleanRuleData.mapId) && j.c(this.cleanOrder, customCleanRuleData.cleanOrder) && j.c(this.cleanItemList, customCleanRuleData.cleanItemList);
    }

    public final List<RobotCleanItemParams> getCleanItemList() {
        return this.cleanItemList;
    }

    public final Boolean getCleanOrder() {
        return this.cleanOrder;
    }

    public final Integer getId() {
        return this.id;
    }

    public final Integer getMapId() {
        return this.mapId;
    }

    public final String getMode() {
        return this.mode;
    }

    public final String getRuleName() {
        String str = this.mRuleName;
        if (str != null) {
            return a.a(str);
        }
        return null;
    }

    public int hashCode() {
        Integer num = this.id;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.mRuleName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.mapId;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.cleanOrder;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<RobotCleanItemParams> list = this.cleanItemList;
        return iHashCode5 + (list != null ? list.hashCode() : 0);
    }

    public final void setCleanItemList(List<RobotCleanItemParams> list) {
        this.cleanItemList = list;
    }

    public final void setId(Integer num) {
        this.id = num;
    }

    public final void setMapId(Integer num) {
        this.mapId = num;
    }

    public final void setMode(String str) {
        this.mode = str;
    }

    public final void setRuleName(String str) {
        this.mRuleName = str != null ? a.c(str) : null;
    }

    public String toString() {
        return "CustomCleanRuleData(id=" + this.id + ", mRuleName=" + this.mRuleName + ", mode=" + this.mode + ", mapId=" + this.mapId + ", cleanOrder=" + this.cleanOrder + ", cleanItemList=" + this.cleanItemList + ')';
    }

    public /* synthetic */ CustomCleanRuleData(Integer num, String str, String str2, Integer num2, Boolean bool, List list, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : num, (i11 & 2) != 0 ? null : str, (i11 & 4) != 0 ? "room" : str2, num2, (i11 & 16) != 0 ? Boolean.TRUE : bool, (i11 & 32) != 0 ? null : list);
    }
}
