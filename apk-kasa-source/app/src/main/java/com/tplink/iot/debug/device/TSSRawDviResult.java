package com.tplink.iot.debug.device;

import kotlin.Metadata;

/* JADX INFO: compiled from: DeviceDebugModels.kt */
/* JADX INFO: loaded from: classes4.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\rHÖ\u0001J\t\u0010\u000e\u001a\u00020\u0003HÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u000f"}, d2 = {"Lcom/tplink/iot/debug/device/TSSRawDviResult;", "", "rawDvi", "", "(Ljava/lang/String;)V", "getRawDvi", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "Kasa_2.13.101(402)_20250219092900_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class TSSRawDviResult {

    @z3.c("raw_dvi")
    private final String rawDvi;

    public TSSRawDviResult(String rawDvi) {
        kotlin.jvm.internal.j.h(rawDvi, "rawDvi");
        this.rawDvi = rawDvi;
    }

    public static /* synthetic */ TSSRawDviResult copy$default(TSSRawDviResult tSSRawDviResult, String str, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = tSSRawDviResult.rawDvi;
        }
        return tSSRawDviResult.copy(str);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final String getRawDvi() {
        return this.rawDvi;
    }

    public final TSSRawDviResult copy(String rawDvi) {
        kotlin.jvm.internal.j.h(rawDvi, "rawDvi");
        return new TSSRawDviResult(rawDvi);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof TSSRawDviResult) && kotlin.jvm.internal.j.c(this.rawDvi, ((TSSRawDviResult) other).rawDvi);
    }

    public final String getRawDvi() {
        return this.rawDvi;
    }

    public int hashCode() {
        return this.rawDvi.hashCode();
    }

    public String toString() {
        return "TSSRawDviResult(rawDvi=" + this.rawDvi + ')';
    }
}
