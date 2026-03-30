package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u0011\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u001b\u0010\n\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R&\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DnSwitchCapability;", "", "dnSwitchModeRange", "", "", "(Ljava/util/List;)V", "getDnSwitchModeRange", "()Ljava/util/List;", "setDnSwitchModeRange", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DnSwitchCapability {

    @z3.c("dn_switch_mode_range")
    private List<String> dnSwitchModeRange;

    public DnSwitchCapability(List<String> list) {
        this.dnSwitchModeRange = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ DnSwitchCapability copy$default(DnSwitchCapability dnSwitchCapability, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = dnSwitchCapability.dnSwitchModeRange;
        }
        return dnSwitchCapability.copy(list);
    }

    public final List<String> component1() {
        return this.dnSwitchModeRange;
    }

    public final DnSwitchCapability copy(List<String> dnSwitchModeRange) {
        return new DnSwitchCapability(dnSwitchModeRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof DnSwitchCapability) && j.c(this.dnSwitchModeRange, ((DnSwitchCapability) other).dnSwitchModeRange);
    }

    public final List<String> getDnSwitchModeRange() {
        return this.dnSwitchModeRange;
    }

    public int hashCode() {
        List<String> list = this.dnSwitchModeRange;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setDnSwitchModeRange(List<String> list) {
        this.dnSwitchModeRange = list;
    }

    public String toString() {
        return "DnSwitchCapability(dnSwitchModeRange=" + this.dnSwitchModeRange + ')';
    }
}
