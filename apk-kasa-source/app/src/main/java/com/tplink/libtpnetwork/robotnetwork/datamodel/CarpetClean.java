package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/CarpetClean;", "", "carpetCleanPrefer", "", "(Ljava/lang/String;)V", "getCarpetCleanPrefer", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class CarpetClean {

    @c("carpet_clean_prefer")
    private final String carpetCleanPrefer;

    public CarpetClean(String carpetCleanPrefer) {
        j.h(carpetCleanPrefer, "carpetCleanPrefer");
        this.carpetCleanPrefer = carpetCleanPrefer;
    }

    public static /* synthetic */ CarpetClean copy$default(CarpetClean carpetClean, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = carpetClean.carpetCleanPrefer;
        }
        return carpetClean.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getCarpetCleanPrefer() {
        return this.carpetCleanPrefer;
    }

    public final CarpetClean copy(String carpetCleanPrefer) {
        j.h(carpetCleanPrefer, "carpetCleanPrefer");
        return new CarpetClean(carpetCleanPrefer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof CarpetClean) && j.c(this.carpetCleanPrefer, ((CarpetClean) other).carpetCleanPrefer);
    }

    public final String getCarpetCleanPrefer() {
        return this.carpetCleanPrefer;
    }

    public int hashCode() {
        return this.carpetCleanPrefer.hashCode();
    }

    public String toString() {
        return "CarpetClean(carpetCleanPrefer=" + this.carpetCleanPrefer + ')';
    }
}
