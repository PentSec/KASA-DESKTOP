package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.q;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005B%\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003¢\u0006\u0002\u0010\u000bJ\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J-\u0010\u0014\u001a\u00020\u00002\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\bHÖ\u0001J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0016\u0010\n\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0016\u0010\t\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/YearlyPlaybackFilter;", "", "start", "", "end", "(Ljava/lang/String;Ljava/lang/String;)V", "channel", "", "", "startDate", "endDate", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getChannel", "()Ljava/util/List;", "getEndDate", "()Ljava/lang/String;", "getStartDate", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class YearlyPlaybackFilter {
    private final List<Integer> channel;

    @z3.c(FirebaseAnalytics.Param.END_DATE)
    private final String endDate;

    @z3.c(FirebaseAnalytics.Param.START_DATE)
    private final String startDate;

    public YearlyPlaybackFilter(List<Integer> channel, String startDate, String endDate) {
        j.h(channel, "channel");
        j.h(startDate, "startDate");
        j.h(endDate, "endDate");
        this.channel = channel;
        this.startDate = startDate;
        this.endDate = endDate;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ YearlyPlaybackFilter copy$default(YearlyPlaybackFilter yearlyPlaybackFilter, List list, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = yearlyPlaybackFilter.channel;
        }
        if ((i11 & 2) != 0) {
            str = yearlyPlaybackFilter.startDate;
        }
        if ((i11 & 4) != 0) {
            str2 = yearlyPlaybackFilter.endDate;
        }
        return yearlyPlaybackFilter.copy(list, str, str2);
    }

    public final List<Integer> component1() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStartDate() {
        return this.startDate;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getEndDate() {
        return this.endDate;
    }

    public final YearlyPlaybackFilter copy(List<Integer> channel, String startDate, String endDate) {
        j.h(channel, "channel");
        j.h(startDate, "startDate");
        j.h(endDate, "endDate");
        return new YearlyPlaybackFilter(channel, startDate, endDate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof YearlyPlaybackFilter)) {
            return false;
        }
        YearlyPlaybackFilter yearlyPlaybackFilter = (YearlyPlaybackFilter) other;
        return j.c(this.channel, yearlyPlaybackFilter.channel) && j.c(this.startDate, yearlyPlaybackFilter.startDate) && j.c(this.endDate, yearlyPlaybackFilter.endDate);
    }

    public final List<Integer> getChannel() {
        return this.channel;
    }

    public final String getEndDate() {
        return this.endDate;
    }

    public final String getStartDate() {
        return this.startDate;
    }

    public int hashCode() {
        return (((this.channel.hashCode() * 31) + this.startDate.hashCode()) * 31) + this.endDate.hashCode();
    }

    public String toString() {
        return "YearlyPlaybackFilter(channel=" + this.channel + ", startDate=" + this.startDate + ", endDate=" + this.endDate + ')';
    }

    public /* synthetic */ YearlyPlaybackFilter(List list, String str, String str2, int i11, f fVar) {
        this((i11 & 1) != 0 ? q.d(0) : list, str, str2);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public YearlyPlaybackFilter(String start, String end) {
        this(null, start, end, 1, null);
        j.h(start, "start");
        j.h(end, "end");
    }
}
