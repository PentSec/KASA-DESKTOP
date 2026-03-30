package com.tplink.libtapocameranetwork.model;

import com.tplinkra.iot.events.EventConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b'\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B}\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000fJ\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0099\u0001\u0010)\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010*\u001a\u00020+2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010-\u001a\u00020.HÖ\u0001J\t\u0010/\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0018\u0010\r\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0011R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0011R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0011R\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0011R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011¨\u00060"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/DstInfo;", "", EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED, "", "hasRule", "dstSavingsNorthern", "dstStartNorthern", "dstEndNorthern", "dstSavingsSouthern", "dstStartSouthern", "dstEndSouthern", "dstLocalStart", "dstLocalEnd", "dstOffset", "synced", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getDstEndNorthern", "()Ljava/lang/String;", "getDstEndSouthern", "getDstLocalEnd", "getDstLocalStart", "getDstOffset", "getDstSavingsNorthern", "getDstSavingsSouthern", "getDstStartNorthern", "getDstStartSouthern", "getEnabled", "getHasRule", "getSynced", "component1", "component10", "component11", "component12", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class DstInfo {

    @z3.c("dst_end_1")
    private final String dstEndNorthern;

    @z3.c("dst_end_2")
    private final String dstEndSouthern;

    @z3.c("dst_local_end")
    private final String dstLocalEnd;

    @z3.c("dst_local_start")
    private final String dstLocalStart;

    @z3.c("dst_offset")
    private final String dstOffset;

    @z3.c("dst_savings_1")
    private final String dstSavingsNorthern;

    @z3.c("dst_savings_2")
    private final String dstSavingsSouthern;

    @z3.c("dst_start_1")
    private final String dstStartNorthern;

    @z3.c("dst_start_2")
    private final String dstStartSouthern;

    @z3.c(EventConstants.RouterRule.NAME_ROUTER_RULE_ENABLED)
    private final String enabled;

    @z3.c("has_rule")
    private final String hasRule;
    private final String synced;

    public DstInfo(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12) {
        this.enabled = str;
        this.hasRule = str2;
        this.dstSavingsNorthern = str3;
        this.dstStartNorthern = str4;
        this.dstEndNorthern = str5;
        this.dstSavingsSouthern = str6;
        this.dstStartSouthern = str7;
        this.dstEndSouthern = str8;
        this.dstLocalStart = str9;
        this.dstLocalEnd = str10;
        this.dstOffset = str11;
        this.synced = str12;
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getEnabled() {
        return this.enabled;
    }

    /* JADX INFO: renamed from: component10, reason: from getter */
    public final String getDstLocalEnd() {
        return this.dstLocalEnd;
    }

    /* JADX INFO: renamed from: component11, reason: from getter */
    public final String getDstOffset() {
        return this.dstOffset;
    }

    /* JADX INFO: renamed from: component12, reason: from getter */
    public final String getSynced() {
        return this.synced;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getHasRule() {
        return this.hasRule;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getDstSavingsNorthern() {
        return this.dstSavingsNorthern;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getDstStartNorthern() {
        return this.dstStartNorthern;
    }

    /* JADX INFO: renamed from: component5, reason: from getter */
    public final String getDstEndNorthern() {
        return this.dstEndNorthern;
    }

    /* JADX INFO: renamed from: component6, reason: from getter */
    public final String getDstSavingsSouthern() {
        return this.dstSavingsSouthern;
    }

    /* JADX INFO: renamed from: component7, reason: from getter */
    public final String getDstStartSouthern() {
        return this.dstStartSouthern;
    }

    /* JADX INFO: renamed from: component8, reason: from getter */
    public final String getDstEndSouthern() {
        return this.dstEndSouthern;
    }

    /* JADX INFO: renamed from: component9, reason: from getter */
    public final String getDstLocalStart() {
        return this.dstLocalStart;
    }

    public final DstInfo copy(String enabled, String hasRule, String dstSavingsNorthern, String dstStartNorthern, String dstEndNorthern, String dstSavingsSouthern, String dstStartSouthern, String dstEndSouthern, String dstLocalStart, String dstLocalEnd, String dstOffset, String synced) {
        return new DstInfo(enabled, hasRule, dstSavingsNorthern, dstStartNorthern, dstEndNorthern, dstSavingsSouthern, dstStartSouthern, dstEndSouthern, dstLocalStart, dstLocalEnd, dstOffset, synced);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DstInfo)) {
            return false;
        }
        DstInfo dstInfo = (DstInfo) other;
        return j.c(this.enabled, dstInfo.enabled) && j.c(this.hasRule, dstInfo.hasRule) && j.c(this.dstSavingsNorthern, dstInfo.dstSavingsNorthern) && j.c(this.dstStartNorthern, dstInfo.dstStartNorthern) && j.c(this.dstEndNorthern, dstInfo.dstEndNorthern) && j.c(this.dstSavingsSouthern, dstInfo.dstSavingsSouthern) && j.c(this.dstStartSouthern, dstInfo.dstStartSouthern) && j.c(this.dstEndSouthern, dstInfo.dstEndSouthern) && j.c(this.dstLocalStart, dstInfo.dstLocalStart) && j.c(this.dstLocalEnd, dstInfo.dstLocalEnd) && j.c(this.dstOffset, dstInfo.dstOffset) && j.c(this.synced, dstInfo.synced);
    }

    public final String getDstEndNorthern() {
        return this.dstEndNorthern;
    }

    public final String getDstEndSouthern() {
        return this.dstEndSouthern;
    }

    public final String getDstLocalEnd() {
        return this.dstLocalEnd;
    }

    public final String getDstLocalStart() {
        return this.dstLocalStart;
    }

    public final String getDstOffset() {
        return this.dstOffset;
    }

    public final String getDstSavingsNorthern() {
        return this.dstSavingsNorthern;
    }

    public final String getDstSavingsSouthern() {
        return this.dstSavingsSouthern;
    }

    public final String getDstStartNorthern() {
        return this.dstStartNorthern;
    }

    public final String getDstStartSouthern() {
        return this.dstStartSouthern;
    }

    public final String getEnabled() {
        return this.enabled;
    }

    public final String getHasRule() {
        return this.hasRule;
    }

    public final String getSynced() {
        return this.synced;
    }

    public int hashCode() {
        String str = this.enabled;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.hasRule;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.dstSavingsNorthern;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.dstStartNorthern;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.dstEndNorthern;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.dstSavingsSouthern;
        int iHashCode6 = (iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.dstStartSouthern;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.dstEndSouthern;
        int iHashCode8 = (iHashCode7 + (str8 == null ? 0 : str8.hashCode())) * 31;
        String str9 = this.dstLocalStart;
        int iHashCode9 = (iHashCode8 + (str9 == null ? 0 : str9.hashCode())) * 31;
        String str10 = this.dstLocalEnd;
        int iHashCode10 = (iHashCode9 + (str10 == null ? 0 : str10.hashCode())) * 31;
        String str11 = this.dstOffset;
        int iHashCode11 = (iHashCode10 + (str11 == null ? 0 : str11.hashCode())) * 31;
        String str12 = this.synced;
        return iHashCode11 + (str12 != null ? str12.hashCode() : 0);
    }

    public String toString() {
        return "DstInfo(enabled=" + this.enabled + ", hasRule=" + this.hasRule + ", dstSavingsNorthern=" + this.dstSavingsNorthern + ", dstStartNorthern=" + this.dstStartNorthern + ", dstEndNorthern=" + this.dstEndNorthern + ", dstSavingsSouthern=" + this.dstSavingsSouthern + ", dstStartSouthern=" + this.dstStartSouthern + ", dstEndSouthern=" + this.dstEndSouthern + ", dstLocalStart=" + this.dstLocalStart + ", dstLocalEnd=" + this.dstLocalEnd + ", dstOffset=" + this.dstOffset + ", synced=" + this.synced + ')';
    }
}
