package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0004HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/SirenTypeList;", "", "sirenTypeList", "", "", "(Ljava/util/List;)V", "getSirenTypeList", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenTypeList {

    @z3.c("siren_type_list")
    private final List<String> sirenTypeList;

    public SirenTypeList(List<String> sirenTypeList) {
        j.h(sirenTypeList, "sirenTypeList");
        this.sirenTypeList = sirenTypeList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SirenTypeList copy$default(SirenTypeList sirenTypeList, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = sirenTypeList.sirenTypeList;
        }
        return sirenTypeList.copy(list);
    }

    public final List<String> component1() {
        return this.sirenTypeList;
    }

    public final SirenTypeList copy(List<String> sirenTypeList) {
        j.h(sirenTypeList, "sirenTypeList");
        return new SirenTypeList(sirenTypeList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof SirenTypeList) && j.c(this.sirenTypeList, ((SirenTypeList) other).sirenTypeList);
    }

    public final List<String> getSirenTypeList() {
        return this.sirenTypeList;
    }

    public int hashCode() {
        return this.sirenTypeList.hashCode();
    }

    public String toString() {
        return "SirenTypeList(sirenTypeList=" + this.sirenTypeList + ')';
    }
}
