package com.tplink.iot.cloud.bean.thing.result;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: SmartControlScheduleBeans.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0005\u0012\u0010\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t¢\u0006\u0002\u0010\u000bJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0010\u0010 \u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0002\u0010\rJ\u0013\u0010!\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0003JR\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00052\u0012\b\u0002\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\tHÆ\u0001¢\u0006\u0002\u0010#J\u0013\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010'HÖ\u0003J\t\u0010(\u001a\u00020\u0005HÖ\u0001J\t\u0010)\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR(\u0010\b\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\"\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u0019\u0010\r\"\u0004\b\u001a\u0010\u000fR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\u001b\u0010\r\"\u0004\b\u001c\u0010\u000f¨\u0006*"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "Ljava/io/Serializable;", "scheduleMode", "", "daySegment", "", "startIndex", "sum", "scheduleList", "", "Lcom/tplink/iot/cloud/bean/thing/result/Schedule;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)V", "getDaySegment", "()Ljava/lang/Integer;", "setDaySegment", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getScheduleList", "()Ljava/util/List;", "setScheduleList", "(Ljava/util/List;)V", "getScheduleMode", "()Ljava/lang/String;", "setScheduleMode", "(Ljava/lang/String;)V", "getStartIndex", "setStartIndex", "getSum", "setSum", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/util/List;)Lcom/tplink/iot/cloud/bean/thing/result/SmartControlScheduleRules;", "equals", "", "other", "", "hashCode", "toString", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SmartControlScheduleRules implements Serializable {

    @c("day_segment")
    private Integer daySegment;

    @c("schedule_list")
    private List<Schedule> scheduleList;

    @c("schedule_mode")
    private String scheduleMode;

    @c("start_index")
    private Integer startIndex;
    private Integer sum;

    public SmartControlScheduleRules(String str, Integer num, Integer num2, Integer num3, List<Schedule> list) {
        this.scheduleMode = str;
        this.daySegment = num;
        this.startIndex = num2;
        this.sum = num3;
        this.scheduleList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SmartControlScheduleRules copy$default(SmartControlScheduleRules smartControlScheduleRules, String str, Integer num, Integer num2, Integer num3, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = smartControlScheduleRules.scheduleMode;
        }
        if ((i11 & 2) != 0) {
            num = smartControlScheduleRules.daySegment;
        }
        Integer num4 = num;
        if ((i11 & 4) != 0) {
            num2 = smartControlScheduleRules.startIndex;
        }
        Integer num5 = num2;
        if ((i11 & 8) != 0) {
            num3 = smartControlScheduleRules.sum;
        }
        Integer num6 = num3;
        if ((i11 & 16) != 0) {
            list = smartControlScheduleRules.scheduleList;
        }
        return smartControlScheduleRules.copy(str, num4, num5, num6, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getDaySegment() {
        return this.daySegment;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getSum() {
        return this.sum;
    }

    public final List<Schedule> component5() {
        return this.scheduleList;
    }

    public final SmartControlScheduleRules copy(String scheduleMode, Integer daySegment, Integer startIndex, Integer sum, List<Schedule> scheduleList) {
        return new SmartControlScheduleRules(scheduleMode, daySegment, startIndex, sum, scheduleList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SmartControlScheduleRules)) {
            return false;
        }
        SmartControlScheduleRules smartControlScheduleRules = (SmartControlScheduleRules) other;
        return j.c(this.scheduleMode, smartControlScheduleRules.scheduleMode) && j.c(this.daySegment, smartControlScheduleRules.daySegment) && j.c(this.startIndex, smartControlScheduleRules.startIndex) && j.c(this.sum, smartControlScheduleRules.sum) && j.c(this.scheduleList, smartControlScheduleRules.scheduleList);
    }

    public final Integer getDaySegment() {
        return this.daySegment;
    }

    public final List<Schedule> getScheduleList() {
        return this.scheduleList;
    }

    public final String getScheduleMode() {
        return this.scheduleMode;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public final Integer getSum() {
        return this.sum;
    }

    public int hashCode() {
        String str = this.scheduleMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Integer num = this.daySegment;
        int iHashCode2 = (iHashCode + (num == null ? 0 : num.hashCode())) * 31;
        Integer num2 = this.startIndex;
        int iHashCode3 = (iHashCode2 + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.sum;
        int iHashCode4 = (iHashCode3 + (num3 == null ? 0 : num3.hashCode())) * 31;
        List<Schedule> list = this.scheduleList;
        return iHashCode4 + (list != null ? list.hashCode() : 0);
    }

    public final void setDaySegment(Integer num) {
        this.daySegment = num;
    }

    public final void setScheduleList(List<Schedule> list) {
        this.scheduleList = list;
    }

    public final void setScheduleMode(String str) {
        this.scheduleMode = str;
    }

    public final void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public final void setSum(Integer num) {
        this.sum = num;
    }

    public String toString() {
        return "SmartControlScheduleRules(scheduleMode=" + this.scheduleMode + ", daySegment=" + this.daySegment + ", startIndex=" + this.startIndex + ", sum=" + this.sum + ", scheduleList=" + this.scheduleList + ')';
    }
}
