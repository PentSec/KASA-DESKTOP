package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000e\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\t¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ChargingMode;", "", "chargingPrivacyMode", "", "adapterMode", "(Ljava/lang/String;Ljava/lang/String;)V", "getAdapterMode", "()Ljava/lang/String;", "setAdapterMode", "(Ljava/lang/String;)V", "getChargingPrivacyMode", "setChargingPrivacyMode", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ChargingMode {

    @z3.c("adapter_mode")
    private String adapterMode;

    @z3.c("charging_privacy_mode")
    private String chargingPrivacyMode;

    public ChargingMode(String str, String str2) {
        this.chargingPrivacyMode = str;
        this.adapterMode = str2;
    }

    public static /* synthetic */ ChargingMode copy$default(ChargingMode chargingMode, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = chargingMode.chargingPrivacyMode;
        }
        if ((i11 & 2) != 0) {
            str2 = chargingMode.adapterMode;
        }
        return chargingMode.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getChargingPrivacyMode() {
        return this.chargingPrivacyMode;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getAdapterMode() {
        return this.adapterMode;
    }

    public final ChargingMode copy(String chargingPrivacyMode, String adapterMode) {
        return new ChargingMode(chargingPrivacyMode, adapterMode);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ChargingMode)) {
            return false;
        }
        ChargingMode chargingMode = (ChargingMode) other;
        return j.c(this.chargingPrivacyMode, chargingMode.chargingPrivacyMode) && j.c(this.adapterMode, chargingMode.adapterMode);
    }

    public final String getAdapterMode() {
        return this.adapterMode;
    }

    public final String getChargingPrivacyMode() {
        return this.chargingPrivacyMode;
    }

    public int hashCode() {
        String str = this.chargingPrivacyMode;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.adapterMode;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setAdapterMode(String str) {
        this.adapterMode = str;
    }

    public final void setChargingPrivacyMode(String str) {
        this.chargingPrivacyMode = str;
    }

    public String toString() {
        return "ChargingMode(chargingPrivacyMode=" + this.chargingPrivacyMode + ", adapterMode=" + this.adapterMode + ')';
    }
}
