package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryCapability;", "", "supportChargingUse", "", "supportChargingPrivacyMode", "supportAdapterMode", "supportBatteryUseTime", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getSupportAdapterMode", "()Ljava/lang/String;", "getSupportBatteryUseTime", "getSupportChargingPrivacyMode", "getSupportChargingUse", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryCapability {

    @z3.c("adapter_mode_support")
    private final String supportAdapterMode;

    @z3.c("battery_use_time_support")
    private final String supportBatteryUseTime;

    @z3.c("charging_privacy_mode_support")
    private final String supportChargingPrivacyMode;

    @z3.c("charging_use_support")
    private final String supportChargingUse;

    public BatteryCapability(String str, String str2, String str3, String str4) {
        this.supportChargingUse = str;
        this.supportChargingPrivacyMode = str2;
        this.supportAdapterMode = str3;
        this.supportBatteryUseTime = str4;
    }

    public static /* synthetic */ BatteryCapability copy$default(BatteryCapability batteryCapability, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = batteryCapability.supportChargingUse;
        }
        if ((i11 & 2) != 0) {
            str2 = batteryCapability.supportChargingPrivacyMode;
        }
        if ((i11 & 4) != 0) {
            str3 = batteryCapability.supportAdapterMode;
        }
        if ((i11 & 8) != 0) {
            str4 = batteryCapability.supportBatteryUseTime;
        }
        return batteryCapability.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSupportChargingUse() {
        return this.supportChargingUse;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSupportChargingPrivacyMode() {
        return this.supportChargingPrivacyMode;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSupportAdapterMode() {
        return this.supportAdapterMode;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSupportBatteryUseTime() {
        return this.supportBatteryUseTime;
    }

    public final BatteryCapability copy(String supportChargingUse, String supportChargingPrivacyMode, String supportAdapterMode, String supportBatteryUseTime) {
        return new BatteryCapability(supportChargingUse, supportChargingPrivacyMode, supportAdapterMode, supportBatteryUseTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryCapability)) {
            return false;
        }
        BatteryCapability batteryCapability = (BatteryCapability) other;
        return j.c(this.supportChargingUse, batteryCapability.supportChargingUse) && j.c(this.supportChargingPrivacyMode, batteryCapability.supportChargingPrivacyMode) && j.c(this.supportAdapterMode, batteryCapability.supportAdapterMode) && j.c(this.supportBatteryUseTime, batteryCapability.supportBatteryUseTime);
    }

    public final String getSupportAdapterMode() {
        return this.supportAdapterMode;
    }

    public final String getSupportBatteryUseTime() {
        return this.supportBatteryUseTime;
    }

    public final String getSupportChargingPrivacyMode() {
        return this.supportChargingPrivacyMode;
    }

    public final String getSupportChargingUse() {
        return this.supportChargingUse;
    }

    public int hashCode() {
        String str = this.supportChargingUse;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.supportChargingPrivacyMode;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.supportAdapterMode;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.supportBatteryUseTime;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "BatteryCapability(supportChargingUse=" + this.supportChargingUse + ", supportChargingPrivacyMode=" + this.supportChargingPrivacyMode + ", supportAdapterMode=" + this.supportAdapterMode + ", supportBatteryUseTime=" + this.supportBatteryUseTime + ')';
    }
}
