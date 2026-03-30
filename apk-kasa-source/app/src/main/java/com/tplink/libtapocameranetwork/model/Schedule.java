package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;

/* JADX INFO: compiled from: ModelAdapter.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0013\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\r2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020!HÖ\u0001R\u0016\u0010\u0005\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0006\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000eR\u0011\u0010\u000f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0011\u0010\u0010\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000eR\u0011\u0010\u0011\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0012\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000eR\u0011\u0010\u0013\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\nR\u0016\u0010\u0004\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\nR\u0016\u0010\u0007\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\n¨\u0006\""}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Schedule;", "", "startHour", "", "startMinute", "endHour", "endMinute", "type", "(IIIII)V", "getEndHour", "()I", "getEndMinute", "isCrossTwoDays", "", "()Z", "isEmpty", "isScheduleAllDay", "isScheduleBeforeDawn", "isScheduleDayTime", "isScheduleMidnight", "getStartHour", "getStartMinute", "getType", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Schedule {

    @z3.c("endHour")
    private final int endHour;

    @z3.c("endMinute")
    private final int endMinute;
    private final boolean isCrossTwoDays;
    private final boolean isEmpty;
    private final boolean isScheduleAllDay;
    private final boolean isScheduleBeforeDawn;
    private final boolean isScheduleDayTime;
    private final boolean isScheduleMidnight;

    @z3.c("startHour")
    private final int startHour;

    @z3.c("startMinute")
    private final int startMinute;

    @z3.c("type")
    private final int type;

    public Schedule(int i11, int i12, int i13, int i14, int i15) {
        this.startHour = i11;
        this.startMinute = i12;
        this.endHour = i13;
        this.endMinute = i14;
        this.type = i15;
        this.isScheduleAllDay = i11 == 0 && i13 == 24 && i12 == 0 && i14 == 0;
        this.isScheduleDayTime = i11 == 8 && i13 == 20 && i12 == 0 && i14 == 0;
        this.isScheduleMidnight = i11 == 20 && i13 == 24 && i12 == 0 && i14 == 0;
        this.isScheduleBeforeDawn = i11 == 0 && i13 == 8 && i12 == 0 && i14 == 0;
        this.isCrossTwoDays = (i11 * 60) + i12 >= (i13 * 60) + i14;
        this.isEmpty = i11 == i13 && i12 == i14;
    }

    public static /* synthetic */ Schedule copy$default(Schedule schedule, int i11, int i12, int i13, int i14, int i15, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            i11 = schedule.startHour;
        }
        if ((i16 & 2) != 0) {
            i12 = schedule.startMinute;
        }
        int i17 = i12;
        if ((i16 & 4) != 0) {
            i13 = schedule.endHour;
        }
        int i18 = i13;
        if ((i16 & 8) != 0) {
            i14 = schedule.endMinute;
        }
        int i19 = i14;
        if ((i16 & 16) != 0) {
            i15 = schedule.type;
        }
        return schedule.copy(i11, i17, i18, i19, i15);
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

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final int getType() {
        return this.type;
    }

    public final Schedule copy(int startHour, int startMinute, int endHour, int endMinute, int type) {
        return new Schedule(startHour, startMinute, endHour, endMinute, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Schedule)) {
            return false;
        }
        Schedule schedule = (Schedule) other;
        return this.startHour == schedule.startHour && this.startMinute == schedule.startMinute && this.endHour == schedule.endHour && this.endMinute == schedule.endMinute && this.type == schedule.type;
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

    public final int getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.startHour) * 31) + Integer.hashCode(this.startMinute)) * 31) + Integer.hashCode(this.endHour)) * 31) + Integer.hashCode(this.endMinute)) * 31) + Integer.hashCode(this.type);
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
        return "Schedule(startHour=" + this.startHour + ", startMinute=" + this.startMinute + ", endHour=" + this.endHour + ", endMinute=" + this.endMinute + ", type=" + this.type + ')';
    }
}
