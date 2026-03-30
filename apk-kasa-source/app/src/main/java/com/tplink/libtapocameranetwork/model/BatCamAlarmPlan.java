package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatCamAlarmPlan;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "alarmPlan", "(Ljava/lang/String;Ljava/lang/String;)V", "getAlarmPlan", "()Ljava/lang/String;", "setAlarmPlan", "(Ljava/lang/String;)V", "getEnabled", "setEnabled", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatCamAlarmPlan {

    @z3.c("alarm_plan")
    private String alarmPlan;
    private String enabled;

    public BatCamAlarmPlan(String str, String str2) {
        this.enabled = str;
        this.alarmPlan = str2;
    }

    public static /* synthetic */ BatCamAlarmPlan copy$default(BatCamAlarmPlan batCamAlarmPlan, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = batCamAlarmPlan.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = batCamAlarmPlan.alarmPlan;
        }
        return batCamAlarmPlan.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAlarmPlan() {
        return this.alarmPlan;
    }

    public final BatCamAlarmPlan copy(String enabled, String alarmPlan) {
        return new BatCamAlarmPlan(enabled, alarmPlan);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatCamAlarmPlan)) {
            return false;
        }
        BatCamAlarmPlan batCamAlarmPlan = (BatCamAlarmPlan) other;
        return j.c(this.enabled, batCamAlarmPlan.enabled) && j.c(this.alarmPlan, batCamAlarmPlan.alarmPlan);
    }

    public final String getAlarmPlan() {
        return this.alarmPlan;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.alarmPlan;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAlarmPlan(String str) {
        this.alarmPlan = str;
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public String toString() {
        return "BatCamAlarmPlan(enabled=" + this.enabled + ", alarmPlan=" + this.alarmPlan + ')';
    }
}
