package com.tplink.iot.cloud.bean.thing.result;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0013\u0010\u0015\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0003J5\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0012\b\u0002\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR(\u0010\u0005\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u0007\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\f¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/EditSchedule;", "Ljava/io/Serializable;", "scheduleMode", "", "id", "ruleList", "", "Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getId", "()Ljava/lang/String;", "setId", "(Ljava/lang/String;)V", "getRuleList", "()Ljava/util/List;", "setRuleList", "(Ljava/util/List;)V", "getScheduleMode", "setScheduleMode", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class EditSchedule implements Serializable {
    private String id;

    @c("rule_list")
    private List<Rule> ruleList;

    @c("schedule_mode")
    private String scheduleMode;

    public EditSchedule(String str, String str2, List<Rule> list) {
        this.scheduleMode = str;
        this.id = str2;
        this.ruleList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ EditSchedule copy$default(EditSchedule editSchedule, String str, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = editSchedule.scheduleMode;
        }
        if ((i11 & 2) != 0) {
            str2 = editSchedule.id;
        }
        if ((i11 & 4) != 0) {
            list = editSchedule.ruleList;
        }
        return editSchedule.copy(str, str2, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getId() {
        return this.id;
    }

    public final List<Rule> component3() {
        return this.ruleList;
    }

    public final EditSchedule copy(String scheduleMode, String id2, List<Rule> ruleList) {
        return new EditSchedule(scheduleMode, id2, ruleList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EditSchedule)) {
            return false;
        }
        EditSchedule editSchedule = (EditSchedule) other;
        return j.c(this.scheduleMode, editSchedule.scheduleMode) && j.c(this.id, editSchedule.id) && j.c(this.ruleList, editSchedule.ruleList);
    }

    public final String getId() {
        return this.id;
    }

    public final List<Rule> getRuleList() {
        return this.ruleList;
    }

    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    public int hashCode() {
        String str = this.scheduleMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Rule> list = this.ruleList;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setId(String str) {
        this.id = str;
    }

    public final void setRuleList(List<Rule> list) {
        this.ruleList = list;
    }

    public final void setScheduleMode(String str) {
        this.scheduleMode = str;
    }

    public String toString() {
        return "EditSchedule(scheduleMode=" + this.scheduleMode + ", id=" + this.id + ", ruleList=" + this.ruleList + ')';
    }
}
