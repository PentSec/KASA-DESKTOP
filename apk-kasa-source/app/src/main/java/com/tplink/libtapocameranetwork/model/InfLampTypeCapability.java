package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0016\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003HÆ\u0003J?\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001d\u001a\u00020\u001eHÖ\u0001J\t\u0010\u001f\u001a\u00020\u0003HÖ\u0001R&\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R \u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010R \u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010¨\u0006 "}, d2 = {"Lcom/tplink/libtapocameranetwork/model/InfLampTypeCapability;", "", "infLampTypeSupport", "", "infLampTypeRange", "", "intensitySupport", "intensityRange", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;)V", "getInfLampTypeRange", "()Ljava/util/List;", "setInfLampTypeRange", "(Ljava/util/List;)V", "getInfLampTypeSupport", "()Ljava/lang/String;", "setInfLampTypeSupport", "(Ljava/lang/String;)V", "getIntensityRange", "setIntensityRange", "getIntensitySupport", "setIntensitySupport", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class InfLampTypeCapability {

    @z3.c("inf_lamp_type_range")
    private List<String> infLampTypeRange;

    @z3.c("inf_lamp_type_support")
    private String infLampTypeSupport;

    @z3.c("intensity_range")
    private String intensityRange;

    @z3.c("intensity_support")
    private String intensitySupport;

    public InfLampTypeCapability(String str, List<String> list, String str2, String str3) {
        this.infLampTypeSupport = str;
        this.infLampTypeRange = list;
        this.intensitySupport = str2;
        this.intensityRange = str3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ InfLampTypeCapability copy$default(InfLampTypeCapability infLampTypeCapability, String str, List list, String str2, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = infLampTypeCapability.infLampTypeSupport;
        }
        if ((i11 & 2) != 0) {
            list = infLampTypeCapability.infLampTypeRange;
        }
        if ((i11 & 4) != 0) {
            str2 = infLampTypeCapability.intensitySupport;
        }
        if ((i11 & 8) != 0) {
            str3 = infLampTypeCapability.intensityRange;
        }
        return infLampTypeCapability.copy(str, list, str2, str3);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getInfLampTypeSupport() {
        return this.infLampTypeSupport;
    }

    public final List<String> component2() {
        return this.infLampTypeRange;
    }

    /* JADX INFO: renamed from: component3, reason: from getter */
    public final String getIntensitySupport() {
        return this.intensitySupport;
    }

    /* JADX INFO: renamed from: component4, reason: from getter */
    public final String getIntensityRange() {
        return this.intensityRange;
    }

    public final InfLampTypeCapability copy(String infLampTypeSupport, List<String> infLampTypeRange, String intensitySupport, String intensityRange) {
        return new InfLampTypeCapability(infLampTypeSupport, infLampTypeRange, intensitySupport, intensityRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfLampTypeCapability)) {
            return false;
        }
        InfLampTypeCapability infLampTypeCapability = (InfLampTypeCapability) other;
        return j.c(this.infLampTypeSupport, infLampTypeCapability.infLampTypeSupport) && j.c(this.infLampTypeRange, infLampTypeCapability.infLampTypeRange) && j.c(this.intensitySupport, infLampTypeCapability.intensitySupport) && j.c(this.intensityRange, infLampTypeCapability.intensityRange);
    }

    public final List<String> getInfLampTypeRange() {
        return this.infLampTypeRange;
    }

    public final String getInfLampTypeSupport() {
        return this.infLampTypeSupport;
    }

    public final String getIntensityRange() {
        return this.intensityRange;
    }

    public final String getIntensitySupport() {
        return this.intensitySupport;
    }

    public int hashCode() {
        String str = this.infLampTypeSupport;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<String> list = this.infLampTypeRange;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        String str2 = this.intensitySupport;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.intensityRange;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    public final void setInfLampTypeRange(List<String> list) {
        this.infLampTypeRange = list;
    }

    public final void setInfLampTypeSupport(String str) {
        this.infLampTypeSupport = str;
    }

    public final void setIntensityRange(String str) {
        this.intensityRange = str;
    }

    public final void setIntensitySupport(String str) {
        this.intensitySupport = str;
    }

    public String toString() {
        return "InfLampTypeCapability(infLampTypeSupport=" + this.infLampTypeSupport + ", infLampTypeRange=" + this.infLampTypeRange + ", intensitySupport=" + this.intensitySupport + ", intensityRange=" + this.intensityRange + ')';
    }
}
