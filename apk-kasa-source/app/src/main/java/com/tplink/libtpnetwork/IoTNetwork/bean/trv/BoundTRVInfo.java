package com.tplink.libtpnetwork.IoTNetwork.bean.trv;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: BoundTRVInfo.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0011\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u0011\u0010\u0011\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0002\u0010\rJ,\u0010\u0013\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\u00062\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0010\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u001a"}, d2 = {"Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoundTRVInfo;", "", "boundDeviceList", "", "", "hidden", "", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getBoundDeviceList", "()Ljava/util/List;", "setBoundDeviceList", "(Ljava/util/List;)V", "getHidden", "()Ljava/lang/Boolean;", "setHidden", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/tplink/libtpnetwork/IoTNetwork/bean/trv/BoundTRVInfo;", "equals", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class BoundTRVInfo {

    @c("bound_device_list")
    private List<String> boundDeviceList;

    @c("hidden")
    private Boolean hidden;

    public BoundTRVInfo() {
        this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ BoundTRVInfo copy$default(BoundTRVInfo boundTRVInfo, List list, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = boundTRVInfo.boundDeviceList;
        }
        if ((i11 & 2) != 0) {
            bool = boundTRVInfo.hidden;
        }
        return boundTRVInfo.copy(list, bool);
    }

    public final List<String> component1() {
        return this.boundDeviceList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getHidden() {
        return this.hidden;
    }

    public final BoundTRVInfo copy(List<String> boundDeviceList, Boolean hidden) {
        return new BoundTRVInfo(boundDeviceList, hidden);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BoundTRVInfo)) {
            return false;
        }
        BoundTRVInfo boundTRVInfo = (BoundTRVInfo) other;
        return j.c(this.boundDeviceList, boundTRVInfo.boundDeviceList) && j.c(this.hidden, boundTRVInfo.hidden);
    }

    public final List<String> getBoundDeviceList() {
        return this.boundDeviceList;
    }

    public final Boolean getHidden() {
        return this.hidden;
    }

    public int hashCode() {
        List<String> list = this.boundDeviceList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.hidden;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public final void setBoundDeviceList(List<String> list) {
        this.boundDeviceList = list;
    }

    public final void setHidden(Boolean bool) {
        this.hidden = bool;
    }

    public String toString() {
        return "BoundTRVInfo(boundDeviceList=" + this.boundDeviceList + ", hidden=" + this.hidden + ')';
    }

    public BoundTRVInfo(List<String> list, Boolean bool) {
        this.boundDeviceList = list;
        this.hidden = bool;
    }

    public /* synthetic */ BoundTRVInfo(List list, Boolean bool, int i11, f fVar) {
        this((i11 & 1) != 0 ? null : list, (i11 & 2) != 0 ? null : bool);
    }
}
