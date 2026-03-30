package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\u0006\u0010\u0014\u001a\u00020\u0010J\u0006\u0010\u0015\u001a\u00020\u0010J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0017"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SpeakerAlgo;", "", "ns", "", "hs", "(Ljava/lang/String;Ljava/lang/String;)V", "getHs", "()Ljava/lang/String;", "setHs", "(Ljava/lang/String;)V", "getNs", "setNs", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "isHsOn", "isNsOn", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SpeakerAlgo {
    private String hs;
    private String ns;

    public SpeakerAlgo(String ns2, String hs2) {
        j.h(ns2, "ns");
        j.h(hs2, "hs");
        this.ns = ns2;
        this.hs = hs2;
    }

    public static /* synthetic */ SpeakerAlgo copy$default(SpeakerAlgo speakerAlgo, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = speakerAlgo.ns;
        }
        if ((i11 & 2) != 0) {
            str2 = speakerAlgo.hs;
        }
        return speakerAlgo.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNs() {
        return this.ns;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHs() {
        return this.hs;
    }

    public final SpeakerAlgo copy(String ns2, String hs2) {
        j.h(ns2, "ns");
        j.h(hs2, "hs");
        return new SpeakerAlgo(ns2, hs2);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SpeakerAlgo)) {
            return false;
        }
        SpeakerAlgo speakerAlgo = (SpeakerAlgo) other;
        return j.c(this.ns, speakerAlgo.ns) && j.c(this.hs, speakerAlgo.hs);
    }

    public final String getHs() {
        return this.hs;
    }

    public final String getNs() {
        return this.ns;
    }

    public int hashCode() {
        return (this.ns.hashCode() * 31) + this.hs.hashCode();
    }

    public final boolean isHsOn() {
        return j.c("on", this.hs);
    }

    public final boolean isNsOn() {
        return j.c("on", this.ns);
    }

    public final void setHs(String str) {
        j.h(str, "<set-?>");
        this.hs = str;
    }

    public final void setNs(String str) {
        j.h(str, "<set-?>");
        this.ns = str;
    }

    public String toString() {
        return "SpeakerAlgo(ns=" + this.ns + ", hs=" + this.hs + ')';
    }
}
