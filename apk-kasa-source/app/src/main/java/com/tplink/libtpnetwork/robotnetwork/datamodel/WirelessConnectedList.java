package com.tplink.libtpnetwork.robotnetwork.datamodel;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedList;", "", "sum", "", "connectedList", "", "Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessConnectedStatus;", "(ILjava/util/List;)V", "getConnectedList", "()Ljava/util/List;", "getSum", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WirelessConnectedList {

    @c("connected_list")
    private final List<WirelessConnectedStatus> connectedList;
    private final int sum;

    public WirelessConnectedList(int i11, List<WirelessConnectedStatus> connectedList) {
        j.h(connectedList, "connectedList");
        this.sum = i11;
        this.connectedList = connectedList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WirelessConnectedList copy$default(WirelessConnectedList wirelessConnectedList, int i11, List list, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = wirelessConnectedList.sum;
        }
        if ((i12 & 2) != 0) {
            list = wirelessConnectedList.connectedList;
        }
        return wirelessConnectedList.copy(i11, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final List<WirelessConnectedStatus> component2() {
        return this.connectedList;
    }

    public final WirelessConnectedList copy(int sum, List<WirelessConnectedStatus> connectedList) {
        j.h(connectedList, "connectedList");
        return new WirelessConnectedList(sum, connectedList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WirelessConnectedList)) {
            return false;
        }
        WirelessConnectedList wirelessConnectedList = (WirelessConnectedList) other;
        return this.sum == wirelessConnectedList.sum && j.c(this.connectedList, wirelessConnectedList.connectedList);
    }

    public final List<WirelessConnectedStatus> getConnectedList() {
        return this.connectedList;
    }

    public final int getSum() {
        return this.sum;
    }

    public int hashCode() {
        return (Integer.hashCode(this.sum) * 31) + this.connectedList.hashCode();
    }

    public String toString() {
        return "WirelessConnectedList(sum=" + this.sum + ", connectedList=" + this.connectedList + ')';
    }
}
