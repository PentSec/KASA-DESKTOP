package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0005HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J)\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0015\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0016"}, d2 = {"Lcom/tplink/iot/debug/device/ProvisioneeInfo;", "", "addr", "", "tick", "", "dvi", "(Ljava/lang/String;ILjava/lang/String;)V", "getAddr", "()Ljava/lang/String;", "getDvi", "getTick", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ProvisioneeInfo {
    private final String addr;
    private final String dvi;
    private final int tick;

    public ProvisioneeInfo(String addr, int i11, String str) {
        kotlin.jvm.internal.j.h(addr, "addr");
        this.addr = addr;
        this.tick = i11;
        this.dvi = str;
    }

    public static /* synthetic */ ProvisioneeInfo copy$default(ProvisioneeInfo provisioneeInfo, String str, int i11, String str2, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            str = provisioneeInfo.addr;
        }
        if ((i12 & 2) != 0) {
            i11 = provisioneeInfo.tick;
        }
        if ((i12 & 4) != 0) {
            str2 = provisioneeInfo.dvi;
        }
        return provisioneeInfo.copy(str, i11, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getAddr() {
        return this.addr;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final int getTick() {
        return this.tick;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDvi() {
        return this.dvi;
    }

    public final ProvisioneeInfo copy(String addr, int tick, String dvi) {
        kotlin.jvm.internal.j.h(addr, "addr");
        return new ProvisioneeInfo(addr, tick, dvi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProvisioneeInfo)) {
            return false;
        }
        ProvisioneeInfo provisioneeInfo = (ProvisioneeInfo) other;
        return kotlin.jvm.internal.j.c(this.addr, provisioneeInfo.addr) && this.tick == provisioneeInfo.tick && kotlin.jvm.internal.j.c(this.dvi, provisioneeInfo.dvi);
    }

    public final String getAddr() {
        return this.addr;
    }

    public final String getDvi() {
        return this.dvi;
    }

    public final int getTick() {
        return this.tick;
    }

    public int hashCode() {
        int iHashCode = ((this.addr.hashCode() * 31) + Integer.hashCode(this.tick)) * 31;
        String str = this.dvi;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    public String toString() {
        return "ProvisioneeInfo(addr=" + this.addr + ", tick=" + this.tick + ", dvi=" + this.dvi + ')';
    }
}
