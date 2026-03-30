package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0007J\u000b\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R\u0018\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0018\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/WhitelampCapability;", "", "wtlIntensityRange", "", "reverseSupport", "timeLimitSupport", "timeLimitMaxSec", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getReverseSupport", "()Ljava/lang/String;", "getTimeLimitMaxSec", "getTimeLimitSupport", "getWtlIntensityRange", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WhitelampCapability {

    @z3.c("reverse_support")
    private final String reverseSupport;

    @z3.c("time_limit_max_sec")
    private final String timeLimitMaxSec;

    @z3.c("time_limit_support")
    private final String timeLimitSupport;

    @z3.c("wtl_intensity_range")
    private final String wtlIntensityRange;

    public WhitelampCapability(String str, String str2, String str3, String str4) {
        this.wtlIntensityRange = str;
        this.reverseSupport = str2;
        this.timeLimitSupport = str3;
        this.timeLimitMaxSec = str4;
    }

    public static /* synthetic */ WhitelampCapability copy$default(WhitelampCapability whitelampCapability, String str, String str2, String str3, String str4, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = whitelampCapability.wtlIntensityRange;
        }
        if ((i11 & 2) != 0) {
            str2 = whitelampCapability.reverseSupport;
        }
        if ((i11 & 4) != 0) {
            str3 = whitelampCapability.timeLimitSupport;
        }
        if ((i11 & 8) != 0) {
            str4 = whitelampCapability.timeLimitMaxSec;
        }
        return whitelampCapability.copy(str, str2, str3, str4);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWtlIntensityRange() {
        return this.wtlIntensityRange;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getReverseSupport() {
        return this.reverseSupport;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getTimeLimitSupport() {
        return this.timeLimitSupport;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getTimeLimitMaxSec() {
        return this.timeLimitMaxSec;
    }

    public final WhitelampCapability copy(String wtlIntensityRange, String reverseSupport, String timeLimitSupport, String timeLimitMaxSec) {
        return new WhitelampCapability(wtlIntensityRange, reverseSupport, timeLimitSupport, timeLimitMaxSec);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhitelampCapability)) {
            return false;
        }
        WhitelampCapability whitelampCapability = (WhitelampCapability) other;
        return j.c(this.wtlIntensityRange, whitelampCapability.wtlIntensityRange) && j.c(this.reverseSupport, whitelampCapability.reverseSupport) && j.c(this.timeLimitSupport, whitelampCapability.timeLimitSupport) && j.c(this.timeLimitMaxSec, whitelampCapability.timeLimitMaxSec);
    }

    public final String getReverseSupport() {
        return this.reverseSupport;
    }

    public final String getTimeLimitMaxSec() {
        return this.timeLimitMaxSec;
    }

    public final String getTimeLimitSupport() {
        return this.timeLimitSupport;
    }

    public final String getWtlIntensityRange() {
        return this.wtlIntensityRange;
    }

    public int hashCode() {
        String str = this.wtlIntensityRange;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.reverseSupport;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.timeLimitSupport;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.timeLimitMaxSec;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    public String toString() {
        return "WhitelampCapability(wtlIntensityRange=" + this.wtlIntensityRange + ", reverseSupport=" + this.reverseSupport + ", timeLimitSupport=" + this.timeLimitSupport + ", timeLimitMaxSec=" + this.timeLimitMaxSec + ')';
    }
}
