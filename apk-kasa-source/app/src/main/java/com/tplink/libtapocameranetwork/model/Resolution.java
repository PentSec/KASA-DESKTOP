package com.tplink.libtapocameranetwork.model;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bJ\t\u0010\f\u001a\u00020\u0006HÆ\u0003J\t\u0010\r\u001a\u00020\u0006HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\n¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/Resolution;", "", "resolutionType", "Lcom/tplink/libtapocameranetwork/model/ResolutionType;", "(Lcom/tplink/libtapocameranetwork/model/ResolutionType;)V", "secname", "", "resolution", "(Ljava/lang/String;Ljava/lang/String;)V", "getResolution", "()Ljava/lang/String;", "getSecname", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class Resolution {
    private final String resolution;
    private final String secname;

    public Resolution(String secname, String resolution) {
        j.h(secname, "secname");
        j.h(resolution, "resolution");
        this.secname = secname;
        this.resolution = resolution;
    }

    public static /* synthetic */ Resolution copy$default(Resolution resolution, String str, String str2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = resolution.secname;
        }
        if ((i11 & 2) != 0) {
            str2 = resolution.resolution;
        }
        return resolution.copy(str, str2);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getSecname() {
        return this.secname;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getResolution() {
        return this.resolution;
    }

    public final Resolution copy(String secname, String resolution) {
        j.h(secname, "secname");
        j.h(resolution, "resolution");
        return new Resolution(secname, resolution);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Resolution)) {
            return false;
        }
        Resolution resolution = (Resolution) other;
        return j.c(this.secname, resolution.secname) && j.c(this.resolution, resolution.resolution);
    }

    public final String getResolution() {
        return this.resolution;
    }

    public final String getSecname() {
        return this.secname;
    }

    public int hashCode() {
        return (this.secname.hashCode() * 31) + this.resolution.hashCode();
    }

    public String toString() {
        return "Resolution(secname=" + this.secname + ", resolution=" + this.resolution + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public Resolution(ResolutionType resolutionType) {
        this("main", resolutionType.toString());
        j.h(resolutionType, "resolutionType");
    }
}
