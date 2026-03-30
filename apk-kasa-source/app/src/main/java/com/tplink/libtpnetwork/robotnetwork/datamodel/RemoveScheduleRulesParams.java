package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RemoveScheduleRulesParams;", "", "removeAll", "", "ruleList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/RemoveIdParams;", "(ZLjava/util/List;)V", "getRemoveAll", "()Z", "getRuleList", "()Ljava/util/List;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class RemoveScheduleRulesParams {

    @c("remove_all")
    private final boolean removeAll;

    @c("rule_list")
    private final List<RemoveIdParams> ruleList;

    public RemoveScheduleRulesParams(boolean z11, List<RemoveIdParams> ruleList) {
        j.h(ruleList, "ruleList");
        this.removeAll = z11;
        this.ruleList = ruleList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RemoveScheduleRulesParams copy$default(RemoveScheduleRulesParams removeScheduleRulesParams, boolean z11, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            z11 = removeScheduleRulesParams.removeAll;
        }
        if ((i11 & 2) != 0) {
            list = removeScheduleRulesParams.ruleList;
        }
        return removeScheduleRulesParams.copy(z11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getRemoveAll() {
        return this.removeAll;
    }

    public final List<RemoveIdParams> component2() {
        return this.ruleList;
    }

    public final RemoveScheduleRulesParams copy(boolean removeAll, List<RemoveIdParams> ruleList) {
        j.h(ruleList, "ruleList");
        return new RemoveScheduleRulesParams(removeAll, ruleList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RemoveScheduleRulesParams)) {
            return false;
        }
        RemoveScheduleRulesParams removeScheduleRulesParams = (RemoveScheduleRulesParams) other;
        return this.removeAll == removeScheduleRulesParams.removeAll && j.c(this.ruleList, removeScheduleRulesParams.ruleList);
    }

    public final boolean getRemoveAll() {
        return this.removeAll;
    }

    public final List<RemoveIdParams> getRuleList() {
        return this.ruleList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v4 */
    /* JADX WARN: Type inference failed for: r0v5 */
    public int hashCode() {
        boolean z11 = this.removeAll;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (r02 * 31) + this.ruleList.hashCode();
    }

    public String toString() {
        return "RemoveScheduleRulesParams(removeAll=" + this.removeAll + ", ruleList=" + this.ruleList + ')';
    }

    public /* synthetic */ RemoveScheduleRulesParams(boolean z11, List list, int i11, f fVar) {
        this((i11 & 1) != 0 ? true : z11, list);
    }
}
