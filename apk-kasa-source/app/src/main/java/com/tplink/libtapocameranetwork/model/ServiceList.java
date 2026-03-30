package com.tplink.libtapocameranetwork.model;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Model.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0013\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\u000e\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u0011J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001R\u001c\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/ServiceList;", "", "functions", "", "Lcom/tplink/libtapocameranetwork/model/TapoCareList;", "(Ljava/util/List;)V", "getFunctions", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "isComponentNeedSubscription", "type", "Lcom/tplink/libtapocameranetwork/model/ComponentType;", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class ServiceList {

    @z3.c("service_list")
    private final List<TapoCareList> functions;

    public ServiceList(List<TapoCareList> functions) {
        j.h(functions, "functions");
        this.functions = functions;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ServiceList copy$default(ServiceList serviceList, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = serviceList.functions;
        }
        return serviceList.copy(list);
    }

    public final List<TapoCareList> component1() {
        return this.functions;
    }

    public final ServiceList copy(List<TapoCareList> functions) {
        j.h(functions, "functions");
        return new ServiceList(functions);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        return (other instanceof ServiceList) && j.c(this.functions, ((ServiceList) other).functions);
    }

    public final List<TapoCareList> getFunctions() {
        return this.functions;
    }

    public int hashCode() {
        return this.functions.hashCode();
    }

    public final boolean isComponentNeedSubscription(ComponentType type) {
        j.h(type, "type");
        if (this.functions.isEmpty()) {
            return false;
        }
        Iterator<TapoCareList> it = this.functions.iterator();
        while (it.hasNext()) {
            if (type == ComponentType.fromComponentName(it.next().getName())) {
                return true;
            }
        }
        return false;
    }

    public String toString() {
        return "ServiceList(functions=" + this.functions + ')';
    }
}
