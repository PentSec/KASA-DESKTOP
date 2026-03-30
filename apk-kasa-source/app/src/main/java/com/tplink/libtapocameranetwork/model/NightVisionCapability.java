package com.tplink.libtapocameranetwork.model;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0011\u0010\n\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0003J-\u0010\f\u001a\u00020\u00002\u0010\b\u0002\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0004HÖ\u0001R\u001e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0015"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/NightVisionCapability;", "", "supplementLampType", "", "", "nightVisionModeRange", "(Ljava/util/List;Ljava/util/List;)V", "getNightVisionModeRange", "()Ljava/util/List;", "getSupplementLampType", "component1", "component2", "copy", "equals", "", "other", "getNightVisionModeTypes", "Lcom/tplink/libtapocameranetwork/model/NightVisionModeType;", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class NightVisionCapability {

    @z3.c("night_vision_mode_range")
    private final List<String> nightVisionModeRange;

    @z3.c("supplement_lamp_type")
    private final List<String> supplementLampType;

    public NightVisionCapability(List<String> list, List<String> list2) {
        this.supplementLampType = list;
        this.nightVisionModeRange = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ NightVisionCapability copy$default(NightVisionCapability nightVisionCapability, List list, List list2, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = nightVisionCapability.supplementLampType;
        }
        if ((i11 & 2) != 0) {
            list2 = nightVisionCapability.nightVisionModeRange;
        }
        return nightVisionCapability.copy(list, list2);
    }

    public final List<String> component1() {
        return this.supplementLampType;
    }

    public final List<String> component2() {
        return this.nightVisionModeRange;
    }

    public final NightVisionCapability copy(List<String> supplementLampType, List<String> nightVisionModeRange) {
        return new NightVisionCapability(supplementLampType, nightVisionModeRange);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof NightVisionCapability)) {
            return false;
        }
        NightVisionCapability nightVisionCapability = (NightVisionCapability) other;
        return j.c(this.supplementLampType, nightVisionCapability.supplementLampType) && j.c(this.nightVisionModeRange, nightVisionCapability.nightVisionModeRange);
    }

    public final List<String> getNightVisionModeRange() {
        return this.nightVisionModeRange;
    }

    public final List<NightVisionModeType> getNightVisionModeTypes() {
        ArrayList arrayList = new ArrayList();
        List<String> list = this.nightVisionModeRange;
        if (list != null) {
            Iterator<String> it = list.iterator();
            while (it.hasNext()) {
                NightVisionModeType nightVisionModeTypeFromString = NightVisionModeType.INSTANCE.fromString(it.next());
                if (nightVisionModeTypeFromString != null) {
                    arrayList.add(nightVisionModeTypeFromString);
                }
            }
        }
        return arrayList;
    }

    public final List<String> getSupplementLampType() {
        return this.supplementLampType;
    }

    public int hashCode() {
        List<String> list = this.supplementLampType;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        List<String> list2 = this.nightVisionModeRange;
        return iHashCode + (list2 != null ? list2.hashCode() : 0);
    }

    public String toString() {
        return "NightVisionCapability(supplementLampType=" + this.supplementLampType + ", nightVisionModeRange=" + this.nightVisionModeRange + ')';
    }
}
