package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\bJ&\u0010\u000f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0010J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001R\u001a\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\t\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000b¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/BatteryUseTime;", "", "useTime", "", "alarmEventNum", "", "(Ljava/lang/Long;Ljava/lang/Integer;)V", "getAlarmEventNum", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getUseTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "copy", "(Ljava/lang/Long;Ljava/lang/Integer;)Lcom/tplink/libtapocameranetwork/model/BatteryUseTime;", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BatteryUseTime {

    @z3.c("alarm_event_num")
    private final Integer alarmEventNum;

    @z3.c("last_battery_use_time")
    private final Long useTime;

    public BatteryUseTime(Long l11, Integer num) {
        this.useTime = l11;
        this.alarmEventNum = num;
    }

    public static /* synthetic */ BatteryUseTime copy$default(BatteryUseTime batteryUseTime, Long l11, Integer num, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            l11 = batteryUseTime.useTime;
        }
        if ((i11 & 2) != 0) {
            num = batteryUseTime.alarmEventNum;
        }
        return batteryUseTime.copy(l11, num);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Long getUseTime() {
        return this.useTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getAlarmEventNum() {
        return this.alarmEventNum;
    }

    public final BatteryUseTime copy(Long useTime, Integer alarmEventNum) {
        return new BatteryUseTime(useTime, alarmEventNum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BatteryUseTime)) {
            return false;
        }
        BatteryUseTime batteryUseTime = (BatteryUseTime) other;
        return j.c(this.useTime, batteryUseTime.useTime) && j.c(this.alarmEventNum, batteryUseTime.alarmEventNum);
    }

    public final Integer getAlarmEventNum() {
        return this.alarmEventNum;
    }

    public final Long getUseTime() {
        return this.useTime;
    }

    public int hashCode() {
        Long l11 = this.useTime;
        int iHashCode = (l11 == null ? 0 : l11.hashCode()) * 31;
        Integer num = this.alarmEventNum;
        return iHashCode + (num != null ? num.hashCode() : 0);
    }

    public String toString() {
        return "BatteryUseTime(useTime=" + this.useTime + ", alarmEventNum=" + this.alarmEventNum + ')';
    }
}
