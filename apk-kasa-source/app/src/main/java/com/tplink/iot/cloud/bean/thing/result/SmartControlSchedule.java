package com.tplink.iot.cloud.bean.thing.result;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/SmartControlSchedule;", "Ljava/io/Serializable;", "info", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "rules", "Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "(Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;)V", "getInfo", "()Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;", "setInfo", "(Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleInfo;)V", "getRules", "()Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "setRules", "(Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;)V", "component1", "component2", "copy", "equals", "", "other", "", "hashCode", "", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SmartControlSchedule implements Serializable {
    private SmartControlScheduleInfo info;
    private SmartControlScheduleRules rules;

    public SmartControlSchedule(SmartControlScheduleInfo smartControlScheduleInfo, SmartControlScheduleRules smartControlScheduleRules) {
        this.info = smartControlScheduleInfo;
        this.rules = smartControlScheduleRules;
    }

    public static /* synthetic */ SmartControlSchedule copy$default(SmartControlSchedule smartControlSchedule, SmartControlScheduleInfo smartControlScheduleInfo, SmartControlScheduleRules smartControlScheduleRules, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            smartControlScheduleInfo = smartControlSchedule.info;
        }
        if ((i11 & 2) != 0) {
            smartControlScheduleRules = smartControlSchedule.rules;
        }
        return smartControlSchedule.copy(smartControlScheduleInfo, smartControlScheduleRules);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final SmartControlScheduleInfo getInfo() {
        return this.info;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final SmartControlScheduleRules getRules() {
        return this.rules;
    }

    public final SmartControlSchedule copy(SmartControlScheduleInfo info, SmartControlScheduleRules rules) {
        return new SmartControlSchedule(info, rules);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartControlSchedule)) {
            return false;
        }
        SmartControlSchedule smartControlSchedule = (SmartControlSchedule) other;
        return j.c(this.info, smartControlSchedule.info) && j.c(this.rules, smartControlSchedule.rules);
    }

    public final SmartControlScheduleInfo getInfo() {
        return this.info;
    }

    public final SmartControlScheduleRules getRules() {
        return this.rules;
    }

    public int hashCode() {
        SmartControlScheduleInfo smartControlScheduleInfo = this.info;
        int iHashCode = (smartControlScheduleInfo == null ? 0 : smartControlScheduleInfo.hashCode()) * 31;
        SmartControlScheduleRules smartControlScheduleRules = this.rules;
        return iHashCode + (smartControlScheduleRules != null ? smartControlScheduleRules.hashCode() : 0);
    }

    public final void setInfo(SmartControlScheduleInfo smartControlScheduleInfo) {
        this.info = smartControlScheduleInfo;
    }

    public final void setRules(SmartControlScheduleRules smartControlScheduleRules) {
        this.rules = smartControlScheduleRules;
    }

    public String toString() {
        return "SmartControlSchedule(info=" + this.info + ", rules=" + this.rules + ')';
    }
}
