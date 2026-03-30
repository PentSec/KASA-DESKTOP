package com.tplink.libtapocameranetwork.model;

import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b%\b\u0086\b\u0018\u0000 22\u00020\u0001:\u00012B\u0007\b\u0016¢\u0006\u0002\u0010\u0002Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0010J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010#\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010%\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010&\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010'\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u0010\u0010(\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0012J\u000b\u0010)\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u000b\u0010*\u001a\u0004\u0018\u00010\u0004HÆ\u0003J\u0010\u0010+\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0002\u0010\u0018J\u0086\u0001\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0002\u0010-J\u0013\u0010.\u001a\u00020\u000e2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u00020\u0006HÖ\u0001J\t\u00101\u001a\u00020\u0004HÖ\u0001R\u001a\u0010\t\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0011\u0010\u0012R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0015R\u001a\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u001a\u0010\u0012\"\u0004\b\u001b\u0010\u001cR\u001a\u0010\n\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001d\u0010\u0012R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0015R\u001a\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u001f\u0010\u0012R\u001a\u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b \u0010\u0018R\u0018\u0010\u0003\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0015¨\u00063"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryStatus;", "", "()V", "powerMode", "", "batteryPercent", "", "batteryCharging", "batteryVoltage", "batteryCapacity", "batteryTemperature", "batteryVendor", "batteryModel", "lowBattery", "", "batteryOverheated", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "getBatteryCapacity", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBatteryCharging", "()Ljava/lang/String;", "getBatteryModel", "getBatteryOverheated", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getBatteryPercent", "setBatteryPercent", "(Ljava/lang/Integer;)V", "getBatteryTemperature", "getBatteryVendor", "getBatteryVoltage", "getLowBattery", "getPowerMode", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;)Lcom/tplink/libtapocameranetwork/model/BatteryStatus;", "equals", "other", "hashCode", "toString", "Companion", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryStatus {

    /* JADX INFO: renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    public static final int DISALLOW_UPDATE_BATTERY_THRESHOLD = 10;
    public static final int LOW_BATTERY_THRESHOLD = 20;

    @z3.c("battery_capacity")
    private final Integer batteryCapacity;

    @z3.c("battery_charging")
    private final String batteryCharging;

    @z3.c("battery_model")
    private final String batteryModel;

    @z3.c("battery_overheated")
    private final Boolean batteryOverheated;

    @z3.c("battery_percent")
    private Integer batteryPercent;

    @z3.c("battery_temperature")
    private final Integer batteryTemperature;

    @z3.c("battery_vendor")
    private final String batteryVendor;

    @z3.c("battery_voltage")
    private final Integer batteryVoltage;

    @z3.c(EnumTRVState.TRV_LOW_BATTERY)
    private final Boolean lowBattery;

    @z3.c("power_mode")
    private final String powerMode;

    /* JADX INFO: compiled from: Model.kt */
    @Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\t\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0004H\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u000b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryStatus$Companion;", "", "()V", "DISALLOW_UPDATE_BATTERY_THRESHOLD", "", "LOW_BATTERY_THRESHOLD", "isBatteryEmpty", "", "batPercent", "isDisallowFirmwareUpdate", "isLowBattery", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(f fVar) {
            this();
        }

        public final boolean isBatteryEmpty(int batPercent) {
            return batPercent <= 0;
        }

        public final boolean isDisallowFirmwareUpdate(int batPercent) {
            return batPercent < 10;
        }

        public final boolean isLowBattery(int batPercent) {
            return batPercent <= 20;
        }

        private Companion() {
        }
    }

    public BatteryStatus(String str, Integer num, String str2, Integer num2, Integer num3, Integer num4, String str3, String str4, Boolean bool, Boolean bool2) {
        this.powerMode = str;
        this.batteryPercent = num;
        this.batteryCharging = str2;
        this.batteryVoltage = num2;
        this.batteryCapacity = num3;
        this.batteryTemperature = num4;
        this.batteryVendor = str3;
        this.batteryModel = str4;
        this.lowBattery = bool;
        this.batteryOverheated = bool2;
    }

    public static final boolean isBatteryEmpty(int i11) {
        return INSTANCE.isBatteryEmpty(i11);
    }

    public static final boolean isDisallowFirmwareUpdate(int i11) {
        return INSTANCE.isDisallowFirmwareUpdate(i11);
    }

    public static final boolean isLowBattery(int i11) {
        return INSTANCE.isLowBattery(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPowerMode() {
        return this.powerMode;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final Boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getBatteryVoltage() {
        return this.batteryVoltage;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Integer getBatteryCapacity() {
        return this.batteryCapacity;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final Integer getBatteryTemperature() {
        return this.batteryTemperature;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getBatteryVendor() {
        return this.batteryVendor;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getBatteryModel() {
        return this.batteryModel;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    public final BatteryStatus copy(String powerMode, Integer batteryPercent, String batteryCharging, Integer batteryVoltage, Integer batteryCapacity, Integer batteryTemperature, String batteryVendor, String batteryModel, Boolean lowBattery, Boolean batteryOverheated) {
        return new BatteryStatus(powerMode, batteryPercent, batteryCharging, batteryVoltage, batteryCapacity, batteryTemperature, batteryVendor, batteryModel, lowBattery, batteryOverheated);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryStatus)) {
            return false;
        }
        BatteryStatus batteryStatus = (BatteryStatus) other;
        return j.c(this.powerMode, batteryStatus.powerMode) && j.c(this.batteryPercent, batteryStatus.batteryPercent) && j.c(this.batteryCharging, batteryStatus.batteryCharging) && j.c(this.batteryVoltage, batteryStatus.batteryVoltage) && j.c(this.batteryCapacity, batteryStatus.batteryCapacity) && j.c(this.batteryTemperature, batteryStatus.batteryTemperature) && j.c(this.batteryVendor, batteryStatus.batteryVendor) && j.c(this.batteryModel, batteryStatus.batteryModel) && j.c(this.lowBattery, batteryStatus.lowBattery) && j.c(this.batteryOverheated, batteryStatus.batteryOverheated);
    }

    public final Integer getBatteryCapacity() {
        return this.batteryCapacity;
    }

    public final String getBatteryCharging() {
        return this.batteryCharging;
    }

    public final String getBatteryModel() {
        return this.batteryModel;
    }

    public final Boolean getBatteryOverheated() {
        return this.batteryOverheated;
    }

    public final Integer getBatteryPercent() {
        return this.batteryPercent;
    }

    public final Integer getBatteryTemperature() {
        return this.batteryTemperature;
    }

    public final String getBatteryVendor() {
        return this.batteryVendor;
    }

    public final Integer getBatteryVoltage() {
        return this.batteryVoltage;
    }

    public final Boolean getLowBattery() {
        return this.lowBattery;
    }

    public final String getPowerMode() {
        return this.powerMode;
    }

    public int hashCode() {
        String str = this.powerMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.batteryPercent;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        String str2 = this.batteryCharging;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Integer num2 = this.batteryVoltage;
        int iHashCode4 = (iHashCode3 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.batteryCapacity;
        int iHashCode5 = (iHashCode4 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.batteryTemperature;
        int iHashCode6 = (iHashCode5 + (num4 == null ? 0 : num4.hashCode())) * 31;
        String str3 = this.batteryVendor;
        int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.batteryModel;
        int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.lowBattery;
        int iHashCode9 = (iHashCode8 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.batteryOverheated;
        return iHashCode9 + (bool2 != null ? bool2.hashCode() : 0);
    }

    public final void setBatteryPercent(Integer num) {
        this.batteryPercent = num;
    }

    public String toString() {
        return "BatteryStatus(powerMode=" + this.powerMode + ", batteryPercent=" + this.batteryPercent + ", batteryCharging=" + this.batteryCharging + ", batteryVoltage=" + this.batteryVoltage + ", batteryCapacity=" + this.batteryCapacity + ", batteryTemperature=" + this.batteryTemperature + ", batteryVendor=" + this.batteryVendor + ", batteryModel=" + this.batteryModel + ", lowBattery=" + this.lowBattery + ", batteryOverheated=" + this.batteryOverheated + ')';
    }

    public BatteryStatus() {
        this(null, null, null, null, null, null, null, null, null, null);
    }
}
