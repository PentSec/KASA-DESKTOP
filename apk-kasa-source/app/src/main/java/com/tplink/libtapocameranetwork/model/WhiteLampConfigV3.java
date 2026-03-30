package com.tplink.libtapocameranetwork.model;

import com.google.firebase.analytics.FirebaseAnalytics;
import com.tplink.libtpffmpeg.FFmpegMediaMetadataRetriever;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005B\u0019\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\tJ\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007HÆ\u0003J!\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0007HÖ\u0001R \u0010\b\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\r¨\u0006\u0018"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/WhiteLampConfigV3;", "", FirebaseAnalytics.Param.LEVEL, "", FFmpegMediaMetadataRetriever.METADATA_KEY_DURATION, "(Ljava/lang/Integer;Ljava/lang/Integer;)V", "wtlIntensityLevel", "", "wtlForceTime", "(Ljava/lang/String;Ljava/lang/String;)V", "getWtlForceTime", "()Ljava/lang/String;", "setWtlForceTime", "(Ljava/lang/String;)V", "getWtlIntensityLevel", "setWtlIntensityLevel", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class WhiteLampConfigV3 {

    @z3.c("wtl_force_time")
    private String wtlForceTime;

    @z3.c("wtl_intensity_level")
    private String wtlIntensityLevel;

    public WhiteLampConfigV3(String str, String str2) {
        this.wtlIntensityLevel = str;
        this.wtlForceTime = str2;
    }

    public static /* synthetic */ WhiteLampConfigV3 copy$default(WhiteLampConfigV3 whiteLampConfigV3, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = whiteLampConfigV3.wtlIntensityLevel;
        }
        if ((i11 & 2) != 0) {
            str2 = whiteLampConfigV3.wtlForceTime;
        }
        return whiteLampConfigV3.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getWtlIntensityLevel() {
        return this.wtlIntensityLevel;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getWtlForceTime() {
        return this.wtlForceTime;
    }

    public final WhiteLampConfigV3 copy(String wtlIntensityLevel, String wtlForceTime) {
        return new WhiteLampConfigV3(wtlIntensityLevel, wtlForceTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhiteLampConfigV3)) {
            return false;
        }
        WhiteLampConfigV3 whiteLampConfigV3 = (WhiteLampConfigV3) other;
        return j.c(this.wtlIntensityLevel, whiteLampConfigV3.wtlIntensityLevel) && j.c(this.wtlForceTime, whiteLampConfigV3.wtlForceTime);
    }

    public final String getWtlForceTime() {
        return this.wtlForceTime;
    }

    public final String getWtlIntensityLevel() {
        return this.wtlIntensityLevel;
    }

    public int hashCode() {
        String str = this.wtlIntensityLevel;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.wtlForceTime;
        return iHashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setWtlForceTime(String str) {
        this.wtlForceTime = str;
    }

    public final void setWtlIntensityLevel(String str) {
        this.wtlIntensityLevel = str;
    }

    public String toString() {
        return "WhiteLampConfigV3(wtlIntensityLevel=" + this.wtlIntensityLevel + ", wtlForceTime=" + this.wtlForceTime + ')';
    }

    public WhiteLampConfigV3(Integer num, Integer num2) {
        this(num != null ? num.toString() : null, num2 != null ? num2.toString() : null);
    }
}
