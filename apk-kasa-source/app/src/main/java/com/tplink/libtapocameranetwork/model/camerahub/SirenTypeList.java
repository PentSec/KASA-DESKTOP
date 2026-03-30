package com.tplink.libtapocameranetwork.model.camerahub;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;
import z3.c;

/* JADX INFO: compiled from: CameraHubModel.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\u000b\u001a\u00020\f2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000e\u001a\u00020\u000fHÖ\u0001J\t\u0010\u0010\u001a\u00020\u0004HÖ\u0001R$\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0005¨\u0006\u0011"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/camerahub/SirenTypeList;", "", "sirenTypeList", "", "", "(Ljava/util/List;)V", "getSirenTypeList", "()Ljava/util/List;", "setSirenTypeList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class SirenTypeList {

    @c("siren_type_list")
    private List<String> sirenTypeList;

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

    public final void setSirenTypeList(List<String> list) {
        j.h(list, "<set-?>");
        this.sirenTypeList = list;
    }

    public String toString() {
        return "SirenTypeList(sirenTypeList=" + this.sirenTypeList + ')';
    }
}
