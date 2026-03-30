package com.tplink.libtapocameranetwork.model;

import com.tplink.libtpstreampreconnect.bean.TalkMode;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\u0012\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J1\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\u0006\u0010\u001c\u001a\u00020\u0018J\u0006\u0010\u001d\u001a\u00020\u0018J\u0006\u0010\u001e\u001a\u00020\u0018J\u0006\u0010\u001f\u001a\u00020\u0018J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b¨\u0006!"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MicrophoneAlgo;", "", "ns", "", "hs", TalkMode.AEC, "sys_aec", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAec", "()Ljava/lang/String;", "setAec", "(Ljava/lang/String;)V", "getHs", "setHs", "getNs", "setNs", "getSys_aec", "setSys_aec", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "isAecOn", "isHsOn", "isNsOn", "isSysAecOn", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MicrophoneAlgo {
    private String aec;
    private String hs;
    private String ns;
    private String sys_aec;

    public MicrophoneAlgo(String ns2, String hs2, String aec, String sys_aec) {
        j.h(ns2, "ns");
        j.h(hs2, "hs");
        j.h(aec, "aec");
        j.h(sys_aec, "sys_aec");
        this.ns = ns2;
        this.hs = hs2;
        this.aec = aec;
        this.sys_aec = sys_aec;
    }

    public static /* synthetic */ MicrophoneAlgo copy$default(MicrophoneAlgo microphoneAlgo, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = microphoneAlgo.ns;
        }
        if ((i11 & 2) != 0) {
            str2 = microphoneAlgo.hs;
        }
        if ((i11 & 4) != 0) {
            str3 = microphoneAlgo.aec;
        }
        if ((i11 & 8) != 0) {
            str4 = microphoneAlgo.sys_aec;
        }
        return microphoneAlgo.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getNs() {
        return this.ns;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHs() {
        return this.hs;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getAec() {
        return this.aec;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getSys_aec() {
        return this.sys_aec;
    }

    public final MicrophoneAlgo copy(String ns2, String hs2, String aec, String sys_aec) {
        j.h(ns2, "ns");
        j.h(hs2, "hs");
        j.h(aec, "aec");
        j.h(sys_aec, "sys_aec");
        return new MicrophoneAlgo(ns2, hs2, aec, sys_aec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MicrophoneAlgo)) {
            return false;
        }
        MicrophoneAlgo microphoneAlgo = (MicrophoneAlgo) other;
        return j.c(this.ns, microphoneAlgo.ns) && j.c(this.hs, microphoneAlgo.hs) && j.c(this.aec, microphoneAlgo.aec) && j.c(this.sys_aec, microphoneAlgo.sys_aec);
    }

    public final String getAec() {
        return this.aec;
    }

    public final String getHs() {
        return this.hs;
    }

    public final String getNs() {
        return this.ns;
    }

    public final String getSys_aec() {
        return this.sys_aec;
    }

    public int hashCode() {
        return (((((this.ns.hashCode() * 31) + this.hs.hashCode()) * 31) + this.aec.hashCode()) * 31) + this.sys_aec.hashCode();
    }

    public final boolean isAecOn() {
        return j.c("on", this.aec);
    }

    public final boolean isHsOn() {
        return j.c("on", this.hs);
    }

    public final boolean isNsOn() {
        return j.c("on", this.ns);
    }

    public final boolean isSysAecOn() {
        return j.c("on", this.sys_aec);
    }

    public final void setAec(String str) {
        j.h(str, "<set-?>");
        this.aec = str;
    }

    public final void setHs(String str) {
        j.h(str, "<set-?>");
        this.hs = str;
    }

    public final void setNs(String str) {
        j.h(str, "<set-?>");
        this.ns = str;
    }

    public final void setSys_aec(String str) {
        j.h(str, "<set-?>");
        this.sys_aec = str;
    }

    public String toString() {
        return "MicrophoneAlgo(ns=" + this.ns + ", hs=" + this.hs + ", aec=" + this.aec + ", sys_aec=" + this.sys_aec + ')';
    }
}
