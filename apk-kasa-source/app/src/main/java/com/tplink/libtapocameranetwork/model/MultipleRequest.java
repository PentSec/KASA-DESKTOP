package com.tplink.libtapocameranetwork.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.j;

/* JADX INFO: compiled from: Base.kt */
/* JADX INFO: loaded from: classes6.dex */
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\b\u0016\u0012\u0012\u0010\u0002\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00050\u00040\u0003¢\u0006\u0002\u0010\u0006B!\b\u0016\u0012\u0010\u0010\u0002\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tB#\u0012\u0012\u0010\u0002\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\u0002\u0010\u000bJ\u0015\u0010\u0011\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u0003HÆ\u0003J\u0010\u0010\u0012\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0002\u0010\rJ0\u0010\u0013\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0002\u0010\u0014J\u0013\u0010\u0015\u001a\u00020\b2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001R\u0015\u0010\n\u001a\u0004\u0018\u00010\b¢\u0006\n\n\u0002\u0010\u000e\u001a\u0004\b\f\u0010\rR\u001d\u0010\u0002\u001a\u000e\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u001b"}, d2 = {"Lcom/tplink/libtapocameranetwork/model/MultipleRequest;", "", "requests", "", "Lcom/tplink/libtapocameranetwork/model/Request;", "Lcom/tplink/libtapocameranetwork/model/Wrappers;", "(Ljava/util/List;)V", "allowAllType", "", "(Ljava/util/List;Z)V", "emptyProperty", "(Ljava/util/List;Ljava/lang/Boolean;)V", "getEmptyProperty", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getRequests", "()Ljava/util/List;", "component1", "component2", "copy", "(Ljava/util/List;Ljava/lang/Boolean;)Lcom/tplink/libtapocameranetwork/model/MultipleRequest;", "equals", "other", "hashCode", "", "toString", "", "libtapocameranetwork_kasaPlaystoreDistRelease"}, k = 1, mv = {1, 7, 1}, xi = 48)
public final /* data */ class MultipleRequest {
    private final Boolean emptyProperty;
    private final List<Request<?>> requests;

    /* JADX WARN: Multi-variable type inference failed */
    public MultipleRequest(List<? extends Request<?>> list, Boolean bool) {
        this.requests = list;
        this.emptyProperty = bool;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ MultipleRequest copy$default(MultipleRequest multipleRequest, List list, Boolean bool, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            list = multipleRequest.requests;
        }
        if ((i11 & 2) != 0) {
            bool = multipleRequest.emptyProperty;
        }
        return multipleRequest.copy(list, bool);
    }

    public final List<Request<?>> component1() {
        return this.requests;
    }

    /* JADX INFO: renamed from: component2, reason: from getter */
    public final Boolean getEmptyProperty() {
        return this.emptyProperty;
    }

    public final MultipleRequest copy(List<? extends Request<?>> requests, Boolean emptyProperty) {
        return new MultipleRequest(requests, emptyProperty);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MultipleRequest)) {
            return false;
        }
        MultipleRequest multipleRequest = (MultipleRequest) other;
        return j.c(this.requests, multipleRequest.requests) && j.c(this.emptyProperty, multipleRequest.emptyProperty);
    }

    public final Boolean getEmptyProperty() {
        return this.emptyProperty;
    }

    public final List<Request<?>> getRequests() {
        return this.requests;
    }

    public int hashCode() {
        List<Request<?>> list = this.requests;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        Boolean bool = this.emptyProperty;
        return iHashCode + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        return "MultipleRequest(requests=" + this.requests + ", emptyProperty=" + this.emptyProperty + ')';
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleRequest(List<Request<Wrappers>> requests) {
        this(requests, (Boolean) null);
        j.h(requests, "requests");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public MultipleRequest(List<? extends Request<?>> requests, boolean z11) {
        this(requests, (Boolean) null);
        j.h(requests, "requests");
    }
}
