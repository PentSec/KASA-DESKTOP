package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/HDRInfo;", "", "secname", "", "hdr", "", "(Ljava/lang/String;I)V", "getHdr", "()I", "setHdr", "(I)V", "getSecname", "()Ljava/lang/String;", "setSecname", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class HDRInfo {
    private int hdr;
    private String secname;

    public HDRInfo(String secname, int i11) {
        j.h(secname, "secname");
        this.secname = secname;
        this.hdr = i11;
    }

    public static /* synthetic */ HDRInfo copy$default(HDRInfo hDRInfo, String str, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = hDRInfo.secname;
        }
        if ((i12 & 2) != 0) {
            i11 = hDRInfo.hdr;
        }
        return hDRInfo.copy(str, i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSecname() {
        return this.secname;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getHdr() {
        return this.hdr;
    }

    public final HDRInfo copy(String secname, int hdr) {
        j.h(secname, "secname");
        return new HDRInfo(secname, hdr);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HDRInfo)) {
            return false;
        }
        HDRInfo hDRInfo = (HDRInfo) other;
        return j.c(this.secname, hDRInfo.secname) && this.hdr == hDRInfo.hdr;
    }

    public final int getHdr() {
        return this.hdr;
    }

    public final String getSecname() {
        return this.secname;
    }

    public int hashCode() {
        return (this.secname.hashCode() * 31) + Integer.hashCode(this.hdr);
    }

    public final void setHdr(int i11) {
        this.hdr = i11;
    }

    public final void setSecname(String str) {
        j.h(str, "<set-?>");
        this.secname = str;
    }

    public String toString() {
        return "HDRInfo(secname=" + this.secname + ", hdr=" + this.hdr + ')';
    }
}
