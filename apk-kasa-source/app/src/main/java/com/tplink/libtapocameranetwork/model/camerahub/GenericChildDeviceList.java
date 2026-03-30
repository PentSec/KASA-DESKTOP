package com.tplink.libtapocameranetwork.model.camerahub;

import com.google.gson.j;
import java.util.List;
import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\u0019\u0010\u001aJ\t\u0010\u0003\u001a\u00020\u0002HÆ\u0003J\t\u0010\u0004\u001a\u00020\u0002HÆ\u0003J\u0011\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0003J/\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\u00022\u0010\b\u0002\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005HÆ\u0001J\t\u0010\r\u001a\u00020\fHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0002HÖ\u0001J\u0013\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003R\u001a\u0010\b\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\b\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\u0012\u001a\u0004\b\u0015\u0010\u0014R\"\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\n\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/GenericChildDeviceList;", "", "", "component1", "component2", "", "Lcom/google/gson/j;", "component3", "startIndex", "sum", "childDeviceList", "copy", "", "toString", "hashCode", "other", "", "equals", "I", "getStartIndex", "()I", "getSum", "Ljava/util/List;", "getChildDeviceList", "()Ljava/util/List;", "<init>", "(IILjava/util/List;)V", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1})
public final /* data */ class GenericChildDeviceList {

    @c("child_device_list")
    private final List<j> childDeviceList;

    @c("start_index")
    private final int startIndex;
    private final int sum;

    public GenericChildDeviceList(int i11, int i12, List<j> list) {
        this.startIndex = i11;
        this.sum = i12;
        this.childDeviceList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenericChildDeviceList copy$default(GenericChildDeviceList genericChildDeviceList, int i11, int i12, List list, int i13, Object obj) {
        if ((i13 & 1) != 0) {
            i11 = genericChildDeviceList.startIndex;
        }
        if ((i13 & 2) != 0) {
            i12 = genericChildDeviceList.sum;
        }
        if ((i13 & 4) != 0) {
            list = genericChildDeviceList.childDeviceList;
        }
        return genericChildDeviceList.copy(i11, i12, list);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final List<j> component3() {
        return this.childDeviceList;
    }

    public final GenericChildDeviceList copy(int startIndex, int sum, List<j> childDeviceList) {
        return new GenericChildDeviceList(startIndex, sum, childDeviceList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GenericChildDeviceList)) {
            return false;
        }
        GenericChildDeviceList genericChildDeviceList = (GenericChildDeviceList) other;
        return this.startIndex == genericChildDeviceList.startIndex && this.sum == genericChildDeviceList.sum && kotlin.jvm.internal.j.c(this.childDeviceList, genericChildDeviceList.childDeviceList);
    }

    public final List<j> getChildDeviceList() {
        return this.childDeviceList;
    }

    public final int getStartIndex() {
        return this.startIndex;
    }

    public final int getSum() {
        return this.sum;
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.startIndex) * 31) + Integer.hashCode(this.sum)) * 31;
        List<j> list = this.childDeviceList;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    public String toString() {
        return "GenericChildDeviceList(startIndex=" + this.startIndex + ", sum=" + this.sum + ", childDeviceList=" + this.childDeviceList + ')';
    }
}
