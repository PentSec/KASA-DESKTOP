package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\fJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J,\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DailyPlaybackList;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "filterEnable", "", "playbackItemList", "", "Lcom/tplink/libtapocameranetwork/model/DailyPlaybackItem;", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getFilterEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPlaybackItemList", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/libtapocameranetwork/model/DailyPlaybackList;", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DailyPlaybackList {

    @z3.c("filter_enable")
    private final Boolean filterEnable;

    @z3.c("search_video_results")
    private final List<DailyPlaybackItem> playbackItemList;

    public DailyPlaybackList(Boolean bool, List<DailyPlaybackItem> list) {
        this.filterEnable = bool;
        this.playbackItemList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DailyPlaybackList copy$default(DailyPlaybackList dailyPlaybackList, Boolean bool, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = dailyPlaybackList.filterEnable;
        }
        if ((i11 & 2) != 0) {
            list = dailyPlaybackList.playbackItemList;
        }
        return dailyPlaybackList.copy(bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getFilterEnable() {
        return this.filterEnable;
    }

    public final List<DailyPlaybackItem> component2() {
        return this.playbackItemList;
    }

    public final DailyPlaybackList copy(Boolean filterEnable, List<DailyPlaybackItem> playbackItemList) {
        return new DailyPlaybackList(filterEnable, playbackItemList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DailyPlaybackList)) {
            return false;
        }
        DailyPlaybackList dailyPlaybackList = (DailyPlaybackList) other;
        return j.c(this.filterEnable, dailyPlaybackList.filterEnable) && j.c(this.playbackItemList, dailyPlaybackList.playbackItemList);
    }

    public final Boolean getFilterEnable() {
        return this.filterEnable;
    }

    public final List<DailyPlaybackItem> getPlaybackItemList() {
        return this.playbackItemList;
    }

    public int hashCode() {
        Boolean bool = this.filterEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<DailyPlaybackItem> list = this.playbackItemList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DailyPlaybackList(filterEnable=" + this.filterEnable + ", playbackItemList=" + this.playbackItemList + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DailyPlaybackList(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        Module module = Module.PLAYBACK;
        this((Boolean) Model.typeCast(wrappers, module, Section.PLAYBACK_FILTER_ENABLE), Model.extractMapList((List) Model.typeCast(wrappers, module, Section.PLAYBACK_DAILY)));
    }
}
