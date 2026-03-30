package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/CloudTerraceCruiseInfo;", "", "coordinate", "", "(Ljava/lang/String;)V", "getCoordinate", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CloudTerraceCruiseInfo {

    @z3.c("coord")
    private final String coordinate;

    public CloudTerraceCruiseInfo(String coordinate) {
        j.h(coordinate, "coordinate");
        this.coordinate = coordinate;
    }

    public static /* synthetic */ CloudTerraceCruiseInfo copy$default(CloudTerraceCruiseInfo cloudTerraceCruiseInfo, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = cloudTerraceCruiseInfo.coordinate;
        }
        return cloudTerraceCruiseInfo.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCoordinate() {
        return this.coordinate;
    }

    public final CloudTerraceCruiseInfo copy(String coordinate) {
        j.h(coordinate, "coordinate");
        return new CloudTerraceCruiseInfo(coordinate);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CloudTerraceCruiseInfo) && j.c(this.coordinate, ((CloudTerraceCruiseInfo) other).coordinate);
    }

    public final String getCoordinate() {
        return this.coordinate;
    }

    public int hashCode() {
        return this.coordinate.hashCode();
    }

    public String toString() {
        return "CloudTerraceCruiseInfo(coordinate=" + this.coordinate + ')';
    }
}
