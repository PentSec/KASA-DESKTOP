package com.tplink.iot.cloud.bean.thing.result;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\rJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0006HÆ\u0003J2\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bHÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000f¨\u0006 "}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "Ljava/io/Serializable;", "startMin", "", "endMin", "desiredStates", "Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;)V", "getDesiredStates", "()Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;", "setDesiredStates", "(Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;)V", "getEndMin", "()Ljava/lang/Integer;", "setEndMin", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getStartMin", "setStartMin", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;)Lcom/tplink/iot/cloud/bean/thing/result/Rule;", "equals", "", "other", "", "hashCode", "toString", "", "Companion", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Rule implements Serializable {
    public static final String RULE_ID_EVERYDAY = "everyday:everyday";
    public static final String RULE_ID_FRI = "single_day:friday";
    public static final String RULE_ID_MON = "single_day:monday";
    public static final String RULE_ID_SAT = "single_day:saturday";
    public static final String RULE_ID_SUN = "single_day:sunday";
    public static final String RULE_ID_THU = "single_day:thursday";
    public static final String RULE_ID_TUE = "single_day:tuesday";
    public static final String RULE_ID_WED = "single_day:wednesday";
    public static final String RULE_ID_WEEKDAY = "weekday_sat_sun:weekday";
    public static final String RULE_ID_WEEKDAY_SAT = "weekday_sat_sun:saturday";
    public static final String RULE_ID_WEEKDAY_SUN = "weekday_sat_sun:sunday";

    @c("desired_states")
    private DesiredStates desiredStates;

    @c("end_min")
    private Integer endMin;

    @c("start_min")
    private Integer startMin;

    public Rule(Integer num, Integer num2, DesiredStates desiredStates) {
        this.startMin = num;
        this.endMin = num2;
        this.desiredStates = desiredStates;
    }

    public static /* synthetic */ Rule copy$default(Rule rule, Integer num, Integer num2, DesiredStates desiredStates, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = rule.startMin;
        }
        if ((i11 & 2) != 0) {
            num2 = rule.endMin;
        }
        if ((i11 & 4) != 0) {
            desiredStates = rule.desiredStates;
        }
        return rule.copy(num, num2, desiredStates);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getStartMin() {
        return this.startMin;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getEndMin() {
        return this.endMin;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final DesiredStates getDesiredStates() {
        return this.desiredStates;
    }

    public final Rule copy(Integer startMin, Integer endMin, DesiredStates desiredStates) {
        return new Rule(startMin, endMin, desiredStates);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Rule)) {
            return false;
        }
        Rule rule = (Rule) other;
        return j.c(this.startMin, rule.startMin) && j.c(this.endMin, rule.endMin) && j.c(this.desiredStates, rule.desiredStates);
    }

    public final DesiredStates getDesiredStates() {
        return this.desiredStates;
    }

    public final Integer getEndMin() {
        return this.endMin;
    }

    public final Integer getStartMin() {
        return this.startMin;
    }

    public int hashCode() {
        Integer num = this.startMin;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.endMin;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        DesiredStates desiredStates = this.desiredStates;
        return iHashCode2 + (desiredStates != null ? desiredStates.hashCode() : 0);
    }

    public final void setDesiredStates(DesiredStates desiredStates) {
        this.desiredStates = desiredStates;
    }

    public final void setEndMin(Integer num) {
        this.endMin = num;
    }

    public final void setStartMin(Integer num) {
        this.startMin = num;
    }

    public String toString() {
        return "Rule(startMin=" + this.startMin + ", endMin=" + this.endMin + ", desiredStates=" + this.desiredStates + ')';
    }
}
