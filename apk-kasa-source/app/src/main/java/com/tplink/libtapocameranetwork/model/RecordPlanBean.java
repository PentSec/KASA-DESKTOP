package com.tplink.libtapocameranetwork.model;

import androidx.annotation.NonNull;

/* JADX INFO: loaded from: classes6.dex */
public class RecordPlanBean implements Comparable<RecordPlanBean> {
    public static final int PLAYBACK_VIDEO_TYPE_COMMON = 1;
    public static final int PLAYBACK_VIDEO_TYPE_MOTION = 2;
    private int dayIndex;
    private int endTime;
    private int recordType;
    private int startTime;

    public RecordPlanBean(int i11, int i12, int i13, int i14) {
        this.recordType = i11;
        this.dayIndex = i12;
        this.startTime = i13;
        this.endTime = i14;
    }

    public boolean contains(int i11) {
        return this.startTime < i11 && this.endTime > i11;
    }

    public boolean containsWithEqual(int i11) {
        return this.startTime <= i11 && this.endTime >= i11;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        RecordPlanBean recordPlanBean = (RecordPlanBean) obj;
        return this.recordType == recordPlanBean.recordType && this.dayIndex == recordPlanBean.dayIndex && this.startTime == recordPlanBean.startTime && this.endTime == recordPlanBean.endTime;
    }

    public int getDayIndex() {
        return this.dayIndex;
    }

    public int getEndTime() {
        return this.endTime;
    }

    public int getRecordType() {
        return this.recordType;
    }

    public int getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (((((this.recordType * 31) + this.dayIndex) * 31) + this.startTime) * 31) + this.endTime;
    }

    public void setDayIndex(int i11) {
        this.dayIndex = i11;
    }

    public void setEndTime(int i11) {
        this.endTime = i11;
    }

    public void setRecordType(int i11) {
        this.recordType = i11;
    }

    public void setStartTime(int i11) {
        this.startTime = i11;
    }

    public String toString() {
        return "RecordPlanBean{recordType=" + this.recordType + ", dayIndex=" + this.dayIndex + ", startTime=" + this.startTime + ", endTime=" + this.endTime + '}';
    }

    @Override // java.lang.Comparable
    public int compareTo(@NonNull RecordPlanBean recordPlanBean) {
        return getStartTime() - recordPlanBean.getStartTime();
    }
}
