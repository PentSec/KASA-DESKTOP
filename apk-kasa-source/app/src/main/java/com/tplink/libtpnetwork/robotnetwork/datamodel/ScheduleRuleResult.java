package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007¨\u0006\u0012"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRuleResult;", "", "id", "", "conflictId", "(Ljava/lang/String;Ljava/lang/String;)V", "getConflictId", "()Ljava/lang/String;", "getId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ScheduleRuleResult {

    @c("conflict_id")
    private final String conflictId;
    private final String id;

    public ScheduleRuleResult(String str, String str2) {
        this.id = str;
        this.conflictId = str2;
    }

    public static /* synthetic */ ScheduleRuleResult copy$default(ScheduleRuleResult scheduleRuleResult, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = scheduleRuleResult.id;
        }
        if ((i11 & 2) != 0) {
            str2 = scheduleRuleResult.conflictId;
        }
        return scheduleRuleResult.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getConflictId() {
        return this.conflictId;
    }

    public final ScheduleRuleResult copy(String id2, String conflictId) {
        return new ScheduleRuleResult(id2, conflictId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ScheduleRuleResult)) {
            return false;
        }
        ScheduleRuleResult scheduleRuleResult = (ScheduleRuleResult) other;
        return j.c(this.id, scheduleRuleResult.id) && j.c(this.conflictId, scheduleRuleResult.conflictId);
    }

    public final String getConflictId() {
        return this.conflictId;
    }

    public final String getId() {
        return this.id;
    }

    public int hashCode() {
        String str = this.id;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.conflictId;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ScheduleRuleResult(id=" + this.id + ", conflictId=" + this.conflictId + ')';
    }
}
