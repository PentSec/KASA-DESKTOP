package com.tplink.iot.cloud.bean.thing.result;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtapoiotnetwork.enumerate.EnumTRVState;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: TempReportResult.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u0010J2\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0018J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001c\u001a\u00020\u001dHÖ\u0001R\u001e\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001e\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\f\u001a\u0004\b\r\u0010\t\"\u0004\b\u000e\u0010\u000bR\u001e\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u0013\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001e"}, d2 = {"Lcom/tplink/iot/cloud/bean/thing/result/OverallReport;", "", FirebaseAnalytics.Param.INDEX, "", EnumTRVState.TRV_HEATING, "windowOpenExist", "", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)V", "getHeating", "()Ljava/lang/Integer;", "setHeating", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getIndex", "setIndex", "getWindowOpenExist", "()Ljava/lang/Boolean;", "setWindowOpenExist", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Boolean;)Lcom/tplink/iot/cloud/bean/thing/result/OverallReport;", "equals", "other", "hashCode", "toString", "", "libtpiotcloud_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class OverallReport {
    private Integer heating;
    private Integer index;
    private Boolean windowOpenExist;

    public OverallReport(Integer num, Integer num2, Boolean bool) {
        this.index = num;
        this.heating = num2;
        this.windowOpenExist = bool;
    }

    public static /* synthetic */ OverallReport copy$default(OverallReport overallReport, Integer num, Integer num2, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = overallReport.index;
        }
        if ((i11 & 2) != 0) {
            num2 = overallReport.heating;
        }
        if ((i11 & 4) != 0) {
            bool = overallReport.windowOpenExist;
        }
        return overallReport.copy(num, num2, bool);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getIndex() {
        return this.index;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getHeating() {
        return this.heating;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final Boolean getWindowOpenExist() {
        return this.windowOpenExist;
    }

    public final OverallReport copy(Integer index, Integer heating, Boolean windowOpenExist) {
        return new OverallReport(index, heating, windowOpenExist);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof OverallReport)) {
            return false;
        }
        OverallReport overallReport = (OverallReport) other;
        return j.c(this.index, overallReport.index) && j.c(this.heating, overallReport.heating) && j.c(this.windowOpenExist, overallReport.windowOpenExist);
    }

    public final Integer getHeating() {
        return this.heating;
    }

    public final Integer getIndex() {
        return this.index;
    }

    public final Boolean getWindowOpenExist() {
        return this.windowOpenExist;
    }

    public int hashCode() {
        Integer num = this.index;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.heating;
        int iHashCode2 = (iHashCode + (num2 == null ? 0 : num2.hashCode())) * 31;
        Boolean bool = this.windowOpenExist;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    public final void setHeating(Integer num) {
        this.heating = num;
    }

    public final void setIndex(Integer num) {
        this.index = num;
    }

    public final void setWindowOpenExist(Boolean bool) {
        this.windowOpenExist = bool;
    }

    public String toString() {
        return "OverallReport(index=" + this.index + ", heating=" + this.heating + ", windowOpenExist=" + this.windowOpenExist + ')';
    }
}
