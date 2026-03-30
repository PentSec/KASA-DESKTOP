package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpcommonstream.stream.control.common.PreviewAudio;
import com.tplinkra.iot.devices.camera.AbstractCamera;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B;\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0005HÆ\u0003J\u000f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0003JA\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u00052\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u00032\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0005HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u001c\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\u0004\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0016\u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/GetScheduleRulesResult;", "", PreviewAudio.AUDIO_ENABLE, "", "scheduleRuleMaxCount", "", "startIndex", "sum", "ruleList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/ScheduleRule;", "(ZIIILjava/util/List;)V", AbstractCamera.getEnable, "()Z", "getRuleList", "()Ljava/util/List;", "getScheduleRuleMaxCount", "()I", "getStartIndex", "getSum", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class GetScheduleRulesResult {
    private final boolean enable;

    @c("rule_list")
    private final List<ScheduleRule> ruleList;

    @c("schedule_rule_max_count")
    private final int scheduleRuleMaxCount;

    @c("start_index")
    private final int startIndex;
    private final int sum;

    public GetScheduleRulesResult(boolean z11, int i11, int i12, int i13, List<ScheduleRule> ruleList) {
        j.h(ruleList, "ruleList");
        this.enable = z11;
        this.scheduleRuleMaxCount = i11;
        this.startIndex = i12;
        this.sum = i13;
        this.ruleList = ruleList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GetScheduleRulesResult copy$default(GetScheduleRulesResult getScheduleRulesResult, boolean z11, int i11, int i12, int i13, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z11 = getScheduleRulesResult.enable;
        }
        if ((i14 & 2) != 0) {
            i11 = getScheduleRulesResult.scheduleRuleMaxCount;
        }
        int i15 = i11;
        if ((i14 & 4) != 0) {
            i12 = getScheduleRulesResult.startIndex;
        }
        int i16 = i12;
        if ((i14 & 8) != 0) {
            i13 = getScheduleRulesResult.sum;
        }
        int i17 = i13;
        if ((i14 & 16) != 0) {
            list = getScheduleRulesResult.ruleList;
        }
        return getScheduleRulesResult.copy(z11, i15, i16, i17, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final boolean getEnable() {
        return this.enable;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getScheduleRuleMaxCount() {
        return this.scheduleRuleMaxCount;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final List<ScheduleRule> component5() {
        return this.ruleList;
    }

    public final GetScheduleRulesResult copy(boolean enable, int scheduleRuleMaxCount, int startIndex, int sum, List<ScheduleRule> ruleList) {
        j.h(ruleList, "ruleList");
        return new GetScheduleRulesResult(enable, scheduleRuleMaxCount, startIndex, sum, ruleList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GetScheduleRulesResult)) {
            return false;
        }
        GetScheduleRulesResult getScheduleRulesResult = (GetScheduleRulesResult) other;
        return this.enable == getScheduleRulesResult.enable && this.scheduleRuleMaxCount == getScheduleRulesResult.scheduleRuleMaxCount && this.startIndex == getScheduleRulesResult.startIndex && this.sum == getScheduleRulesResult.sum && j.c(this.ruleList, getScheduleRulesResult.ruleList);
    }

    public final boolean getEnable() {
        return this.enable;
    }

    public final List<ScheduleRule> getRuleList() {
        return this.ruleList;
    }

    public final int getScheduleRuleMaxCount() {
        return this.scheduleRuleMaxCount;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final int getSum() {
        return this.sum;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v10 */
    /* JADX WARN: Type inference failed for: r0v11 */
    public int hashCode() {
        boolean z11 = this.enable;
        ?? r02 = z11;
        if (z11) {
            r02 = 1;
        }
        return (((((((r02 * 31) + Integer.hashCode(this.scheduleRuleMaxCount)) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.sum)) * 31) + this.ruleList.hashCode();
    }

    public String toString() {
        return "GetScheduleRulesResult(enable=" + this.enable + ", scheduleRuleMaxCount=" + this.scheduleRuleMaxCount + ", startIndex=" + this.startIndex + ", sum=" + this.sum + ", ruleList=" + this.ruleList + ')';
    }

    public /* synthetic */ GetScheduleRulesResult(boolean z11, int i11, int i12, int i13, List list, int i14, f fVar) {
        this((i14 & 1) != 0 ? true : z11, (i14 & 2) != 0 ? 0 : i11, (i14 & 4) != 0 ? 0 : i12, (i14 & 8) != 0 ? 1 : i13, list);
    }
}
