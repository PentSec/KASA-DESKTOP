package com.tplink.hellotp.features.device.region;

import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: KasaUserFormFactors.kt */
/* JADX INFO: loaded from: classes3.dex */
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\t\u0010\f\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n¨\u0006\u0014"}, d2 = {"Lcom/tplink/hellotp/features/device/region/KasaFormFactor;", "", "type", "Lcom/tplink/hellotp/features/device/region/KasaFormFactorType;", "suffix", "", "(Lcom/tplink/hellotp/features/device/region/KasaFormFactorType;Ljava/lang/String;)V", "getSuffix", "()Ljava/lang/String;", "getType", "()Lcom/tplink/hellotp/features/device/region/KasaFormFactorType;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "libkasaprotocol_kasaui_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class KasaFormFactor {
    private final String suffix;
    private final KasaFormFactorType type;

    public KasaFormFactor(KasaFormFactorType type, String suffix) {
        j.h(type, "type");
        j.h(suffix, "suffix");
        this.type = type;
        this.suffix = suffix;
    }

    public static /* synthetic */ KasaFormFactor copy$default(KasaFormFactor kasaFormFactor, KasaFormFactorType kasaFormFactorType, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            kasaFormFactorType = kasaFormFactor.type;
        }
        if ((i11 & 2) != 0) {
            str = kasaFormFactor.suffix;
        }
        return kasaFormFactor.copy(kasaFormFactorType, str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final KasaFormFactorType getType() {
        return this.type;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final String getSuffix() {
        return this.suffix;
    }

    public final KasaFormFactor copy(KasaFormFactorType type, String suffix) {
        j.h(type, "type");
        j.h(suffix, "suffix");
        return new KasaFormFactor(type, suffix);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof KasaFormFactor)) {
            return false;
        }
        KasaFormFactor kasaFormFactor = (KasaFormFactor) other;
        return j.c(this.type, kasaFormFactor.type) && j.c(this.suffix, kasaFormFactor.suffix);
    }

    public final String getSuffix() {
        return this.suffix;
    }

    public final KasaFormFactorType getType() {
        return this.type;
    }

    public int hashCode() {
        return (this.type.hashCode() * 31) + this.suffix.hashCode();
    }

    public String toString() {
        return "KasaFormFactor(type=" + this.type + ", suffix=" + this.suffix + ')';
    }
}
