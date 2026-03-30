package com.tplink.libtapocameranetwork.model;

import com.tplink.cloud.bean.push.params.NotificationMsgParam;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001c\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003JO\u0010\u001e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\"\u001a\u00020#HÖ\u0001J\t\u0010$\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\rR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u000b\"\u0004\b\u0015\u0010\rR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u000b\"\u0004\b\u0017\u0010\r¨\u0006%"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/VHttpd;", "", "ipaddr", "", "status", "proto", "innerPort", NotificationMsgParam.MessageQueryDirection.DESC, "extPort", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDesc", "()Ljava/lang/String;", "setDesc", "(Ljava/lang/String;)V", "getExtPort", "setExtPort", "getInnerPort", "setInnerPort", "getIpaddr", "setIpaddr", "getProto", "setProto", "getStatus", "setStatus", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class VHttpd {
    private String desc;

    @z3.c("ext_port")
    private String extPort;

    @z3.c("inner_port")
    private String innerPort;
    private String ipaddr;
    private String proto;
    private String status;

    public VHttpd(String str, String str2, String proto, String str3, String str4, String str5) {
        j.h(proto, "proto");
        this.ipaddr = str;
        this.status = str2;
        this.proto = proto;
        this.innerPort = str3;
        this.desc = str4;
        this.extPort = str5;
    }

    public static /* synthetic */ VHttpd copy$default(VHttpd vHttpd, String str, String str2, String str3, String str4, String str5, String str6, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = vHttpd.ipaddr;
        }
        if ((i11 & 2) != 0) {
            str2 = vHttpd.status;
        }
        String str7 = str2;
        if ((i11 & 4) != 0) {
            str3 = vHttpd.proto;
        }
        String str8 = str3;
        if ((i11 & 8) != 0) {
            str4 = vHttpd.innerPort;
        }
        String str9 = str4;
        if ((i11 & 16) != 0) {
            str5 = vHttpd.desc;
        }
        String str10 = str5;
        if ((i11 & 32) != 0) {
            str6 = vHttpd.extPort;
        }
        return vHttpd.copy(str, str7, str8, str9, str10, str6);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getIpaddr() {
        return this.ipaddr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getStatus() {
        return this.status;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getProto() {
        return this.proto;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getInnerPort() {
        return this.innerPort;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDesc() {
        return this.desc;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getExtPort() {
        return this.extPort;
    }

    public final VHttpd copy(String ipaddr, String status, String proto, String innerPort, String desc, String extPort) {
        j.h(proto, "proto");
        return new VHttpd(ipaddr, status, proto, innerPort, desc, extPort);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VHttpd)) {
            return false;
        }
        VHttpd vHttpd = (VHttpd) other;
        return j.c(this.ipaddr, vHttpd.ipaddr) && j.c(this.status, vHttpd.status) && j.c(this.proto, vHttpd.proto) && j.c(this.innerPort, vHttpd.innerPort) && j.c(this.desc, vHttpd.desc) && j.c(this.extPort, vHttpd.extPort);
    }

    public final String getDesc() {
        return this.desc;
    }

    public final String getExtPort() {
        return this.extPort;
    }

    public final String getInnerPort() {
        return this.innerPort;
    }

    public final String getIpaddr() {
        return this.ipaddr;
    }

    public final String getProto() {
        return this.proto;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        String str = this.ipaddr;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.status;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.proto.hashCode()) * 31;
        String str3 = this.innerPort;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.desc;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extPort;
        return iHashCode4 + (str5 != null ? str5.hashCode() : 0);
    }

    public final void setDesc(String str) {
        this.desc = str;
    }

    public final void setExtPort(String str) {
        this.extPort = str;
    }

    public final void setInnerPort(String str) {
        this.innerPort = str;
    }

    public final void setIpaddr(String str) {
        this.ipaddr = str;
    }

    public final void setProto(String str) {
        j.h(str, "<set-?>");
        this.proto = str;
    }

    public final void setStatus(String str) {
        this.status = str;
    }

    public String toString() {
        return "VHttpd(ipaddr=" + this.ipaddr + ", status=" + this.status + ", proto=" + this.proto + ", innerPort=" + this.innerPort + ", desc=" + this.desc + ", extPort=" + this.extPort + ')';
    }
}
