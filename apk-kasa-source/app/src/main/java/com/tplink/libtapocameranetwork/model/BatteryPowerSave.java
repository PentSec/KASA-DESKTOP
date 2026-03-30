package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0002\u0010\u0006J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0004HÆ\u0003J!\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004HÆ\u0001J\u0013\u0010\u0010\u001a\u00020\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001J\u0006\u0010\u0015\u001a\u00020\u0011J\t\u0010\u0016\u001a\u00020\u0004HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\b\"\u0004\b\f\u0010\n¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryPowerSave;", "", "()V", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "curStatus", "(Ljava/lang/String;Ljava/lang/String;)V", "getCurStatus", "()Ljava/lang/String;", "setCurStatus", "(Ljava/lang/String;)V", "getEnabled", "setEnabled", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "inPowerSaveMode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryPowerSave {

    @z3.c("cur_status")
    private String curStatus;
    private String enabled;

    public BatteryPowerSave(String str, String str2) {
        this.enabled = str;
        this.curStatus = str2;
    }

    public static /* synthetic */ BatteryPowerSave copy$default(BatteryPowerSave batteryPowerSave, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = batteryPowerSave.enabled;
        }
        if ((i11 & 2) != 0) {
            str2 = batteryPowerSave.curStatus;
        }
        return batteryPowerSave.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getCurStatus() {
        return this.curStatus;
    }

    public final BatteryPowerSave copy(String enabled, String curStatus) {
        return new BatteryPowerSave(enabled, curStatus);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryPowerSave)) {
            return false;
        }
        BatteryPowerSave batteryPowerSave = (BatteryPowerSave) other;
        return j.c(this.enabled, batteryPowerSave.enabled) && j.c(this.curStatus, batteryPowerSave.curStatus);
    }

    public final String getCurStatus() {
        return this.curStatus;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.curStatus;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final boolean inPowerSaveMode() {
        String str = this.enabled;
        boolean zIsOn = str != null ? OptionSwitch.INSTANCE.isOn(str) : false;
        String str2 = this.curStatus;
        return str2 != null ? OptionSwitch.INSTANCE.isOn(str2) : zIsOn;
    }

    public final void setCurStatus(String str) {
        this.curStatus = str;
    }

    public final void setEnabled(String str) {
        this.enabled = str;
    }

    public String toString() {
        return "BatteryPowerSave(enabled=" + this.enabled + ", curStatus=" + this.curStatus + ')';
    }

    public BatteryPowerSave() {
        this(null, null);
    }
}
