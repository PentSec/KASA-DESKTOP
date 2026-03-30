package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u001f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J,\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0013J\u0013\u0010\u0014\u001a\u00020\u00062\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0019HÖ\u0001R\u001e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DetectionList;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "snapshotEnable", "", "detectionList", "", "Lcom/tplink/libtapocameranetwork/model/SnapshotPlaybackItem;", "(Ljava/lang/Boolean;Ljava/util/List;)V", "getDetectionList", "()Ljava/util/List;", "getSnapshotEnable", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/lang/Boolean;Ljava/util/List;)Lcom/tplink/libtapocameranetwork/model/DetectionList;", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DetectionList {

    @z3.c("search_detection_list")
    private final List<SnapshotPlaybackItem> detectionList;

    @z3.c("snapshot_enable")
    private final Boolean snapshotEnable;

    public DetectionList(Boolean bool, List<SnapshotPlaybackItem> list) {
        this.snapshotEnable = bool;
        this.detectionList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DetectionList copy$default(DetectionList detectionList, Boolean bool, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            bool = detectionList.snapshotEnable;
        }
        if ((i11 & 2) != 0) {
            list = detectionList.detectionList;
        }
        return detectionList.copy(bool, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Boolean getSnapshotEnable() {
        return this.snapshotEnable;
    }

    public final List<SnapshotPlaybackItem> component2() {
        return this.detectionList;
    }

    public final DetectionList copy(Boolean snapshotEnable, List<SnapshotPlaybackItem> detectionList) {
        return new DetectionList(snapshotEnable, detectionList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DetectionList)) {
            return false;
        }
        DetectionList detectionList = (DetectionList) other;
        return j.c(this.snapshotEnable, detectionList.snapshotEnable) && j.c(this.detectionList, detectionList.detectionList);
    }

    public final List<SnapshotPlaybackItem> getDetectionList() {
        return this.detectionList;
    }

    public final Boolean getSnapshotEnable() {
        return this.snapshotEnable;
    }

    public int hashCode() {
        Boolean bool = this.snapshotEnable;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        List<SnapshotPlaybackItem> list = this.detectionList;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    public String toString() {
        return "DetectionList(snapshotEnable=" + this.snapshotEnable + ", detectionList=" + this.detectionList + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public DetectionList(Wrappers wrappers) {
        j.h(wrappers, "wrappers");
        Module module = Module.PLAYBACK;
        this((Boolean) Model.typeCast(wrappers, module, Section.PLAYBACK_SNAPSHOT_ENABLE), (List) Model.typeCast(wrappers, module, Section.PLAYBACK_SNAPSHOT_LIST));
    }
}
