package com.tplink.libtpnetwork.robotnetwork.datamodel;

import com.tplink.libtpnetwork.IoTNetwork.bean.quicksetup.result.WirelessScanInfoBean;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.f;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0007\b\u0016¢\u0006\u0002\u0010\u0002B3\u0012\u000e\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\b\b\u0002\u0010\n\u001a\u00020\u0007¢\u0006\u0002\u0010\u000bJ\u0011\u0010\u001d\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003J\u0010\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0002\u0010\u0011J\t\u0010\u001f\u001a\u00020\tHÆ\u0003J\t\u0010 \u001a\u00020\u0007HÆ\u0003J@\u0010!\u001a\u00020\u00002\u0010\b\u0002\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u0007HÆ\u0001¢\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\t2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020\u0007HÖ\u0001J\t\u0010&\u001a\u00020'HÖ\u0001R&\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR\"\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0010\n\u0002\u0010\u0014\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001a\u0010\n\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R\u001e\u0010\b\u001a\u00020\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006("}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessScanInfoResult;", "", "()V", "apList", "", "Lcom/tplink/libtpnetwork/IoTNetwork/bean/quicksetup/result/WirelessScanInfoBean;", "startIndex", "", "wepSupported", "", "sum", "(Ljava/util/List;Ljava/lang/Integer;ZI)V", "getApList", "()Ljava/util/List;", "setApList", "(Ljava/util/List;)V", "getStartIndex", "()Ljava/lang/Integer;", "setStartIndex", "(Ljava/lang/Integer;)V", "Ljava/lang/Integer;", "getSum", "()I", "setSum", "(I)V", "getWepSupported", "()Z", "setWepSupported", "(Z)V", "component1", "component2", "component3", "component4", "copy", "(Ljava/util/List;Ljava/lang/Integer;ZI)Lcom/tplink/libtpnetwork/robotnetwork/datamodel/WirelessScanInfoResult;", "equals", "other", "hashCode", "toString", "", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WirelessScanInfoResult {

    @c("ap_list")
    private List<? extends WirelessScanInfoBean> apList;

    @c("start_index")
    private Integer startIndex;
    private int sum;

    @c("wep_supported")
    private boolean wepSupported;

    public WirelessScanInfoResult(List<? extends WirelessScanInfoBean> list, Integer num, boolean z11, int i11) {
        this.apList = list;
        this.startIndex = num;
        this.wepSupported = z11;
        this.sum = i11;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ WirelessScanInfoResult copy$default(WirelessScanInfoResult wirelessScanInfoResult, List list, Integer num, boolean z11, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            list = wirelessScanInfoResult.apList;
        }
        if ((i12 & 2) != 0) {
            num = wirelessScanInfoResult.startIndex;
        }
        if ((i12 & 4) != 0) {
            z11 = wirelessScanInfoResult.wepSupported;
        }
        if ((i12 & 8) != 0) {
            i11 = wirelessScanInfoResult.sum;
        }
        return wirelessScanInfoResult.copy(list, num, z11, i11);
    }

    public final List<WirelessScanInfoBean> component1() {
        return this.apList;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Integer getStartIndex() {
        return this.startIndex;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final boolean getWepSupported() {
        return this.wepSupported;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final int getSum() {
        return this.sum;
    }

    public final WirelessScanInfoResult copy(List<? extends WirelessScanInfoBean> apList, Integer startIndex, boolean wepSupported, int sum) {
        return new WirelessScanInfoResult(apList, startIndex, wepSupported, sum);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WirelessScanInfoResult)) {
            return false;
        }
        WirelessScanInfoResult wirelessScanInfoResult = (WirelessScanInfoResult) other;
        return j.c(this.apList, wirelessScanInfoResult.apList) && j.c(this.startIndex, wirelessScanInfoResult.startIndex) && this.wepSupported == wirelessScanInfoResult.wepSupported && this.sum == wirelessScanInfoResult.sum;
    }

    public final List<WirelessScanInfoBean> getApList() {
        return this.apList;
    }

    public final Integer getStartIndex() {
        return this.startIndex;
    }

    public final int getSum() {
        return this.sum;
    }

    public final boolean getWepSupported() {
        return this.wepSupported;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v3, types: [int] */
    /* JADX WARN: Type inference failed for: r1v6 */
    /* JADX WARN: Type inference failed for: r1v8 */
    public int hashCode() {
        List<? extends WirelessScanInfoBean> list = this.apList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Integer num = this.startIndex;
        int iHashCode2 = (iHashCode + (num != null ? num.hashCode() : 0)) * 31;
        boolean z11 = this.wepSupported;
        ?? r12 = z11;
        if (z11) {
            r12 = 1;
        }
        return ((iHashCode2 + r12) * 31) + Integer.hashCode(this.sum);
    }

    public final void setApList(List<? extends WirelessScanInfoBean> list) {
        this.apList = list;
    }

    public final void setStartIndex(Integer num) {
        this.startIndex = num;
    }

    public final void setSum(int i11) {
        this.sum = i11;
    }

    public final void setWepSupported(boolean z11) {
        this.wepSupported = z11;
    }

    public String toString() {
        return "WirelessScanInfoResult(apList=" + this.apList + ", startIndex=" + this.startIndex + ", wepSupported=" + this.wepSupported + ", sum=" + this.sum + ')';
    }

    public /* synthetic */ WirelessScanInfoResult(List list, Integer num, boolean z11, int i11, int i12, f fVar) {
        this(list, num, (i12 & 4) != 0 ? false : z11, (i12 & 8) != 0 ? 0 : i11);
    }

    public WirelessScanInfoResult() {
        this(null, 0, false, 0);
    }
}
