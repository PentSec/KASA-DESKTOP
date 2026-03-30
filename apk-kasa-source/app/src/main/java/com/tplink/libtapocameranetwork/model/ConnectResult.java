package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0007J\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0002\u0010\tJ\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J2\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005HÆ\u0001¢\u0006\u0002\u0010\u0012J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\f¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ConnectResult;", "", "connectTime", "", "mac", "", "supportAp", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)V", "getConnectTime", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getMac", "()Ljava/lang/String;", "getSupportAp", "component1", "component2", "component3", "copy", "(Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;)Lcom/tplink/libtapocameranetwork/model/ConnectResult;", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ConnectResult {

    @z3.c("connect_time")
    private final Integer connectTime;
    private final String mac;

    @z3.c("support_ap")
    private final String supportAp;

    public ConnectResult(Integer num, String str, String str2) {
        this.connectTime = num;
        this.mac = str;
        this.supportAp = str2;
    }

    public static /* synthetic */ ConnectResult copy$default(ConnectResult connectResult, Integer num, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            num = connectResult.connectTime;
        }
        if ((i11 & 2) != 0) {
            str = connectResult.mac;
        }
        if ((i11 & 4) != 0) {
            str2 = connectResult.supportAp;
        }
        return connectResult.copy(num, str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final Integer getConnectTime() {
        return this.connectTime;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getMac() {
        return this.mac;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getSupportAp() {
        return this.supportAp;
    }

    public final ConnectResult copy(Integer connectTime, String mac, String supportAp) {
        return new ConnectResult(connectTime, mac, supportAp);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConnectResult)) {
            return false;
        }
        ConnectResult connectResult = (ConnectResult) other;
        return j.c(this.connectTime, connectResult.connectTime) && j.c(this.mac, connectResult.mac) && j.c(this.supportAp, connectResult.supportAp);
    }

    public final Integer getConnectTime() {
        return this.connectTime;
    }

    public final String getMac() {
        return this.mac;
    }

    public final String getSupportAp() {
        return this.supportAp;
    }

    public int hashCode() {
        Integer num = this.connectTime;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        String str = this.mac;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.supportAp;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public String toString() {
        return "ConnectResult(connectTime=" + this.connectTime + ", mac=" + this.mac + ", supportAp=" + this.supportAp + ')';
    }
}
