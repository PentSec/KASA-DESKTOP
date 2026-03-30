package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/UpnpPsk;", "", "psk", "", "pskIdentity", "(Ljava/lang/String;Ljava/lang/String;)V", "getPsk", "()Ljava/lang/String;", "setPsk", "(Ljava/lang/String;)V", "getPskIdentity", "setPskIdentity", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class UpnpPsk {
    private String psk;

    @z3.c("psk_identity")
    private String pskIdentity;

    public UpnpPsk(String str, String str2) {
        this.psk = str;
        this.pskIdentity = str2;
    }

    public static /* synthetic */ UpnpPsk copy$default(UpnpPsk upnpPsk, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = upnpPsk.psk;
        }
        if ((i11 & 2) != 0) {
            str2 = upnpPsk.pskIdentity;
        }
        return upnpPsk.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getPsk() {
        return this.psk;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getPskIdentity() {
        return this.pskIdentity;
    }

    public final UpnpPsk copy(String psk, String pskIdentity) {
        return new UpnpPsk(psk, pskIdentity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpnpPsk)) {
            return false;
        }
        UpnpPsk upnpPsk = (UpnpPsk) other;
        return j.c(this.psk, upnpPsk.psk) && j.c(this.pskIdentity, upnpPsk.pskIdentity);
    }

    public final String getPsk() {
        return this.psk;
    }

    public final String getPskIdentity() {
        return this.pskIdentity;
    }

    public int hashCode() {
        String str = this.psk;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pskIdentity;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPsk(String str) {
        this.psk = str;
    }

    public final void setPskIdentity(String str) {
        this.pskIdentity = str;
    }

    public String toString() {
        return "UpnpPsk(psk=" + this.psk + ", pskIdentity=" + this.pskIdentity + ')';
    }
}
