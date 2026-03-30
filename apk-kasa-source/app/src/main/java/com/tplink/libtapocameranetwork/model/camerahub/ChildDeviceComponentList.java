package com.tplink.libtapocameranetwork.model.camerahub;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\u0011\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J/\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceComponentList;", "", "startIndex", "", "sum", "childComponentList", "", "Lcom/tplink/libtapocameranetwork/model/camerahub/ChildDeviceComponent;", "(IILjava/util/List;)V", "getChildComponentList", "()Ljava/util/List;", "getStartIndex", "()I", "getSum", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChildDeviceComponentList {

    @c("child_component_list")
    private final List<ChildDeviceComponent> childComponentList;

    @c("start_index")
    private final int startIndex;
    private final int sum;

    public ChildDeviceComponentList(int i11, int i12, List<ChildDeviceComponent> list) {
        this.startIndex = i11;
        this.sum = i12;
        this.childComponentList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ChildDeviceComponentList copy$default(ChildDeviceComponentList childDeviceComponentList, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = childDeviceComponentList.startIndex;
        }
        if ((i13 & 2) != 0) {
            i12 = childDeviceComponentList.sum;
        }
        if ((i13 & 4) != 0) {
            list = childDeviceComponentList.childComponentList;
        }
        return childDeviceComponentList.copy(i11, i12, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final List<ChildDeviceComponent> component3() {
        return this.childComponentList;
    }

    public final ChildDeviceComponentList copy(int startIndex, int sum, List<ChildDeviceComponent> childComponentList) {
        return new ChildDeviceComponentList(startIndex, sum, childComponentList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChildDeviceComponentList)) {
            return false;
        }
        ChildDeviceComponentList childDeviceComponentList = (ChildDeviceComponentList) other;
        return this.startIndex == childDeviceComponentList.startIndex && this.sum == childDeviceComponentList.sum && j.c(this.childComponentList, childDeviceComponentList.childComponentList);
    }

    public final List<ChildDeviceComponent> getChildComponentList() {
        return this.childComponentList;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final int getSum() {
        return this.sum;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.startIndex) * 31) + Integer.hashCode(this.sum)) * 31;
        List<ChildDeviceComponent> list = this.childComponentList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "ChildDeviceComponentList(startIndex=" + this.startIndex + ", sum=" + this.sum + ", childComponentList=" + this.childComponentList + ')';
    }
}
