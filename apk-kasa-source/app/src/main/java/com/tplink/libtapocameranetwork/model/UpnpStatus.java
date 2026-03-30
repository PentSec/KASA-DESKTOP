package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u000f\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0006HÆ\u0003J\u0015\u0010\f\u001a\u00020\u00002\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UpnpStatus;", "", "wrappers", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Lcom/tplink/libtapocameranetwork/model/Wrappers;)V", "vHttpd", "Lcom/tplink/libtapocameranetwork/model/VHttpd;", "(Lcom/tplink/libtapocameranetwork/model/VHttpd;)V", "getVHttpd", "()Lcom/tplink/libtapocameranetwork/model/VHttpd;", "setVHttpd", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UpnpStatus {

    @z3.c("vhttpd")
    private VHttpd vHttpd;

    public UpnpStatus(VHttpd vHttpd) {
        this.vHttpd = vHttpd;
    }

    public static /* synthetic */ UpnpStatus copy$default(UpnpStatus upnpStatus, VHttpd vHttpd, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            vHttpd = upnpStatus.vHttpd;
        }
        return upnpStatus.copy(vHttpd);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final VHttpd getVHttpd() {
        return this.vHttpd;
    }

    public final UpnpStatus copy(VHttpd vHttpd) {
        return new UpnpStatus(vHttpd);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof UpnpStatus) && j.c(this.vHttpd, ((UpnpStatus) other).vHttpd);
    }

    public final VHttpd getVHttpd() {
        return this.vHttpd;
    }

    public int hashCode() {
        VHttpd vHttpd = this.vHttpd;
        if (vHttpd == null) {
            return 0;
        }
        return vHttpd.hashCode();
    }

    public final void setVHttpd(VHttpd vHttpd) {
        this.vHttpd = vHttpd;
    }

    public String toString() {
        return "UpnpStatus(vHttpd=" + this.vHttpd + ')';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public UpnpStatus(Wrappers wrappers) {
        UpnpStatus upnpStatus;
        j.h(wrappers, "wrappers");
        List list = (List) Model.typeCast(wrappers, Module.UPNPC, Section.UPNP_STATUS);
        this((list == null || (upnpStatus = (UpnpStatus) CollectionsKt___CollectionsKt.L(list)) == null) ? null : upnpStatus.vHttpd);
    }
}
