package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0014\u0010\u0002\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0006J\u0017\u0010\n\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\u000b\u001a\u00020\u00002\u0016\b\u0002\u0010\u0002\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R,\u0010\u0002\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\u0006¨\u0006\u0013"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/PatrolInfoWrapperList;", "", "wrapperList", "", "Lcom/tplink/libtapocameranetwork/model/Wrapper;", "Lcom/tplink/libtapocameranetwork/model/AllPatrolInfo;", "(Ljava/util/List;)V", "getWrapperList", "()Ljava/util/List;", "setWrapperList", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class PatrolInfoWrapperList {

    @z3.c("wrapperList")
    private List<Wrapper<AllPatrolInfo>> wrapperList;

    public PatrolInfoWrapperList(List<Wrapper<AllPatrolInfo>> list) {
        this.wrapperList = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PatrolInfoWrapperList copy$default(PatrolInfoWrapperList patrolInfoWrapperList, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = patrolInfoWrapperList.wrapperList;
        }
        return patrolInfoWrapperList.copy(list);
    }

    public final List<Wrapper<AllPatrolInfo>> component1() {
        return this.wrapperList;
    }

    public final PatrolInfoWrapperList copy(List<Wrapper<AllPatrolInfo>> wrapperList) {
        return new PatrolInfoWrapperList(wrapperList);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof PatrolInfoWrapperList) && j.c(this.wrapperList, ((PatrolInfoWrapperList) other).wrapperList);
    }

    public final List<Wrapper<AllPatrolInfo>> getWrapperList() {
        return this.wrapperList;
    }

    public int hashCode() {
        List<Wrapper<AllPatrolInfo>> list = this.wrapperList;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public final void setWrapperList(List<Wrapper<AllPatrolInfo>> list) {
        this.wrapperList = list;
    }

    public String toString() {
        return "PatrolInfoWrapperList(wrapperList=" + this.wrapperList + ')';
    }
}
