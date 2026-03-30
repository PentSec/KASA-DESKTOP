package com.tplink.iot.cloud.bean.thing.result;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B#\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\fJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\tHÆ\u0003J2\u0010\u001c\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010\u001dJ\u0013\u0010\u001e\u001a\u00020\u00032\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0007HÖ\u0001J\t\u0010\"\u001a\u00020\tHÖ\u0001R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006$"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;", "Ljava/io/Serializable;", "frostProtectionOnInput", "", "(Z)V", "frostProtectionOn", "targetTemp", "", "tempUnit", "", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;)V", "getFrostProtectionOn", "()Ljava/lang/Boolean;", "setFrostProtectionOn", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "getTargetTemp", "()Ljava/lang/Integer;", "setTargetTemp", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getTempUnit", "()Ljava/lang/String;", "setTempUnit", "(Ljava/lang/String;)V", "component1", "component2", "component3", "copy", "(Ljava/lang/Boolean;Ljava/lang/Integer;Ljava/lang/String;)Lcom/tplink/iot/cloud/bean/thing/result/DesiredStates;", "equals", "other", "", "hashCode", "toString", "Companion", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DesiredStates implements Serializable {
    public static final int TEMP_DEFAULT_CELSIUS = 20;
    public static final String TEMP_UNIT_CELSIUS = "celsius";
    public static final String TEMP_UNIT_FAHRENHEIT = "fahrenheit";

    @c("frost_protection_on")
    private Boolean frostProtectionOn;

    @c("target_temp")
    private Integer targetTemp;

    @c("temp_unit")
    private String tempUnit;

    public DesiredStates(Boolean bool, Integer num, String str) {
        this.frostProtectionOn = bool;
        this.targetTemp = num;
        this.tempUnit = str;
    }

    public static /* synthetic */ DesiredStates copy$default(DesiredStates desiredStates, Boolean bool, Integer num, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = desiredStates.frostProtectionOn;
        }
        if ((i11 & 2) != 0) {
            num = desiredStates.targetTemp;
        }
        if ((i11 & 4) != 0) {
            str = desiredStates.tempUnit;
        }
        return desiredStates.copy(bool, num, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getTargetTemp() {
        return this.targetTemp;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTempUnit() {
        return this.tempUnit;
    }

    public final DesiredStates copy(Boolean frostProtectionOn, Integer targetTemp, String tempUnit) {
        return new DesiredStates(frostProtectionOn, targetTemp, tempUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DesiredStates)) {
            return false;
        }
        DesiredStates desiredStates = (DesiredStates) other;
        return j.c(this.frostProtectionOn, desiredStates.frostProtectionOn) && j.c(this.targetTemp, desiredStates.targetTemp) && j.c(this.tempUnit, desiredStates.tempUnit);
    }

    public final Boolean getFrostProtectionOn() {
        return this.frostProtectionOn;
    }

    public final Integer getTargetTemp() {
        return this.targetTemp;
    }

    public final String getTempUnit() {
        return this.tempUnit;
    }

    public int hashCode() {
        Boolean bool = this.frostProtectionOn;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        Integer num = this.targetTemp;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.tempUnit;
        return iHashCode2 + (str != null ? str.hashCode() : 0);
    }

    public final void setFrostProtectionOn(Boolean bool) {
        this.frostProtectionOn = bool;
    }

    public final void setTargetTemp(Integer num) {
        this.targetTemp = num;
    }

    public final void setTempUnit(String str) {
        this.tempUnit = str;
    }

    public String toString() {
        return "DesiredStates(frostProtectionOn=" + this.frostProtectionOn + ", targetTemp=" + this.targetTemp + ", tempUnit=" + this.tempUnit + ')';
    }

    public DesiredStates(boolean z11) {
        this(Boolean.valueOf(z11), null, null);
    }
}
