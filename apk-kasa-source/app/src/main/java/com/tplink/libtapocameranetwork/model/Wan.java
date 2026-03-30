package com.tplink.libtapocameranetwork.model;

import com.tplinkra.db.android.model.Device;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\u0004¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Wan;", "", Device.IP_ADDRESS, "", "(Ljava/lang/String;)V", "getIpAddress", "()Ljava/lang/String;", "setIpAddress", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Wan {

    @z3.c("ipaddr")
    private String ipAddress;

    public Wan(String ipAddress) {
        j.h(ipAddress, "ipAddress");
        this.ipAddress = ipAddress;
    }

    public static /* synthetic */ Wan copy$default(Wan wan, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = wan.ipAddress;
        }
        return wan.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIpAddress() {
        return this.ipAddress;
    }

    public final Wan copy(String ipAddress) {
        j.h(ipAddress, "ipAddress");
        return new Wan(ipAddress);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof Wan) && j.c(this.ipAddress, ((Wan) other).ipAddress);
    }

    public final String getIpAddress() {
        return this.ipAddress;
    }

    public int hashCode() {
        return this.ipAddress.hashCode();
    }

    public final void setIpAddress(String str) {
        j.h(str, "<set-?>");
        this.ipAddress = str;
    }

    public String toString() {
        return "Wan(ipAddress=" + this.ipAddress + ')';
    }
}
