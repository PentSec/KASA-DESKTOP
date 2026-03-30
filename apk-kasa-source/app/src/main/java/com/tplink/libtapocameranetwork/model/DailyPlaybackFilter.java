package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006B'\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003¢\u0006\u0002\u0010\tB3\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u000eJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0005HÆ\u0003J;\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001J\t\u0010 \u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0016\u0010\r\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0016\u0010\f\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DailyPlaybackFilter;", "", "userId", "", "date", "", "(ILjava/lang/String;)V", "start", "end", "(ILjava/lang/String;II)V", "id", "channel", "startIndex", "endIndex", "(IIIILjava/lang/String;)V", "getChannel", "()I", "getDate", "()Ljava/lang/String;", "getEndIndex", "getId", "getStartIndex", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DailyPlaybackFilter {
    private final int channel;
    private final String date;

    @z3.c("end_index")
    private final int endIndex;
    private final int id;

    @z3.c("start_index")
    private final int startIndex;

    public DailyPlaybackFilter(int i11, int i12, int i13, int i14, String date) {
        j.h(date, "date");
        this.id = i11;
        this.channel = i12;
        this.startIndex = i13;
        this.endIndex = i14;
        this.date = date;
    }

    public static /* synthetic */ DailyPlaybackFilter copy$default(DailyPlaybackFilter dailyPlaybackFilter, int i11, int i12, int i13, int i14, String str, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i11 = dailyPlaybackFilter.id;
        }
        if ((i15 & 2) != 0) {
            i12 = dailyPlaybackFilter.channel;
        }
        int i16 = i12;
        if ((i15 & 4) != 0) {
            i13 = dailyPlaybackFilter.startIndex;
        }
        int i17 = i13;
        if ((i15 & 8) != 0) {
            i14 = dailyPlaybackFilter.endIndex;
        }
        int i18 = i14;
        if ((i15 & 16) != 0) {
            str = dailyPlaybackFilter.date;
        }
        return dailyPlaybackFilter.copy(i11, i16, i17, i18, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getId() {
        return this.id;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getChannel() {
        return this.channel;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getEndIndex() {
        return this.endIndex;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDate() {
        return this.date;
    }

    public final DailyPlaybackFilter copy(int id2, int channel, int startIndex, int endIndex, String date) {
        j.h(date, "date");
        return new DailyPlaybackFilter(id2, channel, startIndex, endIndex, date);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyPlaybackFilter)) {
            return false;
        }
        DailyPlaybackFilter dailyPlaybackFilter = (DailyPlaybackFilter) other;
        return this.id == dailyPlaybackFilter.id && this.channel == dailyPlaybackFilter.channel && this.startIndex == dailyPlaybackFilter.startIndex && this.endIndex == dailyPlaybackFilter.endIndex && j.c(this.date, dailyPlaybackFilter.date);
    }

    public final int getChannel() {
        return this.channel;
    }

    public final String getDate() {
        return this.date;
    }

    public final int getEndIndex() {
        return this.endIndex;
    }

    public final int getId() {
        return this.id;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public int hashCode() {
        return (((((((Integer.hashCode(this.id) * 31) + Integer.hashCode(this.channel)) * 31) + Integer.hashCode(this.startIndex)) * 31) + Integer.hashCode(this.endIndex)) * 31) + this.date.hashCode();
    }

    public String toString() {
        return "DailyPlaybackFilter(id=" + this.id + ", channel=" + this.channel + ", startIndex=" + this.startIndex + ", endIndex=" + this.endIndex + ", date=" + this.date + ')';
    }

    public /* synthetic */ DailyPlaybackFilter(int i11, int i12, int i13, int i14, String str, int i15, f fVar) {
        this(i11, (i15 & 2) != 0 ? 0 : i12, (i15 & 4) != 0 ? 0 : i13, (i15 & 8) != 0 ? 99 : i14, str);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DailyPlaybackFilter(int i11, String date) {
        this(i11, 0, 0, 0, date, 14, null);
        j.h(date, "date");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public DailyPlaybackFilter(int i11, String date, int i12, int i13) {
        this(i11, 0, i12, i13, date, 2, null);
        j.h(date, "date");
    }
}
