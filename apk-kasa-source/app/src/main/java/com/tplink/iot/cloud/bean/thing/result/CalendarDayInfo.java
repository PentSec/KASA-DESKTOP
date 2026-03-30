package com.tplink.iot.cloud.bean.thing.result;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u001c\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\tJ\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\u000bJ\u0010\u0010\u001e\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\u0016JJ\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010#\u001a\u00020\u0003HÖ\u0001J\t\u0010$\u001a\u00020%HÖ\u0001R\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001e\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\rR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0011\u0010\u000b\"\u0004\b\u0012\u0010\rR\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000e\u001a\u0004\b\u0013\u0010\u000b\"\u0004\b\u0014\u0010\rR\u001e\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0019\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006&"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/CalendarDayInfo;", "", "dayNum", "", "month", FirebaseAnalytics.Param.INDEX, EnumTRVState.TRV_HEATING, "windowOpenExist", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getDayNum", "()Ljava/lang/Integer;", "setDayNum", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getHeating", "setHeating", "getIndex", "setIndex", "getMonth", "setMonth", "getWindowOpenExist", "()Ljava/lang/Boolean;", "setWindowOpenExist", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/iot/cloud/bean/thing/result/CalendarDayInfo;", "equals", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CalendarDayInfo {
    private Integer dayNum;
    private Integer heating;
    private Integer index;
    private Integer month;
    private Boolean windowOpenExist;

    public CalendarDayInfo(Integer num, Integer num2, Integer num3, Integer num4, Boolean bool) {
        this.dayNum = num;
        this.month = num2;
        this.index = num3;
        this.heating = num4;
        this.windowOpenExist = bool;
    }

    public static /* synthetic */ CalendarDayInfo copy$default(CalendarDayInfo calendarDayInfo, Integer num, Integer num2, Integer num3, Integer num4, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = calendarDayInfo.dayNum;
        }
        if ((i11 & 2) != 0) {
            num2 = calendarDayInfo.month;
        }
        Integer num5 = num2;
        if ((i11 & 4) != 0) {
            num3 = calendarDayInfo.index;
        }
        Integer num6 = num3;
        if ((i11 & 8) != 0) {
            num4 = calendarDayInfo.heating;
        }
        Integer num7 = num4;
        if ((i11 & 16) != 0) {
            bool = calendarDayInfo.windowOpenExist;
        }
        return calendarDayInfo.copy(num, num5, num6, num7, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getDayNum() {
        return this.dayNum;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getMonth() {
        return this.month;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final Integer getHeating() {
        return this.heating;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final Boolean getWindowOpenExist() {
        return this.windowOpenExist;
    }

    public final CalendarDayInfo copy(Integer dayNum, Integer month, Integer index, Integer heating, Boolean windowOpenExist) {
        return new CalendarDayInfo(dayNum, month, index, heating, windowOpenExist);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarDayInfo)) {
            return false;
        }
        CalendarDayInfo calendarDayInfo = (CalendarDayInfo) other;
        return j.c(this.dayNum, calendarDayInfo.dayNum) && j.c(this.month, calendarDayInfo.month) && j.c(this.index, calendarDayInfo.index) && j.c(this.heating, calendarDayInfo.heating) && j.c(this.windowOpenExist, calendarDayInfo.windowOpenExist);
    }

    public final Integer getDayNum() {
        return this.dayNum;
    }

    public final Integer getHeating() {
        return this.heating;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Integer getMonth() {
        return this.month;
    }

    public final Boolean getWindowOpenExist() {
        return this.windowOpenExist;
    }

    public int hashCode() {
        Integer num = this.dayNum;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.month;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Integer num3 = this.index;
        int iHashCode3 = (iHashCode2 + (num3 == null ? 0 : num3.hashCode())) * 31;
        Integer num4 = this.heating;
        int iHashCode4 = (iHashCode3 + (num4 == null ? 0 : num4.hashCode())) * 31;
        Boolean bool = this.windowOpenExist;
        return iHashCode4 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setDayNum(Integer num) {
        this.dayNum = num;
    }

    public final void setHeating(Integer num) {
        this.heating = num;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setMonth(Integer num) {
        this.month = num;
    }

    public final void setWindowOpenExist(Boolean bool) {
        this.windowOpenExist = bool;
    }

    public String toString() {
        return "CalendarDayInfo(dayNum=" + this.dayNum + ", month=" + this.month + ", index=" + this.index + ", heating=" + this.heating + ", windowOpenExist=" + this.windowOpenExist + ')';
    }
}
