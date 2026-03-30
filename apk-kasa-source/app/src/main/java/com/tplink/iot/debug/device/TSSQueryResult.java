package com.tplink.iot.debug.device;

import java.util.List;
import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0011"}, d2 = {"Lcom/tplink/iot/debug/device/TSSQueryResult;", "", "provisioneeList", "", "Lcom/tplink/iot/debug/device/ProvisioneeInfo;", "(Ljava/util/List;)V", "getProvisioneeList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TSSQueryResult {

    @z3.c("pe_list")
    private final List<ProvisioneeInfo> provisioneeList;

    public TSSQueryResult(List<ProvisioneeInfo> provisioneeList) {
        kotlin.jvm.internal.j.h(provisioneeList, "provisioneeList");
        this.provisioneeList = provisioneeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TSSQueryResult copy$default(TSSQueryResult tSSQueryResult, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = tSSQueryResult.provisioneeList;
        }
        return tSSQueryResult.copy(list);
    }

    public final List<ProvisioneeInfo> component1() {
        return this.provisioneeList;
    }

    public final TSSQueryResult copy(List<ProvisioneeInfo> provisioneeList) {
        kotlin.jvm.internal.j.h(provisioneeList, "provisioneeList");
        return new TSSQueryResult(provisioneeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TSSQueryResult) && kotlin.jvm.internal.j.c(this.provisioneeList, ((TSSQueryResult) other).provisioneeList);
    }

    public final List<ProvisioneeInfo> getProvisioneeList() {
        return this.provisioneeList;
    }

    public int hashCode() {
        return this.provisioneeList.hashCode();
    }

    public String toString() {
        return "TSSQueryResult(provisioneeList=" + this.provisioneeList + ')';
    }
}
