package com.tplink.libtpnetwork.robotnetwork.datamodel;

import ac0.a;
import com.tplinkra.iot.devices.smartplug.AbstractSmartPlug;
import io.netty.handler.codec.rtsp.RtspHeaders;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(B-\u0012\u0006\u0010\r\u001a\u00020\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b&\u0010'J\u000b\u0010\u0003\u001a\u0004\u0018\u00010\u0002HÂ\u0003J\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002J\t\u0010\t\u001a\u00020\bHÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0002HÆ\u0003J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ>\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\r\u001a\u00020\b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\t\u0010\u0013\u001a\u00020\u0002HÖ\u0001J\t\u0010\u0014\u001a\u00020\bHÖ\u0001J\u0013\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\"\u0010\r\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\r\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001cR\u0018\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0002@\u0002X\u0083\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u001dR$\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000f\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R$\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\"\u001a\u0004\b#\u0010\f\"\u0004\b$\u0010%¨\u0006)"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "", "", "component2", "getRuleName", "ruleName", "Lpf0/j;", "setRuleName", "", "component1", "component3", "component4", "()Ljava/lang/Integer;", "id", "mRuleName", RtspHeaders.Values.MODE, "mapId", "copy", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleInfo;", "toString", "hashCode", "other", "", "equals", "I", "getId", "()I", "setId", "(I)V", "Ljava/lang/String;", AbstractSmartPlug.getMode, "()Ljava/lang/String;", AbstractSmartPlug.setMode, "(Ljava/lang/String;)V", "Ljava/lang/Integer;", "getMapId", "setMapId", "(Ljava/lang/Integer;)V", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/Integer;)V", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class CustomCleanRuleInfo {
    public static final String CUSTOM_CLEAN_MODE_AREA = "area";
    public static final String CUSTOM_CLEAN_MODE_ROOM = "room";

    @c("rule_id")
    private int id;

    @c("rule_name")
    private String mRuleName;

    @c("map_id")
    private Integer mapId;

    @c(RtspHeaders.Values.MODE)
    private String mode;

    public CustomCleanRuleInfo(int i11, String str, String str2, Integer num) {
        this.id = i11;
        this.mRuleName = str;
        this.mode = str2;
        this.mapId = num;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    private final String getMRuleName() {
        return this.mRuleName;
    }

    public static /* synthetic */ CustomCleanRuleInfo copy$default(CustomCleanRuleInfo customCleanRuleInfo, int i11, String str, String str2, Integer num, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = customCleanRuleInfo.id;
        }
        if ((i12 & 2) != 0) {
            str = customCleanRuleInfo.mRuleName;
        }
        if ((i12 & 4) != 0) {
            str2 = customCleanRuleInfo.mode;
        }
        if ((i12 & 8) != 0) {
            num = customCleanRuleInfo.mapId;
        }
        return customCleanRuleInfo.copy(i11, str, str2, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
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

    public final CustomCleanRuleInfo copy(int id2, String mRuleName, String mode, Integer mapId) {
        return new CustomCleanRuleInfo(id2, mRuleName, mode, mapId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomCleanRuleInfo)) {
            return false;
        }
        CustomCleanRuleInfo customCleanRuleInfo = (CustomCleanRuleInfo) other;
        return this.id == customCleanRuleInfo.id && j.c(this.mRuleName, customCleanRuleInfo.mRuleName) && j.c(this.mode, customCleanRuleInfo.mode) && j.c(this.mapId, customCleanRuleInfo.mapId);
    }

    public final int getId() {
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
        int iHashCode = Integer.hashCode(this.id) * 31;
        String str = this.mRuleName;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.mode;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num = this.mapId;
        return iHashCode3 + (num != null ? num.hashCode() : 0);
    }

    public final void setId(int i11) {
        this.id = i11;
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
        return "CustomCleanRuleInfo(id=" + this.id + ", mRuleName=" + this.mRuleName + ", mode=" + this.mode + ", mapId=" + this.mapId + ')';
    }
}
