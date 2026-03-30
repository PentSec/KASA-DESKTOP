package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J1\u0010\u0019\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\f2\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\rR\u0011\u0010\u000e\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u000f\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0010\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\rR\u0011\u0010\u0011\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\rR\u0011\u0010\u0012\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\t¨\u0006\u001f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/IntrusionSchedule;", "", "startHour", "", "startMinute", "endHour", "endMinute", "(IIII)V", "getEndHour", "()I", "getEndMinute", "isCrossTwoDays", "", "()Z", "isEmpty", "isScheduleAllDay", "isScheduleBeforeDawn", "isScheduleDayTime", "isScheduleMidnight", "getStartHour", "getStartMinute", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class IntrusionSchedule {
    private final int endHour;
    private final int endMinute;
    private final boolean isCrossTwoDays;
    private final boolean isEmpty;
    private final boolean isScheduleAllDay;
    private final boolean isScheduleBeforeDawn;
    private final boolean isScheduleDayTime;
    private final boolean isScheduleMidnight;
    private final int startHour;
    private final int startMinute;

    public IntrusionSchedule(int i11, int i12, int i13, int i14) {
        this.startHour = i11;
        this.startMinute = i12;
        this.endHour = i13;
        this.endMinute = i14;
        this.isScheduleAllDay = i11 == 0 && i13 == 24 && i12 == 0 && i14 == 0;
        this.isScheduleDayTime = i11 == 8 && i13 == 20 && i12 == 0 && i14 == 0;
        this.isScheduleMidnight = i11 == 20 && i13 == 24 && i12 == 0 && i14 == 0;
        this.isScheduleBeforeDawn = i11 == 0 && i13 == 8 && i12 == 0 && i14 == 0;
        this.isCrossTwoDays = (i11 * 60) + i12 > (i13 * 60) + i14;
        this.isEmpty = i11 == i13 && i12 == i14;
    }

    public static /* synthetic */ IntrusionSchedule copy$default(IntrusionSchedule intrusionSchedule, int i11, int i12, int i13, int i14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = intrusionSchedule.startHour;
        }
        if ((i15 & 2) != 0) {
            i12 = intrusionSchedule.startMinute;
        }
        if ((i15 & 4) != 0) {
            i13 = intrusionSchedule.endHour;
        }
        if ((i15 & 8) != 0) {
            i14 = intrusionSchedule.endMinute;
        }
        return intrusionSchedule.copy(i11, i12, i13, i14);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartHour() {
        return this.startHour;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getStartMinute() {
        return this.startMinute;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getEndHour() {
        return this.endHour;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEndMinute() {
        return this.endMinute;
    }

    public final IntrusionSchedule copy(int startHour, int startMinute, int endHour, int endMinute) {
        return new IntrusionSchedule(startHour, startMinute, endHour, endMinute);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof IntrusionSchedule)) {
            return false;
        }
        IntrusionSchedule intrusionSchedule = (IntrusionSchedule) other;
        return this.startHour == intrusionSchedule.startHour && this.startMinute == intrusionSchedule.startMinute && this.endHour == intrusionSchedule.endHour && this.endMinute == intrusionSchedule.endMinute;
    }

    public final int getEndHour() {
        return this.endHour;
    }

    public final int getEndMinute() {
        return this.endMinute;
    }

    public final int getStartHour() {
        return this.startHour;
    }

    public final int getStartMinute() {
        return this.startMinute;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.startHour) * 31) + Integer.hashCode(this.startMinute)) * 31) + Integer.hashCode(this.endHour)) * 31) + Integer.hashCode(this.endMinute);
    }

    /* JADX INFO: renamed from: isCrossTwoDays, reason: from getter */
    public final boolean getIsCrossTwoDays() {
        return this.isCrossTwoDays;
    }

    /* JADX INFO: renamed from: isEmpty, reason: from getter */
    public final boolean getIsEmpty() {
        return this.isEmpty;
    }

    /* JADX INFO: renamed from: isScheduleAllDay, reason: from getter */
    public final boolean getIsScheduleAllDay() {
        return this.isScheduleAllDay;
    }

    /* JADX INFO: renamed from: isScheduleBeforeDawn, reason: from getter */
    public final boolean getIsScheduleBeforeDawn() {
        return this.isScheduleBeforeDawn;
    }

    /* JADX INFO: renamed from: isScheduleDayTime, reason: from getter */
    public final boolean getIsScheduleDayTime() {
        return this.isScheduleDayTime;
    }

    /* JADX INFO: renamed from: isScheduleMidnight, reason: from getter */
    public final boolean getIsScheduleMidnight() {
        return this.isScheduleMidnight;
    }

    public String toString() {
        return "IntrusionSchedule(startHour=" + this.startHour + ", startMinute=" + this.startMinute + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ')';
    }
}
