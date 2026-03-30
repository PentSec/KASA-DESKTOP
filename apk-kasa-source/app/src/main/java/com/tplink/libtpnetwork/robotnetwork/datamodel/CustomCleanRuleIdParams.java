package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CustomCleanRuleIdParams;", "", "mapId", "", "ruleId", "(II)V", "getMapId", "()I", "setMapId", "(I)V", "getRuleId", "setRuleId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CustomCleanRuleIdParams {

    @c("map_id")
    private int mapId;

    @c("rule_id")
    private int ruleId;

    public CustomCleanRuleIdParams(int i11, int i12) {
        this.mapId = i11;
        this.ruleId = i12;
    }

    public static /* synthetic */ CustomCleanRuleIdParams copy$default(CustomCleanRuleIdParams customCleanRuleIdParams, int i11, int i12, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = customCleanRuleIdParams.mapId;
        }
        if ((i13 & 2) != 0) {
            i12 = customCleanRuleIdParams.ruleId;
        }
        return customCleanRuleIdParams.copy(i11, i12);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getMapId() {
        return this.mapId;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getRuleId() {
        return this.ruleId;
    }

    public final CustomCleanRuleIdParams copy(int mapId, int ruleId) {
        return new CustomCleanRuleIdParams(mapId, ruleId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CustomCleanRuleIdParams)) {
            return false;
        }
        CustomCleanRuleIdParams customCleanRuleIdParams = (CustomCleanRuleIdParams) other;
        return this.mapId == customCleanRuleIdParams.mapId && this.ruleId == customCleanRuleIdParams.ruleId;
    }

    public final int getMapId() {
        return this.mapId;
    }

    public final int getRuleId() {
        return this.ruleId;
    }

    public int hashCode() {
        return (Integer.hashCode(this.mapId) * 31) + Integer.hashCode(this.ruleId);
    }

    public final void setMapId(int i11) {
        this.mapId = i11;
    }

    public final void setRuleId(int i11) {
        this.ruleId = i11;
    }

    public String toString() {
        return "CustomCleanRuleIdParams(mapId=" + this.mapId + ", ruleId=" + this.ruleId + ')';
    }
}
