package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: DoorBellModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\bJ\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HubRingPlan;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "schedule", "", "(ZLjava/lang/String;)V", "ringPlan", "(Ljava/lang/String;Ljava/lang/String;)V", "getEnabled", "()Ljava/lang/String;", "getRingPlan", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HubRingPlan {

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private final String enabled;

    @z3.c("ring_plan_1")
    private final String ringPlan;

    public HubRingPlan(String str, String str2) {
        this.enabled = str;
        this.ringPlan = str2;
    }

    public static /* synthetic */ HubRingPlan copy$default(HubRingPlan hubRingPlan, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = hubRingPlan.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = hubRingPlan.ringPlan;
        }
        return hubRingPlan.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getRingPlan() {
        return this.ringPlan;
    }

    public final HubRingPlan copy(String enabled, String ringPlan) {
        return new HubRingPlan(enabled, ringPlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HubRingPlan)) {
            return false;
        }
        HubRingPlan hubRingPlan = (HubRingPlan) other;
        return j.c(this.enabled, hubRingPlan.enabled) && j.c(this.ringPlan, hubRingPlan.ringPlan);
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getRingPlan() {
        return this.ringPlan;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.ringPlan;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "HubRingPlan(enabled=" + this.enabled + ", ringPlan=" + this.ringPlan + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HubRingPlan(boolean z11, String schedule) {
        this(z11 ? "on" : "off", schedule);
        j.h(schedule, "schedule");
    }
}
