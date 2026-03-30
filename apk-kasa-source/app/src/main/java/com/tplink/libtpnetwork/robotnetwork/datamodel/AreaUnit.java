package com.tplink.libtpnetwork.robotnetwork.datamodel;

import kotlin.Metadata;
import z3.c;

/* JADX INFO: compiled from: DataModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u000f2\u00020\u0001:\u0001\u000fB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\f\u001a\u00020\u0003HÖ\u0001J\t\u0010\r\u001a\u00020\u000eHÖ\u0001R\u0016\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtpnetwork/robotnetwork/datamodel/AreaUnit;", "", "areaUnit", "", "(I)V", "getAreaUnit", "()I", "component1", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "libtpnetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class AreaUnit {
    public static final String AREA_UNIT = "area_unit";

    @c(AREA_UNIT)
    private final int areaUnit;

    public AreaUnit(int i11) {
        this.areaUnit = i11;
    }

    public static /* synthetic */ AreaUnit copy$default(AreaUnit areaUnit, int i11, int i12, Object obj) {
        if ((i12 & 1) != 0) {
            i11 = areaUnit.areaUnit;
        }
        return areaUnit.copy(i11);
    }

    /* JADX INFO: renamed from: component1, reason: from getter */
    public final int getAreaUnit() {
        return this.areaUnit;
    }

    public final AreaUnit copy(int areaUnit) {
        return new AreaUnit(areaUnit);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof AreaUnit) && this.areaUnit == ((AreaUnit) other).areaUnit;
    }

    public final int getAreaUnit() {
        return this.areaUnit;
    }

    public int hashCode() {
        return Integer.hashCode(this.areaUnit);
    }

    public String toString() {
        return "AreaUnit(areaUnit=" + this.areaUnit + ')';
    }
}
